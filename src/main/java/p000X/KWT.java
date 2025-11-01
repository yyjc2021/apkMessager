package p000X;

import android.graphics.PointF;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KWT implements Runnable {
    public static final String __redex_internal_original_name = "EmojiChainingEffectCoordinator$playChainAnimations$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34172GAp A01;
    public final /* synthetic */ C03R A02;

    public KWT(FbUserSession fbUserSession, C34172GAp c34172GAp, C03R c03r) {
        this.A01 = c34172GAp;
        this.A02 = c03r;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA0D = C273418w.A0D(this.A01.A03);
        C03R c03r = this.A02;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(c03r, 0);
        int i = ((FUY) c03r.first).A01 ? -1 : 1;
        PointF pointFA0X = AbstractC36435HSq.A0X((r2.getWidth() * i) / 2.0f, AbstractC36436HSr.A02((View) c03r.second));
        PointF pointFA0X2 = AbstractC36435HSq.A0X(pointFA0X.x * 1.35f, pointFA0X.y * 1.35f);
        float f = i;
        double d = -(f * ((float) ((8.0d * 3.141592653589793d) / 180.0d)));
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f2 = pointFA0X2.x;
        float f3 = pointFA0X2.y;
        PointF pointFA0X3 = AbstractC36435HSq.A0X((f2 * fCos) - (f3 * fSin), (f3 * fCos) + (f2 * fSin));
        AbstractC36436HSr.A0u(new Hh5(2, c03r, objA0D, fbUserSession), ((View) c03r.second).animate().scaleX(1.35f).scaleY(1.35f).rotation(f * 8.0f).translationX(Float.valueOf(pointFA0X3.x - pointFA0X.x).floatValue()).translationY(Float.valueOf(pointFA0X.y - pointFA0X3.y).floatValue()).setDuration(600L).setInterpolator(C41845JqQ.A01));
    }
}
