package p000X;

import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25477BxF extends AbstractC63432tz {

    @Comparable(type = 1)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public double A00;

    @Comparable(type = 1)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public double A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EGI A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAE A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25477BxF() {
        super("MontageComposeComponent");
        this.A09 = false;
    }

    public static BXG A05(C41681s6 c41681s6) {
        C25477BxF c25477BxF = new C25477BxF();
        BXG bxg = new BXG(c25477BxF, c41681s6, 0, 0);
        bxg.A03 = new String[]{"fbUserSession", "innerTilePadding", "listener", "migColorScheme", "model", "numCols", "tileHeight", "tilePadding", "tileWidth"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(9);
        bxg.A02 = bitSetA1D;
        bxg.A01 = c25477BxF;
        bxg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bxg;
    }

    public static final C2H9 A06(C41681s6 c41681s6, CLA cla, MigColorScheme migColorScheme, double d, double d2, int i, int i2) {
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, C01942._name_removed__res_0x7f1f0261);
        c2heA0n.A2T();
        c2heA0n.A2b();
        c2heA0n.A2h(2132027601);
        c2heA0n.A2m(EnumC49722Gy.A02);
        c2heA0n.A0e((((float) d) - (i * 2)) - (i2 * 2));
        c2heA0n.A2g(1);
        if (cla == CLA.A02) {
            c2heA0n.A2g(3);
            c2heA0n.A0R();
            c2heA0n.A0a(((float) d2) * 0.5f);
            float f = i + i2;
            c2heA0n.A1v(AnonymousClass277.END, f);
            c2heA0n.A12(f);
        } else if (cla == CLA.A05) {
            c2heA0n.A2g(3);
            c2heA0n.A10(8.0f);
            c2heA0n.A2Q();
        } else if (cla == CLA.A03) {
            c2heA0n.A2n(C29V.A04);
        }
        c2heA0n.A01.A0E = AbstractC43861wL.A03;
        return c2heA0n.A2N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Object[] objArr;
        boolean zValueOf;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C25477BxF c25477BxF = (C25477BxF) c89744Gn.A00.A01;
            EAE eae = c25477BxF.A07;
            EGI egi = c25477BxF.A06;
            C24750yX.A0G(egi, 2);
            if (eae != null) {
                eae.Bwp(egi.A05);
                return null;
            }
        } else {
            if (i == -1336101728) {
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                int iA0Q = C24750yX.A0Q(0, c41681s6, motionEvent);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == iA0Q || action == 3) && c41681s6.A02 != null) {
                        objArr = new Object[iA0Q];
                        zValueOf = false;
                        objArr[0] = zValueOf;
                        c41681s6.A0S(AbstractC22352AkD.A0U(objArr, 0), "updateState:MontageComposeComponent.updatePressedState");
                    }
                } else if (c41681s6.A02 != null) {
                    objArr = new Object[iA0Q];
                    zValueOf = Boolean.valueOf((boolean) iA0Q);
                    objArr[0] = zValueOf;
                    c41681s6.A0S(AbstractC22352AkD.A0U(objArr, 0), "updateState:MontageComposeComponent.updatePressedState");
                }
                return false;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CLA cla;
        String strA06;
        C26u c26uA01;
        C26u c26uA012;
        C1GB c1gbA06;
        C25587Bz1 c25587Bz1 = (C25587Bz1) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A05;
        MigColorScheme migColorScheme = this.A08;
        double d = this.A01;
        double d2 = this.A00;
        int i = this.A04;
        int i2 = this.A02;
        boolean z = this.A09;
        boolean z2 = c25587Bz1.A00;
        int iA0A = AbstractC165627oS.A0A(fbUserSession, migColorScheme, 1);
        C271818c c271818cA00 = C271818c.A00(16710);
        User userA0Y = C18P.A0Y();
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA013.A2R(c28u);
        c26uA013.A1i(c41681s6.A0E(C25477BxF.class, "MontageComposeComponent", -1336101728));
        AbstractC165607oQ.A1N(c26uA013, c41681s6, C25477BxF.class, "MontageComposeComponent");
        c26uA013.A0z(i);
        float f = (float) d;
        float f2 = i * 2;
        c26uA013.A0p(f + f2);
        C271918d c271918dA00 = C271918d.A00(83179);
        if (z) {
            CLA[] claArrValues = CLA.values();
            int length = claArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    cla = CLA.A02;
                    break;
                }
                cla = claArrValues[i3];
                if (cla.value == 0) {
                    break;
                }
                i3++;
            }
        } else {
            cla = CLA.A02;
        }
        float f3 = (float) d2;
        c26uA013.A0a(f3 + f2);
        c26uA013.A2R(c28u);
        AbstractC272018e.A05(83179);
        if (C18N.A1X(C1CO.A03(), 72341328168688409L) && userA0Y == null) {
            strA06 = null;
            c26uA01 = C26D.A01(c41681s6, null, 0);
        } else {
            PicSquare picSquareA04 = userA0Y.A04();
            strA06 = picSquareA04 != null ? picSquareA04.A01(((int) d2) * 3).url : userA0Y.A06();
            c26uA01 = C26D.A01(c41681s6, null, 0);
        }
        c26uA01.A0p(f);
        c26uA01.A0a(f3);
        C25438Bwc c25438Bwc = new C25438Bwc();
        BXH bxh = new BXH(c25438Bwc, c41681s6, 0, 0);
        bxh.A03 = new String[]{"cornerRadius", "fbUserSession", "imageUri", "migColorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        bxh.A02 = bitSetA1D;
        bxh.A01 = c25438Bwc;
        bxh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25438Bwc.A02 = fbUserSession;
        bitSetA1D.set(1);
        c25438Bwc.A05 = strA06;
        bitSetA1D.set(2);
        bxh.A0p(f);
        bxh.A0a(f3);
        C25438Bwc c25438Bwc2 = bxh.A01;
        c25438Bwc2.A01 = 12;
        BitSet bitSet = bxh.A02;
        bitSet.set(0);
        c25438Bwc2.A04 = migColorScheme;
        bitSet.set(iA0A);
        c25438Bwc2.A03 = cla;
        CLA cla2 = CLA.A03;
        if (cla == cla2) {
            c25438Bwc2.A00 = 1;
        }
        c26uA01.A2O(bxh);
        AbstractC22352AkD.A1G(c26uA01, c26uA013);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A15(-16777216);
        c26uA014.A0R();
        c26uA014.A1o(c28u);
        c26uA014.A0U(z2 ? 0.2f : 0.0f);
        c26uA014.A0p(f);
        c26uA014.A0a(f3);
        c26uA014.A2C("press");
        c26uA014.A0S();
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        c22594AoDA05.A2Y(c26uA014.A00);
        c22594AoDA05.A2Q(1.0f);
        c22594AoDA05.A00.A00 = migColorScheme.BHB();
        c22594AoDA05.A2V(C01882._name_removed__res_0x7f19001b);
        c22594AoDA05.A2P();
        C22594AoD.A07(c22594AoDA05, migColorScheme);
        c26uA013.A2P(c22594AoDA05.A2N());
        if (cla == CLA.A04 || cla == cla2) {
            c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A0R();
            c26uA012.A2S(EnumC49622Gn.SPACE_AROUND);
            c26uA012.A2R(c28u);
            c26uA012.A12(i + i2);
            c271918dA00.get();
            if (!C18N.A1X(C1CO.A03(), 72340842837383125L)) {
                c26uA012.A2P(new C25044BpZ(fbUserSession, (C45761zk) c271818cA00.get(), c41681s6.A0B(C25477BxF.class, "MontageComposeComponent"), cla, migColorScheme, i, i2));
            }
            c1gbA06 = A06(c41681s6, cla, migColorScheme, d, d2, i, i2);
        } else {
            if (cla != CLA.A05) {
                c271918dA00.get();
                if (!C18N.A1X(C1CO.A03(), 72340842837383125L)) {
                    c26uA013.A2P(new C25044BpZ(fbUserSession, (C45761zk) c271818cA00.get(), c41681s6.A0B(C25477BxF.class, "MontageComposeComponent"), cla, migColorScheme, i, i2));
                }
                c26uA013.A2P(A06(c41681s6, cla, migColorScheme, d, d2, i, i2));
                c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A0R();
                c26uA012.A13((float) (d2 * 0.66d));
                c26uA012.A1v(AnonymousClass277.START, (float) (0.66d * d));
                c26uA012.A1J(1);
                c26uA012.A19(1);
                AbstractC22352AkD.A1G(c26uA012, c26uA013);
                return c26uA013.A00;
            }
            c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A0R();
            c26uA012.A2V();
            c26uA012.A2R(c28u);
            AbstractC165617oR.A1A(c26uA012);
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            c26uA015.A25(C2GD.RELATIVE);
            c26uA015.A2V();
            c26uA015.A2R(c28u);
            c271918dA00.get();
            if (!C18N.A1X(C1CO.A03(), 72340842837383125L)) {
                c26uA015.A2P(new C25044BpZ(fbUserSession, (C45761zk) c271818cA00.get(), c41681s6.A0B(C25477BxF.class, "MontageComposeComponent"), cla, migColorScheme, i, i2));
            }
            c1gbA06 = AbstractC165607oQ.A0X(c26uA015, A06(c41681s6, cla, migColorScheme, d, d2, i, i2));
        }
        c26uA012.A2P(c1gbA06);
        AbstractC22352AkD.A1G(c26uA012, c26uA013);
        return c26uA013.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25587Bz1();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, Integer.valueOf(this.A02), Boolean.valueOf(this.A09), this.A07, this.A08, this.A06, Integer.valueOf(this.A03), Double.valueOf(this.A00), Integer.valueOf(this.A04), Double.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
