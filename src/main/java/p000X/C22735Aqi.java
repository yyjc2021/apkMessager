package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Aqi */
/* loaded from: classes6.dex */
public final class C22735Aqi extends AbstractC63432tz {
    public static final EnumC41021qm A08 = EnumC41021qm.A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC41021qm A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C42271tO A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    public C22735Aqi() {
        super("OrbitBadgeOverlay");
        this.A00 = -1;
        this.A05 = A08;
    }

    public static Context A05(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, C23992BWr c23992BWr, MigColorScheme migColorScheme) {
        C25421BwL c25421BwL = c23992BWr.A01;
        c25421BwL.A02 = fbUserSession;
        BitSet bitSet = c23992BWr.A02;
        bitSet.set(5);
        c25421BwL.A07 = migColorScheme;
        bitSet.set(3);
        c23992BWr.A01.A03 = c1gb.makeShallowCopy();
        c23992BWr.A02.set(4);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return context;
    }

    public static C22736Aqj A06(C41681s6 c41681s6) {
        return new C22736Aqj(c41681s6, new C22735Aqi());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0278, code lost:
    
        if (r15.equals(p000X.C18M.A00(24)) != false) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x025e A[Catch: all -> 0x03a5, TRY_LEAVE, TryCatch #3 {all -> 0x03a5, blocks: (B:154:0x01f9, B:156:0x0201, B:158:0x0205, B:177:0x0255, B:204:0x030c, B:217:0x03a1, B:218:0x03a4, B:178:0x0258, B:180:0x025e, B:208:0x038c, B:214:0x0396, B:207:0x0319, B:212:0x0394, B:159:0x020f, B:161:0x0217, B:175:0x024c, B:176:0x0251, B:162:0x021c, B:164:0x0222, B:166:0x0226, B:167:0x022b, B:173:0x0244, B:170:0x0231, B:172:0x0241, B:198:0x0301, B:199:0x0304, B:201:0x0306, B:202:0x030a), top: B:225:0x01f9, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02a1  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C23992BWr c23992BWrA05;
        C29V c29v;
        String str;
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        C1GB c1gb;
        C22755Ar6 c22755Ar6;
        int i2;
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A07;
        C42271tO c42271tO = this.A06;
        C1GB c1gb2 = this.A04;
        int i3 = this.A02;
        int i4 = this.A01;
        U9Q c2o6 = this.A05;
        int i5 = this.A00;
        String strA0O = c41681s6.A0O();
        Object c22753Ar4 = new C22753Ar4(this.A03, this.A05, this.A06, this.A07, strA0O, this.A02, this.A01, this.A00);
        C22785Arc c22785Arc = (C22785Arc) c41681s6.A0N(c22753Ar4, strA0O, 0);
        if (c22785Arc == null) {
            FbUserSession fbUserSession2 = this.A03;
            MigColorScheme migColorScheme2 = this.A07;
            C42271tO c42271tO2 = this.A06;
            int i6 = this.A02;
            int i7 = this.A01;
            Object c2o62 = this.A05;
            int i8 = this.A00;
            C18Q.A0W(fbUserSession2, migColorScheme2, c42271tO2);
            C24750yX.A0G(c2o62, 6);
            if (i8 != -1) {
                c2o62 = new C2O6(i8, i8);
            }
            c22785Arc = new C22785Arc((C22784Arb) C1Y5.A00("com_facebook_messaging_badges_plugins_interfaces_orbitbadgeoverlay_OrbitBadgeOverlayInterfaceSpec", "OrbitBadgeOverlay", new Object[]{fbUserSession2, migColorScheme2, c2o62, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(c42271tO2.A00)}));
            c41681s6.A0U(c22753Ar4, c22785Arc, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1L(migColorScheme, 2, c42271tO);
        C24750yX.A0G(c1gb2, 4);
        C24750yX.A0G(c2o6, 7);
        int i9 = c42271tO.A00;
        if (i9 <= 0) {
            return c1gb2;
        }
        if (i5 != -1) {
            c2o6 = new C2O6(i5, i5);
        }
        U9Q u9q = c2o6;
        String str2 = c42271tO.A01;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1961101640:
                    str = "RED_WITH_TEXT";
                    if (str2.equals(str)) {
                        C22783Ara c22783Ara = c22785Arc.A00.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = c22783Ara.A07;
                        c1ye.A05("messaging.badges.orbitbadgeoverlay.OrbitBadgeOverlayInterfaceSpec", "wrapWithBadge");
                        try {
                            if (str2.equals("RED_WITH_TEXT")) {
                                if (c22783Ara.A00 == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A02("messaging.navigation.orbitbadgeoverlay.redwithtextbadgeoverlay.RedWithTextBadgeOverlayImplementation");
                                    try {
                                        try {
                                            Boolean boolBZU = c22783Ara.A05.BZU("com.facebook.messaging.navigation.plugins.orbitbadgeoverlay.NavigationOrbitbadgeoverlayKillSwitch");
                                            if (boolBZU != null) {
                                                zBooleanValue = boolBZU.booleanValue();
                                            } else {
                                                int i10 = C1Y5.A00;
                                                int i11 = CQU.A00;
                                                if (i11 != i10 || (bool = CQU.A01) == null) {
                                                    if (CQU.A01 == null || i11 != i10) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A03("messaging.navigation.orbitbadgeoverlay.NavigationOrbitbadgeoverlayKillSwitch");
                                                        try {
                                                            try {
                                                                CQU.A01 = true;
                                                                CQU.A00 = i10;
                                                            } catch (Exception e) {
                                                                throw e;
                                                            }
                                                        } finally {
                                                            c1ye.A01();
                                                        }
                                                    }
                                                    zBooleanValue = CQU.A01.booleanValue();
                                                } else {
                                                    zBooleanValue = bool.booleanValue();
                                                }
                                            }
                                            if (zBooleanValue) {
                                                c22783Ara.A00 = C1Y5.A02;
                                            } else {
                                                c22783Ara.A00 = C1Y5.A03;
                                            }
                                            C18P.A17(c1ye);
                                            if (c22783Ara.A00 != C1Y5.A03) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.navigation.orbitbadgeoverlay.redwithtextbadgeoverlay.RedWithTextBadgeOverlayImplementation", "wrapWithBadge");
                                                try {
                                                    try {
                                                        MigColorScheme migColorScheme3 = c22783Ara.A08;
                                                        U9Q u9q2 = c22783Ara.A06;
                                                        int i12 = c22783Ara.A03;
                                                        int i13 = c22783Ara.A02;
                                                        int i14 = c22783Ara.A01;
                                                        FbUserSession fbUserSession3 = c22783Ara.A04;
                                                        int iA0A = AbstractC165627oS.A0A(migColorScheme3, u9q2, 2);
                                                        C24750yX.A0G(fbUserSession3, 7);
                                                        C23992BWr c23992BWrA052 = C25421BwL.A05(c41681s6);
                                                        C25421BwL c25421BwL = c23992BWrA052.A01;
                                                        c25421BwL.A02 = fbUserSession3;
                                                        BitSet bitSet = c23992BWrA052.A02;
                                                        bitSet.set(5);
                                                        c25421BwL.A07 = migColorScheme3;
                                                        bitSet.set(iA0A);
                                                        c23992BWrA052.A01.A03 = c1gb2.makeShallowCopy();
                                                        c23992BWrA052.A02.set(4);
                                                        String strA00 = AbstractC139756gQ.A00(C41681s6.A00(c41681s6), i14);
                                                        C25421BwL c25421BwL2 = c23992BWrA052.A01;
                                                        c25421BwL2.A08 = strA00;
                                                        BitSet bitSet2 = c23992BWrA052.A02;
                                                        bitSet2.set(1);
                                                        c25421BwL2.A04 = C3l4.A05;
                                                        bitSet2.set(0);
                                                        c25421BwL2.A06 = C29V.A0G;
                                                        bitSet2.set(7);
                                                        c25421BwL2.A05 = u9q2;
                                                        bitSet2.set(2);
                                                        c25421BwL2.A01 = i12;
                                                        bitSet2.set(6);
                                                        c25421BwL2.A00 = i13;
                                                        c23992BWrA052.A1J(i12);
                                                        c23992BWrA052.A19(i12);
                                                        AbstractC22357AkI.A1G(c23992BWrA052, bitSet2, c23992BWrA052.A03);
                                                        C25421BwL c25421BwL3 = c23992BWrA052.A01;
                                                        C24750yX.A0C(c25421BwL3);
                                                        C18P.A18(c1ye);
                                                        return c25421BwL3;
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = 820237276;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e3) {
                                            c22783Ara.A00 = C1Y5.A03;
                                            throw e3;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else if (c22783Ara.A00 != C1Y5.A03) {
                                }
                                c23992BWrA05 = C25421BwL.A05(c41681s6);
                                String strValueOf = i9 > 9 ? String.valueOf(i9) : AbstractC165627oS.A14(A05(fbUserSession, c1gb2, c41681s6, c23992BWrA05, migColorScheme), 9, 2132019064);
                                C25421BwL c25421BwL4 = c23992BWrA05.A01;
                                c25421BwL4.A08 = strValueOf;
                                BitSet bitSet3 = c23992BWrA05.A02;
                                bitSet3.set(1);
                                c25421BwL4.A04 = C3l4.A05;
                                bitSet3.set(0);
                                c29v = C29V.A0G;
                                C25421BwL c25421BwL5 = c23992BWrA05.A01;
                                c25421BwL5.A06 = c29v;
                                BitSet bitSet4 = c23992BWrA05.A02;
                                bitSet4.set(7);
                                c25421BwL5.A05 = u9q;
                                bitSet4.set(2);
                                c25421BwL5.A01 = i3;
                                bitSet4.set(6);
                                c25421BwL5.A00 = i4;
                                c23992BWrA05.A1J(i3);
                                c23992BWrA05.A19(i3);
                                AbstractC22357AkI.A1G(c23992BWrA05, bitSet4, c23992BWrA05.A03);
                                c1gb = c23992BWrA05.A01;
                                C24750yX.A0C(c1gb);
                                return c1gb;
                            }
                            c23992BWrA05 = C25421BwL.A05(c41681s6);
                            if (i9 > 9) {
                            }
                            C25421BwL c25421BwL42 = c23992BWrA05.A01;
                            c25421BwL42.A08 = strValueOf;
                            BitSet bitSet32 = c23992BWrA05.A02;
                            bitSet32.set(1);
                            c25421BwL42.A04 = C3l4.A05;
                            bitSet32.set(0);
                            c29v = C29V.A0G;
                            C25421BwL c25421BwL52 = c23992BWrA05.A01;
                            c25421BwL52.A06 = c29v;
                            BitSet bitSet42 = c23992BWrA05.A02;
                            bitSet42.set(7);
                            c25421BwL52.A05 = u9q;
                            bitSet42.set(2);
                            c25421BwL52.A01 = i3;
                            bitSet42.set(6);
                            c25421BwL52.A00 = i4;
                            c23992BWrA05.A1J(i3);
                            c23992BWrA05.A19(i3);
                            AbstractC22357AkI.A1G(c23992BWrA05, bitSet42, c23992BWrA05.A03);
                            c1gb = c23992BWrA05.A01;
                            C24750yX.A0C(c1gb);
                            return c1gb;
                        } finally {
                            c1ye.A00();
                        }
                    }
                    break;
                case -1764631043:
                    if (str2.equals("ACTIVE_NOW")) {
                        c23992BWrA05 = C25421BwL.A05(c41681s6);
                        String strA002 = AbstractC139756gQ.A00(A05(fbUserSession, c1gb2, c41681s6, c23992BWrA05, migColorScheme), i9);
                        C25421BwL c25421BwL6 = c23992BWrA05.A01;
                        c25421BwL6.A08 = strA002;
                        BitSet bitSet5 = c23992BWrA05.A02;
                        bitSet5.set(1);
                        c25421BwL6.A04 = C3l4.A03;
                        bitSet5.set(0);
                        c29v = C29V.A02;
                        C25421BwL c25421BwL522 = c23992BWrA05.A01;
                        c25421BwL522.A06 = c29v;
                        BitSet bitSet422 = c23992BWrA05.A02;
                        bitSet422.set(7);
                        c25421BwL522.A05 = u9q;
                        bitSet422.set(2);
                        c25421BwL522.A01 = i3;
                        bitSet422.set(6);
                        c25421BwL522.A00 = i4;
                        c23992BWrA05.A1J(i3);
                        c23992BWrA05.A19(i3);
                        AbstractC22357AkI.A1G(c23992BWrA05, bitSet422, c23992BWrA05.A03);
                        c1gb = c23992BWrA05.A01;
                        C24750yX.A0C(c1gb);
                        return c1gb;
                    }
                    break;
                case -672754843:
                    if (str2.equals(C18M.A00(671))) {
                        c23992BWrA05 = C25421BwL.A05(c41681s6);
                        String strA003 = AbstractC139756gQ.A00(A05(fbUserSession, c1gb2, c41681s6, c23992BWrA05, migColorScheme), i9);
                        C25421BwL c25421BwL7 = c23992BWrA05.A01;
                        c25421BwL7.A08 = strA003;
                        BitSet bitSet6 = c23992BWrA05.A02;
                        bitSet6.set(1);
                        c25421BwL7.A04 = EnumC50162Iu.A04;
                        bitSet6.set(0);
                        c29v = C29V.A0B;
                        C25421BwL c25421BwL5222 = c23992BWrA05.A01;
                        c25421BwL5222.A06 = c29v;
                        BitSet bitSet4222 = c23992BWrA05.A02;
                        bitSet4222.set(7);
                        c25421BwL5222.A05 = u9q;
                        bitSet4222.set(2);
                        c25421BwL5222.A01 = i3;
                        bitSet4222.set(6);
                        c25421BwL5222.A00 = i4;
                        c23992BWrA05.A1J(i3);
                        c23992BWrA05.A19(i3);
                        AbstractC22357AkI.A1G(c23992BWrA05, bitSet4222, c23992BWrA05.A03);
                        c1gb = c23992BWrA05.A01;
                        C24750yX.A0C(c1gb);
                        return c1gb;
                    }
                    break;
                case -166462817:
                    str = "DO_NOT_DISTURB";
                    if (str2.equals(str)) {
                    }
                    break;
                case -21704729:
                    if (str2.equals(C18M.A00(123))) {
                        c22755Ar6 = new C22755Ar6(c41681s6, new C22754Ar5());
                        C22754Ar5 c22754Ar5 = c22755Ar6.A01;
                        c22754Ar5.A07 = migColorScheme;
                        BitSet bitSet7 = c22755Ar6.A02;
                        bitSet7.set(2);
                        c22754Ar5.A04 = c1gb2.makeShallowCopy();
                        bitSet7.set(3);
                        c22754Ar5.A05 = EnumC45781zm.A03;
                        bitSet7.set(0);
                        c22754Ar5.A06 = u9q;
                        bitSet7.set(1);
                        c22754Ar5.A03 = i3;
                        bitSet7.set(4);
                        c22754Ar5.A02 = i4;
                        c22755Ar6.A1J(i3);
                        c22755Ar6.A19(i3);
                        i2 = 10;
                        C22754Ar5 c22754Ar52 = c22755Ar6.A01;
                        c22754Ar52.A00 = i2;
                        c22754Ar52.A01 = 2;
                        AbstractC88894Cm.A04(c22755Ar6.A02, c22755Ar6.A03);
                        C18Q.A0O(c22755Ar6);
                        c1gb = c22755Ar6.A01;
                        C24750yX.A0C(c1gb);
                        return c1gb;
                    }
                    break;
                case 534897667:
                    if (str2.equals(AbstractC165597oP.A00(69))) {
                        c22755Ar6 = new C22755Ar6(c41681s6, new C22754Ar5());
                        C22754Ar5 c22754Ar53 = c22755Ar6.A01;
                        c22754Ar53.A07 = migColorScheme;
                        BitSet bitSet8 = c22755Ar6.A02;
                        bitSet8.set(2);
                        c22754Ar53.A04 = c1gb2.makeShallowCopy();
                        bitSet8.set(3);
                        c22754Ar53.A05 = C3l4.A05;
                        bitSet8.set(0);
                        c22754Ar53.A06 = u9q;
                        bitSet8.set(1);
                        c22754Ar53.A03 = i3;
                        bitSet8.set(4);
                        c22754Ar53.A02 = i4;
                        c22755Ar6.A1J(i3);
                        c22755Ar6.A19(i3);
                        i2 = 12;
                        C22754Ar5 c22754Ar522 = c22755Ar6.A01;
                        c22754Ar522.A00 = i2;
                        c22754Ar522.A01 = 2;
                        AbstractC88894Cm.A04(c22755Ar6.A02, c22755Ar6.A03);
                        C18Q.A0O(c22755Ar6);
                        c1gb = c22755Ar6.A01;
                        C24750yX.A0C(c1gb);
                        return c1gb;
                    }
                    break;
                case 1801966683:
                    if (str2.equals("RED_DOT")) {
                        c22755Ar6 = new C22755Ar6(c41681s6, new C22754Ar5());
                        C22754Ar5 c22754Ar54 = c22755Ar6.A01;
                        c22754Ar54.A07 = migColorScheme;
                        BitSet bitSet9 = c22755Ar6.A02;
                        bitSet9.set(2);
                        c22754Ar54.A04 = c1gb2.makeShallowCopy();
                        bitSet9.set(3);
                        c22754Ar54.A05 = C3l4.A05;
                        bitSet9.set(0);
                        c22754Ar54.A06 = u9q;
                        bitSet9.set(1);
                        c22754Ar54.A03 = i3;
                        bitSet9.set(4);
                        c22754Ar54.A02 = i4;
                        c22755Ar6.A1J(i3);
                        c22755Ar6.A19(i3);
                        AbstractC88894Cm.A04(c22755Ar6.A02, c22755Ar6.A03);
                        C18Q.A0O(c22755Ar6);
                        c1gb = c22755Ar6.A01;
                        C24750yX.A0C(c1gb);
                        return c1gb;
                    }
                    break;
                case 1947733152:
                    break;
            }
        }
        throw new IllegalStateException();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A07, this.A04, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, Integer.valueOf(this.A02), this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22735Aqi c22735Aqi = (C22735Aqi) super.makeShallowCopy();
        c22735Aqi.A04 = AbstractC93754aD.A0R(c22735Aqi.A04);
        return c22735Aqi;
    }
}
