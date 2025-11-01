package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: X.0AH */
/* loaded from: classes.dex */
public abstract class C0AH {
    public static Field A00;
    public static boolean A01;
    public static WeakHashMap A02;
    public static final C0LX A03;
    public static final int[] A04;
    public static final C0AJ A05;

    /* JADX WARN: Multi-variable type inference failed */
    public static C0UG A02(View view, C0UG c0ug) {
        if (Log.isLoggable("ViewCompat", 3)) {
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC11580Uw.A00(view, c0ug);
        }
        InterfaceC11410Uf interfaceC11410Uf = (InterfaceC11410Uf) view.getTag(R.id._name_removed__res_0x7f0b1647);
        if (interfaceC11410Uf == null || (c0ug = interfaceC11410Uf.COC(view, c0ug)) != null) {
            return (view instanceof C0LX ? (C0LX) view : A03).COD(c0ug);
        }
        return null;
    }

    @NeverInline
    public static void A0E(View view, C0QJ c0qj, InterfaceC11810Vv interfaceC11810Vv, CharSequence charSequence) {
        if (interfaceC11810Vv == null && charSequence == null) {
            A09(view, ((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getId());
        } else {
            A0D(view, new C0QJ(interfaceC11810Vv, charSequence, c0qj.A02, null, c0qj.A00));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(View view, CharSequence charSequence) {
        boolean z;
        new C17R(1).A01(view, charSequence);
        C0AJ c0aj = A05;
        if (charSequence == null) {
            c0aj.A00.remove(view);
            view.removeOnAttachStateChangeListener(c0aj);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(c0aj);
            return;
        }
        WeakHashMap weakHashMap = c0aj.A00;
        if (view.isShown()) {
            z = view.getWindowVisibility() == 0;
        }
        weakHashMap.put(view, Boolean.valueOf(z));
        view.addOnAttachStateChangeListener(c0aj);
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(c0aj);
        }
    }

    public static void A0G(View view, CharSequence charSequence) {
        new C17R(2).A01(view, charSequence);
    }

    @NeverInline
    public static void A0I(View view, boolean z) {
        new C17R(3).A01(view, Boolean.valueOf(z));
    }

    @NeverInline
    public static void A0J(View view, boolean z) {
        new C17R(0).A01(view, Boolean.valueOf(z));
    }

    @NeverInline
    public static boolean A0K(View view) {
        Boolean bool = (Boolean) new C17R(3).A00(view);
        return bool != null && bool.booleanValue();
    }

    @NeverInline
    public static boolean A0L(View view) {
        Boolean bool = (Boolean) new C17R(0).A00(view);
        return bool != null && bool.booleanValue();
    }

    static {
        int[] iArr = new int[32];
        System.arraycopy(new int[]{R.id._name_removed__res_0x7f0b001e, R.id._name_removed__res_0x7f0b001f, R.id._name_removed__res_0x7f0b002a, R.id._name_removed__res_0x7f0b0035, R.id._name_removed__res_0x7f0b0038, R.id._name_removed__res_0x7f0b0039, R.id._name_removed__res_0x7f0b003a, R.id._name_removed__res_0x7f0b003b, R.id._name_removed__res_0x7f0b003c, R.id._name_removed__res_0x7f0b003d, R.id._name_removed__res_0x7f0b0020, R.id._name_removed__res_0x7f0b0021, R.id._name_removed__res_0x7f0b0022, R.id._name_removed__res_0x7f0b0023, R.id._name_removed__res_0x7f0b0024, R.id._name_removed__res_0x7f0b0025, R.id._name_removed__res_0x7f0b0026, R.id._name_removed__res_0x7f0b0027, R.id._name_removed__res_0x7f0b0028, R.id._name_removed__res_0x7f0b0029, R.id._name_removed__res_0x7f0b002b, R.id._name_removed__res_0x7f0b002c, R.id._name_removed__res_0x7f0b002d, R.id._name_removed__res_0x7f0b002e, R.id._name_removed__res_0x7f0b002f, R.id._name_removed__res_0x7f0b0030, R.id._name_removed__res_0x7f0b0031}, 0, iArr, 0, 27);
        System.arraycopy(new int[]{R.id._name_removed__res_0x7f0b0032, R.id._name_removed__res_0x7f0b0033, R.id._name_removed__res_0x7f0b0034, R.id._name_removed__res_0x7f0b0036, R.id._name_removed__res_0x7f0b0037}, 0, iArr, 27, 5);
        A04 = iArr;
        A03 = new C0LX() { // from class: X.0AI
            @Override // p000X.C0LX
            public final C0UG COD(C0UG c0ug) {
                return c0ug;
            }
        };
        A05 = new C0AJ();
    }

    public static View.AccessibilityDelegate A00(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C0B8.A00(view);
        }
        if (!A01) {
            if (A00 == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    A00 = declaredField;
                    declaredField.setAccessible(true);
                } catch (Throwable unused) {
                    A01 = true;
                    return null;
                }
            }
            Object obj = A00.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
        }
        return null;
    }

    @Deprecated
    public static C0VG A03(View view) {
        WeakHashMap weakHashMap = A02;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            A02 = weakHashMap;
        }
        C0VG c0vg = (C0VG) weakHashMap.get(view);
        if (c0vg != null) {
            return c0vg;
        }
        C0VG c0vg2 = new C0VG(view);
        A02.put(view, c0vg2);
        return c0vg2;
    }

