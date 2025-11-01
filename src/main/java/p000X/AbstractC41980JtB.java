package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.systrace.Systrace;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* renamed from: X.JtB */
/* loaded from: classes8.dex */
public abstract class AbstractC41980JtB {
    public static String A00(View view) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
        try {
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.A02);
        } catch (NullPointerException unused) {
            accessibilityNodeInfoCompat = null;
        }
        if (accessibilityNodeInfoCompat != null) {
            CharSequence contentDescription = accessibilityNodeInfoCompat.A02.getContentDescription();
            CharSequence charSequenceA05 = accessibilityNodeInfoCompat.A05();
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceA05);
            boolean z = view instanceof EditText;
            if (!TextUtils.isEmpty(contentDescription) && (!z || zIsEmpty)) {
                return String.valueOf(contentDescription);
            }
            if (!zIsEmpty) {
                return String.valueOf(charSequenceA05);
            }
            if (view instanceof ViewGroup) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
                    childAt.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat2.A02);
                    if (A04(childAt, accessibilityNodeInfoCompat2) && !A03(childAt, accessibilityNodeInfoCompat2)) {
                        String strA00 = A00(childAt);
                        if (!TextUtils.isEmpty(strA00)) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append((Object) strA00);
                            sbA0k.append(AnonymousClass001.A0e(", ", sbA0k2));
                        }
                    }
                }
                int length = sbA0k.length();
                if (length > 0) {
                    sbA0k.delete(length - 2, length);
                }
                return sbA0k.toString();
            }
        }
        return null;
    }

    public static boolean A01(View view) {
        Object parentForAccessibility = view.getParentForAccessibility();
        if (parentForAccessibility instanceof View) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
            View view2 = (View) parentForAccessibility;
            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
            view2.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            if (A02(view2, accessibilityNodeInfoCompat) && accessibilityNodeInfo.getChildCount() > 0) {
                return false;
            }
            if (!A03(view2, accessibilityNodeInfoCompat)) {
                if (A01(view2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean A02(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Window window = null;
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = AbstractC36435HSq.A0R(context)) {
            if (context instanceof Activity) {
                window = ((Activity) context).getWindow();
            }
        }
        if (window == null) {
            return false;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i = attributes.x;
        int i2 = attributes.y;
        Rect rectA0Z = AbstractC36435HSq.A0Z(i, i2, i + ((ViewGroup.LayoutParams) attributes).width, ((ViewGroup.LayoutParams) attributes).height + i2);
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        accessibilityNodeInfoCompat.A02.getBoundsInScreen(rectA0Y);
        return rectA0Z.equals(rectA0Y);
    }

    public static boolean A03(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        View view2;
        Integer numA00;
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        if (accessibilityNodeInfo.isVisibleToUser()) {
            if (!accessibilityNodeInfo.isClickable() && !accessibilityNodeInfo.isLongClickable() && !accessibilityNodeInfo.isFocusable()) {
                List listA06 = accessibilityNodeInfoCompat.A06();
                AnonymousClass066.A00(listA06);
                if (!listA06.contains(16) && !listA06.contains(32) && !listA06.contains(1)) {
                    View view3 = (View) view.getParentForAccessibility();
                    if (view3 != null) {
                        if (!accessibilityNodeInfo.isScrollable()) {
                            List listA062 = accessibilityNodeInfoCompat.A06();
                            AnonymousClass066.A00(listA062);
                            if (listA062.contains(4096) || listA062.contains(Integer.valueOf(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED)) || (((view2 = (View) view3.getParentForAccessibility()) != null && C2KC.A00(view2) == C0RG.A1O) || (numA00 = C2KC.A00(view3)) == C0RG.A1G || numA00 == C0RG.A0j || numA00 == C0RG.A0O || numA00 == C0RG.A0P)) {
                            }
                        }
                        if (A04(view, accessibilityNodeInfoCompat)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0028 A[Catch: all -> 0x008a, TryCatch #1 {all -> 0x008a, blocks: (B:65:0x0016, B:69:0x0020, B:74:0x0034, B:76:0x003c, B:78:0x0042, B:80:0x004c, B:71:0x0028, B:73:0x002c, B:84:0x0059, B:86:0x005f, B:96:0x0084, B:87:0x0068, B:89:0x0073, B:91:0x0079, B:94:0x0080), top: B:108:0x0016, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AutoCloseable c20540q4;
        boolean z = false;
        if (Systrace.A0F(1L)) {
            c20540q4 = new C20540q4();
            AbstractC19600oL.A01("AccessibilityEvaluationUtil.isSpeakingNode");
        } else {
            c20540q4 = AbstractC19600oL.A00;
        }
        try {
            int importantForAccessibility = view.getImportantForAccessibility();
            if (importantForAccessibility != 4 && (importantForAccessibility != 2 || accessibilityNodeInfoCompat.A02.getChildCount() > 0)) {
                AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                if (accessibilityNodeInfo.isCheckable() || (accessibilityNodeInfo.getCollectionInfo() == null && (!TextUtils.isEmpty(accessibilityNodeInfoCompat.A05()) || !TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription())))) {
                    z = true;
                    break;
                }
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null) {
                        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
                        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat2.A02;
                        childAt.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo2);
                        if (accessibilityNodeInfo2.isVisibleToUser() && !A03(childAt, accessibilityNodeInfoCompat2) && A04(childAt, accessibilityNodeInfoCompat2)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            c20540q4.close();
            return z;
        } catch (Throwable th) {
            try {
                c20540q4.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }
}
