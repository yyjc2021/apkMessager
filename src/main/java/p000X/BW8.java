package p000X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;

/* loaded from: classes6.dex */
public final class BW8 extends C0JW implements E8Y {
    public MusicData A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW8) {
                BW8 bw8 = (BW8) obj;
                if (!C24750yX.areEqual(this.A00, bw8.A00) || !C24750yX.areEqual(this.A02, bw8.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.E8Y
    public String getId() {
        return this.A01;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, C18N.A06(this.A00));
    }
}
