package p000X;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.orca.R;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.Hpr */
/* loaded from: classes8.dex */
public class C37399Hpr extends C0U5 {
    public TextInputLayout A00;

    /* JADX WARN: Removed duplicated region for block: B:87:0x0050  */
    @Override // p000X.C0U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean z;
        TextView textView;
        super.A0Z(view, accessibilityNodeInfoCompat);
        TextInputLayout textInputLayout = this.A00;
        EditText editText = textInputLayout.A0V;
        Editable text = editText != null ? editText.getText() : null;
        CharSequence charSequence = textInputLayout.A0n ? textInputLayout.A0b : null;
        C41918Jrj c41918Jrj = textInputLayout.A1F;
        CharSequence charSequence2 = c41918Jrj.A0G ? c41918Jrj.A0D : null;
        CharSequence charSequenceA0Z = textInputLayout.A0q ? textInputLayout.A0d : null;
        int i = textInputLayout.A08;
        CharSequence contentDescription = (textInputLayout.A0g && textInputLayout.A0h && (textView = textInputLayout.A0W) != null) ? textView.getContentDescription() : null;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean z2 = !zIsEmpty;
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence);
        boolean z3 = textInputLayout.A0o;
        boolean zIsEmpty3 = TextUtils.isEmpty(charSequence2);
        if (zIsEmpty3) {
            z = TextUtils.isEmpty(contentDescription) ? false : true;
        }
        String string = !zIsEmpty2 ? charSequence.toString() : "";
        if (!zIsEmpty) {
            accessibilityNodeInfoCompat.A02.setText(text);
        } else if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfoCompat.A02.setText(string);
            if (!z3 && charSequenceA0Z != null) {
                charSequenceA0Z = AnonymousClass001.A0Z(charSequenceA0Z, ", ", AnonymousClass001.A0n(string));
                accessibilityNodeInfoCompat.A02.setText(charSequenceA0Z);
            }
        } else if (charSequenceA0Z != null) {
            accessibilityNodeInfoCompat.A02.setText(charSequenceA0Z);
        }
        if (!TextUtils.isEmpty(string)) {
            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
            accessibilityNodeInfo.setHintText(string);
            accessibilityNodeInfo.setShowingHintText(!z2);
        }
        if (text == null || text.length() != i) {
            i = -1;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo2.setMaxTextLength(i);
        if (z) {
            if (zIsEmpty3) {
                charSequence2 = contentDescription;
            }
            accessibilityNodeInfo2.setError(charSequence2);
        }
        if (editText != null) {
            editText.setLabelFor(R.id._name_removed__res_0x7f0b16b5);
        }
    }
}
