package p000X;

import android.os.LocaleList;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Locale;

/* renamed from: X.0Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09460Kw {
    public static final C09460Kw A01 = new C09460Kw(new C09730Mi(new LocaleList(new Locale[0])));
    public final InterfaceC11250Tn A00;

    public static C09460Kw A00(String str) {
        if (str == null || str.isEmpty()) {
            return A01;
        }
        String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return new C09460Kw(new C09730Mi(new LocaleList(localeArr)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C09460Kw) && this.A00.equals(((C09460Kw) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return this.A00.toString();
    }

    public C09460Kw(InterfaceC11250Tn interfaceC11250Tn) {
        this.A00 = interfaceC11250Tn;
    }
}
