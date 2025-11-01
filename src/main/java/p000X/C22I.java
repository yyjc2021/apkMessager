package p000X;

import com.encryptedbackups.statemanager.model.ApiCacheNotInitializedException;
import com.encryptedbackups.statemanager.model.CreateVirtualDeviceException;
import com.encryptedbackups.statemanager.model.FetchAutoRestoreStatusException;
import com.encryptedbackups.statemanager.model.RemoveAllDevicesFromBackupException;
import com.encryptedbackups.statemanager.model.TPIDException;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* renamed from: X.22I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C22I {
    public volatile Object A00;
    public volatile CountDownLatch A01 = new CountDownLatch(1);
    public volatile ArrayList A02 = new ArrayList();

    public static C22I A00() {
        return new C22I();
    }

    @NeverInline
    public static void A01(C22I c22i, Exception exc) {
        c22i.A05(new C23227AzL(exc));
    }

    public static void A02(C22I c22i, final Object obj, final Object obj2, final int i) {
        c22i.A04(new C48Y(obj, obj2, i) { // from class: X.3OM

            /* renamed from: $t */
            public final int f307$t;
            public final Object A00;
            public final Object A01;

            {
                this.f307$t = i;
                this.A01 = obj;
                this.A00 = obj2;
            }

            @Override // p000X.C48Y
            public /* bridge */ /* synthetic */ void Ct4(Object obj3) {
                C22I c22i2;
                Object c23227AzL;
                Object obj4;
                CP8 c23227AzL2;
                C22I c22i3;
                CP8 cp8;
                switch (this.f307$t) {
                    case 0:
                        if (obj3 instanceof C93844aN) {
                            AnonymousClass224 anonymousClass224 = ((C22E) this.A01).A00;
                            if (anonymousClass224.A08) {
                                c22i2 = (C22I) this.A00;
                                List list = anonymousClass224.A06;
                                if (list == null) {
                                    C24750yX.A0O("virtualDevicesList");
                                    throw C0RU.createAndThrow();
                                }
                                ArrayList arrayListA02 = C22E.A02(list);
                                C24750yX.A0G(arrayListA02, 1);
                                C26063CQg c26063CQg = new C26063CQg();
                                c26063CQg.A00 = arrayListA02;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                obj4 = c26063CQg;
                                c22i2.A05(c23227AzL);
                                return;
                            }
                        }
                        c22i2 = (C22I) this.A00;
                        c23227AzL = new C23227AzL(new ApiCacheNotInitializedException());
                        c22i2.A05(c23227AzL);
                        return;
                    case 1:
                        if (obj3 instanceof C93844aN) {
                            AnonymousClass224 anonymousClass2242 = ((C22E) this.A01).A00;
                            if (anonymousClass2242.A08) {
                                c22i2 = (C22I) this.A00;
                                Object obj5 = anonymousClass2242.A00;
                                obj4 = obj5;
                                c23227AzL = obj5 == null ? new C23227AzL(new FetchAutoRestoreStatusException()) : new C93844aN(obj4);
                                c22i2.A05(c23227AzL);
                                return;
                            }
                        }
                        C22I.A01((C22I) this.A00, new ApiCacheNotInitializedException());
                        return;
                    case 2:
                        c23227AzL2 = (CP8) obj3;
                        ((C3K0) this.A00).A01(c23227AzL2);
                        c22i3 = (C22I) this.A01;
                        if (c23227AzL2 == null) {
                            c23227AzL2 = new C23227AzL(new CreateVirtualDeviceException());
                        }
                        c22i3.A05(c23227AzL2);
                        return;
                    case 3:
                        c23227AzL2 = (CP8) obj3;
                        ((C3K0) this.A00).A01(c23227AzL2);
                        c22i3 = (C22I) this.A01;
                        if (c23227AzL2 == null) {
                            c23227AzL2 = new C23227AzL(new C26026COb());
                        }
                        c22i3.A05(c23227AzL2);
                        return;
                    case 4:
                        cp8 = (CP8) obj3;
                        ((C3K0) this.A00).A01(cp8);
                        if (cp8 == null) {
                            C22I.A01((C22I) this.A01, new C26026COb());
                            return;
                        }
                        ((C22I) this.A01).A05(cp8);
                        return;
                    case 5:
                        cp8 = (CP8) obj3;
                        ((C3K0) this.A00).A01(cp8);
                        if (cp8 == null) {
                            C22I.A01((C22I) this.A01, new C26026COb());
                            return;
                        }
                        ((C22I) this.A01).A05(cp8);
                        return;
                    case 6:
                        cp8 = (CP8) obj3;
                        ((C3K0) this.A00).A01(cp8);
                        if (cp8 == null) {
                            C22I.A01((C22I) this.A01, new TPIDException());
                            return;
                        }
                        ((C22I) this.A01).A05(cp8);
                        return;
                    case 7:
                        cp8 = (CP8) obj3;
                        ((C3K0) this.A00).A01(cp8);
                        if (cp8 == null) {
                            C22I.A01((C22I) this.A01, new TPIDException());
                            return;
                        }
                        ((C22I) this.A01).A05(cp8);
                        return;
                    case 8:
                        c23227AzL2 = (CP8) obj3;
                        ((C3K0) this.A01).A01(c23227AzL2);
                        c22i3 = (C22I) this.A00;
                        if (c23227AzL2 == null) {
                            c23227AzL2 = new C23227AzL(null);
                        }
                        c22i3.A05(c23227AzL2);
                        return;
                    case 9:
                        c23227AzL2 = (CP8) obj3;
                        ((C3K0) this.A01).A01(c23227AzL2);
                        c22i3 = (C22I) this.A00;
                        if (c23227AzL2 == null) {
                            c23227AzL2 = new C23227AzL(new RemoveAllDevicesFromBackupException());
                        }
                        c22i3.A05(c23227AzL2);
                        return;
                    case 10:
                        String str = (String) obj3;
                        if (str != null) {
                            C59362mL c59362mL = (C59362mL) this.A01;
                            C0M4 c0m4 = c59362mL.A03.A00;
                            C44955LEa c44955LEa = (C44955LEa) c0m4.get();
                            MJG mjg = MJG.A01;
                            if (c44955LEa.A03(mjg, true) == 1) {
                                c59362mL.A03(str, "blockstore", null, null);
                                ((L8B) C273418w.A0D(c59362mL.A00)).A0A("machine_id_restored");
                                return;
                            } else {
                                if (((C44955LEa) c0m4.get()).A03(mjg, true) == -1) {
                                    C59362mL.A06 = str;
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    default:
                        C22K c22k = (C22K) this.A01;
                        C22I c22iA00 = C22I.A00();
                        ((C99364kY) C273418w.A0D(c22k.A01)).A01().addResultCallback(new C56232Ryg(c22iA00, c22k, 18));
                        c22iA00.A04(new C58822TdG(2, obj3, this.A00, c22k));
                        return;
                }
            }
        });
    }

    public void A03() {
        this.A01.countDown();
        if (this.A02.isEmpty()) {
            return;
        }
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((C48Y) it.next()).Ct4(this.A00);
        }
    }

    public void A04(C48Y c48y) {
        if (this.A01.getCount() == 0) {
            c48y.Ct4(this.A00);
        } else {
            this.A02.add(c48y);
        }
    }

    public void A05(Object obj) {
        this.A00 = obj;
        A03();
    }
}
