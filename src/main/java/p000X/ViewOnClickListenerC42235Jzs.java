package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptInPreferenceActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroSettingsBottomSheet;

/* renamed from: X.Jzs */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42235Jzs implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2308$t;
    public final Object A00;
    public final String A01;

    public ViewOnClickListenerC42235Jzs(String str, Object obj, int i) {
        this.f2308$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ClipboardManager clipboardManager;
        int iA05;
        String strA04;
        ZeroCmsUtil zeroCmsUtilA12;
        String string;
        String str;
        int i;
        switch (this.f2308$t) {
            case 0:
                iA05 = C0DX.A05(2075430955);
                KUE kue = (KUE) this.A00;
                JPW jpw = kue.A01;
                C42039JuN c42039JuN = jpw.A01;
                C0M4 c0m4 = c42039JuN.A0A;
                c0m4.get();
                C28051Cd c28051CdA00 = C41878Jqy.A00(c42039JuN.A0T);
                if (c28051CdA00 != null) {
                    C41878Jqy c41878Jqy = (C41878Jqy) c0m4.get();
                    c41878Jqy.A00.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C48c c48cA0V = C18P.A0V(c41878Jqy.A01);
                    c48cA0V.CkB(c28051CdA00, jCurrentTimeMillis);
                    c48cA0V.commit();
                    C42039JuN.A08(c42039JuN);
                }
                c42039JuN.A0A.get();
                FbUserSession fbUserSession = jpw.A00;
                Context context = kue.A00;
                CallerContext callerContext = C42039JuN.A0W;
                String str2 = this.A01;
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C59825TyH(fbUserSession, c42039JuN, str2, 1));
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                C0M4 c0m42 = C41878Jqy.A02;
                String strA042 = AbstractC36435HSq.A12(c0m42).A04(fbUserSession, "dismiss_banner_undo_snooze_action", context.getString(2132021761));
                I10 i10A00 = AbstractC40385JCc.A00(c41681s6A0L);
                if (!AbstractC57752iI.A00(str2, "wifi_banner")) {
                    if (!AbstractC57752iI.A00(str2, "autoflex_paid_mode_banner")) {
                        strA04 = "";
                        C24750yX.A0G(strA04, 0);
                        i10A00.A04.A02 = strA04;
                        C24750yX.A0G(c41681s6A0L, 0);
                        I0W i0w = new I0W(c41681s6A0L);
                        C24750yX.A0G(strA042, 0);
                        ((I16) i0w).A05 = strA042;
                        ((I16) i0w).A04 = strA042;
                        ((I16) i0w).A03 = c49332FjA0b;
                        i10A00.A03 = AbstractC40387JCe.A00(i0w);
                        C41693Jlu c41693Jlu = new C41693Jlu(c41681s6A0L);
                        c41693Jlu.A00 = i10A00;
                        c41693Jlu.A01(callerContext).A01();
                        i = 1823752874;
                        break;
                    } else {
                        zeroCmsUtilA12 = AbstractC36435HSq.A12(c0m42);
                        string = context.getString(2132021760);
                        str = "dismiss_autoflex_data_banner_snooze_instant_feedback_text";
                    }
                } else {
                    zeroCmsUtilA12 = AbstractC36435HSq.A12(c0m42);
                    string = context.getString(2132021772);
                    str = "dismiss_wifi_banner_snooze_instant_feedback_text";
                }
                strA04 = zeroCmsUtilA12.A04(fbUserSession, str, string);
                C24750yX.A0G(strA04, 0);
                i10A00.A04.A02 = strA04;
                C24750yX.A0G(c41681s6A0L, 0);
                I0W i0w2 = new I0W(c41681s6A0L);
                C24750yX.A0G(strA042, 0);
                ((I16) i0w2).A05 = strA042;
                ((I16) i0w2).A04 = strA042;
                ((I16) i0w2).A03 = c49332FjA0b;
                i10A00.A03 = AbstractC40387JCe.A00(i0w2);
                C41693Jlu c41693Jlu2 = new C41693Jlu(c41681s6A0L);
                c41693Jlu2.A00 = i10A00;
                c41693Jlu2.A01(callerContext).A01();
                i = 1823752874;
            case 1:
                Fragment fragment = (Fragment) this.A00;
                String str3 = this.A01;
                Context context2 = fragment.getContext();
                if (context2 == null || (clipboardManager = (ClipboardManager) context2.getSystemService("clipboard")) == null) {
                    return;
                }
                clipboardManager.setPrimaryClip(ClipData.newPlainText("nonsense_data", str3));
                AbstractC165607oQ.A1G(context2, "Copied", 0);
                return;
            case 2:
                iA05 = C0DX.A05(-1608122497);
                C40844JUw c40844JUw = ZeroSettingsBottomSheet.A07;
                ZeroMessengerOptInPreferenceActivity zeroMessengerOptInPreferenceActivity = (ZeroMessengerOptInPreferenceActivity) this.A00;
                c40844JUw.A00(zeroMessengerOptInPreferenceActivity.BH4(), this.A01, "OPT_OUT_TOS", ZeroMessengerOptInPreferenceActivity.A1C(zeroMessengerOptInPreferenceActivity) ? "product_semi_free_messenger" : ZeroMessengerOptInPreferenceActivity.A1B(zeroMessengerOptInPreferenceActivity) ? "product_free_messenger" : C18M.A00(215), zeroMessengerOptInPreferenceActivity.A06.get());
                i = 2128761039;
                break;
            case 3:
                iA05 = C0DX.A05(1799716414);
                C40844JUw c40844JUw2 = ZeroSettingsBottomSheet.A07;
                ZeroMessengerOptInPreferenceActivity zeroMessengerOptInPreferenceActivity2 = (ZeroMessengerOptInPreferenceActivity) this.A00;
                c40844JUw2.A00(zeroMessengerOptInPreferenceActivity2.BH4(), this.A01, "OPT_OUT_MESSENGER", ZeroMessengerOptInPreferenceActivity.A1C(zeroMessengerOptInPreferenceActivity2) ? "product_semi_free_messenger" : ZeroMessengerOptInPreferenceActivity.A1B(zeroMessengerOptInPreferenceActivity2) ? "product_free_messenger" : C18M.A00(215), zeroMessengerOptInPreferenceActivity2.A06.get());
                i = 2110558818;
                break;
            default:
                iA05 = C0DX.A05(-1414451068);
                ZeroSettingsBottomSheet zeroSettingsBottomSheet = (ZeroSettingsBottomSheet) this.A00;
                C40844JUw c40844JUw3 = ZeroSettingsBottomSheet.A07;
                C0M4 c0m43 = zeroSettingsBottomSheet.A06.A00;
                C18N.A0W(c0m43).markerStart(238956836, zeroSettingsBottomSheet.A00);
                AbstractC41985JtG.A03(C18N.A0W(c0m43), zeroSettingsBottomSheet.A01, zeroSettingsBottomSheet.A02, 238956836, zeroSettingsBottomSheet.A00);
                C41851JqW c41851JqW = (C41851JqW) C273418w.A0D(zeroSettingsBottomSheet.A04);
                FbUserSession fbUserSession2 = zeroSettingsBottomSheet.fbUserSession;
                zeroSettingsBottomSheet.requireContext();
                String str4 = this.A01;
                int i2 = zeroSettingsBottomSheet.A00;
                C24750yX.A0G(fbUserSession2, 0);
                ((C41697Jlz) C273418w.A0D(c41851JqW.A02)).A01(fbUserSession2, new KIP(fbUserSession2, c41851JqW, str4, "out", "ZeroSettingsBottomSheet", i2), null, str4, "out", "ZeroSettingsBottomSheet", 0);
                zeroSettingsBottomSheet.A0z();
                i = 1382004793;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
