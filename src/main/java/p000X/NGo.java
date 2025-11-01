package p000X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes9.dex */
public final class NGo {
    public final StringBuilder A00 = AnonymousClass001.A0k();

    public static void A00(NGo nGo, String str) {
        nGo.A04(str);
        nGo.A01();
        nGo.A02();
        StringBuilder sb = nGo.A00;
        sb.append("HttpOnly");
        sb.append(";");
    }

    public final void A01() {
        StringBuilder sb = this.A00;
        AbstractC44811L6q.A1S(sb, "Path");
        sb.append("/");
        sb.append(";");
    }

    public final void A02() {
        StringBuilder sb = this.A00;
        sb.append("Secure");
        sb.append(";");
    }

    public final void A03(long j) {
        StringBuilder sb = this.A00;
        AbstractC44811L6q.A1S(sb, "Expires");
        Date date = new Date(j * 1000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C18M.A00(279), Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str = simpleDateFormat.format(date);
        C24750yX.A0C(str);
        sb.append(str);
        sb.append(";");
    }

    public final void A04(String str) {
        StringBuilder sb = this.A00;
        AbstractC44811L6q.A1S(sb, "Domain");
        sb.append(str);
        sb.append(";");
    }

    public final void A05(String str, String str2) {
        StringBuilder sb = this.A00;
        AbstractC44811L6q.A1S(sb, str);
        sb.append(str2);
        sb.append(";");
    }
}
