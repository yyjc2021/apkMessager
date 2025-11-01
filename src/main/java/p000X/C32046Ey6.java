package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ey6 */
/* loaded from: classes7.dex */
public final class C32046Ey6 extends AbstractC63432tz {
    public static final int A06 = AbstractC22353AkE.A02();
    public static final C45441zC A07;
    public static final C45441zC A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36310HNl A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35465Gsm A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    static {
        Float fValueOf = Float.valueOf(3.0f);
        A07 = new C45441zC(fValueOf);
        A08 = new C45441zC(fValueOf);
    }

    public C32046Ey6() {
        super("BroadcastFlowSharePreviewComponent");
    }

    public static C31859Euc A05(C41681s6 c41681s6) {
        C32046Ey6 c32046Ey6 = new C32046Ey6();
        C31859Euc c31859Euc = new C31859Euc(c32046Ey6, c41681s6, 0, 0);
        c31859Euc.A03 = new String[]{"broadcastFlowEnvironment", "colorScheme", "fbUserSession", "previewBackgroundColor", "previewModel", "shouldUseBlurredBackground"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c31859Euc.A02 = bitSetA1D;
        c31859Euc.A01 = c32046Ey6;
        c31859Euc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31859Euc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x012b, code lost:
    
        if (p000X.ECJ.A1N() != false) goto L76;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass277 anonymousClass277;
        C1GB c1gb;
        EnumC45451zD enumC45451zD;
        AnonymousClass277 anonymousClass2772;
        C1GB c1gbA2N;
        AnonymousClass273 anonymousClass273A00;
        FbUserSession fbUserSession = this.A01;
        InterfaceC36310HNl interfaceC36310HNl = this.A02;
        C35465Gsm c35465Gsm = this.A03;
        MigColorScheme migColorScheme = this.A04;
        boolean z = this.A05;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C24750yX.A0G(interfaceC36310HNl, 2);
        C18O.A1M(c35465Gsm, 3, migColorScheme);
        AbstractC272018e.A05(99798);
        C273418w c273418wA00 = C273518x.A00(68201);
        C272118f.A01(68201);
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        if (interfaceC36310HNl instanceof C35446GsQ) {
            C196729Or c196729Or = new C196729Or();
            C31862Euf c31862Euf = new C31862Euf(c196729Or, c41681s6, 0, 0);
            c31862Euf.A03 = new String[]{"fbUserSession", "previewModel"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
            c31862Euf.A02 = bitSetA1D;
            c31862Euf.A01 = c196729Or;
            c31862Euf.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c196729Or.A00 = fbUserSession;
            bitSetA1D.set(0);
            c196729Or.A01 = (C35446GsQ) interfaceC36310HNl;
            bitSetA1D.set(1);
            c196729Or.A02 = migColorScheme;
            c31862Euf.A2A("broadcast_flow_media_mixed_media_preview");
            if (C31351Sk.A01() && c35465Gsm.B0k().A0J == EnumC32463FLf.A05) {
                c31862Euf.A1X(A07);
                ((AbstractC88894Cm) c31862Euf).A00.A0I().put(6, A08);
            }
            anonymousClass273A002.A2V();
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
            anonymousClass273A002.A1s(anonymousClass2773, A06);
            AbstractC88894Cm.A05(c31862Euf.A02, c31862Euf.A03, 2);
            c31862Euf.A0D();
            anonymousClass273A002.A2P(c31862Euf.A01);
            if (ECJ.A1N()) {
                ECF.A1R(anonymousClass273A002, EnumC45451zD.A07, anonymousClass2773);
                anonymousClass2772 = AnonymousClass277.BOTTOM;
                enumC45451zD = EnumC45451zD.A05;
                ECF.A1R(anonymousClass273A002, enumC45451zD, anonymousClass2772);
                AnonymousClass277 anonymousClass2774 = AnonymousClass277.START;
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                ECF.A1R(anonymousClass273A002, enumC45451zD2, anonymousClass2774);
                ECF.A1R(anonymousClass273A002, enumC45451zD2, AnonymousClass277.END);
            }
        } else {
            if (interfaceC36310HNl instanceof C35454GsY) {
                anonymousClass273A002.A2V();
                float f = A06;
                anonymousClass273A002.A0u(f);
                anonymousClass277 = AnonymousClass277.TOP;
                anonymousClass273A002.A1s(anonymousClass277, f);
                C31861Eue c31861EueA05 = C32044Ey4.A05(c41681s6);
                C32044Ey4 c32044Ey4 = c31861EueA05.A01;
                c32044Ey4.A00 = fbUserSession;
                BitSet bitSet = c31861EueA05.A02;
                bitSet.set(1);
                c32044Ey4.A01 = (C35454GsY) interfaceC36310HNl;
                bitSet.set(2);
                c32044Ey4.A02 = migColorScheme;
                bitSet.set(0);
                AbstractC88894Cm.A05(bitSet, c31861EueA05.A03, 3);
                c31861EueA05.A0D();
                c1gbA2N = c31861EueA05.A01;
            } else {
                if (interfaceC36310HNl instanceof C35447GsR) {
                    anonymousClass273A002.A2V();
                    float f2 = A06;
                    anonymousClass273A002.A0u(f2);
                    anonymousClass277 = AnonymousClass277.TOP;
                    anonymousClass273A002.A1s(anonymousClass277, f2);
                    C35447GsR c35447GsR = (C35447GsR) interfaceC36310HNl;
                    C24750yX.A0G(c35447GsR, 2);
                    C31887EvE c31887EvE = new C31887EvE();
                    c31887EvE.A00 = fbUserSession;
                    c31887EvE.A01 = c35447GsR;
                    c1gb = c31887EvE;
                } else if (interfaceC36310HNl instanceof InterfaceC36427HSh) {
                    anonymousClass273A002.A2V();
                    anonymousClass273A002.A0J();
                    float f3 = A06;
                    anonymousClass273A002.A0u(f3);
                    anonymousClass277 = AnonymousClass277.TOP;
                    anonymousClass273A002.A1s(anonymousClass277, f3);
                    InterfaceC36427HSh interfaceC36427HSh = (InterfaceC36427HSh) interfaceC36310HNl;
                    C24750yX.A0G(interfaceC36427HSh, 2);
                    C195749Kv c195749Kv = new C195749Kv();
                    c195749Kv.A00 = fbUserSession;
                    c195749Kv.A01 = interfaceC36427HSh;
                    c195749Kv.A02 = migColorScheme;
                    c195749Kv.A03 = z;
                    c1gb = c195749Kv;
                } else if (interfaceC36310HNl instanceof C35448GsS) {
                    anonymousClass273A002.A2V();
                    anonymousClass273A002.A2U();
                    float f4 = A06;
                    anonymousClass273A002.A0u(f4);
                    anonymousClass277 = AnonymousClass277.TOP;
                    anonymousClass273A002.A1s(anonymousClass277, f4);
                    C35448GsS c35448GsS = (C35448GsS) interfaceC36310HNl;
                    CallerContext callerContext = C31955EwL.A02;
                    C24750yX.A0G(c35448GsS, 2);
                    C31955EwL c31955EwL = new C31955EwL();
                    c31955EwL.A00 = fbUserSession;
                    c31955EwL.A01 = c35448GsS;
                    c1gb = c31955EwL;
                } else if (interfaceC36310HNl instanceof C35451GsV) {
                    anonymousClass273A002.A2U();
                    float f5 = A06;
                    anonymousClass273A002.A0u(f5);
                    anonymousClass277 = AnonymousClass277.TOP;
                    anonymousClass273A002.A1s(anonymousClass277, f5);
                    C35451GsV c35451GsV = (C35451GsV) interfaceC36310HNl;
                    C24750yX.A0G(c35451GsV, 2);
                    C31958EwO c31958EwO = new C31958EwO();
                    c31958EwO.A00 = fbUserSession;
                    c31958EwO.A01 = c35451GsV;
                    c31958EwO.A02 = migColorScheme;
                    c1gb = c31958EwO;
                } else if (interfaceC36310HNl instanceof C35450GsU) {
                    anonymousClass273A002.A2U();
                    C35450GsU c35450GsU = (C35450GsU) interfaceC36310HNl;
                    String str = c35450GsU.A02;
                    String str2 = c35450GsU.A00;
                    String str3 = c35450GsU.A01;
                    C31964EwU c31964EwU = new C31964EwU();
                    c31964EwU.A00 = fbUserSession;
                    c31964EwU.A04 = str;
                    c31964EwU.A02 = str2;
                    c31964EwU.A03 = str3;
                    c31964EwU.A01 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass273A002.A2P(c31964EwU);
                    if (ECJ.A1N()) {
                        anonymousClass277 = AnonymousClass277.TOP;
                        enumC45451zD = EnumC45451zD.A05;
                        ECF.A1R(anonymousClass273A002, enumC45451zD, anonymousClass277);
                        anonymousClass2772 = AnonymousClass277.BOTTOM;
                        ECF.A1R(anonymousClass273A002, enumC45451zD, anonymousClass2772);
                        AnonymousClass277 anonymousClass27742 = AnonymousClass277.START;
                        EnumC45451zD enumC45451zD22 = EnumC45451zD.A03;
                        ECF.A1R(anonymousClass273A002, enumC45451zD22, anonymousClass27742);
                        ECF.A1R(anonymousClass273A002, enumC45451zD22, AnonymousClass277.END);
                    }
                } else {
                    if (!(interfaceC36310HNl instanceof C35453GsX)) {
                        return null;
                    }
                    anonymousClass273A002.A2V();
                    anonymousClass273A002.A2U();
                    float f6 = A06;
                    anonymousClass273A002.A0u(f6);
                    anonymousClass277 = AnonymousClass277.TOP;
                    anonymousClass273A002.A1s(anonymousClass277, f6);
                    C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
                    c22876At8A05.A2Q(migColorScheme);
                    c1gbA2N = c22876At8A05.A2N();
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gbA2N = c1gb;
            }
            anonymousClass273A002.A2P(c1gbA2N);
        }
        c273418wA00.get();
        if (C31351Sk.A01() && c35465Gsm.B0k().A0J == EnumC32463FLf.A05) {
            AnonymousClass273 anonymousClass273A003 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A003.A2U();
            anonymousClass273A003.A0a(350.0f);
            anonymousClass273A00 = anonymousClass273A003;
        } else {
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        }
        anonymousClass273A00.A0J();
        anonymousClass273A002.A0J();
        anonymousClass273A00.A2O(anonymousClass273A002);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, this.A01, Integer.valueOf(this.A00), this.A02, Boolean.valueOf(this.A05)};
    }
}
