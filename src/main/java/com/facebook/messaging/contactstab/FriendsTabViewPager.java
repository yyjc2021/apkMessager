package com.facebook.messaging.contactstab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import p000X.C0DX;

/* loaded from: classes8.dex */
public class FriendsTabViewPager extends ViewPager {
    public FriendsTabViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0DX.A0B(-1513880716, C0DX.A05(1354072999));
        return false;
    }

    public FriendsTabViewPager(Context context) {
        super(context);
    }
}
