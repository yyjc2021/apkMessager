package p000X;

import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.style.SuggestionRangeSpan;
import java.util.Arrays;

/* renamed from: X.7yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170857yK extends Editable.Factory {
    @Override // android.text.Editable.Factory
    public Editable newEditable(final CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return new SpannableStringBuilder(charSequence) { // from class: X.7yL
            @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
            public final /* bridge */ char charAt(int i) {
                return super.charAt(i);
            }

            @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
            public final /* bridge */ int length() {
                return super.length();
            }

            @Override // android.text.SpannableStringBuilder, android.text.Spannable
            public void setSpan(Object obj, int i, int i2, int i3) {
                Object obj2;
                boolean zAreEqual;
                try {
                    if (Build.VERSION.SDK_INT < 33) {
                        if (obj != null) {
                            zAreEqual = C24750yX.areEqual(obj.getClass().getName(), "android.text.style.SuggestionRangeSpan");
                        }
                        super.setSpan(obj, i, i2, i3);
                    }
                    zAreEqual = obj instanceof SuggestionRangeSpan;
                    if (zAreEqual && AnonymousClass050.useSafeSpanEndInTextInputSpec) {
                        i2 = Math.min(i2, length());
                    }
                    super.setSpan(obj, i, i2, i3);
                } catch (IndexOutOfBoundsException e) {
                    String message = e.getMessage();
                    if (obj == null || (obj2 = obj.getClass()) == null) {
                        obj2 = "Unknown";
                    }
                    String str = String.format("%s | span=%s | flags=%d", Arrays.copyOf(C18O.A1a(message, obj2, i3), 3));
                    C24750yX.A0C(str);
                    throw new IndexOutOfBoundsException(str);
                }
            }
        };
    }
}
