package p000X;

import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.TriggerBasedInvalidationTracker$createFlow$1;
import androidx.room.driver.SupportSQLitePooledConnection;
import androidx.work.impl.WorkerWrapper;
import com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.quickpromotion.filterextensions.impl.PostLoadInitializer;

/* renamed from: X.8q2 */
/* loaded from: classes5.dex */
public final class C186458q2 extends C0M7 {

    /* renamed from: $t */
    public final int f426$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186458q2(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f426$t = i;
        this.A04 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C186458q2) && ((C186458q2) obj).f426$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f426$t;
        this.A03 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((TriggerBasedInvalidationTracker$createFlow$1.C00632) this.A04).emit(this, null);
            case 1:
                return TriggerBasedInvalidationTracker.A04((TriggerBasedInvalidationTracker) this.A04, this);
            case 2:
                return SupportSQLitePooledConnection.A00(null, (SupportSQLitePooledConnection) this.A04, this, null);
            case 3:
                return WorkerWrapper.A00((WorkerWrapper) this.A04, this);
            case 4:
                return IntegrityCheckStartupJob.A04(null, (IntegrityCheckStartupJob) this.A04, this);
            case 5:
                return IntegrityCheckStartupJob.A05(null, (IntegrityCheckStartupJob) this.A04, this);
            case 6:
                return ((MutationEngineImpl) this.A04).A01(this);
            default:
                return PostLoadInitializer.A00((PostLoadInitializer) this.A04, null, this);
        }
    }
}
