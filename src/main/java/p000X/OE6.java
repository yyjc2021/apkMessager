package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.quicksilver.views.loading.progress.CircularProgressView;
import com.facebook.widget.text.BetterTextView;
import java.util.Timer;

/* loaded from: classes9.dex */
public final class OE6 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$onMatched$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46977MYw A01;
    public final /* synthetic */ C48738NPt A02;

    public OE6(FbUserSession fbUserSession, C46977MYw c46977MYw, C48738NPt c48738NPt) {
        this.A02 = c48738NPt;
        this.A01 = c46977MYw;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48738NPt c48738NPt = this.A02;
        c48738NPt.A0J = null;
        C46977MYw c46977MYw = this.A01;
        FbUserSession fbUserSession = this.A00;
        ViewGroup viewGroup = c48738NPt.A03;
        if (viewGroup != null) {
            CircularProgressView circularProgressView = c48738NPt.A0A;
            if (circularProgressView == null) {
                circularProgressView = (CircularProgressView) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0d4e);
                c48738NPt.A0A = circularProgressView;
            }
            C24750yX.A0F(circularProgressView);
            circularProgressView.setVisibility(8);
            BetterTextView betterTextViewA00 = c48738NPt.A0C;
            if (betterTextViewA00 == null) {
                betterTextViewA00 = C48738NPt.A00(c48738NPt);
            }
            if (c48738NPt.A0N) {
                C24750yX.A0F(betterTextViewA00);
                betterTextViewA00.setVisibility(8);
                Timer timer = new Timer();
                c48738NPt.A0K = timer;
                timer.schedule(new OLH(fbUserSession, c46977MYw, c48738NPt), 3000L);
            } else {
                if (betterTextViewA00 != null) {
                    betterTextViewA00.setText(2132031313);
                }
                BetterTextView betterTextView = c48738NPt.A0C;
                if (betterTextView != null) {
                    ViewOnClickListenerC48817NbU.A00(betterTextView, fbUserSession, c46977MYw, c48738NPt, 19);
                }
            }
            BetterTextView betterTextViewA01 = c48738NPt.A0D;
            if (betterTextViewA01 == null) {
                betterTextViewA01 = C48738NPt.A01(c48738NPt);
            }
            if (c48738NPt.A0G == null) {
                if (betterTextViewA01 != null) {
                    betterTextViewA01.setText(2132031309);
                }
            } else if (betterTextViewA01 != null) {
                betterTextViewA01.setText(c48738NPt.A0E);
            }
        }
    }
}
