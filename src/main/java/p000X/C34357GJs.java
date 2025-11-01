package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;

/* renamed from: X.GJs */
/* loaded from: classes7.dex */
public final class C34357GJs {
    public final C113345Tk A01 = (C113345Tk) C272118f.A01(67132);
    public final C273418w A00 = ECG.A0J();

    public static final SpannableString A00(Resources resources, ClickableSpan clickableSpan, CharSequence charSequence, String str, int i) {
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(charSequence);
        c0dk.A03(" ");
        c0dk.A05(new StyleSpan(0), 18);
        c0dk.A05(new ForegroundColorSpan(i), 18);
        AbstractC165617oR.A15(c0dk, str, clickableSpan, 18);
        c0dk.A01();
        c0dk.A01();
        return c0dk.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A01(EnumC113335Tj enumC113335Tj) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        if (enumC113335Tj == null) {
            interfaceC90164IoA08 = C1CO.A08();
            j = 36876322916729580L;
        } else {
            int iOrdinal = enumC113335Tj.ordinal();
            if (iOrdinal == 5 || iOrdinal == 12) {
                interfaceC90164IoA08 = C1CO.A08();
                j = 36877826154693444L;
            } else if (iOrdinal == 35) {
                interfaceC90164IoA08 = C1CO.A08();
                j = 36877826154758981L;
            } else if (iOrdinal == 39) {
                interfaceC90164IoA08 = C1CO.A08();
                j = 36880841221080093L;
            }
        }
        return C18O.A0l(interfaceC90164IoA08, "", j);
    }
}
