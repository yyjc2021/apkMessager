package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bm4 */
/* loaded from: classes6.dex */
public final class C24827Bm4 extends C1H4 {
    public int A00;
    public int A01;
    public C57162hE A02;
    public InterfaceC22548AnS A03;
    public Boolean A04;
    public String A05;
    public Function0 A06;
    public Function1 A07;
    public Function2 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0Y;
        C2GG c2ggA05;
        C24750yX.A0G(c479229a, 0);
        C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        InterfaceC22548AnS interfaceC22548AnS = this.A03;
        Drawable drawable = (Drawable) AbstractC22357AkI.A0k(c479229a, this, new Object[]{interfaceC22548AnS}, 37);
        ColorStateList colorStateList = (ColorStateList) C2J4.A00(c479229a, new C22462Am2(this, 4), new Object[]{interfaceC22548AnS});
        ColorStateList colorStateList2 = (ColorStateList) C2J4.A00(c479229a, new C22462Am2(this, 5), new Object[]{interfaceC22548AnS});
        List list = (List) C2J4.A00(c479229a, C43490KgJ.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29612DvT.A00);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        int i = this.A00;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, i));
        long jA02 = C8t6.A02(num);
        long jA022 = C8t6.A02(C0RG.A0C);
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA0d, AbstractC165607oQ.A0r(0, jA02), 0, jA022);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (c146606sq.A02()) {
            C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 0, C8t6.A02(C0RG.A01));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
            InterfaceC22548AnS.A01(c2ggA0K, interfaceC22548AnS, (c2jgA00.A00() == CJD.A02 || (c146606sq.A02() && this.A0A)) ? C0RG.A0P : C0RG.A0L);
            AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A2a, c45761zkA0O);
            AbstractC165617oR.A1L(c2ggA0K, new C22394Aku(31, c146606sq, this, c2h4A0V2));
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V2);
            anonymousClass271A0Y = C2H5.A0Y(c41681s62, c2h4A0V2, c29xA00);
        } else {
            anonymousClass271A0Y = null;
        }
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(anonymousClass271A0Y, c2h4A0V);
        BZI bziA06 = C25497BxZ.A06(c41681s6A0M);
        bziA06.A2P(fbUserSessionA0G);
        C57162hE c57162hE = this.A02;
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A0D = c57162hE;
        c25497BxZ.A06 = drawable;
        c25497BxZ.A00 = C01892.fb_ic_cross_circle_filled_16;
        bziA06.A1A(C01882._name_removed__res_0x7f19005b);
        String str = this.A05;
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0F = str;
        c25497BxZ2.A01 = 2132344837;
        C2GF c2gfA0E = null;
        bziA06.A01.A0B = AbstractC165607oQ.A0b(new C22394Aku(32, c146606sq, this, c2h4A0V));
        if (!c146606sq.A02()) {
            C2GG c2ggA052 = C2GF.A05(c41681s6A0M);
            AbstractC49322Fi.A00(c2ggA052, C61682qx.A00(null, C0RG.A0B, 0, jA022));
            InterfaceC22548AnS.A01(c2ggA052, interfaceC22548AnS, C0RG.A0Q);
            c2ggA052.A2S(C01892.fb_ic_magnifying_glass_outline_16);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA052);
        }
        bziA06.A2Q(c2gfA0E);
        if (c146606sq.A02()) {
            c2ggA05 = C2GF.A05(c41681s6A0M);
            InterfaceC22548AnS.A01(c2ggA05, interfaceC22548AnS, !this.A09 ? C0RG.A0P : C0RG.A0L);
            AbstractC165617oR.A16(c2ggA05, this.A0B ? EnumC34131dQ.A6G : EnumC34131dQ.A0l, c45761zkA0O);
            AbstractC165617oR.A1L(c2ggA05, new C22393Akt(48, c2h4A0V, this));
            c2ggA05.A17(2132023154);
        } else {
            c2ggA05 = null;
        }
        bziA06.A01.A09 = c2ggA05 == null ? null : c2ggA05.A2N();
        boolean zA02 = c146606sq.A02();
        C25497BxZ c25497BxZ3 = bziA06.A01;
        c25497BxZ3.A0H = zA02;
        c25497BxZ3.A05 = colorStateList2;
        c25497BxZ3.A02 = this.A01;
        c25497BxZ3.A0J = true;
        c25497BxZ3.A04 = colorStateList;
        Boolean bool = this.A04;
        bziA06.A01.A0K = C24750yX.areEqual(bool, true);
        bziA06.A01.A0G = C24750yX.areEqual(bool, true) ? list : null;
        return AbstractC165617oR.A0J(bziA06.A2N(), c41681s6, c2h4A0V, c29xA0L);
    }
}
