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

/* renamed from: X.HqL */
/* loaded from: classes8.dex */
public class C37420HqL extends C4Ev {
    public static int A04;
    public View A00;
    public List A01;
    public boolean A02;
    public Spanned A03;

    public static void A00(C37420HqL c37420HqL) {
        ClickableSpan[] clickableSpanArr;
        Integer numA00;
        AbstractC30254EFd abstractC30254EFd;
        String str;
        InterfaceC89924Hk interfaceC89924Hk = (InterfaceC89924Hk) c37420HqL.A00;
        if (interfaceC89924Hk.getText() == c37420HqL.A03 || !(interfaceC89924Hk.getText() instanceof Spanned)) {
            return;
        }
        c37420HqL.A03 = (Spanned) interfaceC89924Hk.getText();
        List list = c37420HqL.A01;
        list.clear();
        Spanned spanned = c37420HqL.A03;
        if (spanned != null) {
            if (c37420HqL.A02) {
                C40814JTp c40814JTp = new C40814JTp();
                c40814JTp.A04 = spanned.toString();
                c40814JTp.A01 = 0;
                c40814JTp.A00 = c37420HqL.A03.length();
                c40814JTp.A05 = true;
                list.add(c40814JTp);
            }
            int length = c37420HqL.A03.length();
            InterfaceC89924Hk interfaceC89924Hk2 = (InterfaceC89924Hk) c37420HqL.A00;
            if (!(interfaceC89924Hk2.getText() instanceof Spanned) || (clickableSpanArr = (ClickableSpan[]) ((Spanned) interfaceC89924Hk2.getText()).getSpans(0, length, ClickableSpan.class)) == null) {
                return;
            }
            for (ClickableSpan clickableSpan : clickableSpanArr) {
                int spanStart = c37420HqL.A03.getSpanStart(clickableSpan);
                int spanEnd = c37420HqL.A03.getSpanEnd(clickableSpan);
                C40814JTp c40814JTp2 = new C40814JTp();
                if (!(clickableSpan instanceof AbstractC30254EFd) || (str = (abstractC30254EFd = (AbstractC30254EFd) clickableSpan).A00) == null) {
                    c40814JTp2.A04 = c37420HqL.A03.subSequence(spanStart, spanEnd).toString();
                } else {
                    c40814JTp2.A04 = str;
                    String str2 = abstractC30254EFd.A01;
                    if (str2 != null) {
                        numA00 = AbstractC41809Jo2.A00(str2);
                    }
                    c40814JTp2.A03 = numA00;
                    c40814JTp2.A01 = spanStart;
                    c40814JTp2.A00 = spanEnd;
                    c40814JTp2.A05 = false;
                    c40814JTp2.A02 = clickableSpan;
                    list.add(c40814JTp2);
                }
                numA00 = C0RG.A01;
                c40814JTp2.A03 = numA00;
                c40814JTp2.A01 = spanStart;
                c40814JTp2.A00 = spanEnd;
                c40814JTp2.A05 = false;
                c40814JTp2.A02 = clickableSpan;
                list.add(c40814JTp2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        ClickableSpan[] clickableSpanArr;
        List list = this.A01;
        if (list.isEmpty()) {
            return -1;
        }
        InterfaceC89924Hk interfaceC89924Hk = (InterfaceC89924Hk) this.A00;
        if (!(interfaceC89924Hk.getText() instanceof Spanned)) {
            return -1;
        }
        float totalPaddingLeft = (f - interfaceC89924Hk.getTotalPaddingLeft()) + r1.getScrollX();
        float totalPaddingTop = (f2 - interfaceC89924Hk.getTotalPaddingTop()) + r1.getScrollY();
        Layout layout = interfaceC89924Hk.getLayout();
        if (layout != null) {
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) totalPaddingTop), totalPaddingLeft);
            InterfaceC89924Hk interfaceC89924Hk2 = (InterfaceC89924Hk) this.A00;
            if ((interfaceC89924Hk2.getText() instanceof Spanned) && (clickableSpanArr = (ClickableSpan[]) ((Spanned) interfaceC89924Hk2.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class)) != null && clickableSpanArr.length != 0) {
                Spanned spanned = (Spanned) interfaceC89924Hk.getText();
                int spanStart = spanned.getSpanStart(clickableSpanArr[0]);
                int spanEnd = spanned.getSpanEnd(clickableSpanArr[0]);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C40814JTp c40814JTp = (C40814JTp) list.get(i);
                    if (c40814JTp.A01 == spanStart && c40814JTp.A00 == spanEnd) {
                        return i;
                    }
                }
            }
        }
        return A04;
    }

    @Override // p000X.C4Ev
    public void A0h(AccessibilityEvent accessibilityEvent, int i) {
        String str;
        C40814JTp c40814JTpA0p = A0p(i);
        String str2 = "";
        if (c40814JTpA0p != null && (str = c40814JTpA0p.A04) != null) {
            str2 = str;
        }
        accessibilityEvent.setContentDescription(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4Ev
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        Rect rect;
        InterfaceC89924Hk interfaceC89924Hk;
        Layout layout;
        C40814JTp c40814JTpA0p = A0p(i);
        if (c40814JTpA0p != null) {
            boolean z = c40814JTpA0p.A05;
            View view = this.A00;
            if (z || (layout = (interfaceC89924Hk = (InterfaceC89924Hk) view).getLayout()) == null) {
                rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            } else {
                rect = AbstractC36435HSq.A0Y();
                int length = layout.getText().length();
                double d = c40814JTpA0p.A01;
                double d2 = c40814JTpA0p.A00;
                if (d >= 0.0d && d2 >= 0.0d) {
                    double d3 = length;
                    if (d <= d3 && d2 <= d3) {
                        double primaryHorizontal = layout.getPrimaryHorizontal((int) d);
                        AbstractC36435HSq.A0U().setTextSize(interfaceC89924Hk.getTextSize());
                        int iA07 = c40814JTpA0p.A04 != null ? AbstractC36435HSq.A07(r15.measureText(r14)) : 0;
                        int lineForOffset = layout.getLineForOffset((int) d);
                        boolean z2 = lineForOffset != layout.getLineForOffset((int) d2);
                        layout.getLineBounds(lineForOffset, rect);
                        int scrollY = view.getScrollY() + interfaceC89924Hk.getTotalPaddingTop();
                        rect.top += scrollY;
                        rect.bottom += scrollY;
                        int totalPaddingLeft = (int) (rect.left + ((primaryHorizontal + interfaceC89924Hk.getTotalPaddingLeft()) - view.getScrollX()));
                        rect.left = totalPaddingLeft;
                        rect = AbstractC36435HSq.A0Z(totalPaddingLeft, rect.top, z2 ? rect.right : totalPaddingLeft + iA07, rect.bottom);
                    }
                }
            }
            if (!rect.isEmpty()) {
                String str = c40814JTpA0p.A04;
                String str2 = str != null ? str : "";
                AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                accessibilityNodeInfo.setText(str2);
                accessibilityNodeInfoCompat.A08(16);
                accessibilityNodeInfo.setBoundsInParent(rect);
                Integer num = c40814JTpA0p.A03;
                if (num != null) {
                    C2KC.A03(accessibilityNodeInfoCompat, num);
                    return;
                }
                return;
            }
        }
        accessibilityNodeInfoCompat.A0E("");
        accessibilityNodeInfoCompat.A02.setBoundsInParent(new Rect(0, 0, 1, 1));
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        A00(this);
        int size = this.A01.size();
        for (int i = 0; i < size; i++) {
            C18N.A1S(list, i);
        }
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) {
        C40814JTp c40814JTpA0p;
        ClickableSpan clickableSpan;
        if (i2 != 16 || (c40814JTpA0p = A0p(i)) == null || (clickableSpan = c40814JTpA0p.A02) == null) {
            return false;
        }
        clickableSpan.onClick(this.A00);
        A0e(i);
        A0f(i, 1);
        return true;
    }

    public C40814JTp A0p(int i) {
        if (i < 0) {
            return null;
        }
        List list = this.A01;
        if (i < list.size()) {
            return (C40814JTp) list.get(i);
        }
        return null;
    }
}
