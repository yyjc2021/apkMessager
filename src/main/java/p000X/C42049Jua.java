package p000X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Jua, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42049Jua implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2276$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C42049Jua(int i, Object obj, Object obj2, Object obj3) {
        this.f2276$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        if (1 - this.f2276$t != 0) {
            super.onAnimationEnd(animator, z);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        C2JG c2jg;
        Object obj;
        if (1 - this.f2276$t == 0) {
            int iOrdinal = ((EnumC56742STz) AbstractC22354AkF.A0w(this.A01)).ordinal();
            if (iOrdinal == 1) {
                c2jg = (C2JG) this.A00;
                obj = this.A02;
            } else {
                if (iOrdinal != 0) {
                    throw C18N.A16();
                }
                c2jg = (C2JG) this.A00;
                obj = EnumC25993CMn.A03;
            }
            c2jg.A03(obj);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z) {
        if (1 - this.f2276$t != 0) {
            super.onAnimationStart(animator, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws NumberFormatException {
        ImmutableList immutableListCopyOf;
        String str;
        switch (this.f2276$t) {
            case 0:
                AbstractC36680HbT.A00((C36624HaZ) this.A02, (C44871L9k) this.A00, (InterfaceC44543KyP) this.A01);
                break;
            case 1:
                C24750yX.A0G(animator, 0);
                break;
            case 2:
                TVv tVv = (TVv) this.A00;
                TCy tCy = (TCy) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                int[] iArr = TVv.A0U;
                if (tVv.A05 != null) {
                    int i = 0;
                    while (true) {
                        List list = tCy.A00.A04;
                        if (i < list.size()) {
                            TVv.A05((TFK) list.get(i), tVv, i);
                            i++;
                        } else {
                            ViewParent parent = ((TFK) list.get(0)).A03.getParent();
                            Preconditions.checkNotNull(parent);
                            ((LinearLayout) parent).setShowDividers(0);
                            C37265Hm6 c37265Hm6 = new C37265Hm6(((TFK) list.get(0)).A03, ((TFK) list.get(1)).A03, ((TFK) list.get(0)).A02, ((TFK) list.get(1)).A02);
                            c37265Hm6.setInterpolator(new AccelerateDecelerateInterpolator());
                            c37265Hm6.setDuration(200L);
                            c37265Hm6.setAnimationListener(new TY5(fbUserSession, tCy, tVv));
                            tVv.A05.startAnimation(c37265Hm6);
                            break;
                        }
                    }
                }
                break;
            default:
                View view = (View) this.A00;
                view.animate().setListener(null);
                C135106Vg c135106Vg = (C135106Vg) this.A01;
                List list2 = c135106Vg.A0I.A02;
                if (list2 == null) {
                    immutableListCopyOf = null;
                } else {
                    immutableListCopyOf = ImmutableList.copyOf((Collection) list2);
                }
                if (immutableListCopyOf != null && !immutableListCopyOf.isEmpty()) {
                    C135106Vg.A02(c135106Vg, immutableListCopyOf);
                    if (c135106Vg.A05 != null) {
                        C157737aX c157737aX = (C157737aX) C273418w.A0D(c135106Vg.A0F);
                        String strA00 = ((MessageSuggestedReply) immutableListCopyOf.get(0)).A00();
                        C24750yX.A0C(strA00);
                        ThreadKey threadKey = c135106Vg.A05;
                        C24750yX.A0F(threadKey);
                        long j = threadKey.A05;
                        ThreadKey threadKey2 = c135106Vg.A05;
                        C24750yX.A0F(threadKey2);
                        long j2 = threadKey2.A02;
                        String str2 = ((MessageSuggestedReply) immutableListCopyOf.get(0)).A02;
                        C24750yX.A0C(str2);
                        Boolean bool = false;
                        if (bool.equals(AnonymousClass001.A0K())) {
                            str = "llm_rag_ppo";
                        } else {
                            str = "ranking";
                        }
                        C157737aX.A00(c157737aX, strA00, "dismiss", str2, str, j, j2);
                    }
                }
                view.setX(((ViewOnTouchListenerC42248K0f) this.A02).A01);
                c135106Vg.A0A = false;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
