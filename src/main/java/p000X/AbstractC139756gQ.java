package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139756gQ {
    @NeverInline
    public static final String A00(Context context, int i) {
        C24750yX.A0G(context, 0);
        if (i <= 0) {
            return "";
        }
        if (i <= 99) {
            return String.valueOf(i);
        }
        String string = context.getString(2132019064, AnonymousClass001.A1Z(99));
        C24750yX.A0C(string);
        return string;
    }
}
