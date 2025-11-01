package p000X;

import android.graphics.Rect;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: X.5EU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5EU implements TransformationMethod {
    public final C273418w A00;
    public final Locale A01;
    public final boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5EU() {
        String str;
        C273418w c273418wA00 = C273518x.A00(16469);
        this.A00 = c273418wA00;
        String strA01 = ((C1D3) c273418wA00.A00.get()).A01();
        boolean z = false;
        switch (strA01.hashCode()) {
            case 92714369:
                str = "af_ZA";
                if (strA01.equals(str)) {
                    z = true;
                    break;
                }
                break;
            case 94948006:
                str = "cs_CZ";
                if (strA01.equals(str)) {
                }
                break;
            case 95335305:
                str = "da_DK";
                if (strA01.equals(str)) {
                }
                break;
            case 95454463:
                str = "de_DE";
                if (strA01.equals(str)) {
                }
                break;
            case 96586627:
                str = "el_GR";
                if (strA01.equals(str)) {
                }
                break;
            case 96646193:
                str = "en_GB";
                if (strA01.equals(str)) {
                }
                break;
            case 96646644:
                str = "en_US";
                if (strA01.equals(str)) {
                }
                break;
            case 96795103:
                str = "es_ES";
                if (strA01.equals(str)) {
                }
                break;
            case 96795302:
                str = "es_LA";
                if (strA01.equals(str)) {
                }
                break;
            case 97688863:
                str = "fr_FR";
                if (strA01.equals(str)) {
                }
                break;
            case 100042431:
                str = "id_ID";
                if (strA01.equals(str)) {
                }
                break;
            case 100519103:
                str = "it_IT";
                if (strA01.equals(str)) {
                }
                break;
            case 104600620:
                str = "nb_NO";
                if (strA01.equals(str)) {
                }
                break;
            case 106983531:
                str = "pt_BR";
                if (strA01.equals(str)) {
                }
                break;
            case 106983967:
                if (strA01.equals("pt_PT")) {
                }
                break;
            case 108860863:
                str = "ru_RU";
                if (strA01.equals(str)) {
                }
                break;
            case 109486495:
                str = "sk_SK";
                if (strA01.equals(str)) {
                }
                break;
            case 109814190:
                str = "sv_SE";
                if (strA01.equals(str)) {
                }
                break;
            case 110439711:
                str = "tl_PH";
                if (strA01.equals(str)) {
                }
                break;
            case 110618591:
                str = "tr_TR";
                if (strA01.equals(str)) {
                }
                break;
            case 112197572:
                str = "vi_VN";
                if (strA01.equals(str)) {
                }
                break;
        }
        this.A02 = z;
        this.A01 = ((C1D3) this.A00.A00.get()).A04();
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        C24750yX.A0G(charSequence, 0);
        if (!this.A02) {
            return charSequence;
        }
        String upperCase = charSequence.toString().toUpperCase(this.A01);
        C24750yX.A0C(upperCase);
        if (!(charSequence instanceof Spanned)) {
            return upperCase;
        }
        Spanned spanned = (Spanned) charSequence;
        Object[] spans = spanned.getSpans(0, charSequence.length(), Object.class);
        SpannableString spannableString = new SpannableString(upperCase);
        C09U c09uA00 = C09T.A00(spans);
        while (c09uA00.hasNext()) {
            Object next = c09uA00.next();
            spannableString.setSpan(next, spanned.getSpanStart(next), spanned.getSpanEnd(next), spanned.getSpanFlags(next));
        }
        return spannableString;
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
    }
}
