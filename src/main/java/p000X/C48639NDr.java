package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.NDr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48639NDr {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C48250Mxy A07;

    public static C48702NLo A00(C48639NDr c48639NDr) {
        return (C48702NLo) c48639NDr.A04.get();
    }

    public static String A01(ImmutableList immutableList, String str) {
        if (str == null) {
            return "";
        }
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (str.contains(strA0h)) {
                return strA0h;
            }
        }
        return "";
    }
}
