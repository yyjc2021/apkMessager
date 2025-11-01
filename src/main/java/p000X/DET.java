package p000X;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.NoSuchElementException;

/* loaded from: classes6.dex */
public final class DET implements InputFilter {
    public final /* synthetic */ C57162hE A00;
    public final /* synthetic */ InterfaceC881248q A01;

    public DET(C57162hE c57162hE, InterfaceC881248q interfaceC881248q) {
        this.A01 = interfaceC881248q;
        this.A00 = c57162hE;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence charSequenceSubSequence;
        int i5;
        StringBuilder sbA0k = null;
        if (charSequence != null && (charSequenceSubSequence = charSequence.subSequence(i, i2)) != null && charSequenceSubSequence.length() != 0) {
            if (i3 == 0) {
                if (charSequenceSubSequence.length() == 0) {
                    throw new NoSuchElementException(AnonymousClass000.A00(34));
                }
                if (C05B.A00(charSequenceSubSequence.charAt(0))) {
                    int length = charSequenceSubSequence.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        if (!C05B.A00(charSequenceSubSequence.charAt(i6))) {
                            return charSequenceSubSequence.subSequence(i6, charSequenceSubSequence.length());
                        }
                    }
                    return "";
                }
            }
            int i7 = 0;
            while (true) {
                if (i7 >= charSequenceSubSequence.length()) {
                    break;
                }
                if (AbstractC18130li.A04("\\*+^@", charSequenceSubSequence.charAt(i7), 0) >= 0) {
                    InterfaceC881248q interfaceC881248q = this.A01;
                    C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                    C57162hE c57162hE = this.A00;
                    String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132025027);
                    C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6AgU, 253781501, c57162hE);
                    if (eventTrigger != null) {
                        C26826CkB c26826CkB = new C26826CkB();
                        c26826CkB.A00 = strA08;
                        AbstractC22352AkD.A1J(eventTrigger, c26826CkB);
                    }
                    sbA0k = AnonymousClass001.A0k();
                    int length2 = charSequenceSubSequence.length();
                    for (int i8 = 0; i8 < length2; i8++) {
                        char cCharAt = charSequenceSubSequence.charAt(i8);
                        while (true) {
                            if (i5 >= "\\*+^@".length()) {
                                sbA0k.append(cCharAt);
                                break;
                            }
                            i5 = "\\*+^@".charAt(i5) != cCharAt ? i5 + 1 : 0;
                        }
                    }
                    if (charSequence instanceof Spanned) {
                        SpannableString spannableString = new SpannableString(sbA0k);
                        TextUtils.copySpansFrom((Spanned) charSequence, i, sbA0k.length(), null, spannableString, 0);
                        return spannableString;
                    }
                } else {
                    i7++;
                }
            }
        }
        return sbA0k;
    }
}
