package p000X;

import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2;
import com.facebook.messaging.communitymessaging.unread.calculator.count.CommunityListUnreadCountsFlowFactory$create$$inlined$map$1$2;
import com.facebook.messaging.encryptedbackups.appjob.InfiniteRetroactiveBackupsStartupJob;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelServerNotificationDataSource;
import com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer.ReplyReminderJewelContentResolver;
import com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer.ReplyReminderJewelResultsTransformer$transformAll$1;

/* renamed from: X.8q1 */
/* loaded from: classes5.dex */
public final class C186448q1 extends C0M7 {

    /* renamed from: $t */
    public final int f425$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186448q1(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f425$t = i;
        this.A03 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C186448q1) && ((C186448q1) obj).f425$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f425$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return TriggerBasedInvalidationTracker.A00(null, (TriggerBasedInvalidationTracker) this.A03, this);
            case 1:
                return ((TriggerBasedInvalidationTracker) this.A03).A05(this);
            case 2:
                return ((FlowUtil$createFlow$$inlined$map$1$2) this.A03).emit(null, this);
            case 3:
                return ((CommunityListUnreadCountsFlowFactory$create$$inlined$map$1$2) this.A03).emit(null, this);
            case 4:
                return ((InfiniteRetroactiveBackupsStartupJob) this.A03).A00(this);
            case 5:
                return ((EbIrbBackupProgressApi) this.A03).A02(this);
            case 6:
                return ((JewelServerNotificationDataSource) this.A03).A00(null, null, null, this, 0);
            case 7:
                return ((ReplyReminderJewelContentResolver) this.A03).A00(null, this);
            default:
                return ((ReplyReminderJewelResultsTransformer$transformAll$1) this.A03).DFa(this);
        }
    }
}
