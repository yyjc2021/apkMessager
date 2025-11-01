package androidx.media;

import p000X.AbstractC48414N3x;
import p000X.ORA;

/* loaded from: classes9.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC48414N3x abstractC48414N3x) throws Throwable {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        ORA oraA04 = audioAttributesCompat.A00;
        if (abstractC48414N3x.A09(1)) {
            oraA04 = abstractC48414N3x.A04();
        }
        audioAttributesCompat.A00 = (AudioAttributesImpl) oraA04;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC48414N3x abstractC48414N3x) throws Throwable {
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.A00;
        abstractC48414N3x.A05(1);
        abstractC48414N3x.A08(audioAttributesImpl);
    }
}
