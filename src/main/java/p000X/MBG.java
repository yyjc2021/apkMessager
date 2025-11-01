package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class MBG extends MN3 {
    public final Context A00;
    public final OVP A01;

    public MBG(Context context, OVP ovp) {
        this.A00 = context;
        this.A01 = ovp;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof MN3) {
                MBG mbg = (MBG) ((MN3) obj);
                if (!this.A00.equals(mbg.A00) || !this.A01.equals(mbg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.A00.hashCode() ^ 1000003) * 1000003) ^ this.A01.hashCode();
    }

    public final String toString() {
        return AbstractC10760Rg.A12("FlagsContext{context=", this.A00.toString(), ", hermeticFileOverrides=", this.A01.toString(), "}");
    }
}
