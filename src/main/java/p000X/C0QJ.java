package p000X;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.0QJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0QJ {
    public static final C0QJ A0A;
    public static final C0QJ A0E;
    public static final C0QJ A0F;
    public static final C0QJ A0G;
    public static final C0QJ A0J;
    public static final C0QJ A0K;
    public static final C0QJ A0M;
    public static final C0QJ A0P;
    public static final C0QJ A0Q;
    public static final C0QJ A0R;
    public static final C0QJ A0S;
    public static final C0QJ A0U;
    public static final C0QJ A0a;
    public static final C0QJ A0g;
    public static final C0QJ A0k;
    public static final C0QJ A0l;
    public final int A00;
    public final InterfaceC11810Vv A01;
    public final Class A02;
    public final Object A03;
    public static final C0QJ A0I = new C0QJ(1, (CharSequence) null);
    public static final C0QJ A06 = new C0QJ(2, (CharSequence) null);
    public static final C0QJ A0f = new C0QJ(4, (CharSequence) null);
    public static final C0QJ A07 = new C0QJ(8, (CharSequence) null);
    public static final C0QJ A08 = new C0QJ(16, (CharSequence) null);
    public static final C0QJ A0L = new C0QJ(32, (CharSequence) null);
    public static final C0QJ A04 = new C0QJ(64, (CharSequence) null);
    public static final C0QJ A05 = new C0QJ(128, (CharSequence) null);
    public static final C0QJ A0N = new C0QJ(C0QK.class, 256);
    public static final C0QJ A0V = new C0QJ(C0QK.class, 512);
    public static final C0QJ A0O = new C0QJ(C0QL.class, 1024);
    public static final C0QJ A0W = new C0QJ(C0QL.class, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
    public static final C0QJ A0Z = new C0QJ(4096, (CharSequence) null);
    public static final C0QJ A0X = new C0QJ(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, (CharSequence) null);
    public static final C0QJ A0B = new C0QJ(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, (CharSequence) null);
    public static final C0QJ A0T = new C0QJ(Constants.LOAD_RESULT_PGO, (CharSequence) null);
    public static final C0QJ A0C = new C0QJ(65536, (CharSequence) null);
    public static final C0QJ A0h = new C0QJ(C0QM.class, 131072);
    public static final C0QJ A0H = new C0QJ(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, (CharSequence) null);
    public static final C0QJ A09 = new C0QJ(Constants.LOAD_RESULT_WITH_VDEX_ODEX, (CharSequence) null);
    public static final C0QJ A0D = new C0QJ(Constants.LOAD_RESULT_NEED_REOPTIMIZATION, (CharSequence) null);
    public static final C0QJ A0i = new C0QJ(C0QN.class, 2097152);
    public static final C0QJ A0j = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen);
    public static final C0QJ A0d = new C0QJ(null, null, C0QO.class, AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition);
    public static final C0QJ A0e = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp);
    public static final C0QJ A0b = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft);
    public static final C0QJ A0Y = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown);
    public static final C0QJ A0c = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight);

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2 = null;
        A0S = new C0QJ(null, null, null, i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp);
        A0P = new C0QJ(null, null, null, i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown);
        A0Q = new C0QJ(null, null, null, i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft);
        if (i >= 29) {
            accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
        }
        A0R = new C0QJ(null, null, null, accessibilityAction2, R.id.accessibilityActionPageRight);
        A0A = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick);
        A0g = new C0QJ(null, null, C0QP.class, AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress);
        A0M = new C0QJ(null, null, C0QQ.class, AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow);
        A0l = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip);
        A0J = new C0QJ(null, null, null, AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip);
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3 = null;
        A0U = new C0QJ(null, null, null, i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold);
        if (i >= 30) {
            accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        }
        A0K = new C0QJ(null, null, null, accessibilityAction3, R.id.accessibilityActionImeEnter);
        A0G = new C0QJ(null, null, null, i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart);
        A0F = new C0QJ(null, null, null, i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop);
        if (i >= 32) {
            accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
        }
        A0E = new C0QJ(null, null, null, accessibilityAction, R.id.accessibilityActionDragCancel);
        int i2 = Build.VERSION.SDK_INT;
        A0k = new C0QJ(null, null, null, i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions);
        A0a = new C0QJ(null, null, null, i2 >= 34 ? C0QI.A00() : null, R.id.accessibilityActionScrollInDirection);
    }

    public C0QJ(int i, CharSequence charSequence) {
        this(null, charSequence, null, null, i);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C0QJ) && this.A03.equals(((C0QJ) obj).A03);
    }

    public int hashCode() {
        return this.A03.hashCode();
    }

    public String toString() {
        String strA00 = AccessibilityNodeInfoCompat.A00(this.A00);
        if (strA00.equals("ACTION_UNKNOWN")) {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) this.A03;
            if (accessibilityAction.getLabel() != null) {
                strA00 = accessibilityAction.getLabel().toString();
            }
        }
        return AbstractC10760Rg.A0Z("AccessibilityActionCompat: ", strA00);
    }

    public C0QJ(InterfaceC11810Vv interfaceC11810Vv, CharSequence charSequence, Class cls, Object obj, int i) {
        this.A00 = i;
        this.A01 = interfaceC11810Vv;
        this.A03 = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i, charSequence) : obj;
        this.A02 = cls;
    }

    public C0QJ(Class cls, int i) {
        this(null, null, cls, null, i);
    }
}
