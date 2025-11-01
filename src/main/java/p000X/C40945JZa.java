package p000X;

import java.util.Date;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40945JZa {
    public long A00;
    public EnumC39894Iwd A01;
    public EnumC39752IuL A02;
    public String A03;
    public String A04;
    public Date A05;

    public static final C40945JZa A00(EnumC39894Iwd enumC39894Iwd, EnumC39752IuL enumC39752IuL, String str, String str2, Date date, long j) {
        C40945JZa c40945JZa = new C40945JZa();
        c40945JZa.A03 = str;
        c40945JZa.A04 = str2;
        c40945JZa.A05 = date;
        c40945JZa.A01 = enumC39894Iwd;
        c40945JZa.A00 = j;
        c40945JZa.A02 = enumC39752IuL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40945JZa;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40945JZa) {
                C40945JZa c40945JZa = (C40945JZa) obj;
                if (!C24750yX.areEqual(this.A04, c40945JZa.A04) || !C24750yX.areEqual(this.A05, c40945JZa.A05) || this.A01 != c40945JZa.A01 || this.A00 != c40945JZa.A00 || this.A02 != c40945JZa.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AbstractC22364AkP.A00(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A03))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Task(id=");
        AbstractC36440HSv.A1H(sbA0k, this.A03);
        sbA0k.append(this.A04);
        sbA0k.append(", date=");
        sbA0k.append(this.A05);
        sbA0k.append(", cadence=");
        sbA0k.append(this.A01);
        sbA0k.append(", deliveryTimestamp=");
        sbA0k.append(this.A00);
        sbA0k.append(", notification=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
