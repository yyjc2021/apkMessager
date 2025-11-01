package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N0B {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public final MTW A00() {
        String str;
        String str2;
        String str3 = this.A03;
        if (str3 == null || str3.length() == 0 || (str = this.A02) == null || str.length() == 0 || (str2 = this.A00) == null || str2.length() == 0) {
            throw AnonymousClass001.A0L("The title, subtitle and action button text of auth dialog screen should NOT be empty.");
        }
        MTW mtw = new MTW();
        mtw.A03 = str3;
        mtw.A02 = str;
        mtw.A00 = str2;
        mtw.A01 = this.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mtw;
    }
}
