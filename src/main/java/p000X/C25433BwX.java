package p000X;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25433BwX extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A08;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A09;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0A;
    public C89744Gn A0B;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A0C;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0D;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0E;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30112E8y A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0H;

    public C25433BwX() {
        super("ExternalMediaSearchComponent");
        this.A00 = C01892.fb_ic_cross_circle_filled_16;
        this.A0H = "";
        this.A04 = C01882._name_removed__res_0x7f19000e;
    }

    public static C24030BYd A05(C41681s6 c41681s6) {
        C25433BwX c25433BwX = new C25433BwX();
        C24030BYd c24030BYd = new C24030BYd(c25433BwX, c41681s6, 0, 0);
        c24030BYd.A03 = new String[]{"emptyResultsTextRes", "fbUserSession", "loader", "onMediaSelectedEventHandler", "textHintRes"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24030BYd.A02 = bitSetA1D;
        c24030BYd.A01 = c25433BwX;
        c24030BYd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24030BYd;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        switch (c89744Gn.A01) {
            case -1628276526:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) c2qo.A01;
                int i = c2qo.A00;
                C25433BwX c25433BwX = (C25433BwX) c4aq;
                FbUserSession fbUserSession = c25433BwX.A08;
                C89744Gn c89744Gn2 = c25433BwX.A0C;
                C18O.A1K(c41681s6, 0, fbUserSession);
                C18O.A1L(c89744Gn2, 2, interfaceC30059E6w);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                Context context = c41681s6.A0C;
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009f);
                C29Y c29y = C29X.A02;
                return AbstractC22354AkF.A0d(new C38554IPv(fbUserSession, null, C61692qy.A01(C61692qy.A01(AbstractC22360AkL.A0W(null, new C22829AsN(i, 12, c41681s6, c89744Gn2, interfaceC30059E6w), 2), C0RG.A03, new C22611AoV(c41681s6, 44), 2), C0RG.A07, AnimatorInflater.loadStateListAnimator(context, C01903.state_animator_media_touch), 2), interfaceC30059E6w, dimensionPixelSize, -1, false), c2q5A0X);
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                String str = ((C27484Cvt) obj).A01;
                C25433BwX c25433BwX2 = (C25433BwX) c4aq2;
                FbUserSession fbUserSession2 = c25433BwX2.A08;
                C89744Gn c89744Gn3 = c25433BwX2.A0F;
                C24750yX.A0G(c41681s62, 0);
                C18O.A1L(fbUserSession2, 1, str);
                C27556CxS c27556CxSA00 = ((CWQ) AbstractC22356AkH.A0m(c41681s62, 82987)).A00("mk_content_search_key");
                C27484Cvt c27484Cvt = new C27484Cvt();
                CharSequence charSequenceA03 = AbstractC29281Ij.A03(str, true);
                String string = charSequenceA03.toString();
                C24750yX.A0G(string, 0);
                c27484Cvt.A01 = string;
                if (c27556CxSA00 != null) {
                    c27556CxSA00.A01(charSequenceA03);
                }
                if (c89744Gn3 != null) {
                    c89744Gn3.A00(c27484Cvt);
                    return null;
                }
                return null;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                InterfaceC30059E6w interfaceC30059E6w2 = (InterfaceC30059E6w) c2qd.A01;
                InterfaceC30059E6w interfaceC30059E6w3 = (InterfaceC30059E6w) c2qd.A00;
                C18P.A1I(interfaceC30059E6w2, interfaceC30059E6w3);
                return Boolean.valueOf(AbstractC26592CgH.A00(interfaceC30059E6w2, interfaceC30059E6w3));
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A08;
        InterfaceC30112E8y interfaceC30112E8y = this.A0G;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A04;
        String str = this.A0H;
        Drawable drawable = this.A07;
        int i4 = this.A02;
        C1GB c1gb = this.A0A;
        C1GB c1gb2 = this.A09;
        C89744Gn c89744Gn = this.A0E;
        C89744Gn c89744Gn2 = this.A0D;
        int i5 = this.A00;
        ColorStateList colorStateList = this.A06;
        ColorStateList colorStateList2 = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(interfaceC30112E8y, 2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        BZ0 bz0A05 = C25485BxN.A05(c41681s6);
        C25485BxN c25485BxN = bz0A05.A01;
        c25485BxN.A05 = fbUserSession;
        BitSet bitSet = bz0A05.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c25485BxN.A0H = interfaceC30112E8y;
        bitSet.set(0);
        bz0A05.A29("RESULTS_CONTAINER_KEY");
        bz0A05.A0M();
        C25485BxN c25485BxN2 = bz0A05.A01;
        c25485BxN2.A00 = i2;
        c25485BxN2.A0I = str;
        BitSet bitSet2 = bz0A05.A02;
        bitSet2.set(2);
        c25485BxN2.A0J = "mk_content_search_key";
        bitSet2.set(3);
        bz0A05.A2O(C01882._name_removed__res_0x7f19009f);
        C89744Gn c89744GnA0D = c41681s6.A0D(C25433BwX.class, "ExternalMediaSearchComponent", 947264300);
        C25485BxN c25485BxN3 = bz0A05.A01;
        c25485BxN3.A0A = c89744GnA0D;
        bz0A05.A1y(AnonymousClass277.VERTICAL, i4);
        c25485BxN3.A0C = c89744Gn;
        c25485BxN3.A0B = c89744Gn2;
        bz0A05.A01.A0D = c41681s6.A0D(C25433BwX.class, "ExternalMediaSearchComponent", -1628276526);
        BitSet bitSet3 = bz0A05.A02;
        bitSet3.set(5);
        AbstractC165617oR.A1K(bz0A05, bitSet3, bz0A05.A03);
        c26uA01.A2P(bz0A05.A01);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A20(AnonymousClass277.HORIZONTAL, i4);
        anonymousClass273A01.A20(AnonymousClass277.BOTTOM, i4);
        anonymousClass273A01.A2F(false);
        anonymousClass273A01.A2P(c1gb);
        BZI bziA06 = C25497BxZ.A06(c41681s6);
        bziA06.A2P(fbUserSession);
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A06 = drawable;
        c25497BxZ.A0F = str;
        c25497BxZ.A00 = i5;
        bziA06.A2Q(c1gb2);
        C89744Gn c89744GnA07 = c41681s6.A07(C25433BwX.class, "ExternalMediaSearchComponent");
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0B = c89744GnA07;
        c25497BxZ2.A02 = i;
        c25497BxZ2.A03 = i3;
        c25497BxZ2.A05 = colorStateList;
        c25497BxZ2.A04 = colorStateList2;
        anonymousClass273A01.A2P(bziA06.A2N());
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Boolean boolA0g = C18N.A0g();
        return new Object[]{boolA0g, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A08, boolA0g, this.A05, this.A0H, this.A0G, null, this.A0C, this.A0D, this.A0E, null, this.A0F, this.A07, this.A09, this.A0A, Integer.valueOf(this.A02), this.A06, Integer.valueOf(this.A03), Integer.valueOf(this.A04)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25433BwX c25433BwX = (C25433BwX) super.makeShallowCopy();
        c25433BwX.A09 = AbstractC22356AkH.A0L(c25433BwX.A09);
        C1GB c1gb = c25433BwX.A0A;
        c25433BwX.A0A = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25433BwX;
    }
}
