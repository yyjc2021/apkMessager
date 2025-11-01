package p000X;

import com.facebook.jewelnotification.mca.MailboxJewelNotificationJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class Ns6 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2916$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public Ns6(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f2916$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f2916$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, new MailboxNullable(null), 0, 1, MailboxFeature.listenForTaskCompletion(LAD.A00, (MailboxFutureImpl) this.A03, mailbox), null, "MCAMailboxAvatarArtifacto", "IssueFetchAvatarFeatureConfigs", L7S.A00(this, 0));
                break;
            case 1:
                NativeHolder nativeHolder = (NativeHolder) MailboxJewelNotificationJNI.dispatchOJOO(0, this.A00, obj, new L8H(this, 0));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            default:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                L7S l7sA00 = L7S.A00(this, 39);
                L7B l7b = C46263LvF.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxMinosPushNotification", "MinosFetchSenderKey", l7sA00);
                break;
        }
    }
}
