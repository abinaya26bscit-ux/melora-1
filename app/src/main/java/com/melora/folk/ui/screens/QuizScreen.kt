package com.melora.folk.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.melora.folk.data.FolkRepository
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MandalaOrnament
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.DeepGold
import com.melora.folk.ui.theme.ForestSage
import com.melora.folk.ui.theme.InkMutedOnDark
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.TerracottaRose
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun QuizScreen(
    bestScore: Int,
    onQuizCompleted: (score: Int) -> Unit,
    contentBottomPadding: PaddingValues
) {
    val questions = FolkRepository.quizQuestions
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    fun restartQuiz() {
        currentIndex = 0
        selectedOption = null
        score = 0
        finished = false
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 14.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Page Header
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Heritage Quiz",
                    style = MaterialTheme.typography.displayMedium,
                    color = RoyalPurple
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Test your knowledge of Indian folk music, instruments & traditions.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
            }
        }

        // Royal Purple Score Banner
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(22.dp),
                color = VelvetNight,
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.6f)),
                shadowElevation = 6.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(listOf(VelvetNight, RoyalPurple, PlumAccent))
                        )
                ) {
                    MandalaOrnament(
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.CenterEnd)
                            .padding(end = 4.dp),
                        color = BrightGold.copy(alpha = 0.18f),
                        spinning = false
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(BrightGold),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Quiz,
                                    contentDescription = null,
                                    tint = VelvetNight,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "BEST SCORE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrightGold
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.Star,
                                        contentDescription = null,
                                        tint = BrightGold,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "$bestScore / ${questions.size}",
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = InkOnDark
                                    )
                                }
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "CURRENT RUN",
                                style = MaterialTheme.typography.labelSmall,
                                color = InkMutedOnDark
                            )
                            Text(
                                text = "$score pts",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = ChampagneGold
                            )
                        }
                    }
                }
            }
        }

        // Active Question Card or Results Card
        item {
            if (finished) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = WarmAlabaster,
                    border = BorderStroke(1.2.dp, AntiqueGold),
                    shadowElevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(listOf(RoyalPurple, PlumAccent))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = BrightGold,
                                modifier = Modifier.size(44.dp)
                            )
                        }
                        Spacer(Modifier.height(14.dp))
                        GoldBadge(text = "QUIZ COMPLETE")
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "$score / ${questions.size}",
                            style = MaterialTheme.typography.displayLarge,
                            color = RoyalPurple
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = when {
                                score == questions.size -> "Maestro of Indian Folk Heritage!"
                                score >= 3 -> "Wonderful knowledge of regional traditions!"
                                else -> "Great start — explore more melodies and try again!"
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            color = InkSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(20.dp))
                        Button(
                            onClick = { restartQuiz() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalPurple,
                                contentColor = BrightGold
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Play Again",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }
                    }
                }
            } else {
                val question = questions[currentIndex]
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = WarmAlabaster,
                    border = BorderStroke(1.dp, SandBorder),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GoldBadge(text = "QUESTION ${currentIndex + 1} OF ${questions.size}")
                            Text(
                                text = "Restart",
                                style = MaterialTheme.typography.labelMedium,
                                color = PlumAccent,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { restartQuiz() }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        LinearProgressIndicator(
                            progress = { (currentIndex + 1f) / questions.size },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = AntiqueGold,
                            trackColor = ChampagneGold
                        )

                        Text(
                            text = question.question,
                            style = MaterialTheme.typography.headlineMedium,
                            color = InkPrimary
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            question.options.forEachIndexed { idx, option ->
                                val isPicked = selectedOption == idx
                                val isCorrect = idx == question.correctIndex
                                val bg = when {
                                    selectedOption == null -> CreamCanvas
                                    isCorrect -> ForestSage.copy(alpha = 0.16f)
                                    isPicked && !isCorrect -> TerracottaRose.copy(alpha = 0.16f)
                                    else -> CreamCanvas
                                }
                                val borderColor = when {
                                    selectedOption == null -> SandBorder
                                    isCorrect -> ForestSage
                                    isPicked && !isCorrect -> TerracottaRose
                                    else -> SandBorder
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable(enabled = selectedOption == null) {
                                            selectedOption = idx
                                            if (idx == question.correctIndex) {
                                                score++
                                            }
                                        },
                                    shape = RoundedCornerShape(16.dp),
                                    color = bg,
                                    border = BorderStroke(1.2.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(28.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        if (selectedOption != null && isCorrect) ForestSage
                                                        else ChampagneGold
                                                    ),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = ('A' + idx).toString(),
                                                    style = MaterialTheme.typography.labelLarge.copy(
                                                        fontWeight = FontWeight.Bold
                                                    ),
                                                    color = if (selectedOption != null && isCorrect) {
                                                        InkOnDark
                                                    } else RoyalPurple
                                                )
                                            }
                                            Spacer(Modifier.width(12.dp))
                                            Text(
                                                text = option,
                                                style = MaterialTheme.typography.titleSmall.copy(
                                                    fontWeight = FontWeight.SemiBold
                                                ),
                                                color = InkPrimary
                                            )
                                        }
                                        if (selectedOption != null && isCorrect) {
                                            Icon(
                                                imageVector = Icons.Filled.CheckCircle,
                                                contentDescription = "Correct",
                                                tint = ForestSage,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (selectedOption != null) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = ChampagneGold.copy(alpha = 0.65f),
                                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Lightbulb,
                                        contentDescription = null,
                                        tint = DeepGold,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = if (selectedOption == question.correctIndex) {
                                                "Correct!"
                                            } else {
                                                "Good try!"
                                            },
                                            style = MaterialTheme.typography.labelLarge.copy(
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = if (selectedOption == question.correctIndex) {
                                                ForestSage
                                            } else RoyalPurple
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = question.explanation,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = InkPrimary
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = {
                                    if (currentIndex + 1 >= questions.size) {
                                        onQuizCompleted(score)
                                        finished = true
                                    } else {
                                        currentIndex++
                                        selectedOption = null
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = RoyalPurple,
                                    contentColor = BrightGold
                                ),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = if (currentIndex + 1 >= questions.size) {
                                        "See Final Score"
                                    } else {
                                        "Next Question"
                                    },
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
