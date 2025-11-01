package p000X;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DES implements InputFilter {
    public final /* synthetic */ Function2 A00;

    public DES(Function2 function2) {
        this.A00 = function2;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String string = spanned.toString();
        StringBuilder sb = new StringBuilder(string);
        sb.replace(i3, i4, charSequence.toString());
        if (AnonymousClass001.A1U(this.A00.invoke(string, C24750yX.A03(sb)))) {
            return null;
        }
        return spanned.subSequence(i3, i4);
    }
}
