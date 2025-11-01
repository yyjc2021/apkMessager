package p000X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130956Dz implements InterfaceC118405he {
    public final Spannable A00;

    @NeverInline
    public C130956Dz(Spannable spannable) {
        if (spannable == null) {
            C2N6.A07(spannable, "text");
            throw C0RU.createAndThrow();
        }
        this.A00 = spannable;
        if (spannable instanceof SpannableStringBuilder) {
            try {
                spannable.hashCode();
            } catch (NullPointerException e) {
                throw new IllegalArgumentException("The given text contains a null span. Due to an Android framework bug, this will cause an exception later down the line.", e);
            }
        }
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130956Dz) && C24750yX.areEqual(this.A00, ((C130956Dz) obj).A00));
    }

    public int hashCode() {
        return C2N6.A04(this.A00, 1);
    }
}
