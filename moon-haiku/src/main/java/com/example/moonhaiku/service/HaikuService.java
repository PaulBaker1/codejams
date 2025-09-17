package com.example.moonhaiku.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.moonhaiku.model.Haiku;

@Service
public class HaikuService {
    private final List<Haiku> haikus = new ArrayList<>(List.of(
    new Haiku("Moonlight on the lake,", "Silent ripples tell a tale,", "Dreams drift with the stars."),
    new Haiku("Silver crescent hangs,", "Over quiet purple skies,", "Owls whisper softly."),
    new Haiku("Dark horizon glows,", "Full moon climbs the sleepy clouds,", "Night exhales in peace."),
    new Haiku("Shadowed craters shine,", "Ancient secrets carved in stone,", "Lunar songs endure."),
    new Haiku("Moonlit night,", "Stars twinkle above,", "Silence wraps the world.")
    ));

    private final Random random = new Random();

    public Haiku getRandom() {
        return haikus.get(random.nextInt(haikus.size()));
    }

    public void addHaiku(Haiku haiku) {
        haikus.add(haiku);
    }

    public List<Haiku> getAll() {
        return haikus;
    }

}
