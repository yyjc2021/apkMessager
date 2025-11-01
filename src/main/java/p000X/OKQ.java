package p000X;

import android.content.res.Resources;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class OKQ extends RuntimeException {
    public final String mDefaultErrorMessage;
    public final String mDefaultErrorTitle;
    public final C4YK mPaymentsApiException;

    public OKQ(Resources resources, String str, String str2, Throwable th) {
        super(th.getMessage(), th);
        Throwable thA01 = AbstractC059703u.A01(C79183m8.class, th);
        this.mPaymentsApiException = thA01 != null ? new C4YK(thA01.getMessage(), thA01) : null;
        this.mDefaultErrorMessage = str2 == null ? resources.getString(2132030174) : str2;
        this.mDefaultErrorTitle = str == null ? resources.getString(2132030175) : str;
    }

    public String A00() {
        C4YK c4yk = this.mPaymentsApiException;
        if (c4yk == null) {
            return this.mDefaultErrorMessage;
        }
        Throwable thA01 = AbstractC059703u.A01(C79183m8.class, c4yk);
        Preconditions.checkNotNull(thA01);
        String strA04 = ((C79183m8) thA01).result.A04();
        Throwable thA012 = AbstractC059703u.A01(C79183m8.class, c4yk);
        Preconditions.checkNotNull(thA012);
        C79183m8 c79183m8 = (C79183m8) thA012;
        return strA04 != null ? c79183m8.result.A04() : c79183m8.AnZ().A03().replaceFirst("^\\(\\#\\d+\\)\\s", "");
    }

    public OKQ(Resources resources, String str, String str2) {
        super(str2);
        this.mPaymentsApiException = null;
        this.mDefaultErrorTitle = str == null ? resources.getString(2132030175) : str;
        this.mDefaultErrorMessage = str2;
    }
}
