package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.widgets.CallStatusView;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.ended.gen.ErrorMessageFallback;
import com.facebook.rsys.ended.gen.UnsupportedCapabilityFallbacks;
import com.facebook.rsys.screenshare.gen.PeerScreenShareStates;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.google.common.base.Optional;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Kc */
/* loaded from: classes5.dex */
public final class C176138Kc extends AbstractC191338zW {
    public String A00;
    public String A01;
    public Function0 A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final InterfaceC22214Ahr A0L;
    public final AbstractC201719hh A0M;
    public final AbstractC89654Ge A0N;
    public final AbstractC201249gl A0O;
    public final AbstractC190198xY A0P;
    public final C4JB A0Q;
    public final AbstractC200829fv A0R;
    public final InterfaceC21970AdT A0S;
    public final C190268xf A0T;
    public final InterfaceC90164Io A0U;
    public final AbstractC191298zS A0V;
    public final C4H8 A0W;
    public final C0K4 A0X;
    public final Function1 A0Y;
    public final C273418w A0Z;
    public final InterfaceC22109Afr A0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.8xf] */
    public C176138Kc(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A0H = C273318u.A01(context, 67007);
        this.A0E = C273318u.A01(context, 67006);
        this.A0J = C273318u.A01(context, 66391);
        this.A0B = C273318u.A01(context, 66848);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0X = AnonymousClass016.A01(new C186548qD(this, 35));
        this.A0U = C1CO.A08();
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 67469);
        this.A0K = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 68146);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 66443);
        this.A0Z = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0Y = new C186618qK(this, 25);
        this.A0T = new C4BO() { // from class: X.8xf
            public boolean A00;

            @Override // p000X.C4BO
            public String BKa() {
                return "CallStatusPresenter";
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
            @Override // p000X.C4BO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CFc(AbstractC186988qx abstractC186988qx) {
                boolean z;
                int i;
                C24750yX.A0G(abstractC186988qx, 0);
                C176138Kc c176138Kc = this.A01;
                C176138Kc.A05(c176138Kc);
                C176138Kc.A06(c176138Kc);
                boolean zA0G = C8R2.A0G(C8QN.A01(abstractC186988qx));
                if (zA0G != this.A00) {
                    this.A00 = zA0G;
                    AbstractC186988qx abstractC186988qxA0k = AbstractC165637oT.A0k(c176138Kc.A07);
                    CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qxA0k);
                    if (callModelA01 != null && callModelA01.inCallState == 7 && C8r3.A0S(c176138Kc)) {
                        List listA0A = C8R2.A0A(callModelA01, false);
                        if (listA0A.size() == 1) {
                            String str2 = ((CallParticipant) listA0A.get(0)).userProfile.name;
                            if (str2 == null) {
                                str2 = "";
                            }
                            CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC186988qx.A04(CryptoE2eeModel.CONVERTER, abstractC186988qxA0k);
                            if (cryptoE2eeModel != null) {
                                z = cryptoE2eeModel.mode == 2;
                            }
                            boolean zA0K = C8R2.A0K(callModelA01);
                            Resources resources = c176138Kc.A04.getResources();
                            if (zA0K) {
                                i = 2132035453;
                                if (z) {
                                    i = 2132035454;
                                }
                            } else {
                                i = 2132035451;
                                if (z) {
                                    i = 2132035452;
                                }
                            }
                            String strA0l = AbstractC93744aC.A0l(resources, str2, i);
                            C24750yX.A0C(strA0l);
                            TextView textView = ((CallStatusView) ((InterfaceC22311AjY) C8r3.A0N(c176138Kc))).A04;
                            if (textView == null) {
                                throw AnonymousClass001.A0O();
                            }
                            AbstractC49542Gf.A07(textView, strA0l);
                        }
                    }
                }
            }
        };
        this.A0V = new C191408zd(this, 14);
        this.A0W = new C187788sY(this, 9);
        this.A0P = new C1916391e(this, 6);
        this.A0S = new C91M(this, 2);
        this.A0N = new C191448zo(this, 6);
        this.A0O = new C1916491f(this, 4);
        this.A0Q = new C188508ub(this, 11);
        this.A0L = new C1916791i(this, 18);
        this.A0R = new C1916291d(this, 3);
        this.A0M = new AnonymousClass921(this, 4);
        this.A0a = new InterfaceC22109Afr() { // from class: X.91v
            @Override // p000X.InterfaceC22109Afr
            public void AP2() {
            }

            @Override // p000X.InterfaceC22109Afr
            public void BSC() {
                C176138Kc.A06(this.A00);
            }
        };
        this.A03 = true;
    }

    public static final C208249ue A00(C176138Kc c176138Kc) {
        if (!Optional.fromNullable(((C8r3) c176138Kc).A01).isPresent()) {
            C208249ue c208249ue = new C208249ue();
            c208249ue.A04 = ((C40531pn) A01(c176138Kc)).A05;
            c176138Kc.A0B.A00.get();
            c208249ue.A0J = true;
            return c208249ue;
        }
        C189768wk c189768wk = (C189768wk) Optional.fromNullable(((C8r3) c176138Kc).A01).get();
        C208249ue c208249ue2 = new C208249ue();
        if (c189768wk == null) {
            C2N6.A06(c189768wk);
            throw C0RU.createAndThrow();
        }
        c208249ue2.A02 = c189768wk.A02;
        c208249ue2.A0A = c189768wk.A0A;
        c208249ue2.A0B = c189768wk.A0B;
        c208249ue2.A0C = c189768wk.A0C;
        c208249ue2.A0D = c189768wk.A0D;
        c208249ue2.A00 = c189768wk.A00;
        c208249ue2.A0E = c189768wk.A0E;
        c208249ue2.A0F = c189768wk.A0F;
        c208249ue2.A0G = c189768wk.A0G;
        c208249ue2.A0H = c189768wk.A0H;
        c208249ue2.A0I = c189768wk.A0I;
        c208249ue2.A08 = c189768wk.A08;
        c208249ue2.A01 = c189768wk.A01;
        c208249ue2.A09 = c189768wk.A09;
        c208249ue2.A04 = c189768wk.A04;
        c208249ue2.A07 = c189768wk.A07;
        c208249ue2.A05 = c189768wk.A05;
        c208249ue2.A06 = c189768wk.A06;
        c208249ue2.A0J = c189768wk.A0J;
        c208249ue2.A03 = c189768wk.A03;
        return c208249ue2;
    }

    public static final C49W A01(C176138Kc c176138Kc) {
        return (C49W) c176138Kc.A0Z.A00.get();
    }

    private final String A02() {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A07.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (callModel == null) {
            return null;
        }
        this.A0E.A00.get();
        Resources resources = this.A04.getResources();
        C24750yX.A0C(resources);
        return C190228xb.A01(resources, callModel.remoteParticipants);
    }

    public static final void A03(C176138Kc c176138Kc) {
        C0M4 c0m4 = c176138Kc.A0I.A00;
        InterfaceC78183kB interfaceC78183kB = ((C8LI) c0m4.get()).A01;
        C53062Yh c53062Yh = ((C8LI) c0m4.get()).A00;
        c176138Kc.A0B.A00.get();
        String strA01 = c53062Yh != null ? ((C125465vQ) c176138Kc.A0J.A00.get()).A01(c53062Yh, 3) : null;
        C208249ue c208249ueA00 = A00(c176138Kc);
        c208249ueA00.A05 = c53062Yh;
        c208249ueA00.A06 = interfaceC78183kB;
        c208249ueA00.A07 = strA01;
        c176138Kc.A0a(new C189768wk(c208249ueA00));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A04(C176138Kc c176138Kc) {
        C0M4 c0m4 = c176138Kc.A0D.A00;
        int size = ((C8HQ) ((InterfaceC22287Aj7) c0m4.get())).A0A.size();
        C190388xs c190388xs = (C190388xs) c176138Kc.A0X.getValue();
        if (size != 1) {
            c190388xs.A02();
            return;
        }
        E e = ((C8HQ) ((InterfaceC22287Aj7) c0m4.get())).A0A.get(0);
        C24750yX.A0C(e);
        c190388xs.A03(c176138Kc.A0a, (String) e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:368:0x019e, code lost:
    
        if (A01(r14).BYq() != false) goto L332;
     */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0588  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C176138Kc c176138Kc) {
        String string;
        boolean zA05;
        boolean z;
        Context context;
        int i;
        Context context2;
        int i2;
        Context context3;
        int i3;
        Context context4;
        int i4;
        Object[] objArr;
        ErrorMessageFallback errorMessageFallback;
        int iA07;
        Context context5;
        int i5;
        String strA03;
        Object[] objArr2;
        C185848of c185848of;
        Context context6;
        int i6;
        Object[] objArr3;
        Object objValueOf;
        Context context7;
        int i7;
        CallModel callModelA00;
        C208249ue c208249ueA00 = A00(c176138Kc);
        String string2 = c176138Kc.A01;
        if (string2 == null) {
            C0M4 c0m4 = c176138Kc.A07.A00;
            AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
            InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
            if (callModel == null) {
                return;
            }
            AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m4.get()).A01();
            InterfaceC881448s interfaceC881448s2 = EndedModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s2);
            EndedModel endedModel = (EndedModel) abstractC186988qxA012.A05(interfaceC881448s2);
            int i8 = callModel.inCallState;
            z = true;
            if (i8 == 0) {
                if (C8r3.A0S(c176138Kc)) {
                    C185848of c185848of2 = (C185848of) C273418w.A0D(c176138Kc.A0H);
                    if (endedModel == null) {
                        string = c185848of2.A00.getResources().getString(2132035442);
                        C24750yX.A0C(string);
                    } else {
                        UnsupportedCapabilityFallbacks unsupportedCapabilityFallbacks = endedModel.fallbacks;
                        if (unsupportedCapabilityFallbacks == null || (errorMessageFallback = unsupportedCapabilityFallbacks.errorMessage) == null || (string = errorMessageFallback.message) == null || AbstractC18130li.A0Q(string)) {
                            int i9 = endedModel.reason;
                            if (Integer.valueOf(i9) != null) {
                                if (i9 == 21) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035445;
                                } else if (i9 == 0 || i9 == 3) {
                                    if (callModel.initialDirection == 0) {
                                        context = c185848of2.A00;
                                        i = 2132035460;
                                    } else {
                                        context = c185848of2.A00;
                                        i = 2132035475;
                                    }
                                    string = context.getString(i);
                                    C24750yX.A0F(string);
                                } else if (i9 == 8) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035444;
                                } else if (i9 == 11) {
                                    C40531pn c40531pn = (C40531pn) C185848of.A00(c185848of2);
                                    String str = c40531pn.A0D;
                                    if (((str == null || str.length() == 0) && (str = c40531pn.A0E) == null) || str.length() == 0) {
                                        context4 = c185848of2.A00;
                                        i4 = 2132032052;
                                        objArr = new Object[]{C185848of.A03(c185848of2)};
                                    } else {
                                        context4 = c185848of2.A00;
                                        i4 = 2132032051;
                                        C40531pn c40531pn2 = (C40531pn) C185848of.A00(c185848of2);
                                        String str2 = c40531pn2.A0D;
                                        if (str2 == null || str2.length() == 0) {
                                            str2 = c40531pn2.A0E;
                                        }
                                        objArr = new Object[]{str2, C185848of.A03(c185848of2)};
                                    }
                                    string = context4.getString(i4, objArr);
                                    C24750yX.A0F(string);
                                } else if (i9 == 4 || i9 == 13) {
                                    if (callModel.initialDirection == 0) {
                                        context = c185848of2.A00;
                                        i = 2132035477;
                                    }
                                    string = context.getString(i);
                                    C24750yX.A0F(string);
                                } else if (i9 == 6 || i9 == 9 || i9 == 10 || i9 == 14 || i9 == 16 || i9 == 30 || i9 == 29 || i9 == 31) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035443;
                                } else if (i9 == 15) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035486;
                                } else if (i9 == 7) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035458;
                                } else if (i9 == 2) {
                                    Context context8 = c185848of2.A00;
                                    C40531pn c40531pn3 = (C40531pn) C185848of.A00(c185848of2);
                                    String str3 = c40531pn3.A0E;
                                    if (str3 == null || str3.length() == 0) {
                                        str3 = c40531pn3.A0D;
                                    }
                                    string = C18O.A0f(context8, str3, 2132035461);
                                    C24750yX.A0C(string);
                                } else if (i9 == 17) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035449;
                                } else if (i9 == 22) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035455;
                                } else if (i9 == 27) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035473;
                                } else if (i9 == 32 || i9 == 5) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035478;
                                } else if (i9 == 33) {
                                    context2 = c185848of2.A00;
                                    i2 = 2132035474;
                                } else {
                                    if (i9 != 36) {
                                        if (i9 == 12) {
                                            context3 = c185848of2.A00;
                                            i3 = 2132035441;
                                        }
                                        string = c185848of2.A00.getResources().getString(2132035442);
                                        C24750yX.A0C(string);
                                    } else {
                                        context3 = c185848of2.A00;
                                        i3 = 2132035479;
                                    }
                                    string = C18N.A0t(context3, i3);
                                }
                                string = context2.getString(i2);
                                C24750yX.A0C(string);
                            }
                        }
                    }
                }
                string2 = string;
                zA05 = false;
                z = false;
            } else if (i8 == 1) {
                string2 = callModel.initialDirection == 1 ? c176138Kc.A04.getResources().getString(2132035455) : c176138Kc.A02();
                if (endedModel == null && (iA07 = AbstractC165627oS.A0j(c176138Kc.A0K).A07()) != 1 && iA07 != 2 && iA07 != 3) {
                    string = c176138Kc.A04.getResources().getString(2132035459);
                    zA05 = false;
                    z = false;
                }
                string = null;
                zA05 = false;
                z = false;
            } else if (i8 == 2) {
                C0M4 c0m42 = c176138Kc.A0H.A00;
                C185848of c185848of3 = (C185848of) c0m42.get();
                AbstractC186988qx abstractC186988qxA013 = ((C40561pr) c185848of3.A02.A00.get()).A01();
                InterfaceC881448s interfaceC881448s3 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s3);
                CallModel callModel2 = (CallModel) abstractC186988qxA013.A05(interfaceC881448s3);
                boolean zA0L = C8R2.A0L(callModel2);
                C40531pn c40531pn4 = (C40531pn) C185848of.A00(c185848of3);
                if (zA0L) {
                    String str4 = c40531pn4.A0D;
                    if (str4 == null || str4.length() == 0 || !((C40531pn) C185848of.A00(c185848of3)).A0V) {
                        String str5 = ((C40531pn) C185848of.A00(c185848of3)).A0D;
                        if (str5 == null || str5.length() == 0 || ((C40531pn) C185848of.A00(c185848of3)).A0V) {
                            if (C185848of.A04(c185848of3) && ((C40531pn) C185848of.A00(c185848of3)).A0V) {
                                context7 = c185848of3.A00;
                                i7 = 2132035468;
                            } else {
                                boolean zA04 = C185848of.A04(c185848of3);
                                context7 = c185848of3.A00;
                                i7 = 2132035463;
                                if (zA04) {
                                    i7 = 2132035466;
                                }
                            }
                            string2 = context7.getString(i7);
                            C24750yX.A0C(string2);
                            zA05 = ((C40691qE) C272118f.A01(16691)).A05("free_messenger_rtc_interstitial");
                            c185848of = (C185848of) c0m42.get();
                            if (((C40531pn) C185848of.A00(c185848of)).A0Q) {
                                AbstractC186988qx abstractC186988qxA014 = ((C40561pr) c185848of.A02.A00.get()).A01();
                                InterfaceC881448s interfaceC881448s4 = CallModel.CONVERTER;
                                C24750yX.A0D(interfaceC881448s4);
                                CallModel callModel3 = (CallModel) abstractC186988qxA014.A05(interfaceC881448s4);
                                int size = C8R2.A06(callModel3).size();
                                if (size != 1) {
                                    context6 = c185848of.A00;
                                    boolean z2 = ((C40531pn) C185848of.A00(c185848of)).A0V;
                                    if (size != 2) {
                                        i6 = z2 ? 2132035493 : 2132035489;
                                        objArr3 = new Object[3];
                                        objArr3[0] = C185848of.A03(c185848of);
                                        objArr3[1] = ((C40531pn) C185848of.A00(c185848of)).A0E;
                                        objValueOf = Integer.valueOf(size - 1);
                                    } else {
                                        i6 = 2132035488;
                                        if (z2) {
                                            i6 = 2132035492;
                                        }
                                    }
                                } else {
                                    if (callModel3 != null) {
                                        UserProfile userProfile = callModel3.selfParticipant.userProfile;
                                        if (userProfile.actorId != null && userProfile.name != null) {
                                            string = c185848of.A00.getString(((C40531pn) C185848of.A00(c185848of)).A0V ? 2132032245 : 2132032244, C185848of.A03(c185848of), ((C40531pn) C185848of.A00(c185848of)).A0E, callModel3.selfParticipant.userProfile.name);
                                            C24750yX.A0F(string);
                                            z = false;
                                        }
                                    }
                                    context6 = c185848of.A00;
                                    i6 = 2132035487;
                                    if (((C40531pn) C185848of.A00(c185848of)).A0V) {
                                        i6 = 2132035491;
                                    }
                                }
                                objArr3 = new Object[]{C185848of.A03(c185848of), ((C40531pn) C185848of.A00(c185848of)).A0E};
                                string = context6.getString(i6, objArr3);
                                C24750yX.A0C(string);
                                z = false;
                            } else {
                                String str6 = ((C40531pn) C185848of.A00(c185848of)).A0E;
                                C0M4 c0m43 = c185848of.A03.A00;
                                VideoChatLink videoChatLinkA0n = AbstractC165627oS.A0n(c0m43);
                                if (videoChatLinkA0n == null || videoChatLinkA0n.A0M == null) {
                                    objValueOf = c185848of.A00.getString(2132032205);
                                } else {
                                    VideoChatLink videoChatLinkA0n2 = AbstractC165627oS.A0n(c0m43);
                                    objValueOf = videoChatLinkA0n2 != null ? videoChatLinkA0n2.A0M : null;
                                }
                                context6 = c185848of.A00;
                                i6 = ((C40531pn) C185848of.A00(c185848of)).A0V ? 2132035494 : 2132035490;
                                objArr3 = new Object[3];
                                objArr3[0] = C185848of.A03(c185848of);
                                objArr3[1] = str6;
                            }
                            objArr3[2] = objValueOf;
                            string = context6.getString(i6, objArr3);
                            C24750yX.A0C(string);
                            z = false;
                        } else {
                            context5 = c185848of3.A00;
                            i5 = 2132035465;
                            if (C185848of.A04(c185848of3)) {
                                i5 = 2132035467;
                            }
                        }
                    } else {
                        context5 = c185848of3.A00;
                        i5 = 2132035469;
                    }
                    objArr2 = new Object[1];
                    strA03 = ((C40531pn) C185848of.A00(c185848of3)).A0D;
                } else {
                    if (c40531pn4.A0V) {
                        context5 = c185848of3.A00;
                        i5 = 2132032174;
                        if (C185848of.A04(c185848of3)) {
                            i5 = 2132032175;
                        }
                    } else if (callModel2 != null) {
                        UserProfile userProfile2 = callModel2.selfParticipant.userProfile;
                        if (userProfile2.actorId != null) {
                            strA03 = userProfile2.name;
                            context5 = c185848of3.A00;
                            i5 = 2132032243;
                            if (strA03 != null) {
                                i5 = 2132032242;
                                objArr2 = new Object[1];
                            }
                        } else {
                            context5 = c185848of3.A00;
                            i5 = 2132035470;
                            if (C185848of.A04(c185848of3)) {
                                i5 = 2132035471;
                            }
                        }
                    }
                    objArr2 = new Object[1];
                    strA03 = C185848of.A03(c185848of3);
                }
                objArr2[0] = strA03;
                string2 = context5.getString(i5, objArr2);
                C24750yX.A0C(string2);
                zA05 = ((C40691qE) C272118f.A01(16691)).A05("free_messenger_rtc_interstitial");
                c185848of = (C185848of) c0m42.get();
                if (((C40531pn) C185848of.A00(c185848of)).A0Q) {
                }
                objArr3[2] = objValueOf;
                string = context6.getString(i6, objArr3);
                C24750yX.A0C(string);
                z = false;
            } else if (i8 != 4) {
                if (i8 != 5) {
                    if (i8 == 7) {
                        if (C8R2.A00(callModel) == 2 && A01(c176138Kc).BYq() && ((C40531pn) A01(c176138Kc)).A0W && !C8R2.A0C(callModel)) {
                            C40531pn c40531pn5 = (C40531pn) A01(c176138Kc);
                            String str7 = c40531pn5.A0D;
                            if (str7 == null || str7.length() == 0) {
                                str7 = c40531pn5.A0E;
                            }
                            if ((str7 == null || str7.length() == 0) && !((C4FH) C273418w.A0D(c176138Kc.A09)).B9T().isEmpty() && (callModelA00 = AbstractC186988qx.A00(c0m4)) != null) {
                                str7 = ((CallParticipant) callModelA00.remoteParticipants.get(0)).userProfile.firstName;
                            }
                            string2 = ((C185848of) C273418w.A0D(c176138Kc.A0H)).A06(str7, C8JG.A02(C8r3.A0M(c176138Kc), String.valueOf(((C40531pn) A01(c176138Kc)).A03)), false);
                        } else {
                            string2 = c176138Kc.A02();
                            if ((string2 == null || string2.length() == 0) && ((!C8R2.A0K(callModel) && (!((C40531pn) A01(c176138Kc)).A0Q || !A01(c176138Kc).BYq())) || (((C8HR) C273418w.A0D(c176138Kc.A0G)).A00 instanceof C8HS))) {
                                string = c176138Kc.A04.getResources().getString(2132035450);
                                zA05 = false;
                            }
                        }
                        string = null;
                        zA05 = false;
                        z = false;
                    }
                }
                Context context9 = c176138Kc.A04;
                string2 = context9.getResources().getString(2132035455);
                string = context9.getResources().getString(2132035455);
                zA05 = false;
                z = false;
            } else {
                string2 = c176138Kc.A02();
                if (string2 == null) {
                    if (!C8R2.A0K(callModel)) {
                        if (((C40531pn) A01(c176138Kc)).A0Q) {
                        }
                        Context context92 = c176138Kc.A04;
                        string2 = context92.getResources().getString(2132035455);
                        string = context92.getResources().getString(2132035455);
                        zA05 = false;
                        z = false;
                    }
                    string = null;
                    zA05 = false;
                    z = false;
                } else {
                    if (string2.length() == 0) {
                    }
                    string = null;
                    zA05 = false;
                    z = false;
                }
            }
            string = null;
            string2 = string;
            zA05 = false;
            z = false;
        } else {
            string = null;
            zA05 = false;
            z = false;
        }
        if (string != null && string.length() != 0 && Optional.fromNullable(((C8r3) c176138Kc).A00).isPresent() && !string.equals(c176138Kc.A00)) {
            c176138Kc.A00 = string;
            TextView textView = ((CallStatusView) ((InterfaceC22311AjY) Optional.fromNullable(((C8r3) c176138Kc).A00).get())).A04;
            if (textView == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC49542Gf.A07(textView, string);
        }
        c208249ueA00.A08 = string2;
        c208249ueA00.A01 = 0;
        c208249ueA00.A09 = null;
        c208249ueA00.A02 = ((C40531pn) A01(c176138Kc)).A02;
        c208249ueA00.A0F = z;
        c208249ueA00.A0H = false;
        c208249ueA00.A03 = null;
        c208249ueA00.A0I = zA05;
        c208249ueA00.A0E = false;
        c208249ueA00.A0C = A01(c176138Kc).BYq();
        c208249ueA00.A0B = c176138Kc.A07();
        c176138Kc.A0a(new C189768wk(c208249ueA00));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C176138Kc c176138Kc) {
        ScreenShareModel screenShareModel;
        PeerScreenShareStates peerScreenShareStates;
        HashSet hashSet;
        C0M4 c0m4 = c176138Kc.A07.A00;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s2 = EndedModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        EndedModel endedModel = (EndedModel) abstractC186988qxA012.A05(interfaceC881448s2);
        C0M4 c0m42 = c176138Kc.A06.A00;
        boolean z = true;
        if (!((InterfaceC22289Aj9) c0m42.get()).A9Q()) {
            C0M4 c0m43 = c176138Kc.A0D.A00;
            if ((!(((C8HQ) ((InterfaceC22287Aj7) c0m43.get())).A07 >= 2) || !AbstractC165627oS.A0j(c176138Kc.A0K).A0I() || endedModel == null || endedModel.reason != 15) && ((!(((C8HR) c176138Kc.A0G.A00.get()).A00 instanceof C8HS) || (AbstractC165617oR.A0O(c176138Kc.A0C).A02 && AbstractC165627oS.A0e(c0m42).A02 == 1)) && !A01(c176138Kc).BZS() && callModel != null && callModel.inCallState != 2)) {
                if (((C8HQ) ((InterfaceC22287Aj7) c0m43.get())).A07 < 2 && (!((C40531pn) A01(c176138Kc)).A0W || !C8R2.A0C(callModel))) {
                    C80023nd c80023nd = (C80023nd) ((AbstractC191338zW) c176138Kc).A00.AqB().invoke();
                    C24750yX.A0G(c80023nd, 0);
                    try {
                        screenShareModel = (ScreenShareModel) c80023nd.A00(ScreenShareModel.class);
                    } catch (UnsatisfiedLinkError unused) {
                        screenShareModel = null;
                    }
                    if (!C8JG.A00(c80023nd).A00() && ((screenShareModel == null || (peerScreenShareStates = screenShareModel.peerStates) == null || (hashSet = peerScreenShareStates.screenSharingPeers) == null || !(!hashSet.isEmpty())) && ((C8HQ) ((InterfaceC22287Aj7) c0m43.get())).A02 != 4)) {
                        z = false;
                    }
                }
            }
        }
        if (c176138Kc.A03 != z) {
            ((AbstractC191338zW) c176138Kc).A00.A00.invoke(new C186238pf(!z, 0));
        }
        c176138Kc.A03 = z;
        C208249ue c208249ueA00 = A00(c176138Kc);
        c208249ueA00.A0A = z;
        c208249ueA00.A0D = ((C40601pw) c176138Kc.A0F.A00.get()).A05();
        c208249ueA00.A0B = c176138Kc.A07();
        c176138Kc.A0a(new C189768wk(c208249ueA00));
    }

    private final boolean A07() {
        return (((C8HR) this.A0G.A00.get()).A00 instanceof C8HS) && ((C8GR) AbstractC165627oS.A0d(this.A06)).A02 == 2;
    }
}
