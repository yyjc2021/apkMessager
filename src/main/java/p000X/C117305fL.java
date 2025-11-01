package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.5fL */
/* loaded from: classes4.dex */
public final class C117305fL {
    public static final C28051Cd A0D = AbstractC117315fM.A02;
    public TextView A00;
    public C2R7 A01;
    public RunnableC117325fN A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Handler A07;
    public final C49Y A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final Context A0B;
    public final WindowManager A0C;

    /* JADX WARN: Type inference failed for: r0v12, types: [X.5fN] */
    public C117305fL() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0B = contextA00;
        this.A0C = (WindowManager) C28231Dh.A01(contextA00, 131208);
        this.A07 = (Handler) AbstractC272018e.A05(16396);
        this.A09 = C273518x.A00(65663);
        this.A08 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A02 = new Runnable() { // from class: X.5fN
            public static final String __redex_internal_original_name = "PhotoCompressionOverlayController$Callback";

            public static C2R7 A00(C117305fL c117305fL, String str, StringBuilder sb) {
                sb.append(str);
                C2R7 c2r7 = c117305fL.A01;
                C24750yX.A0F(c2r7);
                return c2r7;
            }

            public static void A01(C2R7 c2r7, String str, String str2, StringBuilder sb) {
                sb.append(c2r7.A07(str));
                sb.append(str2);
            }

            @Override // java.lang.Runnable
            public void run() {
                String string;
                C117305fL c117305fL = this.A00;
                C28051Cd c28051Cd = C117305fL.A0D;
                Handler handler = c117305fL.A07;
                handler.removeCallbacks(this);
                if (c117305fL.A06 && !c117305fL.A04 && c117305fL.A03) {
                    C117305fL.A00(c117305fL);
                    C2R7 c2r7 = c117305fL.A01;
                    if (c2r7 == null) {
                        string = null;
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("media_type: ");
                        sbA0k.append(c2r7.A07("media_type"));
                        sbA0k.append("\n");
                        A01(A00(c117305fL, "media_send_source: ", sbA0k), "media_send_source", "\n", sbA0k);
                        A01(A00(c117305fL, "duration: ", sbA0k), TraceFieldType.Duration, "\n", sbA0k);
                        A01(A00(c117305fL, "has overlay: ", sbA0k), "has_overlay", "\n", sbA0k);
                        sbA0k.append(A00(c117305fL, "max dimension: ", sbA0k).A07("max_dimension"));
                        sbA0k.append(" ");
                        A01(A00(c117305fL, "compression quality: ", sbA0k), AbstractC44809L6o.A00(376), "\n", sbA0k);
                        A01(A00(c117305fL, "original file size: ", sbA0k), "original_size", "\n", sbA0k);
                        A01(A00(c117305fL, "original height: ", sbA0k), "original_height", " ", sbA0k);
                        A01(A00(c117305fL, "original width: ", sbA0k), "original_width", "\n", sbA0k);
                        A01(A00(c117305fL, "compressed data size: ", sbA0k), "data_size", "\n", sbA0k);
                        A01(A00(c117305fL, "downsized height: ", sbA0k), "downsized_height", " ", sbA0k);
                        A01(A00(c117305fL, "downsized width: ", sbA0k), "downsized_width", "\n", sbA0k);
                        A01(A00(c117305fL, "bitrate: ", sbA0k), "transcoded_bitrate", "\n", sbA0k);
                        A01(A00(c117305fL, "connection: ", sbA0k), "connection_type", "\n", sbA0k);
                        A01(A00(c117305fL, "use double phase: ", sbA0k), "use_double_phase", "\n", sbA0k);
                        A01(A00(c117305fL, "completion status: ", sbA0k), "completion_status", "\n", sbA0k);
                        A01(A00(c117305fL, "server send: ", sbA0k), "is_message_sent_by_server", " ", sbA0k);
                        A01(A00(c117305fL, " -- send succeed: ", sbA0k), "is_message_sent_by_server_successful", "\n", sbA0k);
                        A01(A00(c117305fL, "media fbid: ", sbA0k), "unpublished_media_fbid", "\n", sbA0k);
                        string = sbA0k.toString();
                    }
                    TextView textView = c117305fL.A00;
                    C24750yX.A0F(textView);
                    textView.setText(AbstractC10760Rg.A0x("First_Phase: \n", string, "\nSecond Phase: \n", null));
                    handler.postDelayed(c117305fL.A02, 1000L);
                }
            }
        };
        this.A0A = C273518x.A00(3);
    }

    public static final void A00(C117305fL c117305fL) {
        if (c117305fL.A00 == null) {
            c117305fL.A00 = new TextView(c117305fL.A0B);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 24, -3);
            layoutParams.gravity = 51;
            TextView textView = c117305fL.A00;
            C24750yX.A0F(textView);
            textView.setBackgroundDrawable(new ColorDrawable(-1426063361));
            TextView textView2 = c117305fL.A00;
            C24750yX.A0F(textView2);
            textView2.setTextSize(16.0f);
            TextView textView3 = c117305fL.A00;
            C24750yX.A0F(textView3);
            textView3.setTextColor(-16777216);
            c117305fL.A0C.addView(c117305fL.A00, layoutParams);
        }
    }

    public final void A01() {
        if (this.A06 && !this.A04 && this.A03) {
            A00(this);
            TextView textView = this.A00;
            C24750yX.A0F(textView);
            textView.setVisibility(0);
            this.A07.postDelayed(this.A02, 1000L);
        }
    }

    public final void A02(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A09.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = A0D;
        this.A06 = fbSharedPreferencesA0R.Ac7(c28051Cd, false);
        Context context = this.A0B;
        boolean z = Settings.canDrawOverlays(context);
        this.A03 = z;
        if (this.A06 && !z) {
            Intent intentA08 = AnonymousClass001.A08(AbstractC44809L6o.A00(320));
            AbstractC93734aB.A1H(intentA08, AbstractC10760Rg.A0Z(AbstractC22351AkC.A00(75), context.getPackageName()));
            intentA08.addFlags(268435456);
            ((C10E) ((C06I) C273418w.A0D(this.A0A)).A00.get()).A0B(context, intentA08);
        }
        if (this.A05) {
            return;
        }
        C18N.A0R(c0m4).CmX(new Ny7(this, fbUserSession, 1), c28051Cd);
        C4DX c4dx = (C4DX) this.A08;
        C1Dq c1Dq = new C1Dq(c4dx);
        c1Dq.A05(new C44854L8q(this, 0), "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
        Handler handler = this.A07;
        c1Dq.A04(handler);
        c1Dq.A02().Cm1();
        C1Dq c1Dq2 = new C1Dq(c4dx);
        c1Dq2.A05(new C44854L8q(this, 1), "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
        c1Dq2.A04(handler);
        c1Dq2.A02().Cm1();
        this.A05 = true;
    }
}
