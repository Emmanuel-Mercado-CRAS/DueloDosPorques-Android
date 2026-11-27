package br.com.escolacivicomilitar.duelodosporques

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.escolacivicomilitar.duelodosporques.ui.AppDuelo
import br.com.escolacivicomilitar.duelodosporques.ui.TemaDuelo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TemaDuelo {
                AppDuelo()
            }
        }
    }
}
