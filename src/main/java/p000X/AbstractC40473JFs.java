package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JFs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40473JFs {
    public static JTW A00(C40288J8j c40288J8j, Integer num, Integer num2, Integer num3, boolean z) {
        if (num == null && num2 == null && num3 == null && c40288J8j == null) {
            throw AnonymousClass001.A0P("at least one truncation type needs to be set");
        }
        JTW jtw = new JTW();
        jtw.A01 = num;
        jtw.A02 = num2;
        jtw.A03 = num3;
        jtw.A00 = c40288J8j;
        jtw.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jtw;
    }
}
