package p000X;

import android.content.res.Resources;
import android.os.LocaleList;

/* renamed from: X.Tsn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59580Tsn implements Runnable {
    public static final String __redex_internal_original_name = "zzmt";
    public /* synthetic */ SYW A00;
    public /* synthetic */ TSo A01;
    public /* synthetic */ C58387TCn A02;
    public /* synthetic */ String A03;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        AbstractC46518MCz abstractC46518MCzA00;
        TSo tSo = this.A01;
        C58387TCn c58387TCn = this.A02;
        SYW syw = this.A00;
        String str2 = this.A03;
        TF7 tf7 = c58387TCn.A02;
        tf7.A02 = syw;
        C57216Sj0 c57216Sj0 = tf7.A00().A04;
        if (c57216Sj0 == null || (str = c57216Sj0.A09) == null || str.isEmpty()) {
            str = "NA";
        }
        C58408TDn c58408TDn = new C58408TDn();
        c58408TDn.A04 = tSo.A05;
        c58408TDn.A05 = tSo.A06;
        synchronized (TSo.class) {
            abstractC46518MCzA00 = TSo.A0A;
            if (abstractC46518MCzA00 == null) {
                C09460Kw c09460KwA00 = C0JQ.A00(Resources.getSystem().getConfiguration());
                MCt mCt = new MCt();
                int i = 0;
                while (true) {
                    LocaleList localeList = ((C09730Mi) c09460KwA00.A00).A00;
                    if (i >= localeList.size()) {
                        break;
                    }
                    mCt.A01(localeList.get(i).toLanguageTag());
                    i++;
                }
                abstractC46518MCzA00 = mCt.A00();
                TSo.A0A = abstractC46518MCzA00;
            }
        }
        c58408TDn.A00 = abstractC46518MCzA00;
        c58408TDn.A01 = AnonymousClass001.A0K();
        c58408TDn.A07 = str;
        c58408TDn.A06 = str2;
        AnonymousClass416 anonymousClass416 = tSo.A03;
        c58408TDn.A08 = anonymousClass416.A0F() ? (String) anonymousClass416.A05() : tSo.A04.A00();
        c58408TDn.A02 = 10;
        c58408TDn.A03 = Integer.valueOf(tSo.A00);
        c58387TCn.A00 = c58408TDn;
        tSo.A01.DNa(c58387TCn);
    }
}
