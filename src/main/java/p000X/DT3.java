package p000X;

import com.facebook.forwardratelimit.mca.MailboxForwardRateLimitJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DT3 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1333$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public DT3(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f1333$t = i2;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006f  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecs;
        boolean z;
        Long nullableLong;
        MailboxObservableImpl mailboxObservableImpl;
        AbstractC89134Dp abstractC89134Dp;
        switch (this.f1333$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, MailboxFeature.listenForTaskCompletion(CBS.A00, (MailboxFutureImpl) this.A03, mailbox), null, "MCAMailboxCuckoo", "UpdateFolderOrganization", C22420AlK.A01(this, 36));
                return;
            case 1:
                NativeHolder nativeHolder = (NativeHolder) MailboxForwardRateLimitJNI.dispatchOIOO(0, this.A00, obj, C22388Ako.A00(this, 24));
                mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                abstractC89134Dp = (AbstractC89134Dp) this.A03;
                abstractC89134Dp.A01(nativeHolder);
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
                    return;
                }
                long j = ecs.mResultSet.getLong(0, 0);
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                C150636zf c150636zf = (C150636zf) this.A03;
                ECS ecs2 = (ECS) this.A02;
                int i = this.A00;
                if (!c150636zf.A04 || (nullableLong = ecs2.mResultSet.getNullableLong(i, 81)) == null) {
                    z = false;
                } else {
                    z = true;
                    if (nullableLong.longValue() != j) {
                    }
                }
                abstractC62992t9.set(Boolean.valueOf(z));
                return;
            case 3:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C22420AlK c22420AlKA01 = C22420AlK.A01(this, 73);
                String strA00 = AbstractC56223RyW.A00(25);
                L7B l7b = C37771kB.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, "OrcaMessagesForSendErrorNotification", c22420AlKA01);
                return;
            default:
                AbstractC1070851f.A06(this.A00);
                MailboxOrcaJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A03).A00);
                mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                abstractC89134Dp = null;
                break;
        }
        mailboxObservableImpl.setResult(abstractC89134Dp);
    }
}
