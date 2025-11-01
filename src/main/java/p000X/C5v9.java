package p000X;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImplApi26;

/* renamed from: X.5v9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5v9 {
    public final AudioAttributes.Builder A00;

    public C5v9(int i) {
        this.A00 = new AudioAttributes.Builder();
    }

    public AudioAttributesImplApi26 A00() {
        AudioAttributes audioAttributesBuild = this.A00.build();
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.A01 = audioAttributesBuild;
        audioAttributesImplApi26.A00 = -1;
        return audioAttributesImplApi26;
    }

    public C5v9() {
        this(0);
    }
}
