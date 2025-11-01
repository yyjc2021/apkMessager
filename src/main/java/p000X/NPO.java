package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NPO {
    public Integer A00;
    public Object A01;
    public Throwable A02;

    public static NPO A00(NPO npo, Object obj) {
        Integer num = npo.A00;
        Throwable th = npo.A02;
        NPO npo2 = new NPO();
        npo2.A00 = num;
        npo2.A01 = obj;
        npo2.A02 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return npo2;
    }

    public static NPO A01(Object obj) {
        Integer num = C0RG.A0C;
        NPO npo = new NPO();
        npo.A00 = num;
        npo.A01 = obj;
        npo.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return npo;
    }

    public static NPO A02(Object obj) {
        Integer num = C0RG.A00;
        NPO npo = new NPO();
        npo.A00 = num;
        npo.A01 = obj;
        npo.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return npo;
    }

    public static NPO A03(Object obj, Throwable th) {
        Integer num = C0RG.A01;
        NPO npo = new NPO();
        npo.A00 = num;
        npo.A01 = obj;
        npo.A02 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return npo;
    }

    public static void A04(LiveData liveData, Observer observer) {
        liveData.observeForever(new C48897Nct(liveData, observer, 16));
    }

    public static boolean A05(NPO npo) {
        return npo != null && npo.A00 == C0RG.A01;
    }

    public static boolean A06(NPO npo) {
        return npo != null && npo.A00 == C0RG.A0C;
    }

    public static boolean A07(NPO npo) {
        return npo != null && npo.A00 == C0RG.A00;
    }
}
