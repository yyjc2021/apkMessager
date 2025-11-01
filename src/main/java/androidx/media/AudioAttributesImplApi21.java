package androidx.media;

import android.media.AudioAttributes;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {
    public int A00 = -1;
    public AudioAttributes A01;

    @Override // androidx.media.AudioAttributesImpl
    public Object AZu() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.A01.equals(((AudioAttributesImplApi21) obj).A01);
        }
        return false;
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioAttributesCompat: audioattributes=");
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }
}
