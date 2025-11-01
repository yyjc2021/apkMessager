package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8GB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8GB {
    public Integer A00;
    public final FragmentActivity A01;
    public final Function0 A02;
    public final FbUserSession A03;

    public C8GB(FragmentActivity fragmentActivity, FbUserSession fbUserSession, Function0 function0) {
        this.A01 = fragmentActivity;
        this.A03 = fbUserSession;
        this.A02 = function0;
    }

    public static final boolean A00(C8GB c8gb) {
        View view;
        Integer num = c8gb.A00;
        if (num != null) {
            int iIntValue = num.intValue();
            Fragment fragment = (Fragment) c8gb.A02.invoke();
            if (fragment != null && (view = fragment.mView) != null) {
                view.setImportantForAccessibility(iIntValue);
            }
        }
        c8gb.A00 = null;
        FragmentActivity fragmentActivity = c8gb.A01;
        Fragment fragmentA0a = fragmentActivity.BH4().A0a("multi_call_fragment");
        if (fragmentA0a == null) {
            return false;
        }
        C90W c90w = new C90W(38, fragmentA0a, c8gb);
        try {
            c90w.invoke();
            return true;
        } catch (IllegalStateException e) {
            C78333kU.A00.A04("MultiCallActivityBinder", "FragmentManager transaction already executing when removing MultiCallFragment. Attempting to post removal to main thread.", e);
            fragmentActivity.BH4().A05.A02.post(new AQP(c90w));
            return true;
        }
    }

    public final void A01(Intent intent, boolean z) {
        C9HS c9hsA00;
        CallModel callModel;
        C187898sl c187898sl;
        View view;
        C24750yX.A0G(intent, 0);
        Bundle bundleExtra = intent.getBundleExtra("multi_call_bundle");
        if (bundleExtra == null || (c9hsA00 = AbstractC203099kC.A00(bundleExtra)) == null) {
            return;
        }
        C78333kU c78333kU = C78333kU.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Received intent with MultiCallParams: ");
        sbA0k.append(c9hsA00);
        sbA0k.append(" | fromOnCreate: ");
        sbA0k.append(z);
        c78333kU.A04("MultiCallActivityBinder", sbA0k.toString(), null);
        C80023nd c80023ndA0r = AbstractC165627oS.A0r(c9hsA00.A00);
        State state = (State) c80023ndA0r.A00(State.class);
        if (state == null || state.isActive || (callModel = (CallModel) c80023ndA0r.A00(CallModel.class)) == null || callModel.inCallState != 2) {
            return;
        }
        FragmentActivity fragmentActivity = this.A01;
        C193609Bs c193609Bs = (C193609Bs) fragmentActivity.BH4().A0a("multi_call_fragment");
        if (c9hsA00.equals(c193609Bs != null ? c193609Bs.A04.getValue() : null)) {
            c78333kU.A04("MultiCallActivityBinder", "Already showing Fragment with same params.", null);
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBundle("multi_call_bundle", (Bundle) c9hsA00.A02.getValue());
        C193609Bs c193609Bs2 = new C193609Bs();
        c193609Bs2.setArguments(bundleA0G);
        C0X0 c0x0BH4 = fragmentActivity.BH4();
        if (z) {
            C24750yX.A0C(c0x0BH4);
            c187898sl = new C187898sl(c0x0BH4, 0);
        } else {
            C24750yX.A0C(c0x0BH4);
            c187898sl = new C187898sl(c0x0BH4, 1);
        }
        c187898sl.invoke(false, new C22538AnI(17, c193609Bs, c193609Bs2));
        Fragment fragment = (Fragment) this.A02.invoke();
        if (fragment != null && (view = fragment.mView) != null) {
            this.A00 = Integer.valueOf(view.getImportantForAccessibility());
            view.setImportantForAccessibility(4);
        }
        AbstractC12000Wq.A01(c193609Bs2, "show_current_call_ui", new C22446Alm(this, 23));
    }
}
