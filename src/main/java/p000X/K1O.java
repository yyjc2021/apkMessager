package p000X;

import android.widget.CompoundButton;
import com.facebook.messaging.rtc.incall.impl.active.video.VideoControls;
import com.facebook.rapidreporting.p101ui.reportconfirmation.ReportConfirmationPromptView;
import com.facebook.redrawable.ReDrawableDebugActivity;
import com.facebook.smartcapture.view.SelfieOnboardingActivity;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptInPreferenceActivity;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class K1O implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: $t */
    public final int f2334$t;
    public final Object A00;

    public K1O(Object obj, int i) {
        this.f2334$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Pds pds;
        switch (this.f2334$t) {
            case 0:
                VideoControls videoControls = (VideoControls) this.A00;
                videoControls.A0U(z, videoControls.A07, true);
                C34175GAv c34175GAv = videoControls.A04;
                if (c34175GAv != null) {
                    c34175GAv.A00();
                    return;
                }
                return;
            case 1:
                ViewOnClickListenerC37330Hnr viewOnClickListenerC37330Hnr = (ViewOnClickListenerC37330Hnr) this.A00;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("screen", "report_confirmation_loading_screen");
                mapA0w.put("enabled", Boolean.toString(z));
                viewOnClickListenerC37330Hnr.A04.setEnabled(z);
                return;
            case 2:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((ReportConfirmationPromptView) this.A00).A03;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                    return;
                }
                return;
            case 3:
                ReDrawableDebugActivity reDrawableDebugActivity = (ReDrawableDebugActivity) this.A00;
                reDrawableDebugActivity.A01 = z;
                reDrawableDebugActivity.A04.A07();
                return;
            case 4:
                C37296Hmi c37296Hmi = (C37296Hmi) this.A00;
                if (z) {
                    c37296Hmi.A00();
                    pds = Pds.A02;
                } else {
                    c37296Hmi.A01();
                    pds = Pds.A03;
                }
                InterfaceC44340Kv1 interfaceC44340Kv1 = c37296Hmi.A03;
                if (interfaceC44340Kv1 != null) {
                    C53398QFp c53398QFp = ((SelfieOnboardingActivity) interfaceC44340Kv1).A00;
                    C24750yX.A0F(c53398QFp);
                    c53398QFp.A00.edit().putString("consent_decision", pds.name()).apply();
                    return;
                }
                return;
            case 5:
                ((J7R) ((C37778HxJ) this.A00).A09.get()).A00(ConstantsKt.CAMERA_ID_BACK, C18M.A00(91), z ? "optin" : "optout");
                return;
            default:
                ZeroMessengerOptInPreferenceActivity zeroMessengerOptInPreferenceActivity = (ZeroMessengerOptInPreferenceActivity) this.A00;
                C0M4 c0m4 = zeroMessengerOptInPreferenceActivity.A02.A00;
                boolean z2 = !z;
                ((C77543iv) c0m4.get()).A01("semi_free_messenger_placeholder", z2);
                ((C77543iv) c0m4.get()).A01(C18M.A00(437), z2);
                ((C77543iv) c0m4.get()).A01(C18M.A00(92), z2);
                ((C77543iv) c0m4.get()).A01(C18M.A00(214), z2);
                ((C77543iv) c0m4.get()).A01(C18M.A00(48), z2);
                ((C77543iv) c0m4.get()).A01(C18M.A00(116), z2);
                if (z) {
                    Iterator it = ((C2A6) C273418w.A0D(zeroMessengerOptInPreferenceActivity.A05)).A01.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("onFeatureChanged");
                    }
                    return;
                }
                return;
        }
    }
}
