package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.call.gen.CallModel;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8GP */
/* loaded from: classes5.dex */
public final class C8GP extends AbstractC90684La {
    public C201089gN A00;
    public C201089gN A01;
    public Integer A02;
    public Function0 A03;
    public final Context A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final Function1 A0E;
    public final FbUserSession A0F;

    public C8GP(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0F = fbUserSession;
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 66483);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 66451);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A08 = C273318u.A00(132779);
        this.A04 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 68125);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 67037);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 68174);
        this.A0E = new C186618qK(this, 23);
    }

    public static final C201089gN A00(C8GP c8gp, String str) {
        if (!AbstractC165637oT.A1Y(c8gp.A07)) {
            return null;
        }
        C201089gN c201089gNA01 = ((C8GQ) C273418w.A0D(c8gp.A09)).A01(c8gp.A0F, null, str);
        C55321RfK c55321RfK = new C55321RfK(C273418w.A0D(c8gp.A08), 45);
        if (EndToEnd.isRunningEndToEndTest()) {
            c55321RfK.invoke();
        }
        return c201089gNA01;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CQa(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (((C48202Ak) this.A05.A00.get()).A01() || Build.VERSION.SDK_INT > 30) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        this.A04.sendBroadcast(intent);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        C176318La c176318La = (C176318La) this.A0D.A00.get();
        ScheduledFuture scheduledFuture = c176318La.A00;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c176318La.A00 = null;
        }
        C62082rd c62082rd = (C62082rd) fragment;
        Activity activityA1R = c62082rd.A1R();
        C201089gN c201089gN = this.A00;
        if (c201089gN != null) {
            c201089gN.A00(activityA1R, "CameraStateListener_on_start_continue_camera", true);
        } else {
            C0M4 c0m4 = this.A07.A00;
            if (((C40531pn) ((C49W) c0m4.get())).A09 == C0RG.A0C && !((C40531pn) ((C49W) c0m4.get())).A0P) {
                ((C8GQ) this.A09.A00.get()).A03(activityA1R, null, "CameraStateListener_continue_camera", false, false);
            }
        }
        this.A00 = null;
        C0M4 c0m42 = this.A07.A00;
        if (((C40531pn) ((C49W) c0m42.get())).A09 == C0RG.A0C && !AbstractC165627oS.A0u(c0m42).A0P) {
            C273418w.A0G(this.A0C);
            C55321RfK c55321RfK = new C55321RfK(C273418w.A0D(this.A08), 46);
            if (EndToEnd.isRunningEndToEndTest()) {
                c55321RfK.invoke();
            }
        }
        ((C8HR) this.A0B.A00.get()).A02(true);
        this.A03 = AbstractC79973nY.A01(null, C8J1.A02(fragment), false).A01(new C186618qK(this, 22), true);
        this.A02 = Integer.valueOf(c62082rd.hashCode());
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        Bundle bundle;
        C24750yX.A0G(fragment, 0);
        if (this.A02 != null) {
            int iHashCode = fragment.hashCode();
            Integer num = this.A02;
            if (num == null || iHashCode != num.intValue()) {
                return;
            }
        }
        C176318La c176318La = (C176318La) this.A0D.A00.get();
        long j = C176318La.A02(c176318La) ? 60L : 3600L;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176318La.A06.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (((C40531pn) c176318La.A04.A00.get()).A0Q && ((C8R2.A0G(callModel) || C176318La.A02(c176318La)) && j >= 0 && !C8R2.A0D(callModel))) {
            c176318La.A00 = AbstractC93754aD.A0z(c176318La.A09).schedule(c176318La.A0A, j, TimeUnit.SECONDS);
        }
        if (((C40531pn) ((C49W) this.A07.A00.get())).A0O) {
            Bundle bundle2 = fragment.mArguments;
            if (bundle2 == null || !bundle2.getBoolean("replaced_due_to_local_call_id_change", false)) {
                AbstractC165627oS.A0v(this.A06).A0c();
            } else {
                C78343kV.A03.A05("CameraStateListener", "Not canceling active call countdown during CallScreen replacement.", new Object[0]);
            }
        }
        InterfaceC22250AiV interfaceC22250AiV = ((C8QT) this.A0A.A00.get()).A01;
        if (interfaceC22250AiV == null || !interfaceC22250AiV.Bch()) {
            if (this.A00 == null && ((bundle = fragment.mArguments) == null || !bundle.getBoolean("replaced_due_to_local_call_id_change", false))) {
                this.A00 = A00(this, "CameraStateListener_on_stop_pause_camera");
            }
            ((C8HR) this.A0B.A00.get()).A02(false);
            Function0 function0 = this.A03;
            if (function0 != null) {
                function0.invoke();
            }
            this.A03 = null;
        }
    }
}
