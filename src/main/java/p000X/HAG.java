package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class HAG implements Runnable {
    public static final String __redex_internal_original_name = "MontageOmnistoreCacheExpirationCoordinator$runnable$1";
    public final /* synthetic */ C7So A00;

    public HAG(C7So c7So) {
        this.A00 = c7So;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7So c7So = this.A00;
        String str = c7So.A0A;
        C18960nH.A0F(str, "removing expired stories");
        C64N c64n = c7So.A06;
        H98 h98A00 = C64N.A02(c64n).A00();
        try {
            C0SN c0snA0A = AbstractC93744aC.A0A();
            Iterator itA0u = C18O.A0u(c64n.A06);
            while (itA0u.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(itA0u);
                if (((C6GH) c64n.A03.get()).A0G(messageA0h)) {
                    c0snA0A.add(messageA0h);
                }
            }
            if (h98A00 != null) {
                h98A00.close();
            }
            C1F6 c1f6A17 = ECF.A17();
            if (c0snA0A.isEmpty()) {
                return;
            }
            Iterator it = c0snA0A.iterator();
            while (it.hasNext()) {
                ThreadKey threadKey = AbstractC93734aB.A0h(it).A0V;
                if (threadKey != null) {
                    c1f6A17.A08(AbstractC165607oQ.A12(threadKey));
                }
            }
            C1F6 c1f6A172 = ECF.A17();
            C4GG c4ggA0e = C18N.A0e(c1f6A17.build());
            while (c4ggA0e.hasNext()) {
                Number number = (Number) c4ggA0e.next();
                C24750yX.A0F(number);
                C32746Faj c32746FajA05 = c64n.A05(number.longValue());
                if (c32746FajA05 != null) {
                    MontageBucketInfo montageBucketInfo = c32746FajA05.A01;
                    C6GH c6gh = c7So.A08;
                    ImmutableList immutableList = montageBucketInfo.A02;
                    C24750yX.A0K(immutableList, "null cannot be cast to non-null type com.google.common.collect.ImmutableList<com.facebook.messaging.montage.model.MontageCard?>");
                    C24750yX.A0G(immutableList, 1);
                    ImmutableList immutableListA00 = EEX.A00(immutableList, new C29959E3a(c6gh, 11), 10);
                    C24750yX.A0C(immutableListA00);
                    new HashSet();
                    boolean z = montageBucketInfo.A05;
                    long j = montageBucketInfo.A01;
                    MontageBucketInfo montageBucketInfo2 = new MontageBucketInfo(immutableListA00, montageBucketInfo.A03, C18N.A0y(montageBucketInfo.A04), montageBucketInfo.A00, j, z);
                    C34210GCq c34210GCq = new C34210GCq();
                    c34210GCq.A01(c32746FajA05);
                    c34210GCq.A01 = montageBucketInfo2;
                    c1f6A172.A08(c34210GCq.A00());
                }
            }
            C4GG c4ggA0e2 = C18N.A0e(c1f6A172.build());
            while (c4ggA0e2.hasNext()) {
                C32746Faj c32746Faj = (C32746Faj) c4ggA0e2.next();
                ImmutableList immutableListA01 = AbstractC30354EJm.A01(c32746Faj.A01.A02);
                C24750yX.A0C(immutableListA01);
                if (immutableListA01.isEmpty()) {
                    c64n.A07(c32746Faj.A00);
                } else {
                    c64n.A09(c32746Faj);
                }
            }
            Iterator it2 = c0snA0A.iterator();
            while (it2.hasNext()) {
                String str2 = AbstractC93734aB.A0h(it2).A1f;
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c64n.A08(null, str2);
                c7So.A07.A00(str2);
            }
            C476427v c476427v = (C476427v) C273418w.A0D(c7So.A05);
            C24750yX.A0G(str, 1);
            c476427v.A03(new C56Q());
            C64N c64n2 = c7So.A06;
            h98A00 = C64N.A02(c64n2).A00();
            try {
                Iterator itA0u2 = C18O.A0u(c64n2.A06);
                long j2 = 0;
                while (itA0u2.hasNext()) {
                    Message messageA0h2 = AbstractC93734aB.A0h(itA0u2);
                    long j3 = messageA0h2.A05;
                    c64n2.A03.get();
                    long jA00 = j3 + C6GH.A00(messageA0h2);
                    if (jA00 > C273418w.A00(c64n2.A04) && (j2 == 0 || jA00 < j2)) {
                        j2 = jA00;
                    }
                }
                if (h98A00 != null) {
                    h98A00.close();
                }
                c7So.A00 = j2;
                C4C8 c4c8 = c7So.A03;
                Runnable runnable = c7So.A09;
                c4c8.CoO(runnable);
                long j4 = c7So.A00;
                if (j4 != 0) {
                    c4c8.Chs(runnable, j4);
                }
            } finally {
            }
        } finally {
        }
    }
}
