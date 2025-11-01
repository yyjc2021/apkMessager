package com.facebook.common.p010ui.keyboard;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import p000X.AbstractC43441vY;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C131596Hk;
import p000X.C152517Bk;
import p000X.C152527Bl;
import p000X.C209329xN;
import p000X.C27801Bb;
import p000X.C7n9;
import p000X.HandlerC1278660p;

/* loaded from: classes4.dex */
public class CustomKeyboardLayout extends SoftInputDetectingFrameLayout {
    public int A00;
    public int A01;
    public HandlerC1278660p A02;
    public C152527Bl A03;
    public C152517Bk A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public ViewTreeObserver.OnGlobalFocusChangeListener A0A;
    public InputMethodManager A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public boolean A0E;
    public boolean A0F;

    public CustomKeyboardLayout(Context context) {
        super(context);
        this.A0E = true;
        this.A0B = null;
        A00();
    }

    private void A00() {
        this.A0D = new C27801Bb(getContext(), 67679);
        this.A0C = FbInjector.A00;
        A01();
        C0M4 c0m4 = this.A0C;
        if (c0m4 == null) {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
        this.A05 = ((Context) c0m4.get()).getResources().getConfiguration().orientation;
        this.A0A = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: X.60o
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public void onGlobalFocusChanged(View view, View view2) {
                CustomKeyboardLayout customKeyboardLayout = this.A00;
                if (customKeyboardLayout.A02 != null) {
                    boolean zA03 = CustomKeyboardLayout.A03(customKeyboardLayout);
                    HandlerC1278660p handlerC1278660p = customKeyboardLayout.A02;
                    if (!zA03) {
                        handlerC1278660p.removeMessages(1001);
                    } else {
                        if (handlerC1278660p.hasMessages(1001)) {
                            return;
                        }
                        customKeyboardLayout.A02.sendMessageDelayed(Message.obtain(customKeyboardLayout.A02, 1001), 500L);
                    }
                }
            }
        };
    }

    private void A01() {
        C0M4 c0m4 = this.A0C;
        if (c0m4 != null) {
            this.A08 = ((Context) c0m4.get()).getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070017);
            c0m4 = this.A0C;
            if (c0m4 != null) {
                this.A06 = ((Context) c0m4.get()).getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070016);
                return;
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    public static void A02(CustomKeyboardLayout customKeyboardLayout, boolean z) {
        C152527Bl c152527Bl;
        if (z != customKeyboardLayout.A0F) {
            customKeyboardLayout.A0F = z;
            HandlerC1278660p handlerC1278660p = customKeyboardLayout.A02;
            if (handlerC1278660p != null) {
                handlerC1278660p.removeMessages(1001);
            }
            if (!z || (c152527Bl = customKeyboardLayout.A03) == null) {
                return;
            }
            ComposerKeyboardManager composerKeyboardManager = c152527Bl.A00;
            if (composerKeyboardManager.A02 != null) {
                ((C209329xN) composerKeyboardManager.A0C.get()).A00();
                if (composerKeyboardManager.A02.A03.D84()) {
                    return;
                }
            }
            composerKeyboardManager.A05();
        }
    }

    public static boolean A03(CustomKeyboardLayout customKeyboardLayout) {
        C0M4 c0m4 = customKeyboardLayout.A0D;
        if (c0m4 != null) {
            return ((C131596Hk) c0m4.get()).A04;
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (A03(this)) {
            return;
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.60p] */
    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1853947861);
        super.onAttachedToWindow();
        this.A02 = new Handler(this) { // from class: X.60p
            public final WeakReference A00;

            {
                this.A00 = new WeakReference(this);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                CustomKeyboardLayout customKeyboardLayout = (CustomKeyboardLayout) this.A00.get();
                if (customKeyboardLayout == null || message.what != 1001) {
                    return;
                }
                CustomKeyboardLayout.A02(customKeyboardLayout, true);
            }
        };
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.A0A);
        C0DX.A0C(-497721267, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-194459980);
        HandlerC1278660p handlerC1278660p = this.A02;
        if (handlerC1278660p != null) {
            handlerC1278660p.removeMessages(1001);
            this.A02 = null;
        }
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.A0A);
        super.onDetachedFromWindow();
        C0DX.A0C(941994996, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (A03(this)) {
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062 A[PHI: r0
      0x0062: PHI (r0v10 android.view.inputmethod.InputMethodManager) = (r0v9 android.view.inputmethod.InputMethodManager), (r0v20 android.view.inputmethod.InputMethodManager) binds: [B:19:0x004b, B:21:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.common.p010ui.keyboard.SoftInputDetectingFrameLayout, com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int iMax;
        int childCount;
        int i3;
        C7n9 c7n9;
        C7n9 c7n92;
        C0M4 c0m4 = this.A0C;
        if (c0m4 != null) {
            int i4 = ((Context) c0m4.get()).getResources().getConfiguration().orientation;
            if (i4 != this.A05) {
                A01();
                this.A05 = i4;
            }
            int size = View.MeasureSpec.getSize(i2);
            if (A03(this)) {
                InputMethodManager inputMethodManager = this.A0B;
                if (inputMethodManager == null) {
                    inputMethodManager = (InputMethodManager) ((Context) this.A0C.get()).getSystemService("input_method");
                    this.A0B = inputMethodManager;
                    if (inputMethodManager != null) {
                        if (inputMethodManager.isFullscreenMode()) {
                            this.A09 = 0;
                        } else {
                            c0m4 = this.A0D;
                            if (c0m4 != null) {
                                this.A09 = ((C131596Hk) c0m4.get()).A00;
                            }
                        }
                        A02(this, true);
                    }
                }
            } else {
                int childCount2 = getChildCount();
                for (int i5 = 0; i5 < childCount2; i5++) {
                    if (getChildAt(i5).getVisibility() == 0) {
                        if (!this.A0E) {
                            super.onMeasure(i, i2);
                            A02(this, false);
                            return;
                        }
                        int mode = View.MeasureSpec.getMode(i2);
                        if (mode != 1073741824) {
                            int iMin = Math.min(Math.max(this.A08, this.A09), this.A06) + this.A00;
                            size = mode == Integer.MIN_VALUE ? Math.min(iMin, size - this.A07) : iMin;
                        }
                        iMax = Math.max(size, 0);
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(iMax, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                        A02(this, false);
                        childCount = getChildCount();
                        i3 = 0;
                        while (true) {
                            if (i3 >= childCount) {
                                c0m4 = this.A0D;
                                if (c0m4 != null) {
                                    if (!((C131596Hk) c0m4.get()).A04) {
                                        if (this.A01 != 0) {
                                            this.A01 = 0;
                                            C152517Bk c152517Bk = this.A04;
                                            if (c152517Bk == null || (c7n9 = c152517Bk.A00.A0H.A00.A0G) == null) {
                                                return;
                                            }
                                            c7n9.CB0(0);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            } else if (getChildAt(i3).getVisibility() == 0) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (this.A01 == iMax) {
                            this.A01 = iMax;
                            C152517Bk c152517Bk2 = this.A04;
                            if (c152517Bk2 == null || (c7n92 = c152517Bk2.A00.A0H.A00.A0G) == null) {
                                return;
                            }
                            c7n92.CB0(iMax);
                            return;
                        }
                        return;
                    }
                }
            }
            iMax = this.A09;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            setMeasuredDimension(0, 0);
            childCount = getChildCount();
            i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                }
                i3++;
            }
            if (this.A01 == iMax) {
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    public CustomKeyboardLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0E = true;
        this.A0B = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0R, i, 0);
        this.A07 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        A00();
    }

    public CustomKeyboardLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
