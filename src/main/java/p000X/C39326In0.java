package p000X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.textfield.TextInputLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.In0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39326In0 extends C37399Hpr {
    public final /* synthetic */ C39325Imz A00;

    public C39326In0(C39325Imz c39325Imz, TextInputLayout textInputLayout) {
        this.A00 = c39325Imz;
        ((C37399Hpr) this).A00 = textInputLayout;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C0U5
    public void A0U(View view, AccessibilityEvent accessibilityEvent) {
        super.A0U(view, accessibilityEvent);
        C39325Imz c39325Imz = this.A00;
        TextInputLayout textInputLayout = ((JSG) c39325Imz).A02;
        EditText editText = textInputLayout.A0V;
        if (!(editText instanceof AutoCompleteTextView)) {
            throw AnonymousClass001.A0T("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        if (accessibilityEvent.getEventType() == 1 && c39325Imz.A06.isTouchExplorationEnabled() && textInputLayout.A0V.getKeyListener() == null) {
            C39325Imz.A01(autoCompleteTextView, c39325Imz);
        }
    }

    @Override // p000X.C37399Hpr, p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.A0Z(view, accessibilityNodeInfoCompat);
        if (((JSG) this.A00).A02.A0V.getKeyListener() == null) {
            accessibilityNodeInfoCompat.A0C(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }
}
