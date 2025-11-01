package androidx.media;

import android.media.AudioAttributes;
import p000X.AbstractC48414N3x;

/* loaded from: classes10.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC48414N3x abstractC48414N3x) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.A01 = (AudioAttributes) abstractC48414N3x.A02(audioAttributesImplApi21.A01, 1);
        audioAttributesImplApi21.A00 = abstractC48414N3x.A01(audioAttributesImplApi21.A00, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC48414N3x abstractC48414N3x) {
        abstractC48414N3x.A07(audioAttributesImplApi21.A01, 1);
        abstractC48414N3x.A06(audioAttributesImplApi21.A00, 2);
    }
}
