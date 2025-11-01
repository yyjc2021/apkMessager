package p000X;

import java.util.List;

/* renamed from: X.Jmt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41748Jmt {
    public final JAL A00;
    public final String A01;
    public final List A02;

    public C41748Jmt(JAL jal, String str, List list) {
        this.A02 = list;
        this.A00 = jal;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41748Jmt) {
                C41748Jmt c41748Jmt = (C41748Jmt) obj;
                if (!C24750yX.areEqual(this.A02, c41748Jmt.A02) || !C24750yX.areEqual(this.A00, c41748Jmt.A00) || !C24750yX.areEqual(this.A01, c41748Jmt.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupConsumptionCardDataSources(sources=");
        sbA0k.append(this.A02);
        sbA0k.append(", attributionQuery=");
        sbA0k.append(this.A00);
        sbA0k.append(", searchEngineName=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }

    public C41748Jmt() {
        this(null, null, null);
    }
}
