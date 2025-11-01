package com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.contentpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class NonSwipeableViewPager extends ViewPager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonSwipeableViewPager(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean A0X(int i) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0DX.A0B(1672644810, C0DX.A05(-1932448410));
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonSwipeableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(attributeSet, 2);
    }
}