    @Deprecated
    public static C11670Vf A06(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return AbstractC11570Uv.A00(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new C11670Vf(view, window);
                }
                return null;
            }
        }
        return null;
    }

    public static void A07(Context context, TypedArray typedArray, AttributeSet attributeSet, View view, int[] iArr, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0B8.A01(context, typedArray, attributeSet, view, iArr, i, i2);
        }
    }

    public static void A0B(View view, C0U5 c0u5) {
        if (c0u5 == null && (A00(view) instanceof C0AG)) {
            c0u5 = new C0U5();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0u5 == null ? null : c0u5.A00);
    }

    public static void A0C(View view, InterfaceC11410Uf interfaceC11410Uf, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC11580Uw.A01(view, interfaceC11410Uf, strArr);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z = false;
        C06D.A05(AnonymousClass001.A1S(strArr), "When the listener is set, MIME types must also be set");
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (strArr[i].startsWith("*")) {
                    z = true;
                    break;
                }
                i++;
            }
            C06D.A05(!z, AbstractC10760Rg.A0Z("A MIME type set here must not start with *: ", Arrays.toString(strArr)));
        }
        view.setTag(R.id._name_removed__res_0x7f0b1648, strArr);
        view.setTag(R.id._name_removed__res_0x7f0b1647, interfaceC11410Uf);
    }

    @NeverInline
    public static void A0H(View view, List list) {
        if (Build.VERSION.SDK_INT >= 29) {
            C0B8.A02(view, list);
        }
    }

    public static String[] A0M(View view) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC11580Uw.A02(view) : (String[]) view.getTag(R.id._name_removed__res_0x7f0b1648);
    }

    public static C0U5 A01(View view) {
        View.AccessibilityDelegate accessibilityDelegateA00 = A00(view);
        if (accessibilityDelegateA00 == null) {
            return null;
        }
        return accessibilityDelegateA00 instanceof C0AG ? ((C0AG) accessibilityDelegateA00).A00 : new C0U5(accessibilityDelegateA00);
    }

    public static C0A1 A04(View view, C0A1 c0a1) {
        WindowInsets windowInsetsA02 = c0a1.A02();
        if (windowInsetsA02 != null) {
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsetsA02);
            if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsA02)) {
                return C0A1.A01(view, windowInsetsDispatchApplyWindowInsets);
            }
        }
        return c0a1;
    }

    public static C0A1 A05(View view, C0A1 c0a1) {
        WindowInsets windowInsetsA02 = c0a1.A02();
        if (windowInsetsA02 != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsA02);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsA02)) {
                return C0A1.A01(view, windowInsetsOnApplyWindowInsets);
            }
        }
        return c0a1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(View view, int i) {
        boolean z;
        if (((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            if (new C17R(1).A00(view) == null || !view.isShown()) {
                z = false;
            } else {
                z = true;
                if (view.getWindowVisibility() != 0) {
                }
            }
            if (view.getAccessibilityLiveRegion() == 0 && !z) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", AbstractC10760Rg.A0Z(AnonymousClass001.A0X(view.getParent()), " does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(z ? 32 : EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            accessibilityEventObtain.setContentChangeTypes(i);
            if (z) {
                accessibilityEventObtain.getText().add(new C17R(1).A00(view));
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
            }
            view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
        }
    }

    public static void A09(View view, int i) {
        A0A(view, i);
        A08(view, 0);
    }

    public static void A0A(View view, int i) {
        AbstractList arrayList = (AbstractList) view.getTag(R.id._name_removed__res_0x7f0b163f);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id._name_removed__res_0x7f0b163f, arrayList);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) arrayList.get(i2)).A03).getId() == i) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    public static void A0D(View view, C0QJ c0qj) {
        C0U5 c0u5A01 = A01(view);
        if (c0u5A01 == null) {
            c0u5A01 = new C0U5();
        }
        A0B(view, c0u5A01);
        A0A(view, ((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getId());
        AbstractCollection arrayList = (AbstractCollection) view.getTag(R.id._name_removed__res_0x7f0b163f);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id._name_removed__res_0x7f0b163f, arrayList);
        }
        arrayList.add(c0qj);
        A08(view, 0);
    }
}
