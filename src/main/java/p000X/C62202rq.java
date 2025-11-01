package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemNewResult;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadFail;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadSuccess;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata;
import com.facebook.messaging.tray.plugins.loader.montage.TrayMontageLoaderImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2rq */
/* loaded from: classes2.dex */
public final class C62202rq implements C4G2 {

    /* renamed from: $t */
    public final int f140$t;
    public final Object A00;
    public final Object A01;

    public C62202rq(Object obj, Object obj2, int i) {
        this.f140$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        EnumC37081iu enumC37081iu;
        if (this.f140$t == 0) {
            C28M c28m = (C28M) obj;
            C29R c29r = (C29R) obj2;
            C24750yX.A0I(c28m, c29r);
            boolean zA1W = C18O.A1W(c29r.A00.errorCode, EnumC37701k2.ORCA_STALE_WEB_DATA);
            ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A01;
            if (zA1W) {
                threadListItemSupplierImplementation.A01 = null;
                enumC37081iu = EnumC37081iu.A04;
            } else {
                threadListItemSupplierImplementation.A01 = c29r;
                enumC37081iu = EnumC37081iu.A03;
            }
            threadListItemSupplierImplementation.A03 = enumC37081iu;
            threadListItemSupplierImplementation.A0H.A00.set(enumC37081iu);
            ((C28C) C273418w.A0D(threadListItemSupplierImplementation.A0B)).A00();
            threadListItemSupplierImplementation.A0D.A00("THREAD_LIST", "thread list loading failed");
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            EnumC37101iw enumC37101iw = c28m.A04;
            String string = enumC37101iw == null ? "" : enumC37101iw.toString();
            String string2 = c29r.toString();
            String str = threadListItemSupplierImplementation.A02.A02.A00;
            C24750yX.A0J(string, string2);
            ThreadListLoadFail threadListLoadFail = new ThreadListLoadFail("thread_list_load_fail");
            threadListLoadFail.A03 = zA1W;
            threadListLoadFail.A02 = string;
            threadListLoadFail.A01 = string2;
            threadListLoadFail.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945wA00.Cjl(threadListLoadFail);
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        if (this.f140$t == 0) {
            C37091iv c37091iv = (C37091iv) obj2;
            C24750yX.A0G(c37091iv, 1);
            ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A01;
            C56552fx c56552fx = (C56552fx) threadListItemSupplierImplementation.A06.get();
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            if (c37091iv.A01.A05.asBoolean(false)) {
                C56552fx.A00(C18N.A0G(), fbUserSession, c56552fx);
            }
            ((C28C) C273418w.A0D(threadListItemSupplierImplementation.A0B)).A00();
            C1ON.A00().Cjl(new ThreadListLoadSuccess(c37091iv.A03.toString(), c37091iv.A02.A00));
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        if (this.f140$t == 0) {
            C24750yX.A0G(listenableFuture, 1);
            ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A01;
            threadListItemSupplierImplementation.A01 = null;
            EnumC37081iu enumC37081iu = EnumC37081iu.A02;
            threadListItemSupplierImplementation.A03 = enumC37081iu;
            threadListItemSupplierImplementation.A0H.A00.set(enumC37081iu);
            ((C30041Ly) C273418w.A0D(((C28C) C273418w.A0D(threadListItemSupplierImplementation.A0B)).A00)).A01(listenableFuture);
            threadListItemSupplierImplementation.A0D.A00("THREAD_LIST", "thread list async loading started");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        if (this.f140$t == 0) {
            C37091iv c37091iv = (C37091iv) obj2;
            C24750yX.A0G(c37091iv, 1);
            ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A01;
            threadListItemSupplierImplementation.A02 = c37091iv;
            threadListItemSupplierImplementation.A0J.A03(c37091iv);
            threadListItemSupplierImplementation.A01 = null;
            EnumC37081iu enumC37081iu = threadListItemSupplierImplementation.A02.A02.A02 ? EnumC37081iu.A05 : EnumC37081iu.A04;
            threadListItemSupplierImplementation.A03 = enumC37081iu;
            threadListItemSupplierImplementation.A0H.A00.set(enumC37081iu);
            threadListItemSupplierImplementation.A0D.A00("THREAD_LIST", "thread list result changed");
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            EnumC28201Db enumC28201Db = threadListItemSupplierImplementation.A0F;
            if (enumC28201Db == EnumC28201Db.A02) {
                C273418w.A0G(threadListItemSupplierImplementation.A0A);
                if (C35701gQ.A00(fbUserSession, enumC28201Db)) {
                    ImmutableList immutableList = threadListItemSupplierImplementation.A02.A02.A01;
                    int size = immutableList.size();
                    int i = 0;
                    for (int i2 = threadListItemSupplierImplementation.A00; i2 < size; i2++) {
                        ThreadSummary threadSummary = (ThreadSummary) immutableList.get(i2);
                        C24750yX.A0F(threadSummary);
                        boolean zA0H = C2P5.A0H(threadSummary);
                        if (zA0H) {
                            i++;
                        }
                        ((C2RD) threadListItemSupplierImplementation.A08.A00.get()).A07(fbUserSession, enumC28201Db, String.valueOf(threadSummary.A0i.A0w()), i2, threadSummary.A0O, threadListItemSupplierImplementation.A0C.A01, zA0H);
                    }
                    if (immutableList.size() - threadListItemSupplierImplementation.A00 > 0) {
                        ((C2RD) C273418w.A0D(threadListItemSupplierImplementation.A08)).A06(fbUserSession, enumC28201Db, Boolean.valueOf(i > 0), threadListItemSupplierImplementation.A0C.A01);
                    }
                    threadListItemSupplierImplementation.A00 = immutableList.size();
                }
            }
            C1ON.A00().Cjl(new ThreadListItemNewResult(threadListItemSupplierImplementation.A02.A02.A00));
            return;
        }
        C36171hI c36171hI = (C36171hI) obj2;
        C24750yX.A0G(c36171hI, 1);
        TrayMontageLoaderImpl trayMontageLoaderImpl = (TrayMontageLoaderImpl) this.A01;
        if (C18N.A1X(C31991Xn.A00(trayMontageLoaderImpl.A02.A00), 72340009613856617L) && C24750yX.areEqual(trayMontageLoaderImpl.A00, c36171hI)) {
            return;
        }
        C56682gM c56682gM = (C56682gM) C273418w.A0D(trayMontageLoaderImpl.A04);
        ImmutableList immutableListA0d = C18N.A0d(trayMontageLoaderImpl.A00.A00);
        List<MontageBucketPreview> listA0p = c36171hI.A00;
        ImmutableList immutableListA0d2 = C18N.A0d(listA0p);
        synchronized (c56682gM) {
            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0d2);
            Iterator<E> it = immutableListA0d2.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(((MontageBucketPreview) it.next()).A05.A17);
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA1S);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it2 = immutableListA0d.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!setA0x.contains(((MontageBucketPreview) next).A05.A17)) {
                    arrayListA0t.add(next);
                }
            }
            C4GG c4ggA0e = C18N.A0e(C18N.A0d(arrayListA0t));
            while (c4ggA0e.hasNext()) {
                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) c4ggA0e.next();
                C56692gN c56692gNA04 = c56682gM.A04(String.valueOf(montageBucketPreview != null ? montageBucketPreview.A05.A17 : null));
                if (c56692gNA04 != null) {
                    if (false != c56692gNA04.A0W) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0W = false;
                    if (c56692gNA04.A0J != null) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0J = null;
                    if (c56692gNA04.A0K != null) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0K = null;
                    if (c56692gNA04.A0I != null) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0I = null;
                    if (c56692gNA04.A0M != null) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0M = null;
                    if (false != c56692gNA04.A0Q) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0Q = false;
                    if (c56692gNA04.A0H != null) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0H = null;
                    c56692gNA04.A0X = true;
                    C56692gN.A00(c56692gNA04);
                }
            }
            C4GG c4ggA0e2 = C18N.A0e(immutableListA0d2);
            while (c4ggA0e2.hasNext()) {
                C56682gM.A02(null, (MontageBucketPreview) c4ggA0e2.next(), c56682gM, null, null, null, null);
            }
        }
        C02M.A05("ANL:MontageListLoader.Callback", -2003232012);
        trayMontageLoaderImpl.A00 = c36171hI;
        C35881gm c35881gm = (C35881gm) this.A00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) trayMontageLoaderImpl.A06.A00;
        if (mobileConfigUnsafeContext.Ac4(36322959330856503L)) {
            C24750yX.A0B(listA0p);
            listA0p = AbstractC12100Xa.A0p(listA0p, C18N.A03(mobileConfigUnsafeContext, 36604434307488941L));
        } else {
            C24750yX.A0B(listA0p);
        }
        if (mobileConfigUnsafeContext.Ac4(36322959330266675L)) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj3 : listA0p) {
                MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) obj3;
                if (montageBucketPreview2.A0B || montageBucketPreview2.A0D) {
                    arrayListA0t2.add(obj3);
                }
            }
            listA0p = arrayListA0t2;
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0p);
        for (MontageBucketPreview montageBucketPreview3 : listA0p) {
            C56452fc c56452fc = new C56452fc();
            c56452fc.A00(montageBucketPreview3.A05);
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            c35821ggA00.A01(TrayListItemMontageMetadata.A01, new TrayListItemMontageMetadata(montageBucketPreview3));
            c56452fc.A01(c35821ggA00.A00());
            arrayListA1S2.add(new C56462fd(c56452fc));
        }
        c35881gm.A00(arrayListA1S2, "MONTAGE");
        C02M.A00(-221440997);
    }
}
