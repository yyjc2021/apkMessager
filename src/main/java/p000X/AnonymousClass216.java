package p000X;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.216, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass216 {
    public static final Format A00 = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.US);

    public static final synchronized String A00(long j) {
        String str;
        str = A00.format(new Date(j));
        C24750yX.A0C(str);
        return str;
    }
}
