package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Amg */
/* loaded from: classes6.dex */
public final class C22502Amg extends AbstractC63432tz {
    public static final InterfaceC30109E8v A07 = DYe.A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30109E8v A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC165457nz A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC12750aj A06;

    public C22502Amg() {
        super("PermissionsAwareComponent");
        this.A00 = -1728053248;
        this.A04 = A07;
    }

    public static BZR A05(C41681s6 c41681s6) {
        C22502Amg c22502Amg = new C22502Amg();
        BZR bzr = new BZR(c22502Amg, c41681s6, 0, 0);
        bzr.A03 = new String[]{"appName", "delegate", "layout"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bzr.A02 = bitSetA1D;
        bzr.A01 = c22502Amg;
        bzr.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzr;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 62581162) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            InterfaceC165457nz interfaceC165457nz = ((C22502Amg) c4aq).A05;
            C24750yX.A0I(c41681s6, interfaceC165457nz);
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((C22502Amg) c1gb).A03) != null) {
                C170877yM.A00(c89744Gn2, C7VO.A00(interfaceC165457nz.getClass()));
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25540ByG c25540ByG = (C25540ByG) C1GB.A01(c41681s6).A00();
        InterfaceC165457nz interfaceC165457nz = this.A05;
        C1GB c1gb = this.A02;
        int i = this.A00;
        Drawable drawable = this.A01;
        InterfaceC30109E8v interfaceC30109E8v = this.A04;
        String str = c25540ByG.A00;
        C18P.A1I(interfaceC165457nz, c1gb);
        AbstractC22360AkL.A1Q(interfaceC30109E8v, str);
        Context context = c41681s6.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        if (interfaceC30109E8v.D8f(interfaceC165457nz)) {
            return c1gb;
        }
        C24038BYl c24038BYlA05 = C25428BwS.A05(c41681s6);
        C25428BwS c25428BwS = c24038BYlA05.A01;
        c25428BwS.A03 = fbUserSessionA0G;
        BitSet bitSet = c24038BYlA05.A02;
        bitSet.set(0);
        c25428BwS.A06 = str;
        bitSet.set(3);
        c25428BwS.A01 = i;
        c24038BYlA05.A01.A04 = c41681s6.A0E(C22502Amg.class, "PermissionsAwareComponent", 62581162);
        c24038BYlA05.A01.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
        c24038BYlA05.A02.set(1);
        String strA0P = c41681s6.A0P(2132032497);
        C25428BwS c25428BwS2 = c24038BYlA05.A01;
        c25428BwS2.A05 = strA0P;
        BitSet bitSet2 = c24038BYlA05.A02;
        bitSet2.set(2);
        c25428BwS2.A02 = drawable;
        AbstractC88894Cm.A02(bitSet2, c24038BYlA05.A03);
        c24038BYlA05.A0D();
        C25428BwS c25428BwS3 = c24038BYlA05.A01;
        C24750yX.A0C(c25428BwS3);
        return c25428BwS3;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25540ByG();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        String strA0j;
        C25540ByG c25540ByG = (C25540ByG) abstractC64162vT;
        InterfaceC165457nz interfaceC165457nz = this.A05;
        InterfaceC12750aj interfaceC12750aj = this.A06;
        AbstractC93764aE.A0j(0, c41681s6, interfaceC165457nz, interfaceC12750aj);
        ImmutableList immutableListB0g = interfaceC165457nz.B0g();
        if (immutableListB0g.isEmpty()) {
            strA0j = "";
        } else {
            ArrayList arrayList = new ArrayList(immutableListB0g);
            if (arrayList.contains("android.permission.READ_MEDIA_IMAGES")) {
                AbstractC22359AkK.A1S(AbstractC93724aA.A00(1), arrayList);
            }
            AbstractC22359AkK.A1S("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", arrayList);
            strA0j = C18O.A0j(", ", arrayList, new C22393Akt(16, interfaceC12750aj, c41681s6));
        }
        c25540ByG.A00 = strA0j;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A02, this.A05, AbstractC22354AkF.A0r(), null, this.A01, Integer.valueOf(this.A00), this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22502Amg c22502Amg = (C22502Amg) super.makeShallowCopy();
        c22502Amg.A02 = AbstractC93754aD.A0R(c22502Amg.A02);
        return c22502Amg;
    }
}
