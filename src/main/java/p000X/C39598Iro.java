package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Iro, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39598Iro extends J1B {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39598Iro) && this.A00 == ((C39598Iro) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return AbstractC22353AkE.A04(1 != iIntValue ? "MESSENGER" : "IG_DIRECT", iIntValue);
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC93764aE.A0b("AiLookupFeedbackSurface(surface=", num != null ? 1 - num.intValue() != 0 ? "MESSENGER" : "IG_DIRECT" : StrictModeDI.empty);
    }
}
