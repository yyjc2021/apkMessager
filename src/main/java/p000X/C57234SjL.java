package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SjL */
/* loaded from: classes11.dex */
public final class C57234SjL {
    public C1MV A00;

    public TS3 A00(String str) {
        C63082tI c63082tIA02 = C1MV.A02(this.A00, C0RG.A00, null, str, false);
        C24750yX.A0C(c63082tIA02);
        TS3 ts3 = new TS3();
        ts3.A00 = c63082tIA02;
        ts3.A01 = "ccu_module";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ts3;
    }
}
