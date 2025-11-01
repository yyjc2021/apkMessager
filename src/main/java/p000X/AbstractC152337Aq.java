package p000X;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;

/* renamed from: X.7Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152337Aq implements TextWatcher {
    private void A00(Spannable spannable, int i, int i2) {
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C273418w.A0D(((C1511271k) this).A01);
        if (interfaceC77103i2 != null) {
            interfaceC77103i2.A7d(spannable, -1, i, i2, false);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            int i4 = i + i2;
            InterfaceC873344o[] interfaceC873344oArr = (InterfaceC873344o[]) spannable.getSpans(i, i4, InterfaceC873344o.class);
            if (interfaceC873344oArr.length != 0) {
                C09U c09u = new C09U(interfaceC873344oArr);
                int i5 = i;
                int iMax = i4;
                while (c09u.hasNext()) {
                    Object next = c09u.next();
                    int spanStart = spannable.getSpanStart(next);
                    if (spanStart >= 0 && spanStart < i5) {
                        i5 = spanStart;
                    }
                    iMax = (int) Math.max(iMax, spannable.getSpanEnd(next));
                    spannable.removeSpan(next);
                }
                if (i5 < i) {
                    A00(spannable, i5, i - i5);
                }
                if (i4 < iMax) {
                    A00(spannable, i4, iMax - i4);
                }
            }
            if (i2 != 0) {
                C09U c09uA00 = C09T.A00(spannable.getSpans(i, i4, C79123m0.class));
                while (c09uA00.hasNext()) {
                    spannable.removeSpan(c09uA00.next());
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            C24750yX.A0G(spannable, 0);
            if (i3 >= 1) {
                C1511271k c1511271k = (C1511271k) this;
                if (C273418w.A0D(c1511271k.A01) != null) {
                    A00(spannable, i, i3);
                    ((C1I6) C273418w.A0D(c1511271k.A00)).A01();
                    int i4 = i + i3;
                    int iA00 = C80K.A00(spannable, i, i4, false, true);
                    if (iA00 != -1) {
                        int iA002 = C80K.A00(spannable, iA00 - 8, i, true, false);
                        if (iA002 == -1) {
                            iA002 = iA00;
                        }
                        if (i3 > 2) {
                            iA00 = C80K.A00(spannable, iA00, i4, false, false);
                        }
                        if (iA002 != iA00) {
                            C4G5.A00((C4G5) C273418w.A0D(c1511271k.A02), spannable, iA002, iA00, -1, false);
                        }
                    }
                }
            }
        }
    }
}
