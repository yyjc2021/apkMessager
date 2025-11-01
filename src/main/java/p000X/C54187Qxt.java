package p000X;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableString;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qxt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54187Qxt implements InterfaceC55783RpX {
    public InterfaceC55507RjY A00;
    public C54146Qx8 A01;

    @Override // p000X.InterfaceC55783RpX
    public /* bridge */ /* synthetic */ Object BAr() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55783RpX
    public boolean BQE(C53700QYb c53700QYb, CharSequence charSequence, int i, int i2) {
        if (!C18O.A1T(c53700QYb.A02 & 4)) {
            if (this.A01 == null) {
                Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                C54146Qx8 c54146Qx8 = new C54146Qx8();
                c54146Qx8.A01 = false;
                c54146Qx8.A00 = spannableString;
                this.A01 = c54146Qx8;
            }
            C51403Osa c51403Osa = new C51403Osa();
            c51403Osa.A01 = new Paint.FontMetricsInt();
            c51403Osa.A03 = (short) -1;
            ((AbstractC51369Orp) c51403Osa).A00 = 1.0f;
            c51403Osa.A02 = c53700QYb;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01.setSpan(c51403Osa, i, i2, 33);
        }
        return true;
    }
}
