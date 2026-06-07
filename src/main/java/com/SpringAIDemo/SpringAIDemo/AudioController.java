package com.SpringAIDemo.SpringAIDemo;

import com.openai.models.audio.AudioResponseFormat;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class AudioController {

    private OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;

    public AudioController(OpenAiAudioTranscriptionModel openAiAudioSpeechModel) {
        this.openAiAudioTranscriptionModel = openAiAudioSpeechModel;
    }



    @PostMapping("api/stt")
    public String speechToText(@RequestParam MultipartFile file) {

        OpenAiAudioTranscriptionOptions options = OpenAiAudioTranscriptionOptions.builder()
                .language("kn") // Set the language
                .responseFormat(AudioResponseFormat.SRT) // Provide the timestamp
                .build();

        AudioTranscriptionPrompt audioTranscriptionPrompt = new AudioTranscriptionPrompt(file.getResource(), options);
        return openAiAudioTranscriptionModel.call(audioTranscriptionPrompt).getResult().getOutput();
    }
}
