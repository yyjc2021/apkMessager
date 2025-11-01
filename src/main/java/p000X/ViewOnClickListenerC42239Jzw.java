package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.general.input.DeclinePayDialogFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptinActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroReconsiderDialog;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Jzw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42239Jzw implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2312$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public ViewOnClickListenerC42239Jzw(Object obj, String str, String str2, int i) {
        this.f2312$t = i;
        this.A00 = obj;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        switch (this.f2312$t) {
            case 0:
                iA05 = C0DX.A05(1151992039);
                String str = this.A01;
                String str2 = this.A02;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString(AbstractC22351AkC.A00(86), str);
                bundleA0G.putString(AbstractC93724aA.A00(481), str2);
                DeclinePayDialogFragment declinePayDialogFragment = new DeclinePayDialogFragment();
                declinePayDialogFragment.setArguments(bundleA0G);
                declinePayDialogFragment.A01 = new C47809Moc(this);
                ((M2K) this.A00).A00.A06(declinePayDialogFragment);
                i = -1259682642;
                break;
            case 1:
                iA05 = C0DX.A05(-1291621069);
                ZeroMessengerOptinActivity zeroMessengerOptinActivity = (ZeroMessengerOptinActivity) this.A00;
                C0M4 c0m4 = zeroMessengerOptinActivity.A04.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                AtomicInteger atomicInteger = zeroMessengerOptinActivity.A08;
                quickPerformanceLoggerA0W.markerPoint(238958692, atomicInteger.get(), "opt_in_button_click");
                C18N.A0W(c0m4).markerStart(238948794, atomicInteger.get());
                QuickPerformanceLogger quickPerformanceLoggerA0W2 = C18N.A0W(c0m4);
                int i2 = atomicInteger.get();
                String str3 = this.A01;
                String str4 = this.A02;
                AbstractC41985JtG.A03(quickPerformanceLoggerA0W2, str3, str4, 238948794, i2);
                C41851JqW c41851JqW = (C41851JqW) C273418w.A0D(zeroMessengerOptinActivity.A02);
                FbUserSession fbUserSession = zeroMessengerOptinActivity.A00;
                if (fbUserSession != null) {
                    C24750yX.A0C(zeroMessengerOptinActivity.getApplicationContext());
                    ((C41697Jlz) C273418w.A0D(c41851JqW.A02)).A01(fbUserSession, new KIP(fbUserSession, c41851JqW, "messenger", "in", "ZeroMessengerOptinActivity", atomicInteger.get()), null, "messenger", "in", "ZeroMessengerOptinActivity", 0);
                    C40691qE c40691qE = zeroMessengerOptinActivity.A07;
                    if (zeroMessengerOptinActivity.A00 != null) {
                        c40691qE.A01(str4);
                        Intent intent = zeroMessengerOptinActivity.getIntent();
                        if (intent != null) {
                            ((C77543iv) C273418w.A0D(zeroMessengerOptinActivity.A01)).A01(AbstractC42381tc.A01(intent.getStringExtra("disable_nux_feature")), false);
                        }
                        zeroMessengerOptinActivity.finish();
                        i = 1541714129;
                        break;
                    }
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            default:
                iA05 = C0DX.A05(221438728);
                ZeroMessengerOptinActivity zeroMessengerOptinActivity2 = (ZeroMessengerOptinActivity) this.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(zeroMessengerOptinActivity2.A04);
                AtomicInteger atomicInteger2 = zeroMessengerOptinActivity2.A08;
                quickPerformanceLoggerA0C.markerPoint(238958692, atomicInteger2.get(), "dismiss_button_click");
                C0X0 c0x0BH4 = zeroMessengerOptinActivity2.BH4();
                String str5 = this.A01;
                String str6 = this.A02;
                int i3 = atomicInteger2.get();
                Bundle bundleA0C = AbstractC22356AkH.A0C(c0x0BH4, 0);
                bundleA0C.putString("ARG_CARRIER_NAME", str5);
                bundleA0C.putString("ARG_FEATURE", str6);
                bundleA0C.putInt("QPL_INSTANCE", i3);
                ZeroReconsiderDialog zeroReconsiderDialog = new ZeroReconsiderDialog();
                zeroReconsiderDialog.setArguments(bundleA0C);
                zeroReconsiderDialog.A0x(c0x0BH4, C18M.A00(835));
                i = -728157611;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
