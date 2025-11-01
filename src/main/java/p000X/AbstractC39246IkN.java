package p000X;

import com.facebook.widget.CustomViewPager;

/* renamed from: X.IkN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39246IkN extends CustomViewPager {
    public boolean A00;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        this.A00 = z;
        super.requestDisallowInterceptTouchEvent(z);
    }
}
