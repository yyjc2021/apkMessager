package com.facebook.messaging.media.viewer.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.AbstractC36438HSt;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C40995JaQ;
import p000X.C41853JqY;
import p000X.C41971Jsi;
import p000X.JQ8;

/* loaded from: classes8.dex */
public final class MediaViewPager extends ViewPager {
    public float A00;
    public float A01;
    public int A02;
    public VelocityTracker A03;
    public JQ8 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final int A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A01 = -1.0f;
        this.A00 = -1.0f;
        this.A09 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0110 A[Catch: IllegalArgumentException -> 0x0185, TryCatch #0 {IllegalArgumentException -> 0x0185, blocks: (B:3:0x0005, B:5:0x0009, B:6:0x000f, B:8:0x0013, B:16:0x002d, B:18:0x0031, B:19:0x003b, B:21:0x0041, B:23:0x004d, B:25:0x005e, B:27:0x0062, B:29:0x0066, B:30:0x006a, B:34:0x0075, B:36:0x007d, B:39:0x008b, B:41:0x008f, B:42:0x0092, B:81:0x0128, B:82:0x012f, B:45:0x009a, B:47:0x00a2, B:48:0x00a5, B:51:0x00ac, B:54:0x00b7, B:96:0x0175, B:55:0x00c0, B:57:0x00c8, B:58:0x00d2, B:60:0x00d6, B:62:0x00f3, B:64:0x00f7, B:66:0x00fb, B:68:0x0100, B:70:0x0104, B:72:0x0108, B:74:0x0110, B:76:0x011b, B:78:0x011f, B:86:0x0138, B:83:0x0130, B:85:0x0134, B:87:0x013d, B:88:0x0141, B:89:0x0148, B:91:0x015c, B:92:0x0162, B:94:0x0166, B:95:0x0171, B:97:0x017b, B:99:0x017f), top: B:104:0x0005 }] */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        JQ8 jq8;
        MediaViewFragment mediaViewFragment;
        String str;
        C24750yX.A0G(motionEvent, 0);
        try {
            if (!this.A05) {
                this.A08 = super.onInterceptTouchEvent(motionEvent);
            }
            if (this.A06) {
                int rawY = (int) motionEvent.getRawY();
                int rawX = (int) motionEvent.getRawX();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            VelocityTracker velocityTracker = this.A03;
                            if (velocityTracker != null) {
                                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                                AbstractC36438HSt.A18(motionEvent, motionEventObtain);
                                velocityTracker.addMovement(motionEventObtain);
                            }
                            if (motionEvent.getPointerCount() < 2) {
                                int i = rawY - ((int) this.A01);
                                int i2 = rawX - ((int) this.A00);
                                JQ8 jq82 = this.A04;
                                if (jq82 != null && Math.abs(i) > Math.abs(i2) * 2.0d && this.A09 < i && !this.A05) {
                                    this.A05 = true;
                                    this.A02 = i;
                                }
                                int i3 = i - this.A02;
                                if (this.A05 && i3 > 0 && jq82 != null) {
                                    MediaViewFragment mediaViewFragment2 = jq82.A01;
                                    if (!MediaViewFragment.A0Q(mediaViewFragment2)) {
                                        float f = mediaViewFragment2.A00;
                                        float f2 = (f - (i3 * 2)) / f;
                                        if (f2 < 0.0f) {
                                            f2 = 0.0f;
                                        }
                                        View view = mediaViewFragment2.A07;
                                        if (view != null) {
                                            view.setAlpha(f2);
                                        }
                                        C40995JaQ c40995JaQ = mediaViewFragment2.A0I;
                                        if (c40995JaQ == null) {
                                            str = "mediaViewPagerController";
                                        } else {
                                            Drawable background = c40995JaQ.A03.getBackground();
                                            if (background != null) {
                                                background.setAlpha(0);
                                            }
                                            MediaViewPager mediaViewPager = mediaViewFragment2.A0H;
                                            if (mediaViewPager == null) {
                                                str = "mediaViewPager";
                                            } else {
                                                mediaViewPager.setTranslationY(i3);
                                                C41971Jsi c41971Jsi = mediaViewFragment2.A0T;
                                                if (c41971Jsi == null) {
                                                    str = "mediaViewOverlayController";
                                                } else {
                                                    c41971Jsi.A04.setAlpha(f2);
                                                    jq82.A00 = i3;
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            } else {
                                this.A01 = motionEvent.getRawY();
                            }
                        } else if (actionMasked != 3) {
                        }
                    }
                    int i4 = rawY - ((int) this.A01);
                    VelocityTracker velocityTracker2 = this.A03;
                    if (velocityTracker2 != null) {
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                        AbstractC36438HSt.A18(motionEvent, motionEventObtain2);
                        velocityTracker2.addMovement(motionEventObtain2);
                    }
                    VelocityTracker velocityTracker3 = this.A03;
                    if (velocityTracker3 != null) {
                        velocityTracker3.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        float yVelocity = velocityTracker3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
                        velocityTracker3.recycle();
                        this.A03 = null;
                        if (yVelocity > 200.0f && this.A04 != null && i4 > this.A09) {
                            this.A05 = true;
                            z = true;
                        }
                        jq8 = this.A04;
                        if (jq8 != null && this.A05) {
                            mediaViewFragment = jq8.A01;
                            if (!MediaViewFragment.A0Q(mediaViewFragment)) {
                                str = "mediaViewPager";
                                if (jq8.A00 <= 200.0f) {
                                    MediaViewPager mediaViewPager2 = mediaViewFragment.A0H;
                                    if (mediaViewPager2 != null) {
                                        MediaViewFragment.A0B(mediaViewPager2, mediaViewFragment, 0, z);
                                    }
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                MediaViewPager mediaViewPager3 = mediaViewFragment.A0H;
                                if (mediaViewPager3 != null) {
                                    MediaViewFragment.A0B(mediaViewPager3, mediaViewFragment, 0, true);
                                    C41853JqY c41853JqY = mediaViewFragment.A0K;
                                    if (c41853JqY == null) {
                                        str = "mediaViewerLogger";
                                    } else {
                                        C41853JqY.A01(c41853JqY, C0RG.A01);
                                    }
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            this.A07 = true;
                            this.A05 = false;
                        }
                        this.A01 = -1.0f;
                        this.A00 = -1.0f;
                    }
                    z = false;
                    jq8 = this.A04;
                    if (jq8 != null) {
                        mediaViewFragment = jq8.A01;
                        if (!MediaViewFragment.A0Q(mediaViewFragment)) {
                        }
                        this.A07 = true;
                        this.A05 = false;
                    }
                    this.A01 = -1.0f;
                    this.A00 = -1.0f;
                } else {
                    this.A07 = false;
                    this.A05 = false;
                    this.A01 = motionEvent.getRawY();
                    this.A00 = motionEvent.getRawX();
                    VelocityTracker velocityTracker4 = this.A03;
                    if (velocityTracker4 == null) {
                        this.A03 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    VelocityTracker velocityTracker5 = this.A03;
                    if (velocityTracker5 != null) {
                        MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                        AbstractC36438HSt.A18(motionEvent, motionEventObtain3);
                        velocityTracker5.addMovement(motionEventObtain3);
                    }
                }
            }
            return this.A08 || this.A07;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int iA05 = C0DX.A05(482172122);
        C24750yX.A0G(motionEvent, 0);
        try {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            C0DX.A0B(-1371461846, iA05);
            return zOnTouchEvent;
        } catch (IllegalArgumentException unused) {
            C0DX.A0B(1120451344, iA05);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaViewPager(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A01 = -1.0f;
        this.A00 = -1.0f;
        this.A09 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }
}
