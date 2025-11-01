package p000X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8QY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8QY {
    public Activity A00;
    public C8G5 A01;
    public C175308Ge A02;
    public final C273418w A03;

    public C8QY(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = C273318u.A01(context, 66357);
    }

    public void A00(C09Z c09z, String str) {
        String str2;
        C0X0 childFragmentManager;
        C8G5 c8g5 = this.A01;
        if (c8g5 == null) {
            str2 = "callback";
        } else {
            Object obj = c8g5.A00.A0L;
            if (obj != null) {
                ((Activity) obj).setShowWhenLocked(false);
            }
            C175308Ge c175308Ge = this.A02;
            if (c175308Ge != null) {
                C8G2 c8g2 = c175308Ge.A00;
                FragmentActivity activity = c8g2.getActivity();
                if (activity == null || activity.isFinishing() || (childFragmentManager = c8g2.getChildFragmentManager()) == null) {
                    return;
                }
                c09z.A0x(childFragmentManager, str);
                childFragmentManager.A0s();
                return;
            }
            str2 = "fragmentManagerProvider";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public void A01(InterfaceC22019AeH interfaceC22019AeH) {
        String str;
        final C8QZ c8qz = (C8QZ) C273418w.A0D(this.A03);
        Activity activity = this.A00;
        if (activity == null) {
            str = "callActivity";
        } else {
            final C207079rz c207079rz = new C207079rz(this, interfaceC22019AeH);
            C0M4 c0m4 = c8qz.A02;
            boolean zIsDeviceLocked = ((KeyguardManager) c0m4.get()).isDeviceLocked();
            KeyguardManager keyguardManager = (KeyguardManager) c0m4.get();
            if (zIsDeviceLocked) {
                keyguardManager.requestDismissKeyguard(activity, new KeyguardManager.KeyguardDismissCallback() { // from class: X.99M
                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public void onDismissSucceeded() {
                        c207079rz.A01.CB9();
                    }
                });
                return;
            }
            if (!keyguardManager.isDeviceLocked()) {
                return;
            }
            C8G5 c8g5 = c207079rz.A00.A01;
            if (c8g5 != null) {
                C8G2 c8g2 = c8g5.A00;
                AbstractC272018e.A05(68401);
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(c8g2, 66204);
                Context contextRequireContext = c8g2.requireContext();
                C24750yX.A0I(contextRequireContext, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                c23061AwO.A0M(2132032454);
                c23061AwO.A05(2132032452);
                c23061AwO.A0D(new A6a(c8g2, 5), 2132032453);
                c23061AwO.A07(null);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                dialogInterfaceC37358HogA0L.show();
                c8g2.A06 = dialogInterfaceC37358HogA0L;
                return;
            }
            str = "callback";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public boolean A02() {
        return ((KeyguardManager) ((C8QZ) this.A03.A00.get()).A02.get()).isDeviceLocked();
    }
}
