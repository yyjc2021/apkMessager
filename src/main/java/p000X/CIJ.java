package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes6.dex */
public final class CIJ extends CQH {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CIJ) && this.A00 == ((CIJ) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return AbstractC22353AkE.A04(1 != iIntValue ? "NUX_DISCLAIMERS" : "NUX_VOICE_SELECTOR", iIntValue);
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC93764aE.A0b("Dismissed(stage=", num != null ? 1 - num.intValue() != 0 ? "NUX_DISCLAIMERS" : "NUX_VOICE_SELECTOR" : StrictModeDI.empty);
    }
}
