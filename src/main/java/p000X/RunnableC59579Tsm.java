package p000X;

import android.content.res.Resources;
import android.os.LocaleList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tsm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59579Tsm implements Runnable {
    public static final String __redex_internal_original_name = "zzjp";
    public /* synthetic */ SYR A00;
    public /* synthetic */ TDp A01;
    public /* synthetic */ C57132Sfq A02;
    public /* synthetic */ String A03;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        SS4 ss4;
        SS4 ss42;
        TDp tDp = this.A01;
        C57132Sfq c57132Sfq = this.A02;
        SYR syr = this.A00;
        String str2 = this.A03;
        C58425TEt c58425TEt = c57132Sfq.A00;
        c58425TEt.A01 = syr;
        C57215Siz c57215Siz = c58425TEt.A00().A02;
        if (c57215Siz == null || (str = c57215Siz.A09) == null || str.isEmpty()) {
            str = "NA";
        }
        C58407TDm c58407TDm = new C58407TDm();
        c58407TDm.A04 = tDp.A05;
        c58407TDm.A05 = tDp.A06;
        synchronized (TDp.class) {
            SS4 ss43 = TDp.A0A;
            ss4 = ss43;
            if (ss43 == null) {
                C09460Kw c09460KwA00 = C0JQ.A00(Resources.getSystem().getConfiguration());
                C56696SRz c56696SRz = new C56696SRz();
                int i = 0;
                while (true) {
                    LocaleList localeList = ((C09730Mi) c09460KwA00.A00).A00;
                    if (i >= localeList.size()) {
                        break;
                    }
                    c56696SRz.A00(localeList.get(i).toLanguageTag());
                    i++;
                }
                c56696SRz.A01 = true;
                Object[] objArr = c56696SRz.A02;
                int i2 = c56696SRz.A00;
                AbstractC56693SRw abstractC56693SRw = SS4.A00;
                if (i2 == 0) {
                    ss42 = SS2.A02;
                } else {
                    SS2 ss2 = new SS2();
                    ss2.A01 = objArr;
                    ss2.A00 = i2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ss42 = ss2;
                }
                TDp.A0A = ss42;
                ss4 = ss42;
            }
        }
        c58407TDm.A00 = ss4;
        c58407TDm.A01 = AnonymousClass001.A0K();
        c58407TDm.A07 = str;
        c58407TDm.A06 = str2;
        AnonymousClass416 anonymousClass416 = tDp.A03;
        c58407TDm.A08 = anonymousClass416.A0F() ? (String) anonymousClass416.A05() : tDp.A04.A00();
        c58407TDm.A02 = 10;
        c58407TDm.A03 = Integer.valueOf(tDp.A00);
        c57132Sfq.A01 = c58407TDm;
        tDp.A01.DNZ(c57132Sfq);
    }
}
