package p000X;

import android.content.Context;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* renamed from: X.0kK */
/* loaded from: classes.dex */
public final class C17380kK {
    public static final Pattern A03 = Pattern.compile("^[0-9]+L$");
    public final C17410kN A00;
    public final String A01;
    public final Context A02;

    public static C17370kJ A00(C17380kK c17380kK, String str) throws NumberFormatException {
        long j;
        String str2;
        C17410kN c17410kN = c17380kK.A00;
        String strA00 = c17410kN.A00("com.facebook.versioncontrol.revision", str);
        if (strA00 == null) {
            strA00 = "";
        }
        String strA002 = c17410kN.A00("com.facebook.versioncontrol.branch", str);
        if (strA002 == null) {
            strA002 = "";
        }
        String strA003 = c17410kN.A00("com.facebook.build_time", str);
        if (strA003 == null) {
            strA003 = "";
        }
        if (A03.matcher(strA003).matches()) {
            j = Long.parseLong(strA003.substring(0, strA003.length() - 1));
            DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(1, 0, Locale.US);
            dateTimeInstance.setTimeZone(TimeZone.getTimeZone("PST8PDT"));
            str2 = dateTimeInstance.format(new Date(j));
        } else {
            j = 0;
            str2 = "";
        }
        return new C17370kJ(strA00, strA002, j, str2);
    }

    public C17380kK(Context context, C17410kN c17410kN) {
        this.A02 = context;
        if (c17410kN == null) {
            throw new NullPointerException();
        }
        this.A00 = c17410kN;
        this.A01 = context.getPackageName();
    }
}
