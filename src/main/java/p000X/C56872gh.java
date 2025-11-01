package p000X;

import android.content.Context;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.2gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56872gh {
    public final Context A00;
    public final Locale A0G;
    public final ThreadLocal A04 = new ThreadLocal();
    public final ThreadLocal A0D = new ThreadLocal();
    public final ThreadLocal A0H = new ThreadLocal();
    public final ThreadLocal A0I = new ThreadLocal();
    public final ThreadLocal A05 = new ThreadLocal();
    public final ThreadLocal A0B = new ThreadLocal();
    public final ThreadLocal A0J = new ThreadLocal();
    public final ThreadLocal A06 = new ThreadLocal();
    public final ThreadLocal A01 = new ThreadLocal();
    public final ThreadLocal A08 = new ThreadLocal();
    public final ThreadLocal A02 = new ThreadLocal();
    public final ThreadLocal A0E = new ThreadLocal();
    public final ThreadLocal A0C = new ThreadLocal();
    public final ThreadLocal A0F = new ThreadLocal();
    public final ThreadLocal A07 = new ThreadLocal();
    public final ThreadLocal A09 = new ThreadLocal();
    public final ThreadLocal A03 = new ThreadLocal();
    public final ThreadLocal A0A = new ThreadLocal();

    public C56872gh(Context context, Locale locale) {
        this.A0G = locale;
        this.A00 = context;
    }

    public static SimpleDateFormat A00(C56872gh c56872gh) {
        Object objClone = c56872gh.A01().clone();
        C24750yX.A0K(objClone, "null cannot be cast to non-null type java.text.SimpleDateFormat");
        return (SimpleDateFormat) objClone;
    }

    public final DateFormat A01() {
        ThreadLocal threadLocal = this.A0H;
        DateFormat dateInstance = (DateFormat) threadLocal.get();
        if (dateInstance == null) {
            dateInstance = DateFormat.getDateInstance(2, this.A0G);
            threadLocal.set(dateInstance);
            if (dateInstance == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        return dateInstance;
    }
}
