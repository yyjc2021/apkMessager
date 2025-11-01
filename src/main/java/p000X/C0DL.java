package p000X;

import android.text.TextUtils;
import android.util.Pair;

/* renamed from: X.0DL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DL extends Pair {
    public static final C0DL A00 = new C0DL("", "");

    public static C0DL A00(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? A00 : new C0DL(str, str2);
    }
}
