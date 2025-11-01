package p000X;

import android.text.SpanWatcher;
import android.text.Spannable;

/* renamed from: X.JyD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42132JyD implements SpanWatcher {
    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if (obj instanceof C42161Jyg) {
            spannable.setSpan(new C37199HkH(), i + 1, i2, 33);
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if (obj instanceof C42161Jyg) {
            for (Object obj2 : spannable.getSpans(i, i2, C37199HkH.class)) {
                spannable.removeSpan(obj2);
            }
        }
    }
}
