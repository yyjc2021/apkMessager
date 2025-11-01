package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jlu */
/* loaded from: classes8.dex */
public final class C41693Jlu {
    public I10 A00;
    public InterfaceC44243KtP A01;
    public InterfaceC44244KtQ A02;
    public Integer A03;
    public Long A04;
    public JIX A05 = JIX.A00;
    public final C41681s6 A06;

    public C41693Jlu(C41681s6 c41681s6) {
        this.A06 = c41681s6;
    }

    public static void A00(C41693Jlu c41693Jlu, String str) {
        c41693Jlu.A01(CallerContext.A0B(str)).A01();
    }

    public final C40289J8k A01(CallerContext callerContext) {
        C1GB c1gbA0T;
        C41681s6 c41681s6 = this.A06;
        C40964JZt c40964JZt = new C40964JZt(C41681s6.A00(c41681s6));
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        I10 i10 = this.A00;
        if (i10 != null) {
            i10.A01 = new C40606JKx(c40964JZt);
            i10.A02 = new C40607JKy(c40964JZt);
            c1gbA0T = i10.A0T(callerContext);
        } else {
            c1gbA0T = null;
        }
        anonymousClass273A00.A2P(c1gbA0T);
        anonymousClass273A00.A10(AbstractC41930Jrv.A01(EnumC40031Iyv.A1J, c41681s6));
        anonymousClass273A00.A11(AbstractC41930Jrv.A01(EnumC40031Iyv.A1K, c41681s6));
        AnonymousClass271 anonymousClass271 = anonymousClass273A00.A00;
        InterfaceC44243KtP interfaceC44243KtP = this.A01;
        InterfaceC44244KtQ interfaceC44244KtQ = this.A02;
        Long l = this.A04;
        Integer num = this.A03;
        C40289J8k c40289J8k = new C40289J8k();
        c40289J8k.A04 = c41681s6;
        c40289J8k.A03 = anonymousClass271;
        c40289J8k.A00 = c40964JZt;
        c40289J8k.A01 = interfaceC44243KtP;
        c40289J8k.A02 = interfaceC44244KtQ;
        c40289J8k.A06 = l;
        c40289J8k.A05 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40289J8k;
    }
}
