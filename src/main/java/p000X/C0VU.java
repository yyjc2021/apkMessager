package p000X;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0VU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0VU extends C0VR {
    public final WindowInsetsAnimation A00;

    public C0VU(int i, Interpolator interpolator, long j) {
        this(new WindowInsetsAnimation(i, interpolator, j));
    }

    public static WindowInsetsAnimation.Bounds A00(C0VM c0vm) {
        return new WindowInsetsAnimation.Bounds(c0vm.A00.A03(), c0vm.A01.A03());
    }

    public static void A03(View view, final C0VN c0vn) {
        view.setWindowInsetsAnimationCallback(c0vn != null ? new WindowInsetsAnimation.Callback(c0vn) { // from class: X.0VT
            public ArrayList A00;
            public List A01;
            public final HashMap A02;
            public final C0VN A03;

            {
                super(c0vn.A01);
                this.A02 = AnonymousClass001.A0w();
                this.A03 = c0vn;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                C0VN c0vn2 = this.A03;
                HashMap map = this.A02;
                C0VV c0vvA00 = (C0VV) map.get(windowInsetsAnimation);
                if (c0vvA00 == null) {
                    c0vvA00 = C0VV.A00(windowInsetsAnimation);
                    map.put(windowInsetsAnimation, c0vvA00);
                }
                c0vn2.A03(c0vvA00);
                map.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                C0VN c0vn2 = this.A03;
                HashMap map = this.A02;
                C0VV c0vvA00 = (C0VV) map.get(windowInsetsAnimation);
                if (c0vvA00 == null) {
                    c0vvA00 = C0VV.A00(windowInsetsAnimation);
                    map.put(windowInsetsAnimation, c0vvA00);
                }
                c0vn2.A04(c0vvA00);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.A00;
                if (arrayList == null) {
                    ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
                    this.A00 = arrayListA0u;
                    this.A01 = Collections.unmodifiableList(arrayListA0u);
                } else {
                    arrayList.clear();
                }
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        return this.A03.A01(C0A1.A01(null, windowInsets), this.A01).A02();
                    }
                    WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
                    HashMap map = this.A02;
                    C0VV c0vvA00 = (C0VV) map.get(windowInsetsAnimation);
                    if (c0vvA00 == null) {
                        c0vvA00 = C0VV.A00(windowInsetsAnimation);
                        map.put(windowInsetsAnimation, c0vvA00);
                    }
                    c0vvA00.A00.A09(windowInsetsAnimation.getFraction());
                    this.A00.add(c0vvA00);
                }
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                C0VN c0vn2 = this.A03;
                HashMap map = this.A02;
                C0VV c0vvA00 = (C0VV) map.get(windowInsetsAnimation);
                if (c0vvA00 == null) {
                    c0vvA00 = C0VV.A00(windowInsetsAnimation);
                    map.put(windowInsetsAnimation, c0vvA00);
                }
                C0VM c0vmA00 = C0VM.A00(bounds);
                c0vn2.A02(c0vmA00, c0vvA00);
                return c0vmA00.A01();
            }
        } : null);
    }

    @Override // p000X.C0VR
    public float A06() {
        return this.A00.getInterpolatedFraction();
    }

    @Override // p000X.C0VR
    public int A07() {
        return this.A00.getTypeMask();
    }

    @Override // p000X.C0VR
    public long A08() {
        return this.A00.getDurationMillis();
    }

    @Override // p000X.C0VR
    public void A09(float f) {
        this.A00.setFraction(f);
    }

    public static C0PO A01(WindowInsetsAnimation.Bounds bounds) {
        return C0PO.A01(bounds.getUpperBound());
    }

    public static C0PO A02(WindowInsetsAnimation.Bounds bounds) {
        return C0PO.A01(bounds.getLowerBound());
    }

    public C0VU(WindowInsetsAnimation windowInsetsAnimation) {
        super.A00 = 0;
        this.A02 = null;
        this.A01 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = windowInsetsAnimation;
    }
}
