package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.Gzl */
/* loaded from: classes7.dex */
public final class C35717Gzl implements HRA {
    public LZQ A00;
    public M1Z A01;
    public C35725Gzt A02;

    @Override // p000X.HRA
    public FullRefreshReason Aq2() {
        String strA01 = this.A00.A01(AbstractC33639Fsy.A00);
        if (strA01 == null) {
            strA01 = "";
        }
        return FullRefreshReason.A00(strA01);
    }

    @Override // p000X.HRA
    public long AvV() {
        return this.A00.A00(AbstractC33639Fsy.A02, -1L);
    }

    @Override // p000X.HRA
    public long AvZ() {
        return this.A00.A00(AbstractC33639Fsy.A03, -1L);
    }

    @Override // p000X.HRA
    public long Avd() {
        return this.A00.A00(AbstractC33639Fsy.A04, -1L);
    }

    @Override // p000X.HRA
    public boolean BHU() {
        return this.A00.A05(AbstractC33639Fsy.A09);
    }

    @Override // p000X.HRA
    public String BHW() {
        return this.A00.A01(AbstractC33639Fsy.A0A);
    }

    @Override // p000X.HRA
    public /* bridge */ /* synthetic */ Bundle BQ9(C34199GCc c34199GCc, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SQLiteDatabase sQLiteDatabase = this.A01.get();
        AbstractC058503g.A01(sQLiteDatabase, -1428112930);
        try {
            Bundle bundleA00 = this.A02.Aqx((C56615SLq) c34199GCc.A02).A00(c34199GCc);
            this.A00.A03(AbstractC33639Fsy.A03, c34199GCc.A00);
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, 459286654);
            return bundleA00;
        } catch (Throwable th) {
            try {
                AbstractC058503g.A03(sQLiteDatabase, 459286654);
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.HRA
    public void Cla(C34199GCc c34199GCc) {
    }

    @Override // p000X.HRA
    public void D0V(long j) throws SQLException {
        this.A00.A03(AbstractC33639Fsy.A02, j);
    }

    @Override // p000X.HRA
    public void D0X(long j) throws SQLException {
        this.A00.A03(AbstractC33639Fsy.A04, j);
    }

    @Override // p000X.HRA
    public void D57(FullRefreshReason fullRefreshReason, boolean z) throws SQLException {
        LZQ lzq = this.A00;
        lzq.A04(AbstractC33639Fsy.A09, z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        lzq.A04(AbstractC33639Fsy.A00, fullRefreshReason.toString());
    }

    @Override // p000X.HRA
    public boolean D8O(C34199GCc c34199GCc) {
        return false;
    }
}
