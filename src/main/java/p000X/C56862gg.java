package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.2gg */
/* loaded from: classes2.dex */
public final class C56862gg {
    public C56872gh A00;

    public final DateFormat A00() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A04;
        DateFormat timeInstance = (DateFormat) threadLocal.get();
        if (timeInstance == null) {
            Context context = c56872gh.A00;
            if (context != null) {
                String str = android.text.format.DateFormat.is24HourFormat(context) ? "Hm" : "hm";
                Locale locale = c56872gh.A0G;
                timeInstance = new SimpleDateFormat(android.text.format.DateFormat.getBestDateTimePattern(locale, str), locale);
            } else {
                timeInstance = DateFormat.getTimeInstance(3, c56872gh.A0G);
            }
            threadLocal.set(timeInstance);
        }
        C24750yX.A0F(timeInstance);
        return timeInstance;
    }

    @NeverInline
    public final SimpleDateFormat A01() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A02;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormatA00 = C56872gh.A00(c56872gh);
        simpleDateFormatA00.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMMMd, yyyy"));
        threadLocal.set(simpleDateFormatA00);
        return simpleDateFormatA00;
    }

    @NeverInline
    public final SimpleDateFormat A02() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A03;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormatA00 = C56872gh.A00(c56872gh);
        simpleDateFormatA00.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMMM yyyy"));
        threadLocal.set(simpleDateFormatA00);
        return simpleDateFormatA00;
    }

    @NeverInline
    public final SimpleDateFormat A03() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A05;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEEE", c56872gh.A0G);
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    public final SimpleDateFormat A04() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A06;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        Object objClone = c56872gh.A01().clone();
        if (objClone == null) {
            C24750yX.A0K(objClone, "null cannot be cast to non-null type java.text.SimpleDateFormat");
            throw C0RU.createAndThrow();
        }
        SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) objClone;
        simpleDateFormat2.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMMd"));
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    public final SimpleDateFormat A05() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A08;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        Object objClone = c56872gh.A01().clone();
        if (objClone == null) {
            C24750yX.A0K(objClone, "null cannot be cast to non-null type java.text.SimpleDateFormat");
            throw C0RU.createAndThrow();
        }
        SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) objClone;
        simpleDateFormat2.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMMd, yyyy"));
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    public final SimpleDateFormat A06() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A0A;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormatA00 = C56872gh.A00(c56872gh);
        simpleDateFormatA00.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMM yyyy"));
        threadLocal.set(simpleDateFormatA00);
        return simpleDateFormatA00;
    }

    public final SimpleDateFormat A07() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A0B;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EE", c56872gh.A0G);
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    public final SimpleDateFormat A08() {
        C56872gh c56872gh = this.A00;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) c56872gh.A0C.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormatA00 = C56872gh.A00(c56872gh);
        simpleDateFormatA00.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "EE, MMM d"));
        c56872gh.A0E.set(simpleDateFormatA00);
        return simpleDateFormatA00;
    }

    public final SimpleDateFormat A09() {
        C56872gh c56872gh = this.A00;
        ThreadLocal threadLocal = c56872gh.A0E;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        Object objClone = c56872gh.A01().clone();
        if (objClone == null) {
            C24750yX.A0K(objClone, "null cannot be cast to non-null type java.text.SimpleDateFormat");
            throw C0RU.createAndThrow();
        }
        SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) objClone;
        simpleDateFormat2.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "EEEE, MMMM d"));
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }
}
