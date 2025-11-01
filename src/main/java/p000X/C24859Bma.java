package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bma */
/* loaded from: classes6.dex */
public final class C24859Bma extends C1H4 {
    public int A00;
    public int A01;
    public ColorStateList A02;
    public ColorStateList A03;
    public View A04;
    public Fragment A05;
    public AbstractC89334Eq A06;
    public FbUserSession A07;
    public ThreadKey A08;
    public C146426sY A09;
    public InterfaceC22548AnS A0A;
    public C4H5 A0B;
    public InterfaceC30135E9v A0C;
    public D1C A0D;
    public C70H A0E;
    public InterfaceC163967lM A0F;
    public InterfaceC30112E8y A0G;
    public InterfaceC30112E8y A0H;
    public Function1 A0I;
    public Function1 A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0115 A[PHI: r36
      0x0115: PHI (r36v2 int) = (r36v1 int), (r36v4 int) binds: [B:25:0x010d, B:27:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C24826Bm3 c24826Bm3;
        C1GB c120995n2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29599DvG.A00);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        FbUserSession fbUserSession = this.A07;
        int iA00 = AbstractC22359AkK.A00(c479229a, new C187438rn(23, c479229a, this), new Object[]{fbUserSession});
        C27857DAn c27857DAn = (C27857DAn) C2J4.A00(c479229a, new C187248rS(this, 15), new Object[]{fbUserSession, this.A08, this.A0H, this.A0G});
        C2JG c2jgA002 = C2JB.A00(c479229a, C29598DvF.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29597DvE.A00);
        C2JI.A00(c479229a, new C187348rc(14, c2jgA002, c2jgA003, c27857DAn), new Object[]{c27857DAn});
        AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) C2J4.A00(c479229a, new C187348rc(15, c2jgA00, c120855moA00, this), new Object[]{c120855moA00});
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C36627Hac(6, c27857DAn, this));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22428AlS(26, c120855moA00, c2jgA00, c479229a, this));
        C29Y c29y = C29X.A02;
        int iCsH = this.A0A.CsH(C0RG.A0u);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iCsH));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0O) {
            boolean z = this.A0E.A07;
            C28u c28u = C28u.CENTER;
            Integer num3 = C0RG.A0C;
            C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(AbstractC165637oT.A0N(AbstractC22362AkN.A0a(null, AbstractC22355AkG.A0e(num3, 1), num, 0), AbstractC165607oQ.A0s(num3, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190057)), num, c28u, 1), 0, C8t6.A02(num)), AbstractC22353AkE.A0l(0, C8t6.A02(C0RG.A0Y)), 0, C8t6.A02(num3));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            InterfaceC22548AnS interfaceC22548AnS = this.A0A;
            InterfaceC30135E9v interfaceC30135E9v = this.A0C;
            ColorStateList colorStateList = this.A02;
            ColorStateList colorStateList2 = this.A03;
            int i = 2132022435;
            if (this.A0K) {
                i = 2132018327;
                boolean z2 = z;
                AbstractC22359AkK.A1J(new C25116Bqj(colorStateList, colorStateList2, interfaceC22548AnS, interfaceC30135E9v, Boolean.valueOf(z2), null, function2A02, i, 416, z), c41681s62, c2h4A0V2, c2h4A0V, c29xA0K);
            }
        }
        if (c27857DAn.A0G.length() == 0) {
            C70H c70h = this.A0E;
            if (c70h.A08) {
                C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
                C41681s6 c41681s63 = c2h4A0V.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V3.A00, 0);
                c1071951tA05.A2O();
                c1071951tA05.A1K(2132344938);
                c1071951tA05.A1A(2132344938);
                c1071951tA05.A2P(-7829368);
                c1071951tA05.A0D();
                c120995n2 = AbstractC165607oQ.A0a(c1071951tA05.A01, c41681s63, c2h4A0V3, c29xA002);
            } else {
                ImmutableList immutableList = c70h.A02;
                C24750yX.A0C(immutableList);
                C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0q(num2, 1.0f, 1), num, 0);
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s64 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z3 = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s64);
                AnonymousClass655.A02(anonymousClass655A0Y, immutableList, C29952E2t.A00, new E42(iA00, 6, this));
                c120995n2 = new C120995n2(c4fk, null, null, abstractC89334Eq, null, c29xA0a, null, AnonymousClass657.A05(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z3), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
            c2h4A0V.A00(c120995n2);
            ImmutableList immutableList2 = c70h.A02;
            C24750yX.A0C(immutableList2);
            int i2 = c70h.A01;
            FbUserSession fbUserSession2 = this.A07;
            int iA08 = AbstractC165627oS.A08(c2jgA00);
            InterfaceC22548AnS interfaceC22548AnS2 = this.A0A;
            int i3 = this.A01;
            int i4 = this.A00;
            Integer numValueOf = Integer.valueOf(R.attr._name_removed__res_0x7f040bc9);
            C4H5 c4h5 = this.A0B;
            C24750yX.A0G(fbUserSession2, 1);
            C18O.A1Q(interfaceC22548AnS2, 4, c4h5);
            C24750yX.A0G(function1A01, 10);
            C24800Bld c24800Bld = new C24800Bld();
            c24800Bld.A04 = fbUserSession2;
            c24800Bld.A08 = immutableList2;
            c24800Bld.A00 = iA08;
            c24800Bld.A05 = interfaceC22548AnS2;
            c24800Bld.A02 = i3;
            c24800Bld.A01 = i4;
            c24800Bld.A07 = numValueOf;
            c24800Bld.A03 = i2;
            c24800Bld.A06 = c4h5;
            c24800Bld.A09 = function1A01;
            c24826Bm3 = c24800Bld;
        } else {
            FbUserSession fbUserSession3 = this.A07;
            InterfaceC22548AnS interfaceC22548AnS3 = this.A0A;
            Fragment fragment = this.A05;
            View view = this.A04;
            CQ5 cq5 = (CQ5) c2jgA002.A00();
            CQ4 cq4 = (CQ4) c2jgA003.A00();
            C4H5 c4h52 = this.A0B;
            AbstractC89334Eq abstractC89334Eq2 = this.A06;
            C146426sY c146426sY = this.A09;
            InterfaceC163967lM interfaceC163967lM = this.A0F;
            C24750yX.A0G(fbUserSession3, 1);
            C24750yX.A0G(interfaceC22548AnS3, 3);
            C18O.A1N(fragment, 4, view);
            AbstractC22362AkN.A1U(cq5, cq4, c4h52);
            C24750yX.A0G(abstractC89334Eq2, 10);
            C24826Bm3 c24826Bm32 = new C24826Bm3();
            c24826Bm32.A04 = fbUserSession3;
            c24826Bm32.A00 = iA00;
            c24826Bm32.A06 = interfaceC22548AnS3;
            c24826Bm32.A02 = fragment;
            c24826Bm32.A01 = view;
            c24826Bm32.A08 = c27857DAn;
            c24826Bm32.A0A = cq5;
            c24826Bm32.A09 = cq4;
            c24826Bm32.A07 = c4h52;
            c24826Bm32.A03 = abstractC89334Eq2;
            c24826Bm32.A05 = c146426sY;
            c24826Bm32.A0B = interfaceC163967lM;
            c24826Bm3 = c24826Bm32;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24826Bm3);
        return C2H5.A0G(c41681s6, c2h4A0V, c29xA00);
    }
}
