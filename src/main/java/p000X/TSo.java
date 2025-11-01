package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TSo {
    public static AbstractC46518MCz A0A;
    public static final C50205OGn A0B;
    public int A00;
    public InterfaceC60118U8v A01;
    public AnonymousClass416 A02;
    public AnonymousClass416 A03;
    public C58415TEf A04;
    public String A05;
    public String A06;
    public String A07;
    public Map A08;
    public Map A09;

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        C50205OGn c50205OGn = new C50205OGn();
        c50205OGn.A03 = objArr;
        c50205OGn.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0B = c50205OGn;
    }

    public static long A00(List list, double d) {
        return ECI.A08(list, Math.max(((int) Math.ceil((d / 100.0d) * list.size())) - 1, 0));
    }

    public static final String A01(TSo tSo) {
        AnonymousClass416 anonymousClass416 = tSo.A02;
        return anonymousClass416.A0F() ? (String) anonymousClass416.A05() : C48647NEh.A01.A00(tSo.A07);
    }

    public static final void A02(SYW syw, TSo tSo, C58387TCn c58387TCn, String str) {
        SYZ syz = SYZ.A01;
        RunnableC59580Tsn runnableC59580Tsn = new RunnableC59580Tsn();
        runnableC59580Tsn.A01 = tSo;
        runnableC59580Tsn.A02 = c58387TCn;
        runnableC59580Tsn.A00 = syw;
        runnableC59580Tsn.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        syz.execute(runnableC59580Tsn);
    }
}
