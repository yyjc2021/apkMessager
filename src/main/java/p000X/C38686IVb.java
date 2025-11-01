package p000X;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVb */
/* loaded from: classes8.dex */
public final class C38686IVb extends AbstractC63432tz {
    public static final CallerContext A0C = CallerContext.A0B("CoverImagePluginVitoComponent");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6IX A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HUa A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass899 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44617Kzb A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C38686IVb() {
        super("CoverImagePluginVitoComponent");
        this.A08 = false;
        this.A0A = false;
    }

    public static final void A05(PlayerOrigin playerOrigin, C131276Fw c131276Fw, String str, boolean z) {
        AnonymousClass895 anonymousClass895;
        if (str == null || playerOrigin == null) {
            return;
        }
        C167227rv c167227rvA07 = c131276Fw.A07(playerOrigin, str);
        String str2 = z ? "VISIBLE" : "INVISIBLE";
        J2T j2t = new J2T();
        j2t.A00 = str2;
        Map map = c167227rvA07.A0B;
        C24750yX.A0B(map);
        map.put("CoverImageVisibility", j2t);
        C167327sI c167327sIA04 = c167227rvA07.A04();
        if (c167327sIA04 == null || (anonymousClass895 = c167327sIA04.A1J) == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        C6Jh c6Jh = new C6Jh();
        c6Jh.A03("is_preview_visible", Boolean.valueOf(z));
        c6Jh.A06("preview_updated_time", Long.valueOf(jUptimeMillis));
        anonymousClass895.A01(c6Jh);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 900907473652242L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        boolean z;
        AtomicLong atomicLong;
        long jNow;
        int iAxU;
        boolean zA1V;
        switch (c89744Gn.A01) {
            case -1932591986:
                C1GF c1gf = c89744Gn.A00;
                C38686IVb c38686IVb = (C38686IVb) c1gf.A01;
                IX7 ix7 = (IX7) AbstractC165617oR.A0K(c1gf.A00);
                InterfaceC44617Kzb interfaceC44617Kzb = c38686IVb.A07;
                FbUserSession fbUserSession = c38686IVb.A00;
                C45441zC c45441zC = ix7.A06;
                AtomicBoolean atomicBoolean3 = ix7.A0F;
                AtomicBoolean atomicBoolean4 = ix7.A0D;
                atomicBoolean2 = ix7.A0H;
                AbstractC22363AkO.A0u(2, fbUserSession, c45441zC, atomicBoolean3, atomicBoolean4);
                C24750yX.A0G(atomicBoolean2, 7);
                atomicBoolean4.set(true);
                if (interfaceC44617Kzb == null || !interfaceC44617Kzb.BSM()) {
                    AbstractC22354AkF.A1M(c45441zC, 1.0f);
                    atomicBoolean3.set(true);
                    if (C18N.A1X(C1CO.A08(), 36312995033913688L)) {
                        z = false;
                        atomicBoolean2.set(z);
                        break;
                    }
                }
                break;
            case -1823397085:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq = c1gf2.A01;
                C41681s6 c41681s6 = c1gf2.A00;
                float f = ((C2KK) obj).A00;
                IX7 ix72 = (IX7) AbstractC165617oR.A0K(c41681s6);
                boolean z2 = ((C38686IVb) c4aq).A0B;
                atomicBoolean2 = ix72.A0D;
                atomicBoolean = ix72.A0G;
                AtomicReference atomicReference = ix72.A0J;
                AtomicBoolean atomicBoolean5 = ix72.A0C;
                z = false;
                AbstractC22360AkL.A1O(atomicBoolean2, atomicBoolean);
                C24750yX.A0G(atomicBoolean5, 6);
                C115585c8 c115585c8A00 = AbstractC203929mD.A00();
                C24750yX.A0C(c115585c8A00);
                if (c115585c8A00.A2C) {
                    iAxU = c115585c8A00.A06;
                } else {
                    iAxU = (int) ((MobileConfigUnsafeContext) c115585c8A00.A4q).AxU(C1DO.A09, 36593099925095645L);
                    c115585c8A00.A06 = iAxU;
                    c115585c8A00.A2C = true;
                }
                if (iAxU >= 0 && !z2) {
                    if (c115585c8A00.A3k) {
                        zA1V = c115585c8A00.A3j;
                    } else {
                        zA1V = C18N.A1V(C1DO.A09, c115585c8A00.A4q, 36311624948452849L);
                        c115585c8A00.A3j = zA1V;
                        c115585c8A00.A3k = true;
                    }
                    if (atomicBoolean2.get() && f >= iAxU && atomicReference != null && C6IX.A08 != atomicReference.get()) {
                        boolean z3 = atomicBoolean.get();
                        if (!zA1V || z3) {
                            atomicBoolean5.set(true);
                            if (c41681s6.A02 != null) {
                                c41681s6.A0S(AbstractC22352AkD.A0U(new Object[0], 1), "updateState:CoverImagePluginVitoComponent.updateBlankCoverImage");
                            }
                            atomicBoolean.set(z);
                            atomicBoolean2.set(z);
                            break;
                        }
                    }
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 645237912:
                IX7 ix73 = (IX7) AbstractC165617oR.A0K(c89744Gn.A00.A00);
                InterfaceC17960lN interfaceC17960lN = ix73.A01;
                atomicLong = ix73.A0I;
                C18P.A1I(interfaceC17960lN, atomicLong);
                jNow = interfaceC17960lN.now();
                atomicLong.set(jNow);
                break;
            case 989973407:
                C1GF c1gf3 = c89744Gn.A00;
                C38686IVb c38686IVb2 = (C38686IVb) c1gf3.A01;
                IX7 ix74 = (IX7) AbstractC165617oR.A0K(c1gf3.A00);
                FbUserSession fbUserSession2 = c38686IVb2.A00;
                PlayerOrigin playerOrigin = c38686IVb2.A02;
                C6J9 c6j9 = c38686IVb2.A04;
                InterfaceC17960lN interfaceC17960lN2 = ix74.A01;
                atomicLong = ix74.A0I;
                C41589Jk5 c41589Jk5 = ix74.A04;
                AtomicReference atomicReference2 = ix74.A0K;
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC22363AkO.A0u(2, playerOrigin, interfaceC17960lN2, atomicLong, c41589Jk5);
                C24750yX.A0G(atomicReference2, 7);
                jNow = -1;
                if (atomicLong.get() != -1) {
                    ((C4C8) C273418w.A0D(c41589Jk5.A00)).Chn(new KZ8((C37735Hvm) atomicReference2.get(), fbUserSession2, c41589Jk5, playerOrigin, c6j9 != null ? c6j9.A03() : null, interfaceC17960lN2.now() - atomicLong.get()));
                }
                atomicLong.set(jNow);
                break;
            case 1803022739:
                IX7 ix75 = (IX7) AbstractC165617oR.A0K(c89744Gn.A00.A00);
                C45441zC c45441zC2 = ix75.A06;
                atomicBoolean = ix75.A0F;
                atomicBoolean2 = ix75.A0D;
                z = true;
                AbstractC93764aE.A0j(1, c45441zC2, atomicBoolean, atomicBoolean2);
                AbstractC22354AkF.A1M(c45441zC2, 1.0f);
                atomicBoolean.set(z);
                atomicBoolean2.set(z);
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0276  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int iA00;
        C6IX c6ixA06;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        boolean zA1W;
        int iA03;
        Number number;
        int iIntValue;
        ImmutableMap immutableMap;
        C53C c53c;
        C167327sI c167327sIA05;
        IX7 ix7 = (IX7) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC44617Kzb interfaceC44617Kzb = this.A07;
        PlayerOrigin playerOrigin = this.A02;
        C6J9 c6j9 = this.A04;
        InterfaceC84623wX interfaceC84623wX = this.A01;
        C6IX c6ix = this.A03;
        AnonymousClass899 anonymousClass899 = this.A06;
        boolean z = this.A08;
        boolean z2 = this.A0A;
        boolean z3 = this.A09;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        AtomicBoolean atomicBoolean = ix7.A0F;
        C45441zC c45441zC = ix7.A06;
        boolean z4 = ix7.A0M;
        InterfaceC76143eZ interfaceC76143eZ = ix7.A02;
        Uri uri = ix7.A00;
        AnonymousClass432 anonymousClass432 = ix7.A03;
        AtomicBoolean atomicBoolean2 = ix7.A0C;
        AtomicBoolean atomicBoolean3 = ix7.A0H;
        AtomicBoolean atomicBoolean4 = ix7.A0E;
        AtomicBoolean atomicBoolean5 = ix7.A0B;
        boolean z5 = ix7.A0L;
        AtomicLong atomicLong = ix7.A0I;
        AbstractC36459HTy abstractC36459HTy = ix7.A05;
        AtomicReference atomicReference = ix7.A0K;
        c41681s6.A0L(InterfaceC44097Kr3.class);
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1L(interfaceC44617Kzb, 2, playerOrigin);
        AbstractC165617oR.A1X(atomicBoolean, 14, c45441zC);
        C24750yX.A0G(interfaceC76143eZ, 17);
        C24750yX.A0G(atomicBoolean2, 21);
        C24750yX.A0G(atomicBoolean4, 28);
        C24750yX.A0G(atomicBoolean5, 29);
        C24750yX.A0G(atomicLong, 32);
        C24750yX.A0G(atomicReference, 34);
        String strA03 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0q(100.0f);
        c26uA01.A0b(100.0f);
        c26uA01.A1k(c41681s6.A0E(C38686IVb.class, "CoverImagePluginVitoComponent", -1823397085));
        if (z5) {
            c26uA01.A1c(c41681s6.A0E(C38686IVb.class, "CoverImagePluginVitoComponent", 645237912));
            c26uA01.A1j(c41681s6.A0E(C38686IVb.class, "CoverImagePluginVitoComponent", 989973407));
        }
        c26uA01.A1f(c41681s6.A09(C38686IVb.class, "CoverImagePluginVitoComponent"));
        C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (c6j9 != null) {
            strA03 = c6j9.A03();
        }
        int iA05 = c131276FwA0z.A05(strA03);
        if (anonymousClass899 != null) {
            iA00 = anonymousClass899.A00(playerOrigin, strA03);
            if (strA03 == null || C6IX.A04 == (c6ixA06 = anonymousClass899.A06(playerOrigin, strA03))) {
            }
            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36312995031030069L);
            if (c6ixA06 == C6IX.A06 || (zAc4 && atomicBoolean3 != null && !atomicBoolean3.get())) {
                z2 = false;
            }
            zA1W = C18O.A1W(c6ixA06, C6IX.A08);
            if (mobileConfigUnsafeContext.Ac4(36312995034306908L) && atomicBoolean3 != null && !atomicBoolean3.get()) {
                zA1W = false;
            }
            if (!atomicBoolean5.get()) {
                atomicBoolean4.set(true);
                atomicBoolean5.set(false);
            } else if ((!mobileConfigUnsafeContext.Ac4(36312995034831203L) || anonymousClass899 == null || !anonymousClass899.A01.get() || strA03 == null || (c167327sIA05 = anonymousClass899.A05(playerOrigin, strA03)) == null || !c167327sIA05.A1V()) && (!(zA1W || z2 || ((iA05 > 0 || iA00 > 0) && z3)) || !z || atomicBoolean2.get() || (atomicBoolean.get() && interfaceC44617Kzb.CsT()))) {
                if (z4 && interfaceC44617Kzb.AQR()) {
                    IK5 ik5 = new IK5();
                    ik5.A00 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c53c = ik5;
                } else {
                    CallerContext callerContext = A0C;
                    CallerContext callerContextA02 = CallerContext.A02(callerContext, new ContextChain(contextChain, "pi", callerContext.A0G()), "video");
                    C53F c53fA01 = HTG.A01(interfaceC84623wX, AbstractC165607oQ.A0E());
                    C53D c53d = C53D.A04;
                    if (atomicBoolean2.get()) {
                        atomicBoolean2.set(false);
                        AbstractC22354AkF.A1M(c45441zC, 1.0f);
                    }
                    C53E c53eA06 = C53C.A06(c41681s6);
                    c53eA06.A1V(c45441zC);
                    c53eA06.A0q(100.0f);
                    c53eA06.A0b(100.0f);
                    c53eA06.A2T(callerContextA02);
                    c53eA06.A00.A03 = c53d;
                    c53eA06.A2R(c53fA01);
                    if (z5) {
                        c53eA06.A2Q(abstractC36459HTy);
                    }
                    Object obj = (c6j9 == null || (immutableMap = c6j9.A04) == null) ? null : immutableMap.get(AbstractC165597oP.A00(763));
                    if ((obj instanceof Integer) && (number = (Number) obj) != null && (iIntValue = number.intValue()) != 0) {
                        c53eA06.A1y(AnonymousClass277.TOP, iIntValue);
                    }
                    atomicBoolean4.set(false);
                    if (uri == null) {
                        c53eA06.A2P(uri);
                        if (!interfaceC44617Kzb.AOO()) {
                            if (interfaceC44617Kzb.B6M().DK6()) {
                                iA03 = -14342360;
                            } else {
                                iA03 = AbstractC22353AkE.A03(c41681s6.A0C, interfaceC44617Kzb.B6M().DJu() ? EnumC41571rt.A0J : EnumC41571rt.A0X);
                            }
                            c53eA06.A15(iA03);
                        }
                        c53eA06.A1B(2);
                        c53eA06.A0D();
                        c53c = c53eA06.A00;
                    } else {
                        if (anonymousClass432 != null) {
                            c53eA06.A2S(new C111735Lq(uri, anonymousClass432, null));
                        } else if (mobileConfigUnsafeContext.Ac4(36318355128465168L)) {
                            String strBGD = mobileConfigUnsafeContext.BGD(36881305081807961L);
                            C24750yX.A0C(strBGD);
                            c53eA06.A2S(new C111735Lq(uri, AnonymousClass432.valueOf(strBGD), null));
                        }
                        if (!interfaceC44617Kzb.AOO()) {
                        }
                        c53eA06.A1B(2);
                        c53eA06.A0D();
                        c53c = c53eA06.A00;
                    }
                }
                c26uA01.A2P(c53c);
            } else {
                atomicBoolean4.set(true);
            }
            return c26uA01.A00;
        }
        iA00 = 0;
        c6ixA06 = c6ix;
        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36312995031030069L);
        if (c6ixA06 == C6IX.A06) {
            z2 = false;
        }
        zA1W = C18O.A1W(c6ixA06, C6IX.A08);
        if (mobileConfigUnsafeContext.Ac4(36312995034306908L)) {
            zA1W = false;
        }
        if (!atomicBoolean5.get()) {
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IX7();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Uri uri;
        AtomicBoolean atomicBooleanA1K;
        boolean z;
        boolean z2;
        AtomicReference atomicReference;
        String string;
        C6IC c6ic;
        IX7 ix7 = (IX7) abstractC64162vT;
        Object objA02 = null;
        C39138IhA c39138IhA = null;
        C39139IhB c39139IhB = null;
        C39137Ih9 c39137Ih9 = null;
        C39136Ih8 c39136Ih8 = null;
        AtomicBoolean atomicBooleanA1K2 = null;
        AtomicBoolean atomicBooleanA1K3 = null;
        FbUserSession fbUserSession = this.A00;
        C6J9 c6j9 = this.A04;
        HUa hUa = this.A05;
        PlayerOrigin playerOrigin = this.A02;
        InterfaceC44617Kzb interfaceC44617Kzb = this.A07;
        AnonymousClass899 anonymousClass899 = this.A06;
        boolean z3 = this.A0A;
        boolean z4 = this.A09;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 24);
        C271818c c271818cA00 = C271818c.A00(66885);
        if (c6j9 != null) {
            Object objA022 = c6j9.A02("CoverImageParamsKey");
            uri = objA022 instanceof C2CD ? ((C2CD) objA022).A05 : null;
            objA02 = c6j9.A02("CoverImageSizingHintParamsKey");
        } else {
            uri = null;
        }
        String strA03 = c6j9 != null ? c6j9.A03() : null;
        if (z4) {
            int iA05 = ((C131276Fw) c271818cA00.get()).A05(strA03);
            int iA00 = anonymousClass899 == null ? 0 : anonymousClass899.A00(playerOrigin, strA03);
            if (iA05 <= 0) {
                boolean z5 = iA00 <= 0;
                atomicBooleanA1K = AbstractC36435HSq.A1K(z5);
            }
        } else {
            atomicBooleanA1K = AbstractC36435HSq.A1K(true);
        }
        C45441zC c45441zC = new C45441zC(Float.valueOf(1.0f));
        AtomicBoolean atomicBooleanA1K4 = AbstractC36435HSq.A1K(false);
        AtomicBoolean atomicBooleanA1K5 = AbstractC36435HSq.A1K(false);
        AtomicReference atomicReference2 = new AtomicReference(C6IX.A0B);
        AtomicBoolean atomicBooleanA1K6 = AbstractC36435HSq.A1K(false);
        AtomicBoolean atomicBooleanA1K7 = AbstractC36435HSq.A1K(false);
        if (hUa != null && (c6ic = hUa.A00) != null) {
            C131276Fw c131276Fw = (C131276Fw) c271818cA00.get();
            C115585c8 c115585c8A00 = AbstractC203929mD.A00();
            C24750yX.A0C(c115585c8A00);
            A05(playerOrigin, c131276Fw, strA03, AnonymousClass001.A1O((C18N.A00(c45441zC.A00) > 1.0f ? 1 : (C18N.A00(c45441zC.A00) == 1.0f ? 0 : -1))));
            c39138IhA = new C39138IhA(fbUserSession, c45441zC, c115585c8A00, playerOrigin, c131276Fw, anonymousClass899, strA03, atomicBooleanA1K7, atomicBooleanA1K, atomicReference2, z3);
            c6ic.Cm7(c39138IhA);
            c39139IhB = new C39139IhB(atomicBooleanA1K4);
            c6ic.Cm7(c39139IhB);
            c39137Ih9 = new C39137Ih9(fbUserSession, c45441zC, playerOrigin, (C131276Fw) c271818cA00.get(), c6j9, strA03, atomicBooleanA1K7, atomicBooleanA1K, atomicReference2);
            c6ic.Cm7(c39137Ih9);
            atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
            atomicBooleanA1K3 = AbstractC36435HSq.A1K(false);
            if (C18N.A1X(C1CO.A08(), 36312995034765666L)) {
                c39136Ih8 = new C39136Ih8(c41681s6, c45441zC, atomicBooleanA1K3);
                c6ic.Cm7(c39136Ih8);
            }
        }
        C37948I1s c37948I1s = null;
        C271818c c271818cA0d = AbstractC36436HSr.A0d();
        C271818c c271818cA0Z = AbstractC36436HSr.A0Z();
        K5I k5i = new K5I(c41681s6, 1);
        if (interfaceC44617Kzb == null || !interfaceC44617Kzb.AQR()) {
            z = false;
        } else {
            z = true;
            if (!((C40691qE) c271818cA0Z.get()).A06("reels_interstitial")) {
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (interfaceC44617Kzb != null && interfaceC44617Kzb.AQR()) {
            ((AbstractC90794Lp) c271818cA0d.get()).A0K(k5i);
        }
        Object objA01 = C272118f.A01(115023);
        Object objA012 = C272118f.A01(131160);
        if (objA01 != null) {
            z2 = C41589Jk5.A00(playerOrigin);
        }
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        AtomicLong atomicLong = new AtomicLong(-1L);
        if (uri == null || (string = uri.toString()) == null || !C18O.A1Y(boolValueOf2, true)) {
            atomicReference = new AtomicReference(null);
        } else {
            C37735Hvm c37735Hvm = new C37735Hvm();
            c37735Hvm.A07("thumbnail_uri", string);
            atomicReference = new AtomicReference(c37735Hvm);
            c37948I1s = new C37948I1s(string, atomicReference);
        }
        ix7.A06 = c45441zC;
        if (uri != null) {
            ix7.A00 = uri;
        }
        if (objA02 != null) {
            ix7.A03 = (AnonymousClass432) objA02;
        }
        if (c39138IhA != null) {
            ix7.A09 = c39138IhA;
        }
        if (c39139IhB != null) {
            ix7.A07 = c39139IhB;
        }
        if (c39137Ih9 != null) {
            ix7.A0A = c39137Ih9;
        }
        if (c39136Ih8 != null) {
            ix7.A08 = c39136Ih8;
        }
        if (atomicBooleanA1K2 != null) {
            ix7.A0B = atomicBooleanA1K2;
        }
        if (atomicBooleanA1K3 != null) {
            ix7.A0E = atomicBooleanA1K3;
        }
        ix7.A0H = atomicBooleanA1K7;
        ix7.A0F = atomicBooleanA1K;
        ix7.A0G = atomicBooleanA1K4;
        ix7.A0C = atomicBooleanA1K5;
        if (boolValueOf != null) {
            ix7.A0M = boolValueOf.booleanValue();
        }
        ix7.A02 = k5i;
        ix7.A0J = atomicReference2;
        ix7.A0D = atomicBooleanA1K6;
        if (objA012 != null) {
            ix7.A01 = (InterfaceC17960lN) objA012;
        }
        if (objA01 != null) {
            ix7.A04 = (C41589Jk5) objA01;
        }
        if (boolValueOf2 != null) {
            ix7.A0L = boolValueOf2.booleanValue();
        }
        ix7.A0I = atomicLong;
        if (c37948I1s != null) {
            ix7.A05 = c37948I1s;
        }
        ix7.A0K = atomicReference;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, Boolean.valueOf(this.A08), this.A00, C18N.A0g(), Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), this.A07, this.A06, this.A02, this.A03, this.A04, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
