package com.example.service;

import org.springframework.stereotype.Service;

import javax.sound.sampled.*;
import java.io.*;

@Service
public class TextToSpeechService {

    private static final String PIPER_DIR =
            System.getProperty("user.dir") + "/piper";

    private static final String PIPER_EXE =
            PIPER_DIR + "/piper.exe";

    private static final String MODEL =
            PIPER_DIR + "/en_US-lessac-medium.onnx";

    private static final String OUTPUT =
            PIPER_DIR + "/output.wav";

    public void speak(String text) {

        try {

            System.out.println("=================================");
            System.out.println("PIPER_DIR  : " + PIPER_DIR);
            System.out.println("PIPER_EXE  : " + PIPER_EXE);
            System.out.println("MODEL      : " + MODEL);
            System.out.println("OUTPUT     : " + OUTPUT);

            System.out.println("Piper Exists : "
                    + new File(PIPER_EXE).exists());

            System.out.println("Model Exists : "
                    + new File(MODEL).exists());

            System.out.println("=================================");

            ProcessBuilder pb = new ProcessBuilder(
                    PIPER_EXE,
                    "--model",
                    MODEL,
                    "--output_file",
                    OUTPUT
            );

            pb.directory(new File(PIPER_DIR));
            pb.redirectErrorStream(true);

            Process process = pb.start();

            try (BufferedWriter writer =
                         new BufferedWriter(
                                 new OutputStreamWriter(
                                         process.getOutputStream()))) {


                System.out.println("TEXT RECEIVED: " + text);

                writer.write(text);
                writer.newLine();
                writer.flush();
            }

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()));

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            int exitCode = process.waitFor();

            System.out.println("Piper Exit Code : " + exitCode);

            if (exitCode == 0) {

                File outputFile = new File(OUTPUT);

                System.out.println(
                        "Output Exists : "
                                + outputFile.exists());

                System.out.println(
                        "Output Size : "
                                + outputFile.length());

                System.out.println(
                        "Absolute Path = " +
                                outputFile.getAbsolutePath());

                System.out.println(
                        "Last Modified = " +
                                outputFile.lastModified());

                playAudio();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void playAudio() {

        try {

            ProcessBuilder pb = new ProcessBuilder(
                    "cmd",
                    "/c",
                    "start",
                    "",
                    OUTPUT
            );

            pb.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
