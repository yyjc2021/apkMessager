package p000X;

import android.os.Build;
import android.os.Bundle;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.1ia */
/* loaded from: classes2.dex */
public final class C36911ia {
    public final C32301Zf A00;
    public final C34161dT A01;
    public final C36921ib A02;
    public final C32641aP A03;
    public final Executor A04;

    public C36911ia(C32301Zf c32301Zf, C34161dT c34161dT, C32641aP c32641aP, Executor executor) {
        C32301Zf.A01(c32301Zf);
        C36921ib c36921ib = new C36921ib(c32301Zf.A00, c34161dT);
        this.A00 = c32301Zf;
        this.A01 = c34161dT;
        this.A02 = c36921ib;
        this.A04 = executor;
        this.A03 = c32641aP;
    }

    public static final AnonymousClass416 A00(final Bundle bundle, final C36911ia c36911ia, String str, String str2, String str3) {
        String str4;
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        String strA0b;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        C32301Zf c32301Zf = c36911ia.A00;
        C32301Zf.A01(c32301Zf);
        bundle.putString("gmp_app_id", c32301Zf.A01.A00);
        C34161dT c34161dT = c36911ia.A01;
        bundle.putString("gmsv", Integer.toString(c34161dT.A04()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", c34161dT.A05());
        synchronized (c34161dT) {
            if (c34161dT.A00 == null) {
                C34161dT.A02(c34161dT);
            }
            str4 = c34161dT.A00;
        }
        bundle.putString("app_ver_name", str4);
        bundle.putString("cliv", "fiid-12451000");
        C32641aP c32641aP = c36911ia.A03;
        Set set = c32641aP.A00.A00;
        synchronized (set) {
            setUnmodifiableSet = Collections.unmodifiableSet(set);
        }
        if (setUnmodifiableSet.isEmpty()) {
            strA0b = c32641aP.A01;
        } else {
            String str5 = c32641aP.A01;
            synchronized (set) {
                setUnmodifiableSet2 = Collections.unmodifiableSet(set);
            }
            strA0b = AbstractC10760Rg.A0b(str5, C32641aP.A00(setUnmodifiableSet2), ' ');
        }
        bundle.putString("Firebase-Client", strA0b);
        final AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        c36911ia.A04.execute(new Runnable(bundle, anonymousClass415, c36911ia) { // from class: X.2vR
            public static final String __redex_internal_original_name = "zzr";
            public final Bundle A00;
            public final AnonymousClass415 A01;
            public final C36911ia A02;

            {
                this.A02 = c36911ia;
                this.A00 = bundle;
                this.A01 = anonymousClass415;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                Object objA00;
                int i;
                C36911ia c36911ia2 = this.A02;
                Bundle bundle2 = this.A00;
                AnonymousClass415 anonymousClass4152 = this.A01;
                try {
                    C36921ib c36921ib = c36911ia2.A02;
                    if (c36921ib.A05.A04() >= 12000000) {
                        AnonymousClass412 anonymousClass412A01 = AnonymousClass412.A01(c36921ib.A03);
                        synchronized (anonymousClass412A01) {
                            i = anonymousClass412A01.A00;
                            anonymousClass412A01.A00 = i + 1;
                        }
                        try {
                            objA00 = C41N.A00(AnonymousClass412.A00(anonymousClass412A01, new C79I(bundle2, i, 1)));
                        } catch (InterruptedException | ExecutionException e) {
                            C18P.A1L("FirebaseInstanceId", e);
                            if (!(e.getCause() instanceof C4SS) || ((C4SS) e.getCause()).errorCode != 4) {
                            }
                            anonymousClass4152.A02(objA00);
                        }
                    } else {
                        Bundle bundleA00 = C36921ib.A00(bundle2, c36921ib);
                        objA00 = bundleA00;
                        if (bundleA00 != null) {
                            boolean zContainsKey = bundleA00.containsKey("google.messenger");
                            objA00 = bundleA00;
                            if (zContainsKey) {
                                Bundle bundleA002 = C36921ib.A00(bundle2, c36921ib);
                                objA00 = bundleA002;
                                if (bundleA002 != null) {
                                    boolean zContainsKey2 = bundleA002.containsKey("google.messenger");
                                    objA00 = bundleA002;
                                    if (zContainsKey2) {
                                        objA00 = null;
                                    }
                                }
                            }
                        }
                    }
                    anonymousClass4152.A02(objA00);
                } catch (IOException e2) {
                    anonymousClass4152.A01(e2);
                }
            }
        });
        return anonymousClass415.A00;
    }

    public static void A01(AnonymousClass416 anonymousClass416, FirebaseInstanceId firebaseInstanceId, C36911ia c36911ia) {
        FirebaseInstanceId.A01(anonymousClass416.A02(new C4NJ(c36911ia), c36911ia.A04).A02(new C3Uo(), AbstractC69343Fj.A00), firebaseInstanceId);
    }
}
