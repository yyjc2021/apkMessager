package p000X;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;

/* renamed from: X.HqK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37419HqK extends C4Ev {
    public static int A04;
    public Spanned A00;
    public View A01;
    public List A02;
    public boolean A03;

    private final ClickableSpan[] A00(int i, int i2) {
        InterfaceC44581Kz1 interfaceC44581Kz1 = (InterfaceC44581Kz1) this.A01;
        if (!(interfaceC44581Kz1.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = interfaceC44581Kz1.getText();
        C24750yX.A0K(text, "null cannot be cast to non-null type android.text.Spanned");
        return (ClickableSpan[]) ((Spanned) text).getSpans(i, i2, ClickableSpan.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        int offsetForHorizontal;
        ClickableSpan[] clickableSpanArrA00;
        List list = this.A02;
        if (list.isEmpty()) {
            return -1;
        }
        InterfaceC44581Kz1 interfaceC44581Kz1 = (InterfaceC44581Kz1) this.A01;
        if (!(interfaceC44581Kz1.getText() instanceof Spanned)) {
            return -1;
        }
        float totalPaddingLeft = (f - interfaceC44581Kz1.getTotalPaddingLeft()) + r1.getScrollX();
        float totalPaddingTop = (f2 - interfaceC44581Kz1.getTotalPaddingTop()) + r1.getScrollY();
        Layout layout = interfaceC44581Kz1.getLayout();
        if (layout != null && (clickableSpanArrA00 = A00((offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) totalPaddingTop), totalPaddingLeft)), offsetForHorizontal)) != null && clickableSpanArrA00.length != 0) {
            CharSequence text = interfaceC44581Kz1.getText();
            C24750yX.A0K(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            int spanStart = spanned.getSpanStart(clickableSpanArrA00[0]);
            int spanEnd = spanned.getSpanEnd(clickableSpanArrA00[0]);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C40815JTq c40815JTq = (C40815JTq) list.get(i);
                if (c40815JTq.A01 == spanStart && c40815JTq.A00 == spanEnd) {
                    return i;
                }
            }
        }
        return A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    @Override // p000X.C4Ev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0h(AccessibilityEvent accessibilityEvent, int i) {
        C40815JTq c40815JTq;
        String str;
        if (i >= 0) {
            List list = this.A02;
            c40815JTq = i < list.size() ? (C40815JTq) list.get(i) : null;
        }
        String str2 = "";
        if (c40815JTq != null && (str = c40815JTq.A04) != null) {
            str2 = str;
        }
        accessibilityEvent.setContentDescription(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    @Override // p000X.C4Ev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        C40815JTq c40815JTq;
        Rect rect;
        InterfaceC44581Kz1 interfaceC44581Kz1;
        Layout layout;
        C24750yX.A0G(accessibilityNodeInfoCompat, 1);
        if (i >= 0) {
            List list = this.A02;
            c40815JTq = i < list.size() ? (C40815JTq) list.get(i) : null;
        }
        if (c40815JTq == null) {
            accessibilityNodeInfoCompat.A0E("");
            accessibilityNodeInfoCompat.A02.setBoundsInParent(new Rect(0, 0, 1, 1));
            return;
        }
        boolean z = c40815JTq.A05;
        View view = this.A01;
        if (z || (layout = (interfaceC44581Kz1 = (InterfaceC44581Kz1) view).getLayout()) == null) {
            rect = new Rect(0, 0, view.getWidth(), view.getHeight());
        } else {
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            double d = c40815JTq.A01;
            double d2 = c40815JTq.A00;
            int i2 = (int) d;
            double primaryHorizontal = layout.getPrimaryHorizontal(i2);
            AbstractC36435HSq.A0U().setTextSize(interfaceC44581Kz1.getTextSize());
            int iA07 = AbstractC36435HSq.A07(r14.measureText(c40815JTq.A04));
            int lineForOffset = layout.getLineForOffset(i2);
            boolean z2 = lineForOffset != layout.getLineForOffset((int) d2);
            layout.getLineBounds(lineForOffset, rectA0Y);
            int scrollY = view.getScrollY() + interfaceC44581Kz1.getTotalPaddingTop();
            rectA0Y.top += scrollY;
            rectA0Y.bottom += scrollY;
            int totalPaddingLeft = rectA0Y.left + ((int) ((primaryHorizontal + interfaceC44581Kz1.getTotalPaddingLeft()) - view.getScrollX()));
            rectA0Y.left = totalPaddingLeft;
            int i3 = rectA0Y.top;
            rect = z2 ? AbstractC36435HSq.A0Z(totalPaddingLeft, i3, rectA0Y.right, rectA0Y.bottom) : AbstractC36435HSq.A0Z(totalPaddingLeft, i3, totalPaddingLeft + iA07, rectA0Y.bottom);
        }
        if (rect.isEmpty()) {
            rect.set(0, 0, 1, 1);
        }
        String str = c40815JTq.A04;
        String str2 = str != null ? str : "";
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo.setText(str2);
        accessibilityNodeInfo.setBoundsInParent(rect);
        C2KC.A03(accessibilityNodeInfoCompat, c40815JTq.A03);
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        C24750yX.A0G(list, 0);
        InterfaceC44581Kz1 interfaceC44581Kz1 = (InterfaceC44581Kz1) this.A01;
        if (interfaceC44581Kz1.getText() != this.A00 && (interfaceC44581Kz1.getText() instanceof Spanned)) {
            List list2 = this.A02;
            list2.clear();
            CharSequence text = interfaceC44581Kz1.getText();
            C24750yX.A0K(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            this.A00 = spanned;
            if (spanned == null) {
                throw AnonymousClass001.A0O();
            }
            if (this.A03) {
                C40815JTq c40815JTq = new C40815JTq();
                c40815JTq.A04 = spanned.toString();
                c40815JTq.A01 = 0;
                c40815JTq.A00 = spanned.length();
                c40815JTq.A05 = true;
                list2.add(c40815JTq);
            }
            ClickableSpan[] clickableSpanArrA00 = A00(0, spanned.length());
            if (clickableSpanArrA00 != null) {
                for (ClickableSpan clickableSpan : clickableSpanArrA00) {
                    int spanStart = spanned.getSpanStart(clickableSpan);
                    int spanEnd = spanned.getSpanEnd(clickableSpan);
                    C40815JTq c40815JTq2 = new C40815JTq();
                    c40815JTq2.A04 = AbstractC22356AkH.A0u(spanned, spanStart, spanEnd);
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 0);
                    c40815JTq2.A03 = num;
                    c40815JTq2.A01 = spanStart;
                    c40815JTq2.A00 = spanEnd;
                    c40815JTq2.A05 = false;
                    c40815JTq2.A02 = clickableSpan;
                    list2.add(c40815JTq2);
                }
            }
        }
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            C18N.A1S(list, i);
        }
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) {
        C40815JTq c40815JTq;
        ClickableSpan clickableSpan;
        if (i2 != 16 || i < 0) {
            return false;
        }
        List list = this.A02;
        if (i >= list.size() || (c40815JTq = (C40815JTq) list.get(i)) == null || (clickableSpan = c40815JTq.A02) == null) {
            return false;
        }
        clickableSpan.onClick(this.A01);
        A0e(i);
        A0f(i, 1);
        return true;
    }
}
