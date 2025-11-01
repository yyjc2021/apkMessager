package p000X;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.facebook.orca.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jrl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41920Jrl {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Context A06;
    public Rect A07;
    public View A08;
    public ViewGroup A09;
    public ViewTreeObserver.OnGlobalLayoutListener A0A;
    public AccessibilityManager A0B;
    public AbstractC37304Hmt A0C;
    public InterfaceC44152Krw A0D;
    public InterfaceC44153Krx A0E;
    public Runnable A0F;
    public List A0G;
    public static final int[] A0I = {R.attr._name_removed__res_0x7f040c54};
    public static final Handler A0H = new Handler(Looper.getMainLooper(), new C42118Jvl());

    public static void A02(AbstractC41920Jrl abstractC41920Jrl) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = abstractC41920Jrl.A0B;
        if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
            abstractC41920Jrl.A0C.post(new RunnableC42979KTf(abstractC41920Jrl));
            return;
        }
        AbstractC37304Hmt abstractC37304Hmt = abstractC41920Jrl.A0C;
        if (abstractC37304Hmt.getParent() != null) {
            abstractC37304Hmt.setVisibility(0);
        }
        abstractC41920Jrl.A05();
    }

    public static void A03(AbstractC41920Jrl abstractC41920Jrl) {
        Rect rect;
        AbstractC37304Hmt abstractC37304Hmt = abstractC41920Jrl.A0C;
        ViewGroup.LayoutParams layoutParams = abstractC37304Hmt.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = abstractC41920Jrl.A07) == null) {
            Log.w("BaseTransientBottomBar", "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (abstractC41920Jrl.A08 != null ? abstractC41920Jrl.A01 : abstractC41920Jrl.A03);
        marginLayoutParams.leftMargin = rect.left + abstractC41920Jrl.A04;
        marginLayoutParams.rightMargin = rect.right + abstractC41920Jrl.A05;
        abstractC37304Hmt.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || abstractC41920Jrl.A02 <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = abstractC41920Jrl.A0C.getLayoutParams();
        if ((layoutParams2 instanceof C43461va) && (((C43461va) layoutParams2).A0A instanceof SwipeDismissBehavior)) {
            Runnable runnable = abstractC41920Jrl.A0F;
            abstractC37304Hmt.removeCallbacks(runnable);
            abstractC37304Hmt.post(runnable);
        }
    }

    public abstract int A04();

    public void A05() {
        C42012Jtl c42012JtlA00 = C42012Jtl.A00();
        InterfaceC44153Krx interfaceC44153Krx = this.A0E;
        synchronized (c42012JtlA00.A03) {
            if (C42012Jtl.A03(interfaceC44153Krx, c42012JtlA00)) {
                C42012Jtl.A01(c42012JtlA00.A00, c42012JtlA00);
            }
        }
        List list = this.A0G;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                this.A0G.get(size);
            }
        }
    }

    public void A06() {
        C42012Jtl c42012JtlA00 = C42012Jtl.A00();
        int iA04 = A04();
        InterfaceC44153Krx interfaceC44153Krx = this.A0E;
        synchronized (c42012JtlA00.A03) {
            if (C42012Jtl.A03(interfaceC44153Krx, c42012JtlA00)) {
                C40195J4j c40195J4j = c42012JtlA00.A00;
                c40195J4j.A00 = iA04;
                c42012JtlA00.A02.removeCallbacksAndMessages(c40195J4j);
                C42012Jtl.A01(c42012JtlA00.A00, c42012JtlA00);
            } else {
                C40195J4j c40195J4j2 = c42012JtlA00.A01;
                if (c40195J4j2 == null || interfaceC44153Krx == null || c40195J4j2.A01.get() != interfaceC44153Krx) {
                    C40195J4j c40195J4j3 = new C40195J4j();
                    c40195J4j3.A01 = AbstractC93734aB.A1C(interfaceC44153Krx);
                    c40195J4j3.A00 = iA04;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c42012JtlA00.A01 = c40195J4j3;
                } else {
                    c40195J4j2.A00 = iA04;
                }
                C40195J4j c40195J4j4 = c42012JtlA00.A00;
                if (c40195J4j4 == null || !C42012Jtl.A04(c40195J4j4, c42012JtlA00, 4)) {
                    c42012JtlA00.A00 = null;
                    C42012Jtl.A02(c42012JtlA00);
                }
            }
        }
    }

    public void A07(int i) {
        C40195J4j c40195J4j;
        C42012Jtl c42012JtlA00 = C42012Jtl.A00();
        InterfaceC44153Krx interfaceC44153Krx = this.A0E;
        synchronized (c42012JtlA00.A03) {
            if (C42012Jtl.A03(interfaceC44153Krx, c42012JtlA00)) {
                c40195J4j = c42012JtlA00.A00;
            } else {
                c40195J4j = c42012JtlA00.A01;
                if (c40195J4j != null && interfaceC44153Krx != null && c40195J4j.A01.get() == interfaceC44153Krx) {
                }
            }
            C42012Jtl.A04(c40195J4j, c42012JtlA00, i);
        }
    }

    public void A08(int i) {
        C42012Jtl c42012JtlA00 = C42012Jtl.A00();
        InterfaceC44153Krx interfaceC44153Krx = this.A0E;
        synchronized (c42012JtlA00.A03) {
            if (C42012Jtl.A03(interfaceC44153Krx, c42012JtlA00)) {
                c42012JtlA00.A00 = null;
                if (c42012JtlA00.A01 != null) {
                    C42012Jtl.A02(c42012JtlA00);
                }
            }
        }
        List list = this.A0G;
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((AbstractC40250J6n) this.A0G.get(size)).A00(this, i);
                }
            }
        }
        AbstractC37304Hmt abstractC37304Hmt = this.A0C;
        ViewParent parent = abstractC37304Hmt.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(abstractC37304Hmt);
        }
    }

    public void A09(View view) {
        View view2 = this.A08;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.A0A;
        if (view2 != null) {
            AbstractC36436HSr.A1B(view2, onGlobalLayoutListener);
        }
        this.A08 = view;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }
}
