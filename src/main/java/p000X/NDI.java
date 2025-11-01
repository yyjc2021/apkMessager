package p000X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NDI {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static SpannableString A00(String str, String str2) {
        String strA06 = AbstractC29281Ij.A06(System.getProperty(C18M.A00(28)), str, str2);
        SpannableString spannableString = new SpannableString(strA06);
        spannableString.setSpan(new ForegroundColorSpan(-65536), str.length() + 1, strA06.length(), 34);
        return spannableString;
    }

    public static final NDI A01(C45U c45u) {
        NDI ndi = new NDI();
        ndi.A01 = ECG.A0F(66026);
        ndi.A00 = C271818c.A00(131993);
        ndi.A02 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ndi;
    }
}
