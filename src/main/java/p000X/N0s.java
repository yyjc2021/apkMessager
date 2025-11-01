package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N0s {
    public MX3 A00;
    public MX3 A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    public final C46896MVe A00() {
        String str;
        String str2;
        String str3 = this.A06;
        if (str3 == null || str3.length() == 0 || (str = this.A05) == null || str.length() == 0 || (str2 = this.A03) == null || str2.length() == 0) {
            throw AnonymousClass001.A0L("The title, subtitle and description of PIN keypad screen should NOT be empty.");
        }
        C46896MVe c46896MVe = new C46896MVe();
        c46896MVe.A06 = str3;
        c46896MVe.A05 = str;
        c46896MVe.A03 = str2;
        c46896MVe.A00 = this.A00;
        c46896MVe.A02 = this.A02;
        c46896MVe.A07 = this.A07;
        c46896MVe.A04 = this.A04;
        c46896MVe.A01 = this.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46896MVe;
    }
}
