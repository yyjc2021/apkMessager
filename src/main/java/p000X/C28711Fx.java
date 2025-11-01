package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1Fx */
/* loaded from: classes2.dex */
public final class C28711Fx {
    public boolean A01;
    public final C273418w A02 = C273518x.A00(16431);
    public final C273418w A03 = C273518x.A00(65723);
    public ArrayList A00 = new ArrayList();

    public synchronized void A00(C3JY c3jy) {
        this.A00.add(c3jy);
        if (!this.A01) {
            final FbUserSession fbUserSessionA03 = C1BN.A03();
            ((ScheduledExecutorService) C273418w.A0D(this.A02)).schedule(new Runnable(fbUserSessionA03, this) { // from class: X.3Xa
                public static final String __redex_internal_original_name = "FbPhoneIdSyncStatsReporter$StatsReportingRunnable";
                public final FbUserSession A00;
                public final /* synthetic */ C28711Fx A01;

                {
                    C24750yX.A0G(fbUserSessionA03, 2);
                    this.A01 = this;
                    this.A00 = fbUserSessionA03;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList;
                    C675834s c675834s;
                    C28711Fx c28711Fx = this.A01;
                    synchronized (c28711Fx) {
                        arrayList = c28711Fx.A00;
                        c28711Fx.A00 = AnonymousClass001.A0t();
                        c28711Fx.A01 = false;
                    }
                    Iterator itA0z = C18N.A0z(arrayList);
                    while (itA0z.hasNext()) {
                        C3JY c3jy2 = (C3JY) C18N.A0o(itA0z);
                        if (c3jy2 instanceof C675834s) {
                            C675834s c675834s2 = (C675834s) c3jy2;
                            AbstractC62122ri abstractC62122riA3q = C66332zN.A00((C35291fi) C273418w.A0D(c28711Fx.A03)).A00.A3q("phoneid_sync_stats");
                            if (abstractC62122riA3q.A0C()) {
                                abstractC62122riA3q.A05(c675834s2.A00, "phone_id");
                                abstractC62122riA3q.A09("src_pkg", c675834s2.A03);
                                abstractC62122riA3q.A09("status", c675834s2.A00());
                                long j = ((C3JY) c675834s2).A00;
                                if (j == -1) {
                                    throw AnonymousClass001.A0L("End timestamp not initialized yet.");
                                }
                                abstractC62122riA3q.A07(TraceFieldType.Duration, (int) (j - ((C3JY) c675834s2).A02));
                                abstractC62122riA3q.A05(c675834s2.A01, "prev_phone_id");
                                abstractC62122riA3q.A09("sync_medium", c675834s2.A02);
                                abstractC62122riA3q.A03();
                                c675834s = c675834s2;
                                c675834s.toString();
                            } else {
                                continue;
                            }
                        } else {
                            if (!(c3jy2 instanceof C675734r)) {
                                throw AnonymousClass001.A0L("Unsupported Response type");
                            }
                            C675734r c675734r = (C675734r) c3jy2;
                            AbstractC62122ri abstractC62122riA3q2 = C66332zN.A00((C35291fi) C273418w.A0D(c28711Fx.A03)).A00.A3q("sfdid_sync_stats");
                            if (abstractC62122riA3q2.A0C()) {
                                C65592y4 c65592y4 = c675734r.A01;
                                C65592y4 c65592y42 = c675734r.A00;
                                abstractC62122riA3q2.A09("src_pkg", c675734r.A03);
                                abstractC62122riA3q2.A09("status", c675734r.A00());
                                abstractC62122riA3q2.A05(c65592y4 != null ? Long.valueOf(c65592y4.A00) : null, "creation_time");
                                abstractC62122riA3q2.A09("generator_pkg", c65592y4 != null ? c65592y4.A02 : null);
                                abstractC62122riA3q2.A09("prev_generator_pkg", c65592y42 != null ? c65592y42.A02 : null);
                                abstractC62122riA3q2.A09("generator_action", c65592y4 != null ? c65592y4.A01 : null);
                                abstractC62122riA3q2.A09("prev_generator_action", c65592y42 != null ? c65592y42.A01 : null);
                                abstractC62122riA3q2.A03();
                                c675834s = c675734r;
                                c675834s.toString();
                            }
                        }
                    }
                }
            }, 10L, TimeUnit.SECONDS);
            this.A01 = true;
        }
    }
}
