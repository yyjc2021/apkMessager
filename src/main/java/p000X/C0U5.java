package p000X;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.orca.R;
import java.lang.ref.Reference;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0U5 */
/* loaded from: classes.dex */
public class C0U5 {
    public static final View.AccessibilityDelegate A02 = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate A00;
    public final View.AccessibilityDelegate A01;

    public void A0S(View view, int i) {
        this.A01.sendAccessibilityEvent(view, i);
    }

    public void A0T(View view, AccessibilityEvent accessibilityEvent) {
        this.A01.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void A0U(View view, AccessibilityEvent accessibilityEvent) {
        this.A01.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public void A0V(View view, AccessibilityEvent accessibilityEvent) {
        this.A01.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public boolean A0X(View view, AccessibilityEvent accessibilityEvent) {
        return this.A01.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean A0Y(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.A01.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.A01.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.A02);
    }

    public C11780Vs A0a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.A01.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C11780Vs(accessibilityNodeProvider);
        }
        return null;
    }

    public C0U5(View.AccessibilityDelegate accessibilityDelegate) {
        this.A01 = accessibilityDelegate;
        this.A00 = new C0AG(this);
    }

    public boolean A0W(View view, int i, Bundle bundle) {
        Reference reference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(R.id._name_removed__res_0x7f0b163f);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        int i2 = 0;
        while (true) {
            if (i2 >= listEmptyList.size()) {
                break;
            }
            C0QJ c0qj = (C0QJ) listEmptyList.get(i2);
            if (((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getId() == i) {
                InterfaceC11810Vv interfaceC11810Vv = c0qj.A01;
                if (interfaceC11810Vv != null) {
                    Class cls = c0qj.A02;
                    if (cls != null) {
                        try {
                            ((AbstractC11800Vu) cls.getDeclaredConstructor(null).newInstance(null)).A00 = bundle;
                        } catch (Exception e) {
                            Log.e("A11yActionCompat", AbstractC10760Rg.A0Z("Failed to execute command with argument class ViewCommandArgument: ", cls.getName()), e);
                        }
                    }
                    boolean zCgv = interfaceC11810Vv.Cgv(view);
                    if (zCgv) {
                        return zCgv;
                    }
                }
            } else {
                i2++;
            }
        }
        boolean zPerformAccessibilityAction = this.A01.performAccessibilityAction(view, i, bundle);
        if (zPerformAccessibilityAction || i != R.id._name_removed__res_0x7f0b001d || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id._name_removed__res_0x7f0b1640);
        if (sparseArray != null && (reference = (Reference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) reference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            if (text instanceof Spanned) {
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                if (clickableSpanArr != null) {
                    for (ClickableSpan clickableSpan2 : clickableSpanArr) {
                        if (clickableSpan.equals(clickableSpan2)) {
                            clickableSpan.onClick(view);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public C0U5() {
        this(A02);
    }
}
