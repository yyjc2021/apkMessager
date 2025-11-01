package androidx.media;

import p000X.AbstractC48414N3x;

/* loaded from: classes10.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC48414N3x abstractC48414N3x) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.A03 = abstractC48414N3x.A01(audioAttributesImplBase.A03, 1);
        audioAttributesImplBase.A00 = abstractC48414N3x.A01(audioAttributesImplBase.A00, 2);
        audioAttributesImplBase.A01 = abstractC48414N3x.A01(audioAttributesImplBase.A01, 3);
        audioAttributesImplBase.A02 = abstractC48414N3x.A01(audioAttributesImplBase.A02, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC48414N3x abstractC48414N3x) {
        abstractC48414N3x.A06(audioAttributesImplBase.A03, 1);
        abstractC48414N3x.A06(audioAttributesImplBase.A00, 2);
        abstractC48414N3x.A06(audioAttributesImplBase.A01, 3);
        abstractC48414N3x.A06(audioAttributesImplBase.A02, 4);
    }
}
