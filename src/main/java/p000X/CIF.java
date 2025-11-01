package p000X;

import androidx.fragment.app.Fragment;

/* loaded from: classes6.dex */
public final class CIF extends CQG {
    public Fragment A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CIF) && C24750yX.areEqual(this.A00, ((CIF) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceCardCreated(fragment=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
