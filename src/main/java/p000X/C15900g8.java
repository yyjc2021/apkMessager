package p000X;

import java.lang.reflect.Field;

/* renamed from: X.0g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15900g8 extends AbstractC15500fO {
    public static final C09990Nr A01 = C09990Nr.A00("WhatCode");
    public static final C15900g8 A00 = new C15900g8("What", 159, "EXECUTE_TRANSACTION", "android.app.servertransaction.ClientTransaction", true);

    @Override // p000X.AbstractC15500fO
    public Field A03(C17140ji c17140ji, Class cls, String str) {
        return c17140ji.A0O(null, cls, str);
    }

    @Override // p000X.AbstractC15500fO
    public Class A02(C15620fd c15620fd, C17140ji c17140ji) {
        Class cls;
        AnonymousClass066.A00(c15620fd);
        if (!c15620fd.A0E || (cls = c15620fd.A05) == null) {
            return null;
        }
        return cls;
    }
}
