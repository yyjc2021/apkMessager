package p000X;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;

/* renamed from: X.0Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08490Fp extends C0WK {
    public C0JO A00;
    public boolean A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08490Fp(C07590Bm c07590Bm, boolean z) {
        super(c07590Bm);
        C24750yX.A0G(c07590Bm, 1);
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0JO A02(Context context) throws Resources.NotFoundException {
        boolean zEquals;
        Animation animationLoadAnimation;
        C0JO c0jo;
        int i;
        if (this.A01) {
            return this.A00;
        }
        C07590Bm c07590Bm = super.A00;
        Fragment fragmentA00 = c07590Bm.A00();
        boolean z = c07590Bm.A00 == C0RG.A01;
        boolean z2 = this.A02;
        int nextTransition = fragmentA00.getNextTransition();
        int popEnterAnim = z2 ? z ? fragmentA00.getPopEnterAnim() : fragmentA00.getPopExitAnim() : z ? fragmentA00.getEnterAnim() : fragmentA00.getExitAnim();
        fragmentA00.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragmentA00.mContainer;
        C0JO c0jo2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id._name_removed__res_0x7f0b187b) != null) {
            fragmentA00.mContainer.setTag(R.id._name_removed__res_0x7f0b187b, null);
        }
        ViewGroup viewGroup2 = fragmentA00.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = fragmentA00.onCreateAnimation(nextTransition, z, popEnterAnim);
            if (animationOnCreateAnimation == null) {
                Animator animatorOnCreateAnimator = fragmentA00.onCreateAnimator(nextTransition, z, popEnterAnim);
                if (animatorOnCreateAnimator != null) {
                    c0jo2 = new C0JO(animatorOnCreateAnimator);
                } else if (popEnterAnim != 0) {
                    zEquals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                    if (zEquals) {
                        try {
                            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                            if (animatorLoadAnimator != null) {
                                c0jo = new C0JO(animatorLoadAnimator);
                                c0jo2 = c0jo;
                            }
                        } catch (RuntimeException e) {
                            if (zEquals) {
                                throw e;
                            }
                            animationOnCreateAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                            if (animationOnCreateAnimation != null) {
                            }
                        }
                    } else {
                        try {
                            animationLoadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                        } catch (Resources.NotFoundException e2) {
                            throw e2;
                        } catch (RuntimeException unused) {
                        }
                        if (animationLoadAnimation != null) {
                            c0jo = new C0JO(animationLoadAnimation);
                            c0jo2 = c0jo;
                        }
                    }
                } else if (nextTransition != 0) {
                    if (nextTransition == 4097) {
                        popEnterAnim = R.animator._name_removed__res_0x7f020009;
                        if (z) {
                            popEnterAnim = R.animator._name_removed__res_0x7f020008;
                        }
                    } else if (nextTransition != 8194) {
                        if (nextTransition == 8197) {
                            i = android.R.attr.activityCloseExitAnimation;
                            if (z) {
                                i = android.R.attr.activityCloseEnterAnimation;
                            }
                        } else if (nextTransition == 4099) {
                            popEnterAnim = R.animator._name_removed__res_0x7f020007;
                            if (z) {
                                popEnterAnim = R.animator._name_removed__res_0x7f020006;
                            }
                        } else if (nextTransition != 4100) {
                            popEnterAnim = -1;
                        } else {
                            i = android.R.attr.activityOpenExitAnimation;
                            if (z) {
                                i = android.R.attr.activityOpenEnterAnimation;
                            }
                        }
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
                        popEnterAnim = typedArrayObtainStyledAttributes.getResourceId(0, -1);
                        typedArrayObtainStyledAttributes.recycle();
                        if (popEnterAnim != 0) {
                        }
                    } else {
                        popEnterAnim = R.animator._name_removed__res_0x7f020005;
                        if (z) {
                            popEnterAnim = R.animator._name_removed__res_0x7f020004;
                        }
                    }
                    zEquals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                    if (zEquals) {
                    }
                }
            } else {
                c0jo2 = new C0JO(animationOnCreateAnimation);
            }
        }
        this.A00 = c0jo2;
        this.A01 = true;
        return c0jo2;
    }
}
