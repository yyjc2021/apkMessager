package p000X;

import android.animation.Animator;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.FEx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32395FEx extends AbstractC36501HVv {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ G0V A03;
    public final /* synthetic */ FZL A04;
    public final /* synthetic */ EKN A05;
    public final /* synthetic */ FbFrameLayout A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C32395FEx(ImageView imageView, FbUserSession fbUserSession, C41681s6 c41681s6, G0V g0v, FZL fzl, EKN ekn, FbFrameLayout fbFrameLayout, String str, String str2, String str3) {
        this.A04 = fzl;
        this.A01 = fbUserSession;
        this.A07 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A03 = g0v;
        this.A05 = ekn;
        this.A02 = c41681s6;
        this.A06 = fbFrameLayout;
        this.A00 = imageView;
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        C30281EGj c30281EGj;
        C32058EyI.A09.getAndDecrement();
        C30300EHf c30300EHf = this.A05.A01;
        if (c30300EHf != null && (c30281EGj = c30300EHf.A00) != null) {
            C30281EGj.A00(c30281EGj).A01(EnumC30323EIe.A0e);
        }
        this.A06.removeView(this.A00);
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C30281EGj c30281EGj;
        AtomicInteger atomicInteger = C32058EyI.A09;
        atomicInteger.getAndDecrement();
        FZL fzl = this.A04;
        FbUserSession fbUserSession = this.A01;
        String str = this.A07;
        String str2 = this.A08;
        String str3 = this.A09;
        G0V g0v = this.A03;
        EZb eZb = new EZb();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, 1, "count");
        C06T.A00(c06tA0Q, str, "story_card_reaction_sticker_id");
        C06T.A00(c06tA0Q, str3, "client_viewer_session_id");
        C06T.A00(c06tA0Q, ((User) fzl.A01.get()).A17, "actor_id");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) eZb).A00, "input");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lL = new C99824lL(eZb);
        AbstractC93734aB.A1N(c99824lL, 158987426143252L);
        C1E6.A0C(fzl.A02, new EJ7(fzl, g0v, str2, 3), c1obA02.A05(c99824lL, C1081055s.A02));
        C30300EHf c30300EHf = this.A05.A01;
        if (c30300EHf != null && (c30281EGj = c30300EHf.A00) != null) {
            C30281EGj.A00(c30281EGj).A01(EnumC30323EIe.A0e);
        }
        if (atomicInteger.get() <= 0) {
            C32058EyI.A06(this.A02, 3);
        }
        this.A06.removeView(this.A00);
    }
}
