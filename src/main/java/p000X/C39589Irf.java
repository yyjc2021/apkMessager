package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Irf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39589Irf extends AbstractC40140J2e {
    public J9V A00;
    public Integer A01;
    public String A02;
    public String A03;
    public Function0 A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39589Irf) {
                C39589Irf c39589Irf = (C39589Irf) obj;
                if (!C24750yX.areEqual(this.A00, c39589Irf.A00) || !C24750yX.areEqual(this.A02, c39589Irf.A02) || !C24750yX.areEqual(this.A03, c39589Irf.A03) || this.A01 != c39589Irf.A01 || !C24750yX.areEqual(this.A04, c39589Irf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A02, C18N.A06(this.A00)) + C18P.A05(this.A03)) * 31;
        Integer num = this.A01;
        return C18N.A07(this.A04, AbstractC36440HSv.A0A(num, AbstractC57729Su7.A00(num), iA04));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Poll(pollMetadata=");
        sbA0k.append(this.A00);
        sbA0k.append(", label=");
        AbstractC36440HSv.A1I(sbA0k, this.A02);
        sbA0k.append(this.A03);
        sbA0k.append(", action=");
        Integer num = this.A01;
        sbA0k.append(num != null ? AbstractC57729Su7.A00(num) : StrictModeDI.empty);
        sbA0k.append(", dismissBottomSheet=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
