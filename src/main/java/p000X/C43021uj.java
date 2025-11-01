package p000X;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.voice.repository.C0124xbb2f25f1;
import com.facebook.messaging.aibot.voice.repository.C0125x1c4c205e;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1uj */
/* loaded from: classes2.dex */
public final class C43021uj implements C4H3 {
    public C4CT A00;
    public Function0 A01;
    public Function0 A02;
    public InterfaceC880948m A03;
    public boolean A04;
    public boolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C43201v5 A0A;
    public final C1v0 A0B;
    public final C4D0 A0C;
    public final InterfaceC17500kW A0D;
    public final InterfaceC17500kW A0E;
    public final C0WC A0F;
    public final C0WC A0G;
    public final C0WC A0H;
    public final C0WC A0I;
    public final C0WC A0J;
    public final C0WC A0K;
    public final C0WC A0L;
    public final C0WC A0M;
    public final C0WC A0N;
    public final C0WF A0O;
    public final C0WF A0P;
    public final C0WF A0Q;
    public final C0WF A0R;
    public final C0WF A0S;
    public final C0WF A0T;
    public final C0WF A0U;
    public final C0WF A0V;
    public final C0WF A0W;
    public final C0WF A0X;
    public final C0WF A0Y;
    public final C0WF A0Z;
    public final C0WF A0a;
    public final C0WF A0b;
    public final C273418w A0c;
    public final InterfaceC17500kW A0d;
    public final InterfaceC17500kW A0e;
    public final InterfaceC17500kW A0f;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C43021uj(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00));
        this.A06 = contextA00;
        this.A0C = c43081upA01;
        C0VW c0vw = new C0VW(false);
        this.A0N = c0vw;
        this.A0M = new C0VW(false);
        C0VW c0vw2 = new C0VW("");
        this.A0H = c0vw2;
        C0VW c0vw3 = new C0VW(false);
        this.A0J = c0vw3;
        C0VW c0vw4 = new C0VW(false);
        this.A0K = c0vw4;
        C0VW c0vw5 = new C0VW(false);
        this.A0I = c0vw5;
        this.A0b = c0vw;
        this.A0S = c0vw2;
        this.A0U = c0vw3;
        this.A0V = c0vw4;
        this.A0T = c0vw5;
        C0VW c0vw6 = new C0VW(false);
        this.A0L = c0vw6;
        this.A0a = c0vw6;
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0G = c0vwA00;
        C07290Ad c07290Ad = new C07290Ad(null, c0vwA00);
        this.A0R = c07290Ad;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A0F = c0vwA002;
        this.A0Q = new C07290Ad(null, c0vwA002);
        C07310Af c07310AfA02 = AbstractC07300Ae.A02(new C22372AkY(31, null), c0vwA00);
        C0KO c0ko = C07320Ag.A00;
        this.A0P = AbstractC07350Aj.A02(null, c43081upA01, c07310AfA02, c0ko);
        this.A0O = AbstractC07350Aj.A02(null, c43081upA01, AbstractC07300Ae.A02(new C22372AkY(32, null), c0vwA00), c0ko);
        this.A0Y = AbstractC07350Aj.A02(null, c43081upA01, AbstractC07300Ae.A02(new C22372AkY(33, null), c0vwA00), c0ko);
        this.A0X = AbstractC07350Aj.A02(null, c43081upA01, AbstractC07300Ae.A02(new C22372AkY(34, null), c0vwA00), c0ko);
        this.A0E = AbstractC07350Aj.A02(null, c43081upA01, AbstractC07300Ae.A02(new C22372AkY(35, null), c0vwA00), c0ko);
        this.A0Z = AbstractC07350Aj.A02(null, c43081upA01, new C07400Ar(new C22471AmB(AbstractC07350Aj.A01(c43081upA01, AbstractC07300Ae.A02(new C22372AkY(36, null), c07290Ad), c0ko, 1), (InterfaceC09350Kg) null, this, 33)), new C07410As(0L));
        this.A0W = AbstractC07350Aj.A02(null, c43081upA01, AbstractC07300Ae.A02(new C22372AkY(37, null), c07290Ad), c0ko);
        this.A07 = fbUserSession;
        this.A0c = C273518x.A00(67782);
        this.A09 = C273518x.A00(67779);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0B = new C1v0(contextA002);
        ((C29561Jx) C272118f.A01(67657)).A00(this);
        A00(this);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964352746526L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341950938816502L)) {
            AbstractC42681u7.A02(null, null, new C22689App(this, null, 32), this.A0C, 3);
        }
        A00(this);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964352812063L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341950939013111L)) {
            AbstractC42681u7.A02(null, null, new C22436Ala(this, null, 34), this.A0C, 3);
        }
        A00(this);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964353795116L)) {
            A00(this);
            if (!C40501pk.A02(fbUserSession)) {
                A00(this);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342599479731138L)) {
                    AbstractC42681u7.A02(null, null, new C61712r0(this, null, 1), this.A0C, 3);
                }
            }
        }
        A00(this);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342599479862212L)) {
            FbUserSession fbUserSession2 = this.A07;
            InterfaceC30159EAt interfaceC30159EAtA00 = AbstractC26240CZz.A00(fbUserSession2);
            C4D0 c4d0 = this.A0C;
            AbstractC42681u7.A02(null, null, new C22434AlY(interfaceC30159EAtA00, this, null, 36), c4d0, 3);
            AbstractC42681u7.A02(null, null, new C22434AlY(interfaceC30159EAtA00, this, null, 37), c4d0, 3);
            A00(this);
            C24750yX.A0G(fbUserSession2, 0);
            if (C18N.A1X(C1CO.A03(), 72342599480976329L)) {
                AbstractC42681u7.A02(null, null, new C22938AuA(interfaceC30159EAtA00, this, null, 23), c4d0, 3);
            }
            AbstractC42681u7.A02(null, null, new C22434AlY(interfaceC30159EAtA00, this, null, 38), c4d0, 3);
        }
        this.A08 = C273518x.A00(67762);
        this.A0A = new DefaultLifecycleObserver() { // from class: X.1v5
            public C43201v5() {
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0029 A[PHI: r7
              0x0029: PHI (r7v3 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:37:0x0027, B:35:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x005e A[PHI: r7
              0x005e: PHI (r7v1 boolean) = (r7v0 boolean), (r7v3 boolean), (r7v3 boolean), (r7v3 boolean) binds: [B:37:0x0027, B:39:0x002b, B:41:0x0035, B:43:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onPause(LifecycleOwner lifecycleOwner) throws NumberFormatException {
                boolean z;
                boolean z2;
                C43021uj c43021uj = this.A00;
                c43021uj.A05 = true;
                C23894BPw c23894BPw = (C23894BPw) c43021uj.A0O.getValue();
                if ((c23894BPw != null ? c23894BPw.A00 : null) != null) {
                    z = true;
                    if (!((C34781ei) C273418w.A0D(c43021uj.A08)).A1T(c23894BPw.A00)) {
                        z = false;
                        if (c23894BPw != null) {
                            String str = c23894BPw.A00;
                            if (str != null) {
                                long j = Long.parseLong(str);
                                z2 = Long.valueOf(j) != null && 1916727749130433L == j;
                            }
                        }
                    }
                }
                if (c43021uj.A05 && (c43021uj.A0A(z) || z2)) {
                    AbstractC42681u7.A02(null, null, new C22550AnU(c43021uj, "end_call_app_backgrounded_sub_reason", null, 19), c43021uj.A0C, 3);
                }
                C43021uj.A01(c43021uj);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner lifecycleOwner) {
                C43021uj c43021uj = this.A00;
                c43021uj.A05 = false;
                C43021uj.A01(c43021uj);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            }
        };
        C0WF c0wf = this.A0P;
        C0WF c0wf2 = this.A0O;
        C0WF c0wf3 = this.A0b;
        C0WF c0wf4 = this.A0a;
        AnonymousClass188 anonymousClass188 = new AnonymousClass188(new C0125x1c4c205e(this, null), new InterfaceC17500kW[]{c0wf, c0wf2, c0wf3, c0wf4, this.A0M}, 4);
        this.A0e = anonymousClass188;
        AnonymousClass188 anonymousClass188A00 = C0BB.A00(new C61702qz(1, null), this.A0V, c0wf3, c0wf4);
        this.A0f = anonymousClass188A00;
        C0BC c0bcA01 = C0BB.A01(new C0124xbb2f25f1(null), anonymousClass188A00, anonymousClass188);
        this.A0D = c0bcA01;
        this.A0d = C0BB.A00(new C61702qz(0, null), c0wf3, c0wf4, c0bcA01);
    }

    public static final void A00(C43021uj c43021uj) {
        c43021uj.A0c.A00.get();
    }

    public static final void A01(C43021uj c43021uj) {
        int i;
        boolean z;
        boolean z2;
        C0MK c0mk;
        A00(c43021uj);
        if (!C18N.A1X(C1CO.A0B(c43021uj.A07, 0), 36323964353795116L) || (c43021uj.A0P.getValue() instanceof BWA)) {
            return;
        }
        if (AnonymousClass001.A1U(c43021uj.A0b.getValue())) {
            c0mk = new C0MK(3, false, false);
        } else {
            if (c43021uj.A05) {
                i = 4;
                z = true;
                z2 = false;
            } else {
                i = 5;
                z = false;
                z2 = true;
            }
            c0mk = new C0MK(i, z, z2);
        }
        int iA01 = AnonymousClass001.A01(c0mk.first);
        boolean zA1U = AnonymousClass001.A1U(c0mk.second);
        boolean zA1U2 = AnonymousClass001.A1U(c0mk.third);
        C0WF c0wf = c43021uj.A0R;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) c0wf.getValue();
        if (metaAiRsysSdkRealTimeSession != null) {
            C27600CyN c27600CyN = metaAiRsysSdkRealTimeSession.A04;
            C21743AZe c21743AZe = new C21743AZe(zA1U, zA1U2);
            InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
            if (interfaceC186928qq != null) {
                c21743AZe.invoke(interfaceC186928qq);
            } else {
                C78333kU.A00.A03("MetaAiRsysSdkCall", "setIsBackgrounded called before call object is available. Caching the action to execute later");
                c27600CyN.A00.A01.add(c21743AZe);
            }
        }
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) c0wf.getValue();
        if (metaAiRsysSdkRealTimeSession2 != null) {
            metaAiRsysSdkRealTimeSession2.A02(iA01);
        }
    }

    private final boolean A06() {
        C0WF c0wf;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A0R.getValue();
        Object value = (metaAiRsysSdkRealTimeSession == null || (c0wf = (C0WF) metaAiRsysSdkRealTimeSession.A0D.getValue()) == null) ? null : c0wf.getValue();
        return ((value instanceof C43301vK) || (value instanceof C43311vL) || (value instanceof C43321vM)) && !AnonymousClass001.A1U(this.A0U.getValue());
    }

    public final void A02(boolean z) {
        this.A0J.D60(Boolean.valueOf(z));
    }

    public final void A03(boolean z) {
        C0WC c0wc = this.A0N;
        Boolean boolValueOf = Boolean.valueOf(z);
        c0wc.D60(boolValueOf);
        this.A0M.D60(boolValueOf);
    }

    public final boolean A04() {
        C0WF c0wf;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A0R.getValue();
        return (((metaAiRsysSdkRealTimeSession == null || (c0wf = (C0WF) metaAiRsysSdkRealTimeSession.A0D.getValue()) == null) ? null : c0wf.getValue()) instanceof C43301vK) && !AnonymousClass001.A1U(this.A0U.getValue());
    }

    public final boolean A05() {
        return A04() && A07();
    }

    public final boolean A07() {
        C23894BPw c23894BPw = (C23894BPw) this.A0O.getValue();
        String str = c23894BPw != null ? c23894BPw.A00 : null;
        C273418w.A0G(this.A08);
        return AbstractC18140lj.A0c(str, C34781ei.A0E(this.A07), false);
    }

    public final boolean A08() {
        String str;
        C23894BPw c23894BPw = (C23894BPw) this.A0O.getValue();
        return (c23894BPw == null || (str = c23894BPw.A00) == null || str.length() == 0 || ((C34781ei) C273418w.A0D(this.A08)).A1T(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A09() throws NumberFormatException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        String str2;
        boolean zBooleanValue = ((Boolean) this.A0b.getValue()).booleanValue();
        C0WF c0wf = this.A0O;
        C23894BPw c23894BPw = (C23894BPw) c0wf.getValue();
        if (!((Boolean) this.A0M.getValue()).booleanValue()) {
            z = zBooleanValue;
        }
        if (c23894BPw == null || (str2 = c23894BPw.A00) == null || !((C34781ei) C273418w.A0D(this.A08)).A1T(str2)) {
            z2 = false;
        } else {
            A00(this);
            z2 = true;
            if (!C40501pk.A06(this.A07)) {
            }
        }
        if (this.A04) {
            C273418w.A0G(this.A08);
            C24750yX.A0G(this.A07, 0);
            z3 = C18N.A1X(C1CO.A03(), 72340211480269310L);
        }
        A00(this);
        C24750yX.A0G(this.A07, 0);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342599478748091L)) {
            z4 = AnonymousClass001.A1U(this.A0a.getValue());
        }
        if (A06()) {
            A00(this);
            if (!C18N.A1X(C1CO.A03(), 72342599478748091L)) {
                A00(this);
                if (!C18N.A1X(C1CO.A03(), 72342599481041866L)) {
                    z5 = false;
                }
            }
            z5 = true;
        }
        if ((!A04() && !z5) || z || z4) {
            return false;
        }
        if (!z2 && !z3) {
            if (!A06() || zBooleanValue) {
                return false;
            }
            C23894BPw c23894BPw2 = (C23894BPw) c0wf.getValue();
            if (c23894BPw2 != null && (str = c23894BPw2.A00) != null) {
                long j = Long.parseLong(str);
                if (Long.valueOf(j) != null && 1916727749130433L == j) {
                    if (!C18N.A1X(C1CO.A03(), 72340860017055777L)) {
                        return false;
                    }
                }
            }
            this.A0R.getValue();
            return false;
        }
        return true;
    }

    public final boolean A0A(boolean z) {
        if (z) {
            A00(this);
            FbUserSession fbUserSession = this.A07;
            if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964352025622L)) {
                return true;
            }
            A00(this);
            if (C40501pk.A02(fbUserSession)) {
                C45401z8 c45401z8 = (C45401z8) C273418w.A0D(this.A09);
                if (!C45401z8.A03(c45401z8).Ac7(C45401z8.A05(c45401z8).A00(AbstractC22351AkC.A00(632)), false)) {
                    return true;
                }
            }
        }
        if (!this.A04) {
            return false;
        }
        C273418w.A0G(this.A08);
        return !C18N.A1X(C1CO.A05(this.A07), 72340211480662528L);
    }

    @Override // p000X.C4H3
    public void AG0() {
        AbstractC42681u7.A02(null, null, new C22550AnU(this, "end_call_logged_out_sub_reason", null, 19), this.A0C, 3);
    }
}
