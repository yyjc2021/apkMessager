package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Irg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39590Irg extends AbstractC40140J2e {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Function0 A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39590Irg) {
                C39590Irg c39590Irg = (C39590Irg) obj;
                if (!C24750yX.areEqual(this.A04, c39590Irg.A04) || !C24750yX.areEqual(this.A03, c39590Irg.A03) || this.A00 != c39590Irg.A00 || !C24750yX.areEqual(this.A01, c39590Irg.A01) || !C24750yX.areEqual(this.A02, c39590Irg.A02) || !C24750yX.areEqual(this.A05, c39590Irg.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04));
        Integer num = this.A00;
        return C18N.A07(this.A05, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A01, AbstractC36440HSv.A0A(num, AbstractC57729Su7.A00(num), iA04))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Image(uri=");
        sbA0k.append(this.A04);
        sbA0k.append(", taskName=");
        sbA0k.append(this.A03);
        sbA0k.append(", action=");
        Integer num = this.A00;
        sbA0k.append(num != null ? AbstractC57729Su7.A00(num) : StrictModeDI.empty);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A01);
        sbA0k.append(this.A02);
        sbA0k.append(", dismissBottomSheet=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }
}
