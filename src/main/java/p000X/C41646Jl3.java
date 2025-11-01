package p000X;

import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Jl3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41646Jl3 {
    public static C40171J3k A00(CharSequence charSequence) {
        int length;
        C40171J3k c40171J3k;
        if (charSequence instanceof Spannable) {
            Spanned spanned = (Spanned) charSequence;
            int selectionStart = Selection.getSelectionStart(spanned);
            if (selectionStart == Selection.getSelectionEnd(spanned)) {
                length = charSequence.length();
                int iMax = 0;
                for (AbstractC37191Hk9 abstractC37191Hk9 : (AbstractC37191Hk9[]) spanned.getSpans(0, charSequence.length(), AbstractC37191Hk9.class)) {
                    int spanStart = spanned.getSpanStart(abstractC37191Hk9);
                    int spanEnd = spanned.getSpanEnd(abstractC37191Hk9);
                    if (spanStart >= selectionStart || spanEnd <= selectionStart) {
                        if (spanStart < selectionStart) {
                            iMax = Math.max(iMax, spanEnd);
                        } else if (spanEnd > selectionStart) {
                            length = Math.min(length, spanStart);
                        }
                    }
                }
                while (iMax < length && AbstractC36437HSs.A1a(spanned, iMax)) {
                    iMax++;
                }
                while (iMax < length - 1 && AbstractC36437HSs.A1a(spanned, length - 1)) {
                    length--;
                }
                c40171J3k = new C40171J3k();
                c40171J3k.A01 = iMax;
            }
            return null;
        }
        length = charSequence.length();
        c40171J3k = new C40171J3k();
        c40171J3k.A01 = 0;
        c40171J3k.A00 = length;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40171J3k;
    }

    public CharSequence A01(CharSequence charSequence) {
        try {
            C40171J3k c40171J3kA00 = A00(charSequence);
            return c40171J3kA00 != null ? charSequence.subSequence(c40171J3kA00.A01, c40171J3kA00.A00) : "";
        } catch (ArrayStoreException | IndexOutOfBoundsException e) {
            C18960nH.A0J("TokenPickerEditableUtil", "Failed to find plain test subsequence near insertion point.", e);
            return "";
        }
    }
}
