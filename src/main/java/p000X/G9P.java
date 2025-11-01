package p000X;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class G9P {
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C06E A01 = new C06E();

    public final void A00(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C1BN.A09();
        long jA00 = C273418w.A00(this.A00);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC22357AkI.A12(simpleDateFormat, jA00));
        sbA0k.append(" (");
        sbA0k.append(jA00);
        String strA12 = AbstractC10760Rg.A12(C18P.A0o(sbA0k), " : ", str, " : ", str2);
        C06E c06e = this.A01;
        synchronized (c06e) {
            while (c06e.size() >= 50) {
                c06e.A0T();
            }
            c06e.add(strA12);
        }
    }
}
