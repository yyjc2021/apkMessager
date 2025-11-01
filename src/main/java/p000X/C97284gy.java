package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4gy */
/* loaded from: classes4.dex */
public final class C97284gy {
    public final C0M4 A00 = new C271818c(16518);

    @NeverInline
    public C97284gy() {
    }

    public boolean A00(Activity activity, InterfaceC165307ni interfaceC165307ni, String str) {
        InterfaceC12540aG interfaceC12540aGA0J;
        EnumC96704fv enumC96704fv;
        String str2;
        if (activity == null) {
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "no activity to use as a currentContext to launch a new screen";
        } else if (activity.getBaseContext() == null) {
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "activity base context was null";
        } else {
            if (!activity.isFinishing()) {
                AbstractC93744aC.A17(activity);
                return A01(activity, interfaceC165307ni, str);
            }
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "activity is currently finishing, privacy flow trigger will not be launched";
        }
        AbstractC97294h0.A00(interfaceC12540aGA0J, enumC96704fv, interfaceC165307ni, str, str2);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A01(Context context, InterfaceC165307ni interfaceC165307ni, String str) {
        InterfaceC12540aG interfaceC12540aGA0J;
        EnumC96704fv enumC96704fv;
        String str2;
        Lifecycle.State currentState = (context instanceof LifecycleOwner ? (LifecycleOwner) context : ProcessLifecycleOwner.newInstance).getLifecycle().getCurrentState();
        if (currentState == Lifecycle.State.DESTROYED) {
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "pft will not be launched, activity has been destroyed";
        } else {
            if (currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                return true;
            }
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "pft will not be launched, activity has not been started and foregrounded";
        }
        AbstractC97294h0.A00(interfaceC12540aGA0J, enumC96704fv, interfaceC165307ni, str, str2);
        return false;
    }

    public boolean A02(InterfaceC165307ni interfaceC165307ni, String str) {
        InterfaceC12540aG interfaceC12540aGA0J;
        EnumC96704fv enumC96704fv;
        String str2;
        if (interfaceC165307ni == null) {
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_RECEIVE_RESPONSE_NULL;
            str2 = "missing PrivacyFlowTrigger response";
        } else if (interfaceC165307ni.ApB() == null) {
            interfaceC12540aGA0J = (InterfaceC12540aG) this.A00.get();
            enumC96704fv = EnumC96704fv.CLIENT_RECEIVE_RESPONSE_NULL;
            str2 = "no flow_name in response";
        } else if (interfaceC165307ni.B0h() == null && interfaceC165307ni.B0j() == null) {
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "Flow name exists but no deeplink given";
        } else {
            if (interfaceC165307ni.BL7() != null) {
                return true;
            }
            interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A00);
            enumC96704fv = EnumC96704fv.CLIENT_ERROR;
            str2 = "Client does not support the behavior: 'null'";
        }
        AbstractC97294h0.A00(interfaceC12540aGA0J, enumC96704fv, interfaceC165307ni, str, str2);
        return false;
    }
}
