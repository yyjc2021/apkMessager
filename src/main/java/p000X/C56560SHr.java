package p000X;

import java.util.List;

/* renamed from: X.SHr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56560SHr extends C0JW implements U8T {
    public long A00;
    public long A01;
    public String A02;
    public List A03;

    @Override // p000X.U8T
    public long BD4() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56560SHr) {
                C56560SHr c56560SHr = (C56560SHr) obj;
                if (this.A01 != c56560SHr.A01 || !C24750yX.areEqual(this.A02, c56560SHr.A02) || !C24750yX.areEqual(this.A03, c56560SHr.A03) || this.A00 != c56560SHr.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A00, AnonymousClass002.A03(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass002.A00(this.A01))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreParticipantManagementDelta(sequenceId=");
        AbstractC56225RyY.A17(this.A01, sbA0k);
        sbA0k.append(this.A02);
        sbA0k.append(", participantFbids=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC22351AkC.A00(91));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
