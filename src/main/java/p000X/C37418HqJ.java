package p000X;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import java.util.List;

/* renamed from: X.HqJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37418HqJ extends C4Ev {
    public final Rect A00;
    public final String A01;
    public final /* synthetic */ TokenizedAutoCompleteTextView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37418HqJ(Rect rect, TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView, TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView2, String str) {
        super(tokenizedAutoCompleteTextView2);
        this.A02 = tokenizedAutoCompleteTextView;
        this.A00 = rect;
        this.A01 = str;
    }

    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        return this.A00.contains((int) f, (int) f2) ? 1 : Integer.MIN_VALUE;
    }

    @Override // p000X.C4Ev
    public void A0h(AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setContentDescription(this.A01);
    }

    @Override // p000X.C4Ev
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        Rect rect = this.A00;
        if (rect.isEmpty()) {
            rect = new Rect(0, 0, 1, 1);
        }
        accessibilityNodeInfoCompat.A02.setBoundsInParent(rect);
        String str = this.A01;
        if (str == null) {
            str = "";
        }
        accessibilityNodeInfoCompat.A0E(str);
        accessibilityNodeInfoCompat.A08(16);
        accessibilityNodeInfoCompat.A0L(true);
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        C18N.A1S(list, 1);
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) {
        if (i != 1) {
            return false;
        }
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A02;
        if (tokenizedAutoCompleteTextView.A0C.intValue() == 1) {
            TokenizedAutoCompleteTextView.A09(tokenizedAutoCompleteTextView);
            tokenizedAutoCompleteTextView.setText((CharSequence) null);
        }
        return true;
    }
}
