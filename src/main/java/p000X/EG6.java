package p000X;

import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.simplejni.NativeHolder;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes7.dex */
public final class EG6 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1646$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public EG6(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1646$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1646$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext = (PrivacyContext) this.A03;
                ECV ecvA02 = ECV.A02(this, 36);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "OptimisticCancelPendingMemberRequestForThread", ecvA02);
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext2 = (PrivacyContext) this.A03;
                ECV ecvA022 = ECV.A02(this, 57);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, null, privacyContext2, "MCAMailboxCommunity", "VerifyCommunityChannelListSynced", ecvA022);
                break;
            case 2:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext3 = (PrivacyContext) this.A03;
                ECV ecvA023 = ECV.A02(this, 60);
                L7B l7b3 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0x, 0, 0, null, privacyContext3, "MCAMailboxCommunity", "GetCommunityChannelByThreadKey", ecvA023);
                break;
            case 3:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x2 = ECF.A0x(null);
                PrivacyContext privacyContext4 = (PrivacyContext) this.A03;
                ECV ecvA024 = ECV.A02(this, 62);
                L7B l7b4 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, mailboxNullableA0x2, 0, 0, null, privacyContext4, "MCAMailboxCommunity", "GetCommunityFolder", ecvA024);
                break;
            case 4:
                NativeHolder nativeHolder = (NativeHolder) MailboxMemoriesJNI.dispatchOJOO(6, this.A00, obj, ECr.A00(this, 8));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A03;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A02;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            default:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x3 = ECF.A0x(null);
                PrivacyContext privacyContext5 = (PrivacyContext) this.A03;
                ECV ecvA025 = ECV.A02(this, MapboxConstants.ANIMATION_DURATION_SHORT);
                String strA00 = C18M.A00(140);
                L7B l7b5 = C479629e.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, mailboxNullableA0x3, 0, 0, null, privacyContext5, strA00, "QuickPromotionByActionId", ecvA025);
                break;
        }
    }
}
