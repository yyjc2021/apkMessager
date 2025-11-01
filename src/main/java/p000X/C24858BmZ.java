package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BmZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24858BmZ extends C1H4 {
    public FbUserSession A00;
    public E6P A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function2 A0G;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ac  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        E6P e6p;
        String str;
        E7D e7dA01;
        C24726BkR c24726BkR;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        MigColorScheme migColorScheme2 = this.A02;
        AbstractC22357AkI.A1M(migColorScheme2, c93934aXA0h, zA1b);
        AbstractC22353AkE.A1Q(migColorScheme2, c93934aXA0h);
        C28261DSh.A03(c93934aXA0h, this, 74);
        E6P e6p2 = this.A01;
        if (e6p2 instanceof BVD) {
            i = 2132034056;
        } else if (e6p2 instanceof BVA) {
            i = 2132034025;
        } else {
            if (!(e6p2 instanceof BV9)) {
                if (e6p2 instanceof BVC) {
                    boolean z = ((BVC) e6p2).A03;
                    i = 2132034075;
                    if (z) {
                        i = 2132034067;
                    }
                }
                AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0h);
                e6p = this.A01;
                if (!(e6p instanceof BVD)) {
                    BVD bvd = (BVD) e6p;
                    boolean z2 = bvd.A03;
                    String str2 = bvd.A02;
                    boolean z3 = bvd.A04;
                    CJN cjn = bvd.A01;
                    int i2 = bvd.A00;
                    boolean z4 = bvd.A05;
                    Function0 function0 = this.A09;
                    Function0 function02 = this.A05;
                    Function1 function1 = this.A0D;
                    Function1 function12 = this.A0E;
                    Function0 function03 = this.A0A;
                    C18O.A1O(fbUserSession, 1, cjn);
                    C24750yX.A0G(function0, 9);
                    AbstractC93764aE.A15(function02, function1, function12);
                    C24750yX.A0G(function03, 13);
                    C24833BmA c24833BmA = new C24833BmA();
                    c24833BmA.A01 = fbUserSession;
                    c24833BmA.A03 = migColorScheme;
                    c24833BmA.A0A = z2;
                    c24833BmA.A04 = str2;
                    c24833BmA.A0B = z3;
                    c24833BmA.A02 = cjn;
                    c24833BmA.A00 = i2;
                    c24833BmA.A0C = z4;
                    c24833BmA.A06 = function0;
                    c24833BmA.A05 = function02;
                    c24833BmA.A08 = function1;
                    c24833BmA.A09 = function12;
                    c24833BmA.A07 = function03;
                    c24726BkR = c24833BmA;
                } else if (e6p instanceof C28089DLj) {
                    Function1 function13 = this.A0D;
                    C18P.A1J(fbUserSession, function13);
                    C24192Bbp c24192Bbp = new C24192Bbp();
                    c24192Bbp.A00 = fbUserSession;
                    c24192Bbp.A01 = migColorScheme;
                    c24192Bbp.A02 = function13;
                    c24726BkR = c24192Bbp;
                } else if (e6p instanceof BVA) {
                    BVA bva = (BVA) e6p;
                    List<BR7> list = bva.A01;
                    Collection collection = bva.A00;
                    Function2 function2 = this.A0G;
                    AbstractC22360AkL.A0x(zA1b ? 1 : 0, 2, fbUserSession, list, collection);
                    C24750yX.A0G(function2, 4);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    for (BR7 br7 : list) {
                        boolean zContains = collection.contains(Integer.valueOf(br7.A00));
                        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
                        String str3 = br7.A02;
                        c1083656wA0W.A08(str3);
                        String str4 = br7.A01;
                        if (str4.length() == 0) {
                            str = "";
                            e7dA01 = AbstractC27714D0z.A01("", AbstractC22355AkG.A0F().A02(EnumC34141dR.A1E), migColorScheme.BCJ(), migColorScheme.B7P());
                        } else {
                            str = "";
                            e7dA01 = AbstractC157497a8.A01(C0C4.A04(str4), AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, migColorScheme, "", 4);
                        }
                        c1083656wA0W.A03 = e7dA01;
                        AbstractC22355AkG.A1S(c1083656wA0W, AbstractC26529CfD.A00(new DSK(function2, br7, 1), migColorScheme, str, zA1b ? 1 : 0, zContains));
                        c1083656wA0W.A02(C5Z0.A00(new DRG(2, br7, function2, zContains), null, migColorScheme, str3, null, "android.widget.CompoundButton", true, zContains));
                        AbstractC22358AkJ.A1N(c1083656wA0W, builderA0x);
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                    boolean z5 = bva.A03;
                    boolean z6 = bva.A02;
                    Function1 function14 = this.A0E;
                    Function0 function04 = this.A07;
                    AbstractC22360AkL.A1P(function14, function04);
                    C24672BjZ c24672BjZ = new C24672BjZ();
                    c24672BjZ.A00 = fbUserSession;
                    c24672BjZ.A01 = migColorScheme;
                    c24672BjZ.A02 = immutableListA01;
                    c24672BjZ.A06 = z5;
                    c24672BjZ.A05 = z6;
                    c24672BjZ.A04 = function14;
                    c24672BjZ.A03 = function04;
                    c24726BkR = c24672BjZ;
                } else if (e6p instanceof BV9) {
                    BV9 bv9 = (BV9) e6p;
                    boolean z7 = bv9.A01;
                    CJN cjn2 = bv9.A00;
                    Function1 function15 = this.A0C;
                    Function0 function05 = this.A08;
                    AbstractC22363AkO.A0u(1, fbUserSession, cjn2, function15, function05);
                    C25017Bp8 c25017Bp8 = new C25017Bp8();
                    c25017Bp8.A00 = fbUserSession;
                    c25017Bp8.A02 = migColorScheme;
                    c25017Bp8.A05 = z7;
                    c25017Bp8.A01 = cjn2;
                    c25017Bp8.A04 = function15;
                    c25017Bp8.A03 = function05;
                    c24726BkR = c25017Bp8;
                } else if (e6p instanceof BVB) {
                    BVB bvb = (BVB) e6p;
                    String str5 = bvb.A01;
                    boolean z8 = bvb.A02;
                    boolean z9 = bvb.A03;
                    Function0 function06 = this.A06;
                    Function0 function07 = this.A03;
                    C18P.A1J(fbUserSession, str5);
                    AbstractC22360AkL.A1P(function06, function07);
                    C24725BkQ c24725BkQ = new C24725BkQ();
                    c24725BkQ.A00 = fbUserSession;
                    c24725BkQ.A02 = migColorScheme;
                    c24725BkQ.A03 = str5;
                    c24725BkQ.A06 = z8;
                    c24725BkQ.A07 = z9;
                    c24725BkQ.A05 = function06;
                    c24725BkQ.A04 = function07;
                    c24725BkQ.A01 = C273518x.A00(67656);
                    c24726BkR = c24725BkQ;
                } else {
                    if (!(e6p instanceof BVC)) {
                        throw AnonymousClass001.A0L("Unknown screen type");
                    }
                    BVC bvc = (BVC) e6p;
                    String str6 = bvc.A02;
                    BTL btl = bvc.A00;
                    Function1 function16 = this.A0F;
                    Function0 function08 = this.A04;
                    boolean z10 = bvc.A04;
                    AbstractC22363AkO.A0u(1, fbUserSession, btl, function16, function08);
                    C24726BkR c24726BkR2 = new C24726BkR();
                    c24726BkR2.A00 = fbUserSession;
                    c24726BkR2.A03 = migColorScheme;
                    c24726BkR2.A04 = str6;
                    c24726BkR2.A02 = btl;
                    c24726BkR2.A06 = function16;
                    c24726BkR2.A05 = function08;
                    c24726BkR2.A07 = z10;
                    c24726BkR2.A01 = C273518x.A00(67656);
                    c24726BkR = c24726BkR2;
                }
                return AbstractC22358AkJ.A0S(c24726BkR, c41681s6, c2h4A0V, c29xA0d);
            }
            i = 2132034031;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            c93934aXA0h.A2S(numValueOf.intValue());
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0h);
        e6p = this.A01;
        if (!(e6p instanceof BVD)) {
        }
        return AbstractC22358AkJ.A0S(c24726BkR, c41681s6, c2h4A0V, c29xA0d);
    }
}
