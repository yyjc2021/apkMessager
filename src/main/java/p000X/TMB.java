package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMB {
    public final /* synthetic */ THA A00;
    public final /* synthetic */ C22I A01;

    public TMB(THA tha, C22I c22i) {
        this.A00 = tha;
        this.A01 = c22i;
    }

    public static void A00(SUi sUi, SUR sur, TMB tmb, Throwable th) {
        tmb.A01(new C56850SYp(sUi, sur, th));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C56850SYp c56850SYp) {
        EnumC56750SUk enumC56750SUk;
        THA tha = this.A00;
        String message = c56850SYp.getMessage();
        if (message == null) {
            message = "Unknown Vesta registration failure";
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = tha.A02;
        int i = tha.A00;
        int i2 = tha.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "vesta_registration_failed");
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "vesta_registration_error", message);
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, message, i, i2);
        C22I c22i = this.A01;
        SUR sur = c56850SYp.exceptionType;
        if (sur == SUR.A0A) {
            SUi sUi = c56850SYp.vestaServiceErrorCode;
            if (sUi == null) {
                enumC56750SUk = EnumC56750SUk.A0A;
            } else {
                int iOrdinal = sUi.ordinal();
                if (iOrdinal == 2) {
                    enumC56750SUk = EnumC56750SUk.A0H;
                } else if (iOrdinal == 3) {
                    enumC56750SUk = EnumC56750SUk.A0B;
                } else if (iOrdinal == 10) {
                    enumC56750SUk = EnumC56750SUk.A07;
                } else if (iOrdinal == 11) {
                    enumC56750SUk = EnumC56750SUk.A0C;
                }
            }
        } else if (sur == SUR.A07) {
            enumC56750SUk = EnumC56750SUk.A08;
        }
        S9I s9i = new S9I();
        s9i.A00 = enumC56750SUk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22i.A05(s9i);
    }
}
