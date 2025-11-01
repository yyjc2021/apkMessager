package p000X;

import android.text.Editable;
import android.text.SpannableStringBuilder;

/* renamed from: X.3wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84713wk extends Editable.Factory {
    public final C0M4 A00;

    public C84713wk(C0M4 c0m4) {
        C24750yX.A0G(c0m4, 1);
        this.A00 = c0m4;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(final CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return new SpannableStringBuilder(charSequence) { // from class: X.3wl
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
                C24750yX.A0G(obj, 0);
                try {
                    super.setSpan(obj, i, i2, i3);
                } catch (IndexOutOfBoundsException e) {
                    C18N.A0I(this.A00.A00).softReport("failed_to_set_span_composer_edit_text", e);
                }
            }
        };
    }
}
