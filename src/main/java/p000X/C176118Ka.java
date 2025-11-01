package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.view.gen.MessengerCallingModel;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8Ka */
/* loaded from: classes5.dex */
public final class C176118Ka extends AbstractC191338zW {
    public int A00;
    public int A01;
    public BTN A02;
    public C53062Yh A03;
    public InterfaceC78183kB A04;
    public String A05;
    public String A06;
    public Function0 A07;
    public boolean A08;
    public int[] A09;
    public final Context A0A;
    public final FbUserSession A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C188478uY A0P;
    public final C0K4 A0Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176118Ka(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A0B = fbUserSession;
        this.A0A = context;
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A0M = C273518x.A00(66506);
        this.A0N = AbstractC29061Hl.A00(context, fbUserSession, 65584);
        this.A0L = C273318u.A01(context, 67007);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A0E = C273318u.A01(context, 66848);
        this.A0K = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A0H = C273518x.A00(114922);
        this.A0O = C273518x.A00(16398);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 100573);
        this.A0Q = AnonymousClass016.A01(new C186548qD(this, 44));
        this.A08 = true;
        this.A0J = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0P = new C188478uY(this, 18);
    }

    @NeverInline
    public static final CallParticipant A00(C176118Ka c176118Ka, AbstractC186988qx abstractC186988qx) {
        String str;
        BTN btn = c176118Ka.A02;
        if (btn == null || (str = ((UserKey) btn.A00).f3830id) == null) {
            return null;
        }
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s);
        if (callModel != null) {
            return btn.A01 ? callModel.selfParticipant : C8R2.A03(callModel, str);
        }
        return null;
    }

    @NeverInline
    public static void A01(C176118Ka c176118Ka) {
        A03(c176118Ka, ((C40561pr) c176118Ka.A0J.A00.get()).A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0183 A[PHI: r5
      0x0183: PHI (r5v2 X.5TN) = (r5v1 X.5TN), (r5v3 X.5TN), (r5v4 X.5TN) binds: [B:149:0x016b, B:150:0x016d, B:147:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C176118Ka c176118Ka, CallParticipant callParticipant) {
        String str;
        C5TN c5tn;
        MessengerCallingModel messengerCallingModel;
        String strA06;
        UserKey userKey;
        String str2;
        Set set;
        UserKey userKey2;
        String string;
        UserKey userKey3;
        String str3;
        C185368ng c185368ng;
        C80113nm c80113nm = ((AbstractC191338zW) c176118Ka).A00;
        AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00((C80023nd) c80113nm.AqB().invoke());
        Map map = (!(abstractC191478zrA00 instanceof C185368ng) || (c185368ng = (C185368ng) abstractC191478zrA00) == null) ? null : c185368ng.A01;
        BTN btn = c176118Ka.A02;
        if (btn == null || (userKey3 = (UserKey) btn.A00) == null || (str3 = userKey3.f3830id) == null || map == null || (str = (String) map.get(str3)) == null) {
            str = callParticipant == null ? null : callParticipant.userProfile.firstName;
        }
        if (((C40601pw) c176118Ka.A0G.A00.get()).A05()) {
            c5tn = null;
            c176118Ka.A03 = c5tn;
            c176118Ka.A05 = null;
        } else {
            BTN btn2 = c176118Ka.A02;
            if (btn2 == null || !btn2.A01) {
                if (str != null) {
                    if (((Ff3) c176118Ka.A0C.A00.get()).A00()) {
                        C189528wK c189528wK = (C189528wK) ((C80023nd) c80113nm.AqB().invoke()).A00(C189528wK.class);
                        if (c189528wK != null && (set = c189528wK.A02) != null) {
                            BTN btn3 = c176118Ka.A02;
                            if (AbstractC12100Xa.A15(set, (btn3 == null || (userKey2 = (UserKey) btn3.A00) == null) ? null : userKey2.f3830id)) {
                                strA06 = C18O.A0f(c176118Ka.A0A, str, 2132032472);
                            }
                        }
                        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176118Ka.A0J.A00.get()).A01();
                        InterfaceC881448s interfaceC881448s = MessengerCallingModel.CONVERTER;
                        C24750yX.A0D(interfaceC881448s);
                        messengerCallingModel = (MessengerCallingModel) abstractC186988qxA01.A05(interfaceC881448s);
                        if (messengerCallingModel == null && messengerCallingModel.isInVideoCall) {
                            C185848of c185848of = (C185848of) c176118Ka.A0L.A00.get();
                            BTN btn4 = c176118Ka.A02;
                            strA06 = c185848of.A06(str, (btn4 == null || (userKey = (UserKey) btn4.A00) == null || (str2 = userKey.f3830id) == null) ? false : C8JG.A02((C80023nd) c80113nm.AqB().invoke(), str2), false);
                        } else {
                            c176118Ka.A0N.A00.get();
                            ImmutableList immutableListM411of = ImmutableList.m411of((Object) str);
                            C24750yX.A0C(immutableListM411of);
                            c5tn = new C5TN(null, immutableListM411of, null, -1L);
                        }
                    } else {
                        Map map2 = AbstractC165637oT.A0a(c176118Ka.A0F).A0E;
                        BTN btn5 = c176118Ka.A02;
                        if (!C18O.A1Y(map2.get(btn5 != null ? btn5.A00 : null), true)) {
                            AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c176118Ka.A0J.A00.get()).A01();
                            InterfaceC881448s interfaceC881448s2 = MessengerCallingModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s2);
                            messengerCallingModel = (MessengerCallingModel) abstractC186988qxA012.A05(interfaceC881448s2);
                            if (messengerCallingModel == null) {
                            }
                            c176118Ka.A0N.A00.get();
                            ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) str);
                            C24750yX.A0C(immutableListM411of2);
                            c5tn = new C5TN(null, immutableListM411of2, null, -1L);
                        }
                    }
                }
                c176118Ka.A03 = c5tn;
                c176118Ka.A05 = null;
            } else if (!C8JG.A00((C80023nd) c80113nm.AqB().invoke()).A00()) {
                Context context = c176118Ka.A0A;
                strA06 = context.getResources().getString(2132035376);
                string = context.getResources().getString(2132035375);
                c5tn = null;
                if (strA06 == null) {
                    c176118Ka.A03 = null;
                    c176118Ka.A05 = strA06;
                    c176118Ka.A06 = string;
                } else {
                    c176118Ka.A03 = c5tn;
                    c176118Ka.A05 = null;
                }
            } else if (AbstractC165627oS.A0k(c176118Ka.A0F).Bb7()) {
                c176118Ka.A03 = null;
                c176118Ka.A05 = null;
                c176118Ka.A06 = null;
            } else {
                strA06 = c176118Ka.A0A.getResources().getString(2132035379);
            }
            string = null;
            c5tn = null;
            if (strA06 == null) {
            }
        }
        A03(c176118Ka, ((C40561pr) c176118Ka.A0J.A00.get()).A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C176118Ka c176118Ka, AbstractC186988qx abstractC186988qx) {
        boolean z;
        Context context;
        Resources resources;
        int i;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        if (Optional.fromNullable(((C8r3) c176118Ka).A00).orNull() != null) {
            InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s);
            C189708we c189708we = (C189708we) AbstractC272018e.A05(66859);
            if (callModel == null || !C8R2.A0B(callModel) || (arrayList = callModel.remoteParticipants) == null || arrayList.size() != 1) {
                z = false;
            } else {
                z = true;
                if (!C18N.A1X(AbstractC93744aC.A0L(c189708we.A00), 36314910565278805L)) {
                }
            }
            if (((C40601pw) c176118Ka.A0G.A00.get()).A05()) {
                BTN btn = c176118Ka.A02;
                if (btn == null) {
                    context = c176118Ka.A0A;
                    resources = context.getResources();
                } else {
                    C0M4 c0m4 = c176118Ka.A0F.A00;
                    int i2 = ((C8HQ) ((InterfaceC22287Aj7) c0m4.get())).A07;
                    InterfaceC22287Aj7 interfaceC22287Aj7 = (InterfaceC22287Aj7) c0m4.get();
                    String str = ((UserKey) btn.A00).f3830id;
                    C24750yX.A0C(str);
                    boolean zContains = ((C8HQ) interfaceC22287Aj7).A0F.contains(str);
                    if (i2 == 2 || (i2 == 3 && zContains)) {
                        z = true;
                    }
                    context = c176118Ka.A0A;
                    resources = context.getResources();
                    i = C01882._name_removed__res_0x7f190002;
                    if (!z) {
                    }
                }
                i = C01882._name_removed__res_0x7f190020;
            } else {
                int i3 = c176118Ka.A01;
                if (i3 == 4 || i3 == 5) {
                    context = c176118Ka.A0A;
                    resources = context.getResources();
                    i = C01882._name_removed__res_0x7f190039;
                } else {
                    C0M4 c0m42 = c176118Ka.A0F.A00;
                    int i4 = ((C8HQ) ((InterfaceC22287Aj7) c0m42.get())).A04;
                    int i5 = ((C8HQ) ((InterfaceC22287Aj7) c0m42.get())).A05;
                    z = c176118Ka.A00 <= ((Number) c176118Ka.A0Q.getValue()).intValue() || (i4 != 1 ? !(i4 != 2 || i5 <= 1) : i5 > 2);
                    context = c176118Ka.A0A;
                    resources = context.getResources();
                    i = C01882._name_removed__res_0x7f19000f;
                    if (z) {
                        i = C01882._name_removed__res_0x7f190027;
                    }
                }
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(i);
            C53062Yh c53062Yh = c176118Ka.A03;
            String str2 = c176118Ka.A05;
            String str3 = c176118Ka.A06;
            boolean z4 = c176118Ka.A08;
            InterfaceC78183kB interfaceC78183kB = c176118Ka.A04;
            int[] iArr = c176118Ka.A09;
            C0M4 c0m43 = c176118Ka.A0E.A00;
            if (!((C8G1) c0m43.get()).A00() || c176118Ka.A01 == 3) {
                z2 = false;
            } else {
                z2 = true;
                if (c176118Ka.A09 == null) {
                }
            }
            if (c176118Ka.A01 != 3) {
                z3 = ((C8G1) c0m43.get()).A00() ? false : true;
            }
            int i6 = c176118Ka.A01;
            boolean z5 = i6 != 3;
            boolean z6 = true;
            if (i6 != 4) {
                if (i6 != 5) {
                    InterfaceC881448s interfaceC881448s2 = State.CONVERTER;
                    C24750yX.A0D(interfaceC881448s2);
                    State state = (State) abstractC186988qx.A05(interfaceC881448s2);
                    if (state != null) {
                        boolean z7 = state.callState == 4;
                        boolean z8 = C8CO.A01((C80023nd) ((AbstractC191338zW) c176118Ka).A00.AqB().invoke()).A00;
                        BTN btn2 = c176118Ka.A02;
                        if ((btn2 != null && btn2.A01 && ((C40531pn) ((C49W) c176118Ka.A0K.A00.get())).A0O) || c176118Ka.A01 == 3 || ((z8 && !(((C8HR) c176118Ka.A0I.A00.get()).A00 instanceof C8HS)) || z7)) {
                        }
                    }
                } else if (c176118Ka.A00 != 0) {
                    if (c176118Ka.A00 <= AbstractC165627oS.A05(context)) {
                        z6 = false;
                    }
                }
            }
            c176118Ka.A0a(new C190298xj(c53062Yh, interfaceC78183kB, str2, str3, iArr, dimensionPixelSize, z5, c176118Ka.A00 <= ((Number) c176118Ka.A0Q.getValue()).intValue(), z, z4, z2, z3, z6));
        }
    }

    public final void A0d(BTN btn) {
        if (C24750yX.areEqual(this.A02, btn)) {
            return;
        }
        this.A02 = btn;
        C1E6.A0E(new AnonymousClass949(btn, this, 7), ((C8BU) this.A0M.A00.get()).A02(this.A0B, (UserKey) btn.A00), (Executor) this.A0O.A00.get());
        this.A0P.CFc(((C40561pr) this.A0J.A00.get()).A01());
    }
}
