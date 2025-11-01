package p000X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

/* loaded from: classes9.dex */
public final class OGM implements Runnable, InterfaceC50498OVp {
    public static final String __redex_internal_original_name = "DcpRetriableBillingClientV7$StartConnectionRunnable";
    public C48736NPk A00;
    public C104524v2 A01;
    public NGU A02;
    public String A03;
    public ConcurrentLinkedQueue A04;
    public Semaphore A05;
    public Long A06;

    private final void A00(NEj nEj) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A04;
        LinkedList linkedListA11 = C18N.A11();
        for (Object objPoll = concurrentLinkedQueue.poll(); objPoll != null; objPoll = concurrentLinkedQueue.poll()) {
            linkedListA11.add(objPoll);
        }
        while (true) {
            N3m n3m = (N3m) linkedListA11.poll();
            if (n3m == null) {
                return;
            }
            if (n3m instanceof LxN) {
                n3m.A03(new Nv2(nEj), new C29977E3s(nEj, 20));
            } else {
                n3m.A02();
            }
        }
    }

    @Override // p000X.InterfaceC50498OVp
    public void Bri() {
        this.A02.A01(new C49714Nuy(this), this.A03, false);
    }

    @Override // p000X.InterfaceC50498OVp
    public void Brj(NEj nEj) {
        C24750yX.A0G(nEj, 0);
        this.A05.release();
        if (N6B.A01(nEj.A00) == MGn.A0A) {
            this.A01.A0K(EnumC46653MKf.START_CONNECTION, this.A06, this.A03, null, null);
        } else {
            this.A01.A0J(EnumC46653MKf.START_CONNECTION, new Nv2(nEj), this.A06, this.A03, null, null);
        }
        A00(nEj);
    }

    @Override // java.lang.Runnable
    public void run() {
        NEj nEj;
        PN9 pn9A00;
        int i;
        C48736NPk c48736NPk = this.A00;
        if (!c48736NPk.A08()) {
            Semaphore semaphore = this.A05;
            if (!semaphore.tryAcquire()) {
                return;
            }
            if (!c48736NPk.A08()) {
                this.A06 = AnonymousClass002.A06();
                this.A01.A0L(EnumC46653MKf.START_CONNECTION, this.A03, null, null);
                if (c48736NPk.A08()) {
                    NQ8.A09("BillingClient", "Service connection is valid. No need to re-initialize.");
                    C48736NPk.A07(c48736NPk, NH8.A01(6));
                    nEj = AbstractC47632Mlb.A0D;
                } else {
                    int i2 = 1;
                    if (c48736NPk.A0J == 1) {
                        NQ8.A0A("BillingClient", "Client is already in the process of connecting to billing service.");
                        i = 37;
                        nEj = AbstractC47632Mlb.A06;
                    } else if (c48736NPk.A0J == 3) {
                        NQ8.A0A("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        i = 38;
                        nEj = AbstractC47632Mlb.A0E;
                    } else {
                        c48736NPk.A0J = 1;
                        NQ8.A09("BillingClient", "Starting in-app billing setup.");
                        c48736NPk.A0K = new NRC(c48736NPk, this);
                        Intent intentA08 = AnonymousClass001.A08("com.android.vending.billing.InAppBillingService.BIND");
                        intentA08.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = c48736NPk.A01.getPackageManager().queryIntentServices(intentA08, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = ((PackageItemInfo) serviceInfo).packageName;
                                String str2 = ((PackageItemInfo) serviceInfo).name;
                                if (!"com.android.vending".equals(str) || str2 == null) {
                                    NQ8.A0A("BillingClient", "The device doesn't have valid Play Store.");
                                    i2 = 40;
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent = new Intent(intentA08);
                                    intent.setComponent(componentName);
                                    intent.putExtra("playBillingLibraryVersion", c48736NPk.A05);
                                    if (c48736NPk.A01.bindService(intent, c48736NPk.A0K, 1)) {
                                        NQ8.A09("BillingClient", "Service was bonded successfully.");
                                        return;
                                    } else {
                                        NQ8.A0A("BillingClient", "Connection to Billing service is blocked.");
                                        i2 = 39;
                                    }
                                }
                            }
                        }
                        c48736NPk.A0J = 0;
                        NQ8.A09("BillingClient", "Billing service unavailable on device.");
                        nEj = AbstractC47632Mlb.A05;
                        pn9A00 = NH8.A00(nEj, i2, 6);
                        c48736NPk.A04.DNo(pn9A00, c48736NPk.A00);
                    }
                    pn9A00 = NH8.A00(nEj, i, 6);
                    c48736NPk.A04.DNo(pn9A00, c48736NPk.A00);
                }
                Brj(nEj);
                return;
            }
            semaphore.release();
        }
        A00(NEj.A00("", N6B.A00(MGn.A0A)));
    }
}
