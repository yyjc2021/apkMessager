package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.omnistore.Collection;
import com.facebook.omnistore.CollectionName;
import com.facebook.omnistore.Delta;
import com.facebook.omnistore.IndexedFields;
import com.facebook.omnistore.Omnistore;
import com.facebook.omnistore.module.OmnistoreComponent;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2nB */
/* loaded from: classes2.dex */
public final class C59622nB implements OmnistoreComponent {
    public static final String A0D;
    public CollectionName A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03 = C273518x.A00(65727);
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final AtomicBoolean A09;
    public final AtomicBoolean A0A;
    public final Context A0B;
    public final InterfaceC75813df A0C;

    static {
        String name = C59622nB.class.getName();
        C24750yX.A0C(name);
        A0D = name;
    }

    public C59622nB() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0B = contextA00;
        this.A06 = C273518x.A00(98435);
        this.A05 = C273318u.A00(100794);
        this.A08 = C273318u.A00(16874);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        C273318u.A01(contextA002, 16869);
        this.A02 = C273518x.A00(67028);
        this.A01 = C273518x.A00(16424);
        this.A04 = C273518x.A00(66011);
        this.A07 = C273518x.A00(98410);
        C59632nC c59632nC = new InterfaceC75813df() { // from class: X.2nC
            public C59632nC() {
            }

            @Override // p000X.InterfaceC75813df
            public final void CFN() {
                final C59622nB c59622nB = this.A00;
                if (((C34581eE) C273418w.A0D(c59622nB.A06)).A00() && !((C59752nT) C273418w.A0D(c59622nB.A07)).A03(C0RG.A00) && c59622nB.A0A.compareAndSet(false, true)) {
                    Runnable runnable = new Runnable() { // from class: X.3WZ
                        public static final String __redex_internal_original_name = "MontageOmnistoreComponent$tryToGetMontageCollection$runnable$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C02M.A05("MontageOmnistoreComponent:tryToGetMontageCollection", -552206588);
                            try {
                                C59622nB c59622nB2 = c59622nB;
                                C21C c21c = (C21C) AbstractC29061Hl.A06(C273418w.A05(c59622nB2.A04), 100807);
                                if (((C34581eE) C273418w.A0D(c59622nB2.A06)).A00() && !((C59752nT) C273418w.A0D(c59622nB2.A07)).A03(C0RG.A00)) {
                                    synchronized (c21c.A00) {
                                    }
                                    ((C59742nS) C273418w.A0D(c59622nB2.A08)).A00(c59622nB2, AnonymousClass001.A0k());
                                }
                                c59622nB2.A0A.set(false);
                                C02M.A00(592932482);
                            } catch (Throwable th) {
                                C02M.A00(-745622800);
                                throw th;
                            }
                        }
                    };
                    long j = C273418w.A07(c59622nB.A01).A0A() ? 2L : 3L;
                    C1BN.A0C();
                    if (!C18N.A1X(C1CO.A08(), 36320996529030192L) && j == 3) {
                        runnable.run();
                        return;
                    }
                    C1I7 c1i7A0M = C18P.A0M();
                    C1IT c1it = (C1IT) C273418w.A0D(c59622nB.A02);
                    c1i7A0M.A01 = runnable;
                    c1i7A0M.A03("MontageOmnistoreTryToGetCollection");
                    c1i7A0M.A02("Foreground");
                    c1it.A03(c1i7A0M.A01(), "KeepExisting");
                }
            }
        };
        this.A0C = c59632nC;
        this.A0A = new AtomicBoolean(false);
        this.A09 = new AtomicBoolean(false);
        C59642nD c59642nD = (C59642nD) C272118f.A01(98434);
        synchronized (c59642nD) {
            c59642nD.A00.add(c59632nC);
        }
    }

    @Override // p000X.InterfaceC76413fH
    public IndexedFields BT6(String str, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        try {
            C273418w.A0G(this.A05);
            return C3KD.A00(byteBuffer);
        } catch (Exception e) {
            C273418w.A06(this.A03).softReport(A0D, "indexObject", e);
            return new IndexedFields();
        }
    }

    @Override // p000X.InterfaceC76413fH
    public void Bzx() {
        C34331GIn c34331GIn = (C34331GIn) AbstractC29061Hl.A06(C273418w.A05(this.A04), 100799);
        c34331GIn.A03 = false;
        C34331GIn.A00(c34331GIn);
    }

    @Override // p000X.InterfaceC76413fH
    public void Bzy() {
        ((C34331GIn) AbstractC29061Hl.A06(C273418w.A05(this.A04), 100799)).A03 = true;
    }

    @Override // p000X.InterfaceC76413fH
    public void Bzz(List list) {
        String strA0C;
        C24750yX.A0G(list, 0);
        try {
            C34331GIn c34331GIn = (C34331GIn) AbstractC29061Hl.A06(C273418w.A05(this.A04), 100799);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Delta delta = (Delta) it.next();
                if (delta.getType() == 2) {
                    C34675GdT c34675GdT = c34331GIn.A01;
                    String primaryKey = delta.getPrimaryKey();
                    C24750yX.A0C(primaryKey);
                    synchronized (c34675GdT) {
                        try {
                            c34675GdT.A0C.add(primaryKey);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (delta.getType() != 1) {
                    continue;
                } else {
                    C32423FJq c32423FJqA00 = C32423FJq.A00(delta.getBlob());
                    C32421FJo c32421FJoA0C = c32423FJqA00.A0C();
                    if (c32421FJoA0C == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c32421FJoA0C.A0D()) {
                        int iA08 = c32421FJoA0C.A08(6);
                        strA0C = iA08 != 0 ? C18O.A0i(c32421FJoA0C, iA08) : null;
                    } else {
                        strA0C = c32421FJoA0C.A0C();
                    }
                    hashSetA0x.add(strA0C);
                    String strA0E = c32423FJqA00.A0E();
                    if (strA0E == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c34331GIn.A02.A03(strA0E) == null) {
                        hashSetA0x2.add(c32423FJqA00);
                    }
                }
            }
            C34675GdT c34675GdT2 = c34331GIn.A01;
            synchronized (c34675GdT2) {
                try {
                    c34675GdT2.A0E.addAll(AbstractC12100Xa.A0j(hashSetA0x));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (c34675GdT2) {
                try {
                    c34675GdT2.A0D.addAll(hashSetA0x2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (c34331GIn.A03) {
                return;
            }
            C34331GIn.A00(c34331GIn);
        } catch (Exception e) {
            C273418w.A06(this.A03).softReport(A0D, "onDeltasReceived", e);
        }
    }

    @Override // p000X.InterfaceC76413fH
    public void CUz(int i) {
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public String getCollectionLabel() {
        return "messenger_montage_v2";
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public void onCollectionAvailable(Collection collection) {
        int i;
        C24750yX.A0G(collection, 0);
        C02M.A05("MontageOmnistoreComponent:onCollectionAvailable", -1479465674);
        try {
            C0M4 c0m4 = this.A07.A00;
            C59752nT c59752nT = (C59752nT) c0m4.get();
            Integer num = C0RG.A00;
            boolean zA03 = c59752nT.A03(num);
            ((C59752nT) c0m4.get()).A01(collection, num);
            if (zA03) {
                i = -1362490704;
            } else {
                if (this.A09.compareAndSet(false, true)) {
                    C0M4 c0m42 = this.A04.A00;
                    RunnableC36080HDw runnableC36080HDw = new RunnableC36080HDw((C21C) AbstractC29061Hl.A06(((C19p) c0m42.get()).A02(), 100807), (C34675GdT) AbstractC29061Hl.A06(((C19p) c0m42.get()).A02(), 100798), this);
                    long j = C273418w.A07(this.A01).A0A() ? 2L : 3L;
                    C1BN.A0F(C18N.A0D(), null);
                    if (C18N.A1X(C1CO.A08(), 36320996529030192L) || j != 3) {
                        C1I7 c1i7A0M = C18P.A0M();
                        C1IT c1it = (C1IT) C273418w.A0D(this.A02);
                        c1i7A0M.A01 = runnableC36080HDw;
                        c1i7A0M.A03("MontageOmnistoreLoadAllStories");
                        c1i7A0M.A02("Foreground");
                        c1it.A03(c1i7A0M.A01(), "KeepExisting");
                    } else {
                        runnableC36080HDw.run();
                    }
                }
                i = -96398313;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-2086113617);
            throw th;
        }
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public void onCollectionInvalidated() {
        ((C59752nT) this.A07.A00.get()).A02(C0RG.A00);
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public C59712nP provideSubscriptionInfo(Omnistore omnistore) {
        C24750yX.A0G(omnistore, 0);
        CollectionName.Builder builderCreateCollectionNameBuilder = omnistore.createCollectionNameBuilder(getCollectionLabel());
        builderCreateCollectionNameBuilder.addSegment(((FbUserSessionImpl) ((C19p) this.A04.A00.get()).A02()).A02);
        builderCreateCollectionNameBuilder.addDeviceId();
        CollectionName collectionNameBuild = builderCreateCollectionNameBuilder.build();
        C24750yX.A0C(collectionNameBuild);
        this.A00 = collectionNameBuild;
        return new C59712nP(collectionNameBuild, C0RG.A01);
    }
}
