package p000X;

import android.os.Build;
import redex.C$StoreFenceHelper;

/* renamed from: X.TMb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58532TMb {
    public static C58532TMb A03 = AbstractC56224RyX.A0a(Build.MANUFACTURER, Build.MODEL);
    public static C58532TMb A04;
    public String A00;
    public String A01;
    public String A02 = "";

    static {
        String str = Build.PRODUCT;
        C58532TMb c58532TMb = new C58532TMb();
        c58532TMb.A02 = str;
        c58532TMb.A00 = "";
        c58532TMb.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c58532TMb;
    }

    public C58532TMb(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        String strA0b;
        String strA0b2;
        if (!(obj instanceof C58532TMb)) {
            return false;
        }
        C58532TMb c58532TMb = (C58532TMb) obj;
        String str = this.A00;
        if (!str.isEmpty()) {
            z = this.A01.isEmpty() ? false : true;
        }
        boolean z2 = (c58532TMb.A00.isEmpty() || c58532TMb.A01.isEmpty()) ? false : true;
        if (z && z2) {
            strA0b = AbstractC10760Rg.A0b(str, this.A01, ':');
            strA0b2 = AbstractC10760Rg.A0b(c58532TMb.A00, c58532TMb.A01, ':');
        } else {
            strA0b = this.A02;
            if (strA0b.isEmpty()) {
                return false;
            }
            strA0b2 = c58532TMb.A02;
            if (strA0b2.isEmpty()) {
                return false;
            }
        }
        return strA0b.equals(strA0b2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        String strA0b;
        String str = this.A00;
        if (!str.isEmpty()) {
            String str2 = this.A01;
            strA0b = !str2.isEmpty() ? AbstractC10760Rg.A0b(str, str2, ':') : this.A02;
        }
        return strA0b.hashCode();
    }
}
