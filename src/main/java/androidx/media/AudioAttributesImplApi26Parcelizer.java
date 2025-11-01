package androidx.media;

import android.media.AudioAttributes;
import p000X.AbstractC48414N3x;

/* loaded from: classes10.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC48414N3x abstractC48414N3x) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.A01 = (AudioAttributes) abstractC48414N3x.A02(audioAttributesImplApi26.A01, 1);
        audioAttributesImplApi26.A00 = abstractC48414N3x.A01(audioAttributesImplApi26.A00, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC48414N3x abstractC48414N3x) {
        abstractC48414N3x.A07(audioAttributesImplApi26.A01, 1);
        abstractC48414N3x.A06(audioAttributesImplApi26.A00, 2);
    }
}
