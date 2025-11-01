package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.LongSparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sync.delta.PrefetchedSyncData;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Gzm */
/* loaded from: classes7.dex */
public final class C35718Gzm implements HRA {
    public FbUserSession A00;
    public GE5 A01;
    public C44A A02;
    public C32972FgO A03;
    public C35726Gzu A04;
    public C32717Fa2 A05;

    @Override // p000X.HRA
    public FullRefreshReason Aq2() {
        String strA01 = this.A01.A01(AbstractC101554oX.A00);
        if (strA01 == null) {
            strA01 = "";
        }
        return FullRefreshReason.A00(strA01);
    }

    @Override // p000X.HRA
    public long AvV() {
        return this.A01.A00(AbstractC101554oX.A02);
    }

    @Override // p000X.HRA
    public long AvZ() {
        return this.A03.A00();
    }

    @Override // p000X.HRA
    public long Avd() {
        return this.A01.A00(AbstractC101554oX.A04);
    }

    @Override // p000X.HRA
    public boolean BHU() {
        return this.A01.A04(AbstractC101554oX.A05, false);
    }

    @Override // p000X.HRA
    public String BHW() {
        return this.A01.A01(AbstractC101554oX.A08);
    }

    @Override // p000X.HRA
    public /* bridge */ /* synthetic */ Bundle BQ9(C34199GCc c34199GCc, Object obj) throws Exception {
        Bundle bundleA0Z;
        PrefetchedSyncData prefetchedSyncData = (PrefetchedSyncData) obj;
        try {
            SQLiteDatabase sQLiteDatabaseAVx = this.A02.A00.AVx();
            AbstractC058503g.A01(sQLiteDatabaseAVx, -1428112930);
            try {
                Object obj2 = c34199GCc.A02;
                C32394FEw c32394FEw = (C32394FEw) obj2;
                if (c32394FEw.setField_ != 1 || ((H2P) C32394FEw.A00(c32394FEw, 1)).numNoOps == null || ((H2P) C32394FEw.A00(c32394FEw, 1)).numNoOps.intValue() <= 1) {
                    AbstractC35722Gzq abstractC35722GzqAqx = this.A04.Aqx(c32394FEw);
                    long j = c34199GCc.A00;
                    abstractC35722GzqAqx.A0a(obj2);
                    bundleA0Z = abstractC35722GzqAqx.A0Z(prefetchedSyncData, c34199GCc);
                    PrefetchedSyncData prefetchedSyncDataA00 = GG3.A00(bundleA0Z, prefetchedSyncData);
                    if (prefetchedSyncData != prefetchedSyncDataA00) {
                        bundleA0Z.putParcelable("updatedPrefetchData", prefetchedSyncDataA00);
                    }
                    this.A03.A01(j);
                } else {
                    this.A03.A01((c34199GCc.A00 + ((H2P) C32394FEw.A00(c32394FEw, 1)).numNoOps.intValue()) - 1);
                    bundleA0Z = C18N.A0G();
                }
                sQLiteDatabaseAVx.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseAVx, 459286654);
                return bundleA0Z;
            } finally {
            }
        } catch (Exception e) {
            C18960nH.A0O("MessagesSyncDbHandler", "Error applying delta type %d seqid %d error: %s", Integer.valueOf(((H08) c34199GCc.A02).setField_), Long.valueOf(c34199GCc.A00), e);
            throw e;
        }
    }

    @Override // p000X.HRA
    public void Cla(C34199GCc c34199GCc) {
        C35726Gzu c35726Gzu = this.A04;
        Object obj = c34199GCc.A02;
        ImmutableSet immutableSetA0a = c35726Gzu.Aqx((C32394FEw) obj).A0a(obj);
        if (immutableSetA0a.isEmpty()) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableSetA0a.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA0t, ECF.A0m(it).A0w());
        }
        C32717Fa2 c32717Fa2 = this.A05;
        AnonymousClass066.A04(((InterfaceC36387HQm) c32717Fa2.A03.get()).BYu());
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            long jA07 = ECI.A07(it2);
            LongSparseArray longSparseArray = c32717Fa2.A01;
            Number number = (Number) longSparseArray.get(jA07);
            longSparseArray.put(jA07, number == null ? 1L : Long.valueOf(number.longValue() + 1));
        }
    }

    @Override // p000X.HRA
    public void D0V(long j) {
        this.A01.A03(AbstractC101554oX.A02, Long.toString(j));
    }

    @Override // p000X.HRA
    public void D0X(long j) {
        this.A01.A03(AbstractC101554oX.A04, Long.toString(j));
    }

    @Override // p000X.HRA
    public void D57(FullRefreshReason fullRefreshReason, boolean z) {
        GE5 ge5 = this.A01;
        ge5.A03(AbstractC101554oX.A05, z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        ge5.A03(AbstractC101554oX.A00, fullRefreshReason.toString());
    }

    @Override // p000X.HRA
    public boolean D8O(C34199GCc c34199GCc) {
        return this.A04.Aqx((C32394FEw) c34199GCc.A02).A0e(c34199GCc);
    }
}
