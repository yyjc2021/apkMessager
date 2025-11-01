package p000X;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jy7 */
/* loaded from: classes8.dex */
public final class C42126Jy7 implements InputFilter {
    public TextView A00;
    public AbstractC52803Pte A01;

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0016, code lost:
    
        if (r1 != 3) goto L40;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.A00;
        if (!textView.isInEditMode()) {
            int iA01 = C53770Qaj.A00().A01();
            if (iA01 != 0) {
                if (iA01 == 1) {
                    if ((i4 != 0 || i3 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i != 0 || i2 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i, i2);
                        }
                        return C53770Qaj.A00().A02(charSequence, 0, charSequence.length(), 0);
                    }
                }
            }
            C53770Qaj c53770QajA00 = C53770Qaj.A00();
            AbstractC52803Pte abstractC52803Pte = this.A01;
            AbstractC52803Pte abstractC52803Pte2 = abstractC52803Pte;
            if (abstractC52803Pte == null) {
                TextView textView2 = this.A00;
                RunnableC37427HqS runnableC37427HqS = new RunnableC37427HqS();
                runnableC37427HqS.A01 = AbstractC93734aB.A1C(textView2);
                runnableC37427HqS.A00 = AbstractC93734aB.A1C(this);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = runnableC37427HqS;
                abstractC52803Pte2 = runnableC37427HqS;
            }
            c53770QajA00.A03(abstractC52803Pte2);
            return charSequence;
        }
        return charSequence;
    }
}
