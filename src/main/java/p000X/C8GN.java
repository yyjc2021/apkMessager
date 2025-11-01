package p000X;

import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8GN */
/* loaded from: classes5.dex */
public final class C8GN {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C8GN(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A02 = C273518x.A00(16809);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A01 = C273318u.A00(67836);
    }

    public static final CallModel A00(C8GN c8gn, C80023nd c80023nd) {
        if (!C18N.A1X(C1CO.A08(), 36323895632417623L)) {
            return AbstractC186988qx.A00(c8gn.A03.A00);
        }
        C98P c98p = (C98P) c80023nd.A00(C98P.class);
        if (c98p != null) {
            return c98p.A00;
        }
        return null;
    }

    public static final C49W A01(C8GN c8gn) {
        return (C49W) c8gn.A04.A00.get();
    }

    public final AbstractC91244Nt A02(String str) {
        ThreadKey threadKey;
        if (C18N.A1X(C1CO.A08(), 36323895632417623L)) {
            AbstractC191478zr abstractC191478zr = (AbstractC191478zr) AbstractC165627oS.A0r(str).A00(AbstractC191478zr.class);
            threadKey = abstractC191478zr instanceof C185368ng ? ((C185368ng) abstractC191478zr).A00.A0i : null;
        } else {
            threadKey = ((C40531pn) A01(this)).A05;
        }
        if (((C40531pn) A01(this)).A03 == 0 && threadKey == null) {
            C78343kV.A03.A06("EndCallHelper", "Invalid state for redial. is 1:1: %b is group: %b", Boolean.valueOf(ThreadKey.A0q(((C40531pn) A01(this)).A05)), Boolean.valueOf(ThreadKey.A0m(((C40531pn) A01(this)).A05)));
            return null;
        }
        if (threadKey == null) {
            C78343kV.A03.A06("EndCallHelper", "Cannot redial call without ThreadKey", new Object[0]);
            C201419hA c201419hAA00 = C186968qu.A00();
            c201419hAA00.A01("location", "EndCallHelper");
            c201419hAA00.A01("redial_error", "ThreadKey null");
            boolean z = ((C40531pn) A01(this)).A0S;
            InterfaceC09250Jq interfaceC09250Jq = c201419hAA00.A00;
            if (interfaceC09250Jq != null) {
                interfaceC09250Jq.A8d("is_outgoing", z);
            }
            c201419hAA00.A02.put("is_outgoing", String.valueOf(z));
            boolean z2 = ((C40531pn) A01(this)).A0N;
            InterfaceC09250Jq interfaceC09250Jq2 = c201419hAA00.A00;
            if (interfaceC09250Jq2 != null) {
                interfaceC09250Jq2.A8d("is_e2ee", z2);
            }
            c201419hAA00.A02.put("is_e2ee", String.valueOf(z2));
            c201419hAA00.A00();
            return null;
        }
        boolean zA1C = threadKey.A1C();
        C40531pn c40531pn = (C40531pn) A01(this);
        if (zA1C) {
            ImmutableList immutableListA01 = C5T5.A01(c40531pn.A06);
            String strA0g = C18O.A0g(threadKey);
            boolean z3 = ((C40531pn) A01(this)).A0V;
            if (immutableListA01 == null) {
                immutableListA01 = C18N.A0c();
            }
            return new C1920293f(threadKey, immutableListA01, strA0g, "redial_button", null, "call_ended_redial", null, C18O.A0e(), z3, true, true);
        }
        long j = c40531pn.A03;
        if (j > 0) {
            return new C9UY(threadKey, null, C18O.A0e(), "redial_button", null, "call_ended_redial", null, j, ((C40531pn) A01(this)).A0V, true, false, false);
        }
        C78343kV.A03.A06("EndCallHelper", "Cannot redial 1:1 without peerId", new Object[0]);
        C201419hA c201419hAA002 = C186968qu.A00();
        c201419hAA002.A01("location", "EndCallHelper");
        c201419hAA002.A01("one_to_one_redial_error", AbstractC10760Rg.A0W("peerId: ", j));
        c201419hAA002.A00();
        return null;
    }

    public final boolean A03() {
        return ((C125315v5) this.A01.A00.get()).A01(this.A00, ((C40531pn) A01(this)).A05);
    }

    public final boolean A04(C80023nd c80023nd) {
        EndedModel endedModel;
        NetworkInfo networkInfoA01;
        if (C18N.A1X(C1CO.A0B(c80023nd, 0), 36323895632417623L)) {
            C98P c98p = (C98P) c80023nd.A00(C98P.class);
            if (c98p == null) {
                return false;
            }
            endedModel = c98p.A01;
        } else {
            endedModel = (EndedModel) AbstractC186988qx.A04(EndedModel.CONVERTER, AbstractC165637oT.A0k(this.A03));
        }
        return endedModel != null && (networkInfoA01 = ((DeviceConditionHelper) C273418w.A0D(this.A02)).A01()) != null && endedModel.canTryAgain && networkInfoA01.isConnectedOrConnecting();
    }

    public final boolean A05(C80023nd c80023nd) {
        EndedModel endedModel;
        boolean z = false;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A0B(c80023nd, 0);
        if (mobileConfigUnsafeContext.Ac4(36323895632417623L)) {
            C98P c98p = (C98P) c80023nd.A00(C98P.class);
            if (c98p != null) {
                endedModel = c98p.A01;
            }
            return z;
        }
        endedModel = (EndedModel) AbstractC186988qx.A04(EndedModel.CONVERTER, AbstractC165637oT.A0k(this.A03));
        if (endedModel != null) {
            boolean zA03 = A03();
            z = endedModel.shouldTriggerVoicemail;
            if (zA03) {
                return z && mobileConfigUnsafeContext.Ac4(36317036569899003L);
            }
        }
        return z;
    }
}
