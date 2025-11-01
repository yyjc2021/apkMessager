package p000X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.util.ArrayDeque;

/* renamed from: X.2Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC49542Gf {
    public static View A00(View view) {
        ArrayDeque arrayDeque = new ArrayDeque();
        do {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (true) {
                    childCount--;
                    if (childCount < 0) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt != null) {
                        arrayDeque.addFirst(childAt);
                    }
                }
            }
            if (arrayDeque.isEmpty()) {
                return null;
            }
            view = (View) arrayDeque.removeFirst();
        } while (!A09(view));
        return view;
    }

    public static View A01(View view) {
        boolean z;
        int importantForAccessibility;
        ArrayDeque arrayDeque = new ArrayDeque();
        do {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (true) {
                    childCount--;
                    if (childCount < 0) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt != null) {
                        arrayDeque.addFirst(childAt);
                    }
                }
            }
            if (arrayDeque.isEmpty()) {
                return null;
            }
            view = (View) arrayDeque.removeFirst();
            if (view == null || (importantForAccessibility = view.getImportantForAccessibility()) == 2 || importantForAccessibility == 4) {
                z = false;
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (!(parent instanceof View)) {
                        try {
                            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
                            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                            if (!AbstractC41980JtB.A02(view, accessibilityNodeInfoCompat) || accessibilityNodeInfo.getChildCount() <= 0) {
                                if (!accessibilityNodeInfo.isVisibleToUser() || (!AbstractC41980JtB.A03(view, accessibilityNodeInfoCompat) ? !(accessibilityNodeInfo.getCollectionInfo() != null || ((TextUtils.isEmpty(accessibilityNodeInfoCompat.A05()) && TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription())) || AbstractC41980JtB.A01(view))) : !(accessibilityNodeInfo.getChildCount() > 0 && !AbstractC41980JtB.A04(view, accessibilityNodeInfoCompat)))) {
                                    break;
                                }
                                z = true;
                            }
                        } catch (IllegalArgumentException | NullPointerException unused) {
                        }
                    } else {
                        if (((View) parent).getImportantForAccessibility() == 4) {
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
                z = false;
            }
        } while (!z);
        return view;
    }

    public static StringBuilder A02(CharSequence... charSequenceArr) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (CharSequence charSequence : charSequenceArr) {
            A08(charSequence, sbA0k, true);
        }
        return sbA0k;
    }

    public static void A03(View view) {
        if (view == null || !AbstractC879047q.A00(view.getContext())) {
            return;
        }
        view.sendAccessibilityEvent(4194304);
        try {
            view.performAccessibilityAction(64, null);
        } catch (NullPointerException unused) {
        }
    }

    public static void A04(View view, int i) {
        if (AbstractC879047q.A01(view.getContext(), true)) {
            view.setImportantForAccessibility(i);
        }
    }

    public static void A05(View view, long j) {
        if (view != null) {
            view.postDelayed(new RunnableC42898KQb(view), j);
        }
    }

    public static void A06(final View view, long j) {
        if (view != null) {
            if (j < 500) {
                j = 500;
            }
            view.postDelayed(new Runnable() { // from class: X.3W7
                public static final String __redex_internal_original_name = "ViewAccessibilityHelper$2";

                @Override // java.lang.Runnable
                public void run() {
                    AbstractC49542Gf.A03(view);
                }
            }, j);
        }
    }

    public static void A07(View view, CharSequence charSequence) {
        ViewParent parent;
        if (!AbstractC879047q.A01(view.getContext(), false) || (parent = view.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        if (charSequence != null) {
            accessibilityEventObtain.getText().add(charSequence);
            accessibilityEventObtain.setContentDescription(null);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }

    public static void A08(CharSequence charSequence, StringBuilder sb, boolean z) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (z && !TextUtils.isEmpty(sb)) {
            sb.append(',');
            sb.append(' ');
        }
        sb.append(charSequence);
    }

    public static boolean A09(View view) {
        if (view == null) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        try {
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            return accessibilityNodeInfoObtain.isAccessibilityFocused();
        } catch (NullPointerException unused) {
            return false;
        }
    }
}
