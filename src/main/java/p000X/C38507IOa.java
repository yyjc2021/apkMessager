package p000X;

import android.text.TextUtils;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOa */
/* loaded from: classes8.dex */
public final class C38507IOa extends C1H4 {
    public Integer A00 = null;
    public Function0 A01 = null;

    public C38507IOa() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0C = AbstractC165627oS.A0C();
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0O = AbstractC22361AkM.A0O(C61672qw.A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A09, zA1b ? 1 : 0, jA0B), AbstractC165607oQ.A0s(C0RG.A0B, zA1b ? 1 : 0, jA0B), zA1b ? 1 : 0, jA0C), C0RG.A01, 0.0f, 1), C0RG.A0C, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = this.A00;
        CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(AbstractC480029j.A08(c2h4A0V, num != null ? num.intValue() : 2132026453), JGP.A00(c2h4A0V, new C43994Kop(5, C43984Kob.A00(c2h4A0V, 34), this)));
        C24750yX.A0C(charSequenceExpandTemplate);
        c2h4A0V.A00(new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A0o, C39688ItG.A00(AbstractC165617oR.A03()), charSequenceExpandTemplate, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b));
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0O);
    }
}
