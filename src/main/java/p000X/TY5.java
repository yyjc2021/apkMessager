package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TY5 implements Animation.AnimationListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ TCy A01;
    public final /* synthetic */ TVv A02;

    public TY5(FbUserSession fbUserSession, TCy tCy, TVv tVv) {
        this.A02 = tVv;
        this.A01 = tCy;
        this.A00 = fbUserSession;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        TVv tVv = this.A02;
        TCy tCy = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = tCy.A02;
        C58401TDe c58401TDe = tCy.A00;
        TVv.A02(fbUserSession, c58401TDe, tVv, str);
        tVv.A02 = new AnimatorSet();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c58401TDe.A04.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(ObjectAnimator.ofFloat(((TFK) it.next()).A04, "alpha", 0.0f, 1.0f).setDuration(150L));
        }
        tVv.A02.playTogether(arrayListA0t);
        tVv.A02.setInterpolator(new AccelerateDecelerateInterpolator());
        tVv.A02.addListener(new TWM(tVv, 0));
        C0ID.A00(tVv.A02);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
