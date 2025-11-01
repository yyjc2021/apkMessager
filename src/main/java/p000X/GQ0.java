package p000X;

import android.content.Context;
import android.view.MenuItem;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GQ0 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C41681s6 A0B;
    public LithoView A0C;
    public C44101wk A0D;
    public FSY A0E;
    public ThreadKey A0F;
    public C31351Sk A0G;
    public C33914Fy3 A0H;
    public C33916Fy5 A0I;
    public C33920Fy9 A0J;
    public C33921FyA A0K;
    public C33922FyB A0L;
    public C33923FyC A0M;
    public C33346Fo1 A0N;
    public GQT A0O;
    public C35465Gsm A0P;
    public HPR A0Q;
    public FyT A0R;
    public C33940FyV A0S;
    public C33378FoX A0T;
    public C32800FcC A0U;
    public C32942Ffc A0V;
    public C34429GRe A0W;
    public MigColorScheme A0X;
    public String A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;

    private final C31933Evz A00(G6C g6c) {
        if (!g6c.A0w) {
            return null;
        }
        FbUserSession fbUserSession = this.A02;
        C35465Gsm c35465Gsm = this.A0P;
        MigColorScheme migColorScheme = this.A0X;
        int i = this.A00;
        C18P.A1J(fbUserSession, migColorScheme);
        C24750yX.A0G(c35465Gsm, 5);
        C31933Evz c31933Evz = new C31933Evz();
        c31933Evz.A01 = fbUserSession;
        c31933Evz.A02 = g6c;
        c31933Evz.A05 = migColorScheme;
        c31933Evz.A00 = i;
        c31933Evz.A03 = c35465Gsm;
        c31933Evz.A04 = c35465Gsm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31933Evz;
    }

    public static void A01(G6C g6c, C32122EzM c32122EzM, GQ0 gq0, InterfaceC36356HPh interfaceC36356HPh) {
        c32122EzM.A0H = interfaceC36356HPh;
        c32122EzM.A0M = gq0.A0Y;
        c32122EzM.A0L = g6c.A0a;
        c32122EzM.A0N = g6c.A0Z;
        c32122EzM.A03 = g6c.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(GQ0 gq0, boolean z) {
        EW4 ew4;
        Toolbar toolbar;
        boolean z2;
        TextView textViewA0D;
        InterfaceC36310HNl interfaceC36310HNl;
        C26u c26uA01;
        C2Sd c2SdA05;
        C32122EzM c32122EzM;
        String str;
        C1GB c1gbA00;
        AnonymousClass273 anonymousClass273A01;
        C31979Ewj c31979Ewj;
        FbUserSession fbUserSession;
        Context context;
        int i;
        boolean z3;
        boolean z4;
        C32046Ey6 c32046Ey6;
        C32052EyC c32052EyC;
        C22723AqT c22723AqTA2N;
        Ev3 ev3;
        C1GB c1gbA0X;
        Context context2;
        int i2;
        int i3;
        C1GB c1gbA2N;
        C34429GRe c34429GRe;
        TextView textViewA0D2;
        C183408k9 c183408k9;
        EnumC183418kA enumC183418kA;
        GQT gqt = gq0.A0O;
        G6C g6c = gqt.A00;
        C33914Fy3 c33914Fy3 = gq0.A0H;
        boolean z5 = g6c.A0x;
        boolean z6 = true;
        boolean z7 = !z5;
        Toolbar toolbar2 = c33914Fy3.A00.A05;
        if (toolbar2 != null) {
            toolbar2.setVisibility(z7 ? 0 : 4);
        }
        if (g6c.A0K == null) {
            SendButtonStates sendButtonStates = g6c.A0I;
            C32942Ffc c32942Ffc = gq0.A0V;
            EnumC32463FLf enumC32463FLf = g6c.A0J;
            if (SendButtonStates.A01(enumC32463FLf, c32942Ffc, sendButtonStates.A01)) {
                long jA00 = C273418w.A00(c32942Ffc.A01);
                C273418w.A0G(c32942Ffc.A03);
                long jA0B = jA00 + C18N.A0B(C1CO.A0A(c32942Ffc.A00), 36602205217888404L);
                C461821h c461821h = (C461821h) C273418w.A0D(c32942Ffc.A02);
                if (C18N.A1X(C461821h.A00(c461821h), 36317461771661844L) && !C18N.A1X(C461821h.A00(c461821h), 36320876270339002L)) {
                    c183408k9 = (C183408k9) c32942Ffc.A06.getValue();
                    enumC183418kA = EnumC183418kA.A03;
                } else if (C18N.A1X(C461821h.A00((C461821h) C273418w.A0D(c32942Ffc.A02)), 36317461772382743L)) {
                    c183408k9 = (C183408k9) c32942Ffc.A06.getValue();
                    enumC183418kA = EnumC183418kA.A05;
                } else {
                    if (C18N.A1X(C461821h.A00((C461821h) C273418w.A0D(c32942Ffc.A02)), 36317461772251670L)) {
                        c183408k9 = (C183408k9) c32942Ffc.A06.getValue();
                        enumC183418kA = EnumC183418kA.A04;
                    }
                    c34429GRe = gq0.A0W;
                    if (!SendButtonStates.A03(enumC32463FLf, c34429GRe, sendButtonStates.A01) || SendButtonStates.A04(enumC32463FLf, c34429GRe, sendButtonStates.A01)) {
                        ew4 = gq0.A0J.A00;
                        toolbar = ew4.A05;
                        if (toolbar != null && (textViewA0D = ECF.A0D(toolbar, R.id._name_removed__res_0x7f0b005f)) != null) {
                            textViewA0D.setEnabled(false);
                            textViewA0D.setTextColor(EW4.A04(ew4).Ak8());
                        }
                        z2 = false;
                    } else {
                        C33920Fy9 c33920Fy9 = gq0.A0J;
                        EW4 ew42 = c33920Fy9.A00;
                        Toolbar toolbar3 = ew42.A05;
                        if (toolbar3 != null && (textViewA0D2 = ECF.A0D(toolbar3, R.id._name_removed__res_0x7f0b005f)) != null) {
                            textViewA0D2.setEnabled(true);
                            AbstractC22355AkG.A16(textViewA0D2, EW4.A04(ew42));
                            ViewOnClickListenerC34509Gah.A02(textViewA0D2, c33920Fy9, 6);
                            EW4.A08(ew42);
                        }
                        z2 = true;
                    }
                }
                synchronized (c183408k9) {
                    C06F c06fAQD = ((InterfaceC056402f) c183408k9.A02.getValue()).AQD();
                    c06fAQD.A0A("active_forward_limits_forward_rate_limit_reason_key", enumC183418kA.name());
                    c06fAQD.A09(AbstractC165597oP.A00(401), jA0B);
                    c06fAQD.A0D();
                }
                ew4 = gq0.A0J.A00;
                toolbar = ew4.A05;
                if (toolbar != null) {
                    textViewA0D.setEnabled(false);
                    textViewA0D.setTextColor(EW4.A04(ew4).Ak8());
                }
                z2 = false;
            } else {
                c34429GRe = gq0.A0W;
                if (SendButtonStates.A03(enumC32463FLf, c34429GRe, sendButtonStates.A01)) {
                    ew4 = gq0.A0J.A00;
                    toolbar = ew4.A05;
                    if (toolbar != null) {
                    }
                    z2 = false;
                }
            }
        }
        boolean z8 = g6c.A0G.A0E;
        if (z8) {
            C33921FyA c33921FyA = gq0.A0K;
            boolean zA00 = AbstractC33379FoY.A00(g6c);
            MenuItem menuItem = c33921FyA.A00.A01;
            if (menuItem != null) {
                menuItem.setEnabled(zA00);
            }
        }
        if (z5) {
            G6C g6c2 = gqt.A00;
            C24750yX.A0C(g6c2);
            C41681s6 c41681s6 = gq0.A0B;
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            FVf fVf = g6c2.A0E;
            if (fVf == null) {
                MigColorScheme migColorScheme = gq0.A0X;
                C24750yX.A0H(c41681s6, 1, migColorScheme);
                C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
                c22876At8A05.A2Q(migColorScheme);
                c1gbA2N = c22876At8A05.A2N();
            } else {
                MigColorScheme migColorScheme2 = gq0.A0X;
                C24750yX.A0H(c41681s6, 1, migColorScheme2);
                C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, c41681s6.A0Q(2132025363, AnonymousClass001.A1a(Integer.valueOf(fVf.A00), fVf.A01)), false);
                c2heA0i.A2d();
                c2heA0i.A2U();
                c2heA0i.A2p(migColorScheme2);
                c2heA0i.A0G();
                c1gbA2N = c2heA0i.A2N();
            }
            anonymousClass273A00.A2P(c1gbA2N);
            anonymousClass273A00.A2V();
            c1gbA0X = anonymousClass273A00.A00;
        } else {
            EnumC32454FKw enumC32454FKw = g6c.A0H;
            EnumC32454FKw enumC32454FKw2 = EnumC32454FKw.NULL_STATE;
            if (enumC32454FKw != enumC32454FKw2 && enumC32454FKw != EnumC32454FKw.SEARCH_LOADING && enumC32454FKw != EnumC32454FKw.SEARCH_LOADED) {
                z6 = false;
            }
            SendButtonStates sendButtonStates2 = g6c.A0I;
            C32942Ffc c32942Ffc2 = gq0.A0V;
            EnumC32463FLf enumC32463FLf2 = g6c.A0J;
            ImmutableMap immutableMap = sendButtonStates2.A01;
            SendState sendState = SendState.UNDO;
            if (!immutableMap.containsValue(sendState)) {
                boolean z9 = SendButtonStates.A01(enumC32463FLf2, c32942Ffc2, immutableMap);
                if (z9) {
                    AbstractC272018e.A05(68344);
                    Context context3 = gq0.A01;
                    FbUserSession fbUserSession2 = gq0.A02;
                    C8V5 c8v5 = new C8V5(fbUserSession2, context3);
                    if (gq0.A0Z || !c8v5.A00()) {
                        C34429GRe c34429GRe2 = gq0.A0W;
                        ImmutableMap immutableMap2 = sendButtonStates2.A01;
                        if (!immutableMap2.containsValue(sendState) && SendButtonStates.A03(enumC32463FLf2, c34429GRe2, immutableMap2)) {
                            if (!gq0.A0Z) {
                                AbstractC272018e.A05(99926);
                                GGB.A00(gq0.A01, gq0.A0C, gq0.A0X);
                            }
                            if (!gq0.A0Z) {
                                ((C34133G8k) gq0.A06.get()).A00(gq0.A0F, 1, gq0.A0W.A04());
                            }
                        }
                        interfaceC36310HNl = g6c.A09;
                        if (C31351Sk.A01() || enumC32463FLf2 != EnumC32463FLf.A05 || interfaceC36310HNl == null) {
                            c26uA01 = C26D.A01(gq0.A0B, null, 0);
                            C1GB c1gbA0X2 = null;
                            if (!z6 && gq0.A0b) {
                                fbUserSession = gq0.A02;
                                if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323002279481042L)) {
                                    boolean zA1X = C18N.A1X(C1CO.A08(), 36323002279415505L);
                                    context = gq0.A01;
                                    i = 2132019787;
                                    if (zA1X) {
                                        i = 2132019790;
                                    }
                                } else {
                                    context = gq0.A01;
                                    i = 2132019788;
                                }
                                String strA0v = AbstractC22353AkE.A0v(context, i);
                                boolean z10 = true;
                                if (interfaceC36310HNl != null || g6c.A0q) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                    z4 = true;
                                    if (!g6c.A0h) {
                                    }
                                    if (!z8) {
                                        boolean z11 = C18N.A1X(C1CO.A08(), 2342156605514128816L);
                                        String str2 = interfaceC36310HNl instanceof C35454GsY ? ((C35454GsY) interfaceC36310HNl).A05 : interfaceC36310HNl instanceof C21236ADr ? ((C21236ADr) interfaceC36310HNl).A03 : "";
                                        boolean z12 = g6c.A0m;
                                        C41681s6 c41681s62 = gq0.A0B;
                                        C480129k c480129kA05 = C29h.A05(c41681s62);
                                        c480129kA05.A2P(fbUserSession);
                                        c480129kA05.A2Q(new C35287GpU(gq0, 8));
                                        MigColorScheme migColorScheme3 = gq0.A0X;
                                        C24750yX.A0G(migColorScheme3, 0);
                                        AbstractC22356AkH.A1I(c480129kA05, migColorScheme3);
                                        c480129kA05.A2H(true);
                                        ECF.A1R(c480129kA05, ECJ.A1N() ? EnumC45451zD.A03 : EnumC45451zD.A05, AnonymousClass277.TOP);
                                        ContactShareModel contactShareModel = g6c.A0C;
                                        C26u c26uA012 = C26D.A01(c41681s62, null, 0);
                                        if (interfaceC36310HNl == null || !z3) {
                                            c32046Ey6 = null;
                                        } else {
                                            C31859Euc c31859EucA05 = C32046Ey6.A05(c41681s62);
                                            C32046Ey6 c32046Ey62 = c31859EucA05.A01;
                                            c32046Ey62.A01 = fbUserSession;
                                            BitSet bitSet = c31859EucA05.A02;
                                            bitSet.set(2);
                                            c32046Ey62.A02 = interfaceC36310HNl;
                                            bitSet.set(4);
                                            c32046Ey62.A03 = gq0.A0P;
                                            bitSet.set(0);
                                            c32046Ey62.A04 = migColorScheme3;
                                            bitSet.set(1);
                                            c32046Ey62.A00 = gq0.A00;
                                            bitSet.set(3);
                                            if (contactShareModel != null && contactShareModel.A07) {
                                                z10 = false;
                                            }
                                            c32046Ey62.A05 = z10;
                                            bitSet.set(5);
                                            AbstractC165617oR.A1K(c31859EucA05, bitSet, c31859EucA05.A03);
                                            c32046Ey6 = c31859EucA05.A01;
                                        }
                                        c26uA012.A2P(c32046Ey6);
                                        if (z4) {
                                            C31857Eua c31857EuaA05 = C32052EyC.A05(c41681s62);
                                            C32052EyC c32052EyC2 = c31857EuaA05.A01;
                                            c32052EyC2.A00 = fbUserSession;
                                            BitSet bitSet2 = c31857EuaA05.A02;
                                            bitSet2.set(1);
                                            c32052EyC2.A01 = gq0.A0P;
                                            bitSet2.set(0);
                                            c32052EyC2.A04 = g6c.A0U;
                                            bitSet2.set(2);
                                            c32052EyC2.A02 = migColorScheme3;
                                            c32052EyC2.A03 = strA0v;
                                            AbstractC88894Cm.A03(bitSet2, c31857EuaA05.A03);
                                            c31857EuaA05.A0D();
                                            c32052EyC = c31857EuaA05.A01;
                                        } else {
                                            c32052EyC = null;
                                        }
                                        c26uA012.A2P(c32052EyC);
                                        if (z4) {
                                            C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s62);
                                            c22722AqSA05.A2P(migColorScheme3);
                                            c22723AqTA2N = c22722AqSA05.A2N();
                                        } else {
                                            c22723AqTA2N = null;
                                        }
                                        c26uA012.A2P(c22723AqTA2N);
                                        if (gq0.A0a) {
                                            MigColorScheme migColorScheme4 = gq0.A0X;
                                            C24750yX.A0G(migColorScheme4, 1);
                                            ev3 = new Ev3();
                                            ev3.A00 = migColorScheme4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        } else {
                                            ev3 = null;
                                        }
                                        c26uA012.A2P(ev3);
                                        c26uA012.A2P(!z11 ? null : c480129kA05.A2N());
                                        if (z12 && str2 != null) {
                                            c1gbA0X2 = new C31968EwY(EnumC34131dQ.A0J, EnumC34131dQ.A1u, new C35587Guo(g6c, contactShareModel, gq0, str2, 2), gq0.A0X, C18N.A0t(gq0.A01, 2132033006), null);
                                        }
                                        c26uA012.A2P(c1gbA0X2);
                                        C32980Fgb c32980Fgb = g6c.A0B;
                                        c26uA012.A2P((g6c.A0n || interfaceC36310HNl == null || !z3 || str2 == null || str2.length() == 0 || c32980Fgb == null) ? null : new C31968EwY(EnumC34131dQ.A7H, null, new Gv2(c32980Fgb, gq0, 23), gq0.A0X, AbstractC93744aC.A0k(AbstractC165607oQ.A09(gq0.A0B), 2132018011), null));
                                        boolean z13 = g6c.A0l;
                                        c26uA012.A2P((!z13 || interfaceC36310HNl == null || !z3 || str2 == null || str2.length() == 0) ? null : new C31968EwY(EnumC34131dQ.A2H, null, new Gv4(gq0, g6c, str2, 11), gq0.A0X, AbstractC93744aC.A0k(AbstractC165607oQ.A09(gq0.A0B), 2132021069), str2));
                                        c1gbA0X2 = AbstractC165607oQ.A0X(c26uA012, (!z13 || interfaceC36310HNl == null || !z3 || str2 == null || str2.length() == 0) ? null : new C31968EwY(EnumC34131dQ.A6j, null, new Gv4(gq0, g6c, str2, 12), gq0.A0X, AbstractC93744aC.A0k(AbstractC165607oQ.A09(gq0.A0B), 2132032985), null));
                                    }
                                }
                                z4 = false;
                                if (!z8) {
                                }
                            }
                            c26uA01.A2P(c1gbA0X2);
                            if (z6) {
                                Context context4 = gq0.A01;
                                String strA0t = C18N.A0t(context4, 2132019787);
                                gq0.A08.get();
                                boolean z14 = false;
                                if (C18P.A1O() && (str = ((User) C273318u.A05(context4, 66265)).A0a.displayName) != null) {
                                    strA0t = C18O.A0f(context4, str, 2132019789);
                                }
                                boolean z15 = gq0.A0b;
                                boolean z16 = !z15;
                                c2SdA05 = C2SV.A05(gq0.A0B);
                                c2SdA05.A2a(true);
                                c2SdA05.A2R((AbstractC89334Eq) C28231Dh.A01(context4, 99805));
                                c32122EzM = new C32122EzM();
                                c32122EzM.A0C = gq0.A0P;
                                c32122EzM.A07 = gq0.A0O;
                                c32122EzM.A0I = g6c.A0T;
                                c32122EzM.A06 = interfaceC36310HNl;
                                c32122EzM.A0O = g6c.A0P;
                                c32122EzM.A09 = g6c.A0F;
                                c32122EzM.A0B = sendButtonStates2;
                                c32122EzM.A0P = g6c.A0h;
                                c32122EzM.A0K = g6c.A0U;
                                c32122EzM.A0J = strA0t;
                                C32800FcC c32800FcC = gq0.A0U;
                                A01(g6c, c32122EzM, gq0, c32800FcC != null ? c32800FcC.A04 : null);
                                c32122EzM.A0S = z16;
                                if (!z15 && enumC32454FKw != EnumC32454FKw.SEARCH_LOADING && enumC32454FKw != EnumC32454FKw.SEARCH_LOADED) {
                                    z14 = true;
                                }
                                c32122EzM.A0T = z14;
                                c32122EzM.A0Q = z2;
                                c32122EzM.A0G = gq0.A0X;
                                c32122EzM.A0F = gq0.A0W;
                                c32122EzM.A0E = gq0.A0V;
                                c32122EzM.A00 = gq0.A00;
                                c32122EzM.A0R = z;
                                c32122EzM.A01 = gq0.A0C;
                                c32122EzM.A0D = gq0.A0Q;
                                c32122EzM.A04 = gq0.A0I;
                                c32122EzM.A02 = gq0.A02;
                                c32122EzM.A05 = gq0.A0M;
                                c32122EzM.A08 = g6c.A0D;
                            } else {
                                c2SdA05 = C2SV.A05(gq0.A0B);
                                c2SdA05.A2a(true);
                                c2SdA05.A2R((AbstractC89334Eq) AbstractC93744aC.A0c(gq0.A01, 1, 99805));
                                c32122EzM = new C32122EzM();
                                c32122EzM.A0C = gq0.A0P;
                                c32122EzM.A07 = gq0.A0O;
                                if (enumC32454FKw == enumC32454FKw2) {
                                    c32122EzM.A0O = g6c.A0P;
                                    c32122EzM.A09 = g6c.A0F;
                                    c32122EzM.A0B = sendButtonStates2;
                                    c32122EzM.A0P = false;
                                    c32122EzM.A0K = "";
                                    C32800FcC c32800FcC2 = gq0.A0U;
                                    A01(g6c, c32122EzM, gq0, c32800FcC2 != null ? c32800FcC2.A04 : null);
                                    c32122EzM.A0Q = z2;
                                    c32122EzM.A0G = gq0.A0X;
                                    c32122EzM.A0F = gq0.A0W;
                                    c32122EzM.A0E = gq0.A0V;
                                    c32122EzM.A0R = false;
                                    c32122EzM.A0A = enumC32454FKw2;
                                    c32122EzM.A01 = gq0.A0C;
                                    c32122EzM.A0D = gq0.A0Q;
                                    c32122EzM.A02 = gq0.A02;
                                } else {
                                    c32122EzM.A0O = g6c.A0N;
                                    c32122EzM.A09 = g6c.A0F;
                                    c32122EzM.A0B = sendButtonStates2;
                                    c32122EzM.A0P = false;
                                    c32122EzM.A0K = "";
                                    C32800FcC c32800FcC3 = gq0.A0U;
                                    A01(g6c, c32122EzM, gq0, c32800FcC3 != null ? c32800FcC3.A04 : null);
                                    c32122EzM.A0G = gq0.A0X;
                                    c32122EzM.A0F = gq0.A0W;
                                    c32122EzM.A0E = gq0.A0V;
                                    c32122EzM.A0R = false;
                                    c32122EzM.A0A = enumC32454FKw;
                                    c32122EzM.A01 = gq0.A0C;
                                    c32122EzM.A0D = gq0.A0Q;
                                    c32122EzM.A02 = gq0.A02;
                                    c32122EzM.A08 = enumC32454FKw == EnumC32454FKw.SEARCH_LOADING ? LoadMoreState.LOADING : LoadMoreState.LOADED;
                                }
                                c32122EzM.A05 = gq0.A0M;
                            }
                            c2SdA05.A2W(c32122EzM);
                            c2SdA05.A0K();
                            c26uA01.A2P(c2SdA05.A2N());
                            FSY fsy = gq0.A0E;
                            c26uA01.A2P(fsy != null ? null : new C24989Bog(Pj8.A0u, gq0.A02, fsy, null, null));
                            if (z6) {
                                c1gbA00 = gq0.A00(g6c);
                                InterfaceC36310HNl interfaceC36310HNl2 = gq0.A0O.A00.A09;
                                if (interfaceC36310HNl2 instanceof C35449GsT) {
                                    C35449GsT c35449GsT = (C35449GsT) interfaceC36310HNl2;
                                    if (c35449GsT == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    SpeakeasyShareSheetModel speakeasyShareSheetModel = c35449GsT.A00;
                                    gq0.A07.get();
                                    String str3 = speakeasyShareSheetModel.A0B;
                                    C24750yX.A0C(str3);
                                    String str4 = speakeasyShareSheetModel.A0A;
                                    C24750yX.A0C(str4);
                                    if (str3.equals("create_mode") || (str3.equals("edit_mode") && "rooms_management_invite".equals(str4))) {
                                        ImmutableList immutableListA06 = sendButtonStates2.A06(SendState.CHECKED);
                                        C24750yX.A0C(immutableListA06);
                                        anonymousClass273A01 = AbstractC474926y.A01(gq0.A0B, null);
                                        InterfaceC89594Fw interfaceC89594Fw = C31979Ewj.A09;
                                        MigColorScheme migColorScheme5 = gq0.A0X;
                                        C35465Gsm c35465Gsm = gq0.A0P;
                                        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ECG.A0s(gq0.A0A);
                                        LithoView lithoView = gq0.A0C;
                                        FbUserSession fbUserSession3 = gq0.A02;
                                        AbstractC22360AkL.A1N(migColorScheme5, c35465Gsm);
                                        AbstractC22361AkM.A0z(6, scheduledExecutorService, lithoView, fbUserSession3);
                                        c31979Ewj = new C31979Ewj();
                                        c31979Ewj.A04 = migColorScheme5;
                                        c31979Ewj.A06 = str3;
                                        c31979Ewj.A02 = g6c;
                                        c31979Ewj.A03 = c35465Gsm;
                                        c31979Ewj.A05 = immutableListA06;
                                        c31979Ewj.A08 = scheduledExecutorService;
                                        c31979Ewj.A00 = lithoView;
                                        c31979Ewj.A01 = fbUserSession3;
                                        c31979Ewj.A07 = null;
                                    }
                                }
                            } else {
                                c1gbA00 = null;
                            }
                            c1gbA0X = AbstractC165607oQ.A0X(c26uA01, c1gbA00);
                        } else {
                            c26uA01 = C26D.A01(gq0.A0B, null, 0);
                            ContactShareModel contactShareModel2 = g6c.A0C;
                            C41681s6 c41681s63 = gq0.A0B;
                            C26u c26uA013 = C26D.A01(c41681s63, null, 0);
                            C31859Euc c31859EucA052 = C32046Ey6.A05(c41681s63);
                            FbUserSession fbUserSession4 = gq0.A02;
                            C32046Ey6 c32046Ey63 = c31859EucA052.A01;
                            c32046Ey63.A01 = fbUserSession4;
                            BitSet bitSet3 = c31859EucA052.A02;
                            bitSet3.set(2);
                            c32046Ey63.A02 = interfaceC36310HNl;
                            bitSet3.set(4);
                            c32046Ey63.A03 = gq0.A0P;
                            bitSet3.set(0);
                            c32046Ey63.A04 = gq0.A0X;
                            bitSet3.set(1);
                            c32046Ey63.A00 = gq0.A00;
                            bitSet3.set(3);
                            if (contactShareModel2 != null) {
                                boolean z17 = contactShareModel2.A07 ? false : true;
                                c32046Ey63.A05 = z17;
                                bitSet3.set(5);
                                AbstractC165617oR.A1K(c31859EucA052, bitSet3, c31859EucA052.A03);
                                AbstractC22355AkG.A1C(c26uA013, c26uA01, c31859EucA052.A01);
                                gq0.A00(g6c);
                                if (C18N.A1X(C1CO.A0B(gq0.A02, 0), 36323002279481042L)) {
                                    context2 = gq0.A01;
                                    i2 = 2132019788;
                                } else {
                                    boolean zA1X2 = C18N.A1X(C1CO.A08(), 36323002279415505L);
                                    context2 = gq0.A01;
                                    i2 = 2132019787;
                                    if (zA1X2) {
                                        i2 = 2132019790;
                                    }
                                }
                                String strA0v2 = AbstractC22353AkE.A0v(context2, i2);
                                ImmutableList immutableListA062 = sendButtonStates2.A06(SendState.SEND);
                                C24750yX.A0C(immutableListA062);
                                anonymousClass273A01 = AbstractC474926y.A01(gq0.A0B, null);
                                anonymousClass273A01.A0a(200.0f);
                                anonymousClass273A01.A2U();
                                InterfaceC89594Fw interfaceC89594Fw2 = C31979Ewj.A09;
                                MigColorScheme migColorScheme6 = gq0.A0X;
                                C35465Gsm c35465Gsm2 = gq0.A0P;
                                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) ECG.A0s(gq0.A0A);
                                LithoView lithoView2 = gq0.A0C;
                                FbUserSession fbUserSession5 = gq0.A02;
                                AbstractC22360AkL.A1N(migColorScheme6, c35465Gsm2);
                                AbstractC22361AkM.A0z(6, scheduledExecutorService2, lithoView2, fbUserSession5);
                                c31979Ewj = new C31979Ewj();
                                c31979Ewj.A04 = migColorScheme6;
                                c31979Ewj.A06 = null;
                                c31979Ewj.A02 = g6c;
                                c31979Ewj.A03 = c35465Gsm2;
                                c31979Ewj.A05 = immutableListA062;
                                c31979Ewj.A08 = scheduledExecutorService2;
                                c31979Ewj.A00 = lithoView2;
                                c31979Ewj.A01 = fbUserSession5;
                                c31979Ewj.A07 = strA0v2;
                            }
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass273A01.A2P(c31979Ewj);
                        c1gbA00 = anonymousClass273A01.A00;
                        c1gbA0X = AbstractC165607oQ.A0X(c26uA01, c1gbA00);
                    } else {
                        AbstractC272018e.A05(99845);
                        GBJ gbj = new GBJ(fbUserSession2, context3);
                        LithoView lithoView3 = gq0.A0C;
                        boolean zA1X3 = AbstractC165627oS.A1X(1, lithoView3, context3);
                        EnumC183418kA enumC183418kAA00 = ((C183408k9) gbj.A07.getValue()).A00();
                        if (enumC183418kAA00 != null) {
                            int iOrdinal = enumC183418kAA00.ordinal();
                            if (iOrdinal != zA1X3 && iOrdinal != 1 && iOrdinal != 2) {
                                throw C18N.A16();
                            }
                            C93834aM c93834aM = (C93834aM) C273418w.A0D(gbj.A05);
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(gbj.A02);
                            CharSequence text = context3.getText(2132022858);
                            C24750yX.A0C(text);
                            c93834aM.A04(lithoView3, migColorSchemeA0o, text);
                            lithoView3.announceForAccessibility(context3.getText(2132022858));
                        }
                    }
                    gq0.A0Z = true;
                    interfaceC36310HNl = g6c.A09;
                    if (C31351Sk.A01()) {
                        c26uA01 = C26D.A01(gq0.A0B, null, 0);
                        C1GB c1gbA0X22 = null;
                        if (!z6) {
                            fbUserSession = gq0.A02;
                            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323002279481042L)) {
                            }
                            String strA0v3 = AbstractC22353AkE.A0v(context, i);
                            boolean z102 = true;
                            if (interfaceC36310HNl != null) {
                                z3 = false;
                                z4 = false;
                                if (!z8) {
                                }
                            }
                        }
                        c26uA01.A2P(c1gbA0X22);
                        if (z6) {
                        }
                        c2SdA05.A2W(c32122EzM);
                        c2SdA05.A0K();
                        c26uA01.A2P(c2SdA05.A2N());
                        FSY fsy2 = gq0.A0E;
                        c26uA01.A2P(fsy2 != null ? null : new C24989Bog(Pj8.A0u, gq0.A02, fsy2, null, null));
                        if (z6) {
                        }
                        c1gbA0X = AbstractC165607oQ.A0X(c26uA01, c1gbA00);
                    }
                }
            }
        }
        LithoView lithoView4 = gq0.A0C;
        ComponentTree componentTree = lithoView4.A00;
        if (componentTree == null) {
            AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gbA0X, gq0.A0B);
            Object obj = gq0.A01;
            if (obj instanceof LifecycleOwner) {
                gq0.A04.get();
                if (C18N.A1X(C1CO.A0A(gq0.A02), 2342158521069545308L)) {
                    String strA00 = AbstractC165597oP.A00(101);
                    C24750yX.A0K(obj, strA00);
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
                    anonymousClass209A01.A05 = new C1071551n(lifecycleOwner);
                    C24750yX.A0K(obj, strA00);
                    anonymousClass209A01.A02 = lifecycleOwner;
                }
            }
            lithoView4.A12(anonymousClass209A01.A00());
        } else {
            componentTree.A0M(c1gbA0X);
        }
        FyT fyT = gq0.A0R;
        Context context5 = gq0.A01;
        String str5 = gqt.A00.A0V;
        C35465Gsm c35465Gsm3 = gq0.A0P;
        C18P.A1J(context5, c35465Gsm3);
        DialogC37024HhJ dialogC37024HhJ = fyT.A00;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.hide();
            fyT.A00 = null;
        }
        if (str5 != null) {
            switch (str5.hashCode()) {
                case -203836621:
                    if (str5.equals("ERROR_FAILED_TO_LOAD_CONTACTS")) {
                        i3 = 2132022337;
                        break;
                    } else {
                        return;
                    }
                case -99437291:
                    if (str5.equals("ERROR_VIDEO_TOO_LARGE")) {
                        i3 = 2132022362;
                        break;
                    } else {
                        return;
                    }
                case 77770336:
                    if (str5.equals("ERROR_GENERIC")) {
                        i3 = 2132022342;
                        break;
                    } else {
                        return;
                    }
                case 107187633:
                    if (str5.equals("ERROR_FORMAT_NOT_SUPPORTED")) {
                        i3 = 2132022339;
                        break;
                    } else {
                        return;
                    }
                case 1233746052:
                    if (str5.equals("ERROR_FILE_TOO_LARGE")) {
                        i3 = 2132022338;
                        break;
                    } else {
                        return;
                    }
                default:
                    return;
            }
            try {
                C37893Hzj c37893Hzj = new C37893Hzj(context5);
                c37893Hzj.A03(2132022361);
                c37893Hzj.A02(i3);
                c37893Hzj.A05(GUS.A00(c35465Gsm3, 83), android.R.string.ok);
                DialogC37024HhJ dialogC37024HhJA00 = c37893Hzj.A00();
                try {
                    dialogC37024HhJA00.show();
                } catch (Throwable unused) {
                }
                fyT.A00 = dialogC37024HhJA00;
            } catch (WindowManager.BadTokenException unused2) {
            }
        }
    }
}
