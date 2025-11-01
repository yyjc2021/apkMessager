package p000X;

import android.text.Editable;
import com.facebook.tagging.model.TaggingProfile;

/* renamed from: X.JkN */
/* loaded from: classes8.dex */
public final class C41607JkN {
    public final String A00;
    public final C37164Hji A01;
    public final /* synthetic */ C37164Hji A02;

    public C41607JkN(C37164Hji c37164Hji, C37164Hji c37164Hji2, String str) {
        this.A02 = c37164Hji;
        this.A00 = str;
        this.A01 = c37164Hji2;
    }

    public static boolean A00(Editable editable, C41607JkN c41607JkN, boolean z) {
        int spanStart = editable.getSpanStart(c41607JkN);
        C37164Hji c37164Hji = c41607JkN.A02;
        int iA00 = C37164Hji.A00(editable, c41607JkN, c37164Hji, z);
        if (spanStart != -1 && iA00 != -1 && iA00 >= spanStart && c41607JkN.A00.equals(editable.subSequence(spanStart, iA00).toString())) {
            C37164Hji c37164Hji2 = c41607JkN.A01;
            if (spanStart <= c37164Hji2.BF8(editable) || spanStart == 0 || editable.charAt(spanStart - 1) == ' ' || editable.charAt(spanStart - 1) == '\n' || c37164Hji.A06.A04 == TaggingProfile.Type.PAGE_WHATSAPP_NUMBER) {
                return iA00 >= c37164Hji2.Am6(editable) || z || editable.charAt(iA00) == ' ' || editable.charAt(iA00) == '\n' || c37164Hji.A06.A04 == TaggingProfile.Type.PAGE_WHATSAPP_NUMBER;
            }
        }
        return false;
    }
}
