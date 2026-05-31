package com.smartalarm.sound;

public class SoundProfile {

    private String soundName;
    private int volume;
    private boolean progressiveVolume;

    public SoundProfile(String soundName, int volume, boolean progressiveVolume) {
        this.soundName = soundName;
        this.volume = volume;
        this.progressiveVolume = progressiveVolume;
    }

    public String getSoundName() {
        return soundName;
    }

    public int getVolume() {
        return volume;
    }

    public boolean isProgressiveVolume() {
        return progressiveVolume;
    }

    @Override
    public String toString() {
        return "SoundProfile{" + "soundName='" + soundName + '\'' + ", volume=" + volume + ", progressiveVolume="
                + progressiveVolume + '}';
    }

}
