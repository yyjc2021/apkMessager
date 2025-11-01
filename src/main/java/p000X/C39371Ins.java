package p000X;

import java.util.Map;

/* renamed from: X.Ins, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39371Ins extends AbstractC36793HdN {
    public JT1 A00;
    public LDG A01;
    public Map A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39371Ins) {
                C39371Ins c39371Ins = (C39371Ins) obj;
                if (!C24750yX.areEqual(this.A00, c39371Ins.A00) || !C24750yX.areEqual(this.A02, c39371Ins.A02) || !C24750yX.areEqual(this.A01, c39371Ins.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuccessWithAction(action=");
        sbA0k.append(this.A00);
        sbA0k.append(", externalVariables=");
        sbA0k.append(this.A02);
        sbA0k.append(", fetchSummaryData=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
