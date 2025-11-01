package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1va */
/* loaded from: classes2.dex */
public final class C43461va extends ViewGroup.MarginLayoutParams {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public View A08;
    public View A09;
    public CoordinatorLayout.Behavior A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final Rect A0F;

    public C43461va(C43461va c43461va) {
        super((ViewGroup.MarginLayoutParams) c43461va);
        this.A0F = A00(this);
    }

    public static Rect A00(C43461va c43461va) {
        c43461va.A0B = false;
        c43461va.A02 = 0;
        c43461va.A00 = 0;
        c43461va.A04 = -1;
        c43461va.A05 = -1;
        c43461va.A03 = 0;
        c43461va.A01 = 0;
        return new Rect();
    }

    public void A01(CoordinatorLayout.Behavior behavior) {
        CoordinatorLayout.Behavior behavior2 = this.A0A;
        if (behavior2 != behavior) {
            if (behavior2 != null) {
                behavior2.onDetachedFromLayoutParams();
            }
            this.A0A = behavior;
            this.A0B = true;
            if (behavior != null) {
                behavior.onAttachedToLayoutParams(this);
            }
        }
    }

    public C43461va(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.A0F = A00(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6 A[Catch: Exception -> 0x00d5, TryCatch #0 {Exception -> 0x00d5, blocks: (B:55:0x009c, B:57:0x00a6, B:58:0x00ae, B:60:0x00b6, B:61:0x00ca), top: B:65:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6 A[Catch: Exception -> 0x00d5, TryCatch #0 {Exception -> 0x00d5, blocks: (B:55:0x009c, B:57:0x00a6, B:58:0x00ae, B:60:0x00b6, B:61:0x00ca), top: B:65:0x009c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C43461va(Context context, AttributeSet attributeSet) throws NoSuchMethodException, SecurityException {
        StringBuilder sbA0n;
        Map map;
        Constructor<?> constructor;
        CoordinatorLayout.Behavior behavior;
        super(context, attributeSet);
        this.A0B = false;
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = -1;
        this.A05 = -1;
        this.A03 = 0;
        this.A01 = 0;
        this.A0F = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1v2.A01);
        this.A02 = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.A05 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.A00 = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.A04 = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.A03 = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.A01 = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.A0B = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            Class[] clsArr = CoordinatorLayout.A0M;
            if (TextUtils.isEmpty(string)) {
                behavior = null;
            } else {
                try {
                    if (string.startsWith(".")) {
                        sbA0n = AnonymousClass001.A0k();
                        sbA0n.append(context.getPackageName());
                    } else {
                        if (string.indexOf(46) < 0) {
                            String str = CoordinatorLayout.A0J;
                            if (!TextUtils.isEmpty(str)) {
                                sbA0n = AnonymousClass001.A0n(str);
                                sbA0n.append('.');
                            }
                        }
                        ThreadLocal threadLocal = CoordinatorLayout.A0K;
                        map = (Map) threadLocal.get();
                        if (map == null) {
                            map = new HashMap();
                            threadLocal.set(map);
                        }
                        constructor = (Constructor) map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.A0M);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        behavior = (CoordinatorLayout.Behavior) constructor.newInstance(context, attributeSet);
                    }
                    ThreadLocal threadLocal2 = CoordinatorLayout.A0K;
                    map = (Map) threadLocal2.get();
                    if (map == null) {
                    }
                    constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                    }
                    behavior = (CoordinatorLayout.Behavior) constructor.newInstance(context, attributeSet);
                } catch (Exception e) {
                    throw C18N.A0r(AbstractC10760Rg.A0Z("Could not inflate Behavior subclass ", string), e);
                }
                string = AnonymousClass001.A0e(string, sbA0n);
            }
            this.A0A = behavior;
        }
        typedArrayObtainStyledAttributes.recycle();
        CoordinatorLayout.Behavior behavior2 = this.A0A;
        if (behavior2 != null) {
            behavior2.onAttachedToLayoutParams(this);
        }
    }

    public C43461va(int i, int i2) {
        super(i, i2);
        this.A0B = false;
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = -1;
        this.A05 = -1;
        this.A03 = 0;
        this.A01 = 0;
        this.A0F = new Rect();
    }

    public C43461va(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.A0F = A00(this);
    }
}
