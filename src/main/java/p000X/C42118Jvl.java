package p000X;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;

/* renamed from: X.Jvl */
/* loaded from: classes8.dex */
public final class C42118Jvl implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int height;
        ValueAnimator valueAnimator;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            AbstractC41920Jrl abstractC41920Jrl = (AbstractC41920Jrl) message.obj;
            int i2 = message.arg1;
            AccessibilityManager accessibilityManager = abstractC41920Jrl.A0B;
            if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || abstractC41920Jrl.A0C.getVisibility() != 0) {
                abstractC41920Jrl.A08(i2);
                return true;
            }
            if (abstractC41920Jrl.A0C.A00 == 1) {
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                // fill-array-data instruction
                fArrA1Y[0] = 1.0f;
                fArrA1Y[1] = 0.0f;
                valueAnimator = ValueAnimator.ofFloat(fArrA1Y);
                valueAnimator.setInterpolator(JK0.A03);
                valueAnimator.addUpdateListener(new C36458HTw(abstractC41920Jrl, 55));
                valueAnimator.setDuration(75L);
                valueAnimator.addListener(new C36516HWt(i2, 4, abstractC41920Jrl));
            } else {
                valueAnimator = new ValueAnimator();
                AbstractC37304Hmt abstractC37304Hmt = abstractC41920Jrl.A0C;
                int height2 = abstractC37304Hmt.getHeight();
                ViewGroup.LayoutParams layoutParams = abstractC37304Hmt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    height2 += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                valueAnimator.setIntValues(0, height2);
                valueAnimator.setInterpolator(JK0.A02);
                valueAnimator.setDuration(250L);
                valueAnimator.addListener(new C36516HWt(i2, 5, abstractC41920Jrl));
                valueAnimator.addUpdateListener(new C36458HTw(abstractC41920Jrl, 58));
            }
            C0ID.A00(valueAnimator);
            return true;
        }
        AbstractC41920Jrl abstractC41920Jrl2 = (AbstractC41920Jrl) message.obj;
        AbstractC37304Hmt abstractC37304Hmt2 = abstractC41920Jrl2.A0C;
        abstractC37304Hmt2.A02 = new C42713KIl(abstractC41920Jrl2);
        if (abstractC37304Hmt2.getParent() == null) {
            ViewGroup.LayoutParams layoutParams2 = abstractC37304Hmt2.getLayoutParams();
            if (layoutParams2 instanceof C43461va) {
                C43461va c43461va = (C43461va) layoutParams2;
                BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                baseTransientBottomBar$Behavior.A00.A00 = abstractC41920Jrl2.A0E;
                baseTransientBottomBar$Behavior.A04 = new C42708KIc(abstractC41920Jrl2);
                c43461va.A01(baseTransientBottomBar$Behavior);
                if (abstractC41920Jrl2.A08 == null) {
                    c43461va.A03 = 80;
                }
            }
            View view = abstractC41920Jrl2.A08;
            if (view == null) {
                height = 0;
            } else {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i3 = iArr[1];
                int[] iArr2 = new int[2];
                ViewGroup viewGroup = abstractC41920Jrl2.A09;
                viewGroup.getLocationOnScreen(iArr2);
                height = (iArr2[1] + viewGroup.getHeight()) - i3;
            }
            abstractC41920Jrl2.A01 = height;
            AbstractC41920Jrl.A03(abstractC41920Jrl2);
            abstractC37304Hmt2.setVisibility(4);
            abstractC41920Jrl2.A09.addView(abstractC37304Hmt2);
        }
        if (abstractC37304Hmt2.isLaidOut()) {
            AbstractC41920Jrl.A02(abstractC41920Jrl2);
            return true;
        }
        abstractC37304Hmt2.A03 = new C42714KIm(abstractC41920Jrl2);
        return true;
    }
}
