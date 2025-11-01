package p000X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import java.util.concurrent.Executor;

/* renamed from: X.Jkw */
/* loaded from: classes8.dex */
public final class C41640Jkw {
    public int A00;
    public final float[] A01 = AbstractC36435HSq.A1Y();
    public final /* synthetic */ Context A02;
    public final /* synthetic */ View A03;
    public final /* synthetic */ ImageView A04;
    public final /* synthetic */ FbUserSession A05;
    public final /* synthetic */ C40762JRh A06;
    public final /* synthetic */ ChoreographerFrameCallbackC37124Hiv A07;
    public final /* synthetic */ ViewOnTouchListenerC37114Hil A08;
    public final /* synthetic */ EH0 A09;
    public final /* synthetic */ C33194FlV A0A;
    public final /* synthetic */ EKN A0B;
    public final /* synthetic */ User A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ Executor A0E;

    public C41640Jkw(Context context, View view, ImageView imageView, FbUserSession fbUserSession, C40762JRh c40762JRh, ChoreographerFrameCallbackC37124Hiv choreographerFrameCallbackC37124Hiv, ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil, EH0 eh0, C33194FlV c33194FlV, EKN ekn, User user, String str, Executor executor) {
        this.A04 = imageView;
        this.A0B = ekn;
        this.A09 = eh0;
        this.A0D = str;
        this.A0C = user;
        this.A05 = fbUserSession;
        this.A02 = context;
        this.A08 = viewOnTouchListenerC37114Hil;
        this.A0A = c33194FlV;
        this.A0E = executor;
        this.A06 = c40762JRh;
        this.A03 = view;
        this.A07 = choreographerFrameCallbackC37124Hiv;
        this.A00 = C18O.A08(imageView.getContext()).widthPixels;
    }

    public static final void A00(C41640Jkw c41640Jkw, float f) {
        ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil = c41640Jkw.A08;
        float[] fArr = c41640Jkw.A01;
        C24750yX.A0G(fArr, 0);
        ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = viewOnTouchListenerC37114Hil.A0F;
        fArr[0] = viewOnTouchListenerC37115Him.A00 * AbstractC36435HSq.A03(AbstractC36436HSr.A0J(viewOnTouchListenerC37115Him));
        fArr[1] = AbstractC36437HSs.A0C(viewOnTouchListenerC37115Him) / 2;
        fArr[0] = fArr[0] + viewOnTouchListenerC37114Hil.A04;
        fArr[1] = viewOnTouchListenerC37114Hil.getIntrinsicHeight() - ((int) (((viewOnTouchListenerC37115Him.getIntrinsicHeight() + (ViewOnTouchListenerC37114Hil.A01(viewOnTouchListenerC37114Hil) ? viewOnTouchListenerC37114Hil.A02 : viewOnTouchListenerC37114Hil.A03)) - ((int) fArr[1])) * viewOnTouchListenerC37114Hil.A00));
        ImageView imageView = c41640Jkw.A04;
        imageView.getMatrix().mapPoints(fArr);
        if (AbstractC49292Ff.A00(AbstractC93734aB.A0B(imageView))) {
            fArr[0] = (fArr[0] + c41640Jkw.A00) - AbstractC36435HSq.A04(imageView);
        }
        ChoreographerFrameCallbackC37124Hiv choreographerFrameCallbackC37124Hiv = c41640Jkw.A07;
        float f2 = fArr[0];
        float f3 = fArr[1];
        choreographerFrameCallbackC37124Hiv.A00 = f2;
        choreographerFrameCallbackC37124Hiv.A01 = f3;
        C40223J5m c40223J5m = choreographerFrameCallbackC37124Hiv.A08;
        if (c40223J5m != null) {
            c40223J5m.A03 = f2;
            c40223J5m.A04 = f3;
        }
        choreographerFrameCallbackC37124Hiv.invalidateSelf();
        float f4 = choreographerFrameCallbackC37124Hiv.A05 + (f * (choreographerFrameCallbackC37124Hiv.A04 - r2));
        choreographerFrameCallbackC37124Hiv.A02 = f4;
        C40223J5m c40223J5m2 = choreographerFrameCallbackC37124Hiv.A08;
        if (c40223J5m2 != null) {
            c40223J5m2.A01 = f4;
        }
        choreographerFrameCallbackC37124Hiv.invalidateSelf();
    }
}
