package p000X;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nl8 implements HML {
    public final Context A00;

    public Nl8(Context context) {
        this.A00 = context;
    }

    @Override // p000X.HML
    public AnonymousClass416 BKB(String str) {
        C46881MUf c46881MUf;
        AnonymousClass416 anonymousClass416;
        C24750yX.A0G(str, 0);
        if (AbstractC18130li.A04(str, '+', 0) < 0 && AbstractC18130li.A04(str, '/', 0) < 0 && AbstractC18130li.A04(str, '=', 0) < 0) {
            try {
                if (AbstractC44810L6p.A1b(str, 10).length >= 16) {
                    Context context = this.A00;
                    synchronized (MNY.class) {
                        c46881MUf = MNY.A00;
                        if (c46881MUf == null) {
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            c46881MUf = new C46881MUf();
                            c46881MUf.A00 = c46881MUf;
                            O41 o41 = new O41();
                            o41.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c46881MUf.A01 = o41;
                            O40 o40 = AbstractC47538Mk4.A00;
                            O42 o42 = new O42();
                            Object obj = O42.A02;
                            o42.A01 = obj;
                            o42.A00 = o40;
                            c46881MUf.A02 = o42;
                            O3z o3z = new O3z();
                            o3z.A00 = o41;
                            o3z.A01 = o42;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            O42 o422 = new O42();
                            o422.A01 = obj;
                            o422.A00 = o3z;
                            c46881MUf.A03 = o422;
                            O3y o3y = new O3y();
                            o3y.A00 = o422;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            O42 o423 = new O42();
                            o423.A01 = obj;
                            o423.A00 = o3y;
                            c46881MUf.A04 = o423;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            MNY.A00 = c46881MUf;
                        }
                    }
                    OST ost = (OST) c46881MUf.A04.A3Z();
                    C24750yX.A0C(ost);
                    C46521MDc c46521MDc = new C46521MDc();
                    c46521MDc.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MTC mtc = ((C49914O3w) ost).A00;
                    NFU nfu = mtc.A01;
                    if (nfu == null) {
                        M82 m82 = new M82(-2, null);
                        anonymousClass416 = new AnonymousClass416();
                        anonymousClass416.A0C(m82);
                    } else {
                        try {
                            byte[] bArrDecode = Base64.decode(str, 10);
                            mtc.A00.A00("requestIntegrityToken(%s)", c46521MDc);
                            AnonymousClass415 anonymousClass415 = new AnonymousClass415();
                            C46524MDs c46524MDs = new C46524MDs(anonymousClass415, anonymousClass415, c46521MDc, mtc, bArrDecode);
                            Object obj2 = nfu.A07;
                            synchronized (obj2) {
                                nfu.A0A.add(anonymousClass415);
                                anonymousClass416 = anonymousClass415.A00;
                                O3R o3r = new O3R();
                                o3r.A01 = nfu;
                                o3r.A00 = anonymousClass415;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                anonymousClass416.A08(o3r);
                            }
                            synchronized (obj2) {
                                if (nfu.A0B.getAndIncrement() > 0) {
                                    C46918MWg c46918MWg = nfu.A06;
                                    if (Log.isLoggable("PlayCore", 3)) {
                                        AbstractC10760Rg.A0k(c46918MWg.A00, " : ", "Already connected to the service.");
                                    }
                                }
                            }
                            nfu.A01().post(new MDq(((OG9) c46524MDs).A00, c46524MDs, nfu));
                        } catch (IllegalArgumentException e) {
                            M82 m822 = new M82(-13, e);
                            anonymousClass416 = new AnonymousClass416();
                            anonymousClass416.A0C(m822);
                        }
                    }
                    return anonymousClass416.A02(O3L.A00, C41O.A00);
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Nonce is invalid. Needs to be Base64URL and at least 16 characters");
        AnonymousClass416 anonymousClass4162 = new AnonymousClass416();
        anonymousClass4162.A0C(illegalArgumentExceptionA0L);
        return anonymousClass4162;
    }
}
