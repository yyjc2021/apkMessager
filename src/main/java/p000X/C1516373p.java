package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.73p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1516373p {
    public final C273418w A06 = C273518x.A00(65574);
    public final C273418w A03 = C273518x.A00(67656);
    public final C273418w A01 = C273318u.A00(69001);
    public final C273418w A04 = C273318u.A00(69007);
    public final C273418w A02 = C273318u.A00(69316);
    public final AtomicBoolean A05 = new AtomicBoolean(false);
    public final C273418w A00 = C273318u.A00(69004);

    @NeverInline
    public static final HT1 A00(C1516373p c1516373p) {
        return (HT1) C273418w.A0D(c1516373p.A06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C9IE A01(InterfaceC162797jO interfaceC162797jO, C1516373p c1516373p, boolean z) throws Resources.NotFoundException {
        C6FS c6fs;
        String str;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36323491905229058L);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72343690399459470L);
        boolean zAcD2 = mobileConfigUnsafeContext.AcD(c1do, 36323491905097985L);
        boolean zA1O = C18P.A1O();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36326622936718519L);
        if (zA1X) {
            String strA0k = AbstractC93744aC.A0k(A00(c1516373p), 2132026121);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strA0k);
            RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(0.89f);
            int length = strA0k.length();
            spannableStringBuilder.setSpan(relativeSizeSpan, 0, length, 33);
            spannableStringBuilder.setSpan(new C1931999m(), 0, length, 33);
            c6fs = C6FS.A0Q;
            str = spannableStringBuilder;
        } else {
            if (AbstractC93754aD.A1Y(c1516373p.A03) || ((z && !zAcD) || mobileConfigUnsafeContext.Ac4(36313274177887116L) || "Interop".equals(((ECS) interfaceC162797jO).mResultSet.getString(0, 3)) || !zAcD2 || (!zAc4 && zA1O))) {
                return null;
            }
            String strA0k2 = AbstractC93744aC.A0k(A00(c1516373p), 2132031392);
            c6fs = C6FS.A1h;
            str = strA0k2;
        }
        return new C9IE(c6fs, str);
    }
}
