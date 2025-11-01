package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import java.util.Iterator;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hq0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37408Hq0 extends C0U5 {
    public ReboundViewPager A00;
    public final C37400Hps A01;

    public C37408Hq0(ReboundViewPager reboundViewPager) {
        this.A00 = reboundViewPager;
        if (reboundViewPager.getImportantForAccessibility() == 0) {
            this.A00.setImportantForAccessibility(1);
        }
        C37400Hps c37400Hps = new C37400Hps();
        c37400Hps.A00 = this;
        c37400Hps.A01 = new WeakHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c37400Hps;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[LOOP:0: B:15:0x0037->B:17:0x003d, LOOP_END] */
    @Override // p000X.C0U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0W(View view, int i, Bundle bundle) {
        ReboundViewPager reboundViewPager;
        int i2;
        Iterator it;
        C24750yX.A0G(view, 0);
        if (i == 4096) {
            reboundViewPager = this.A00;
            if (reboundViewPager.canScrollHorizontally(1)) {
                i2 = reboundViewPager.A05 + 1;
                ReboundViewPager.A08(reboundViewPager, 0.0d, i2, false);
                it = reboundViewPager.A0n.iterator();
                while (it.hasNext()) {
                }
            }
        } else {
            if (i != 8192) {
                return super.A0W(view, i, bundle);
            }
            reboundViewPager = this.A00;
            if (reboundViewPager.canScrollHorizontally(-1)) {
                i2 = reboundViewPager.A05 - 1;
                ReboundViewPager.A08(reboundViewPager, 0.0d, i2, false);
                it = reboundViewPager.A0n.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
        return false;
    }

    @Override // p000X.C0U5
    public boolean A0X(View view, AccessibilityEvent accessibilityEvent) {
        View view2;
        C24750yX.A0I(view, accessibilityEvent);
        return (accessibilityEvent.getEventType() == 4096 || (view2 = this.A00.A0A) == null) ? super.A01.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : view2.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // p000X.C0U5
    public boolean A0Y(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        AbstractC93764aE.A13(viewGroup, view, accessibilityEvent);
        if (accessibilityEvent.getEventType() == 32768) {
            viewGroup.postDelayed(new RunnableC42985KTl(viewGroup), 1000L);
        }
        return super.A0Y(viewGroup, view, accessibilityEvent);
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        C24750yX.A0I(view, accessibilityNodeInfoCompat);
        super.A0Z(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.A08(4096);
        accessibilityNodeInfoCompat.A08(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
    }
}
