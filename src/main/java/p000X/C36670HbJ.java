package p000X;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.rendercore.text.RCTextView;
import java.util.List;

/* renamed from: X.HbJ */
/* loaded from: classes8.dex */
public final class C36670HbJ extends C4Ev {
    public C0U5 A00;
    public final /* synthetic */ RCTextView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36670HbJ(RCTextView rCTextView) {
        super(rCTextView);
        this.A01 = rCTextView;
        rCTextView.setFocusable(false);
        rCTextView.setImportantForAccessibility(1);
    }

    @Override // p000X.C0U5
    public void A0U(View view, AccessibilityEvent accessibilityEvent) {
        super.A0U(view, accessibilityEvent);
        RCTextView rCTextView = this.A01;
        if (TextUtils.isEmpty(rCTextView.A0F)) {
            return;
        }
        accessibilityEvent.getText().add(RCTextView.A03(rCTextView));
    }

    @Override // p000X.C4Ev, p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.A0Z(view, accessibilityNodeInfoCompat);
        CharSequence charSequenceA03 = RCTextView.A03((RCTextView) view);
        if (!TextUtils.isEmpty(charSequenceA03)) {
            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
            accessibilityNodeInfo.setText(charSequenceA03);
            accessibilityNodeInfoCompat.A08(256);
            accessibilityNodeInfoCompat.A08(512);
            accessibilityNodeInfo.setMovementGranularities(31);
            accessibilityNodeInfoCompat.A08(131072);
        }
        C0U5 c0u5 = this.A00;
        if (c0u5 != null) {
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
        }
    }

    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        RCTextView rCTextView = this.A01;
        CharSequence charSequence = rCTextView.A0F;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            int i = 0;
            while (true) {
                ClickableSpan[] clickableSpanArr = rCTextView.A0K;
                if (i >= clickableSpanArr.length) {
                    break;
                }
                ClickableSpan clickableSpan = clickableSpanArr[i];
                int spanStart = spanned.getSpanStart(clickableSpan);
                int spanEnd = spanned.getSpanEnd(clickableSpan);
                int iA01 = RCTextView.A01(rCTextView, (int) f, (int) f2);
                if (iA01 >= spanStart && iA01 <= spanEnd) {
                    return i;
                }
                i++;
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // p000X.C4Ev
    public void A0g(int i, boolean z) {
        RCTextView rCTextView = this.A01;
        if (rCTextView.A0K[i] instanceof AbstractC37168Hjm) {
            rCTextView.invalidate();
        }
    }

    @Override // p000X.C4Ev
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        RCTextView rCTextView = this.A01;
        CharSequence charSequence = rCTextView.A0F;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            ClickableSpan[] clickableSpanArr = rCTextView.A0K;
            if (clickableSpanArr == null || i >= clickableSpanArr.length) {
                AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                accessibilityNodeInfo.setText("");
                accessibilityNodeInfo.setBoundsInParent(rectA0Y);
                return;
            }
            ClickableSpan clickableSpan = clickableSpanArr[i];
            int spanStart = spanned.getSpanStart(clickableSpan);
            int spanEnd = spanned.getSpanEnd(clickableSpan);
            int lineForOffset = rCTextView.A0B.getLineForOffset(spanStart);
            int lineForOffset2 = rCTextView.A0B.getLineForOffset(spanEnd);
            Path pathA0W = AbstractC36435HSq.A0W();
            RectF rectFA0a = AbstractC36435HSq.A0a();
            rCTextView.A0B.getSelectionPath(spanStart, lineForOffset == lineForOffset2 ? spanEnd : rCTextView.A0B.getLineVisibleEnd(lineForOffset), pathA0W);
            pathA0W.computeBounds(rectFA0a, true);
            rectFA0a.offset(rCTextView.A01, rCTextView.A02);
            rectFA0a.round(rectA0Y);
            AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.A02;
            accessibilityNodeInfo2.setBoundsInParent(rectA0Y);
            accessibilityNodeInfoCompat.A0L(true);
            accessibilityNodeInfo2.setFocusable(true);
            accessibilityNodeInfo2.setEnabled(true);
            accessibilityNodeInfo2.setVisibleToUser(true);
            accessibilityNodeInfo2.setText(spanned.subSequence(spanStart, spanEnd));
            accessibilityNodeInfoCompat.A0C("android.widget.Button");
            if (clickableSpan instanceof AbstractC37168Hjm) {
                AbstractC37168Hjm abstractC37168Hjm = (AbstractC37168Hjm) clickableSpan;
                String str = abstractC37168Hjm.A00;
                String str2 = abstractC37168Hjm.A01;
                if (str2 == null) {
                    str2 = "Link";
                }
                if (str != null) {
                    accessibilityNodeInfoCompat.A0E(str);
                }
                JFB.A00(rCTextView.getContext(), null, accessibilityNodeInfoCompat, str2);
            }
        }
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        ClickableSpan[] clickableSpanArr = this.A01.A0K;
        if (clickableSpanArr != null) {
            int length = clickableSpanArr.length;
            for (int i = 0; i < length; i++) {
                C18N.A1S(list, i);
            }
        }
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) {
        if (i2 != 16) {
            return false;
        }
        RCTextView rCTextView = this.A01;
        rCTextView.A0K[i].onClick(rCTextView);
        return true;
    }
}
