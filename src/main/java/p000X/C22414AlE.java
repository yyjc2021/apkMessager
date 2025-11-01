package p000X;

import android.net.Uri;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.plugins.reviewbanner.UgcReviewBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.seecommunitybanneractionhandler.GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation;
import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSharingRepository;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlE */
/* loaded from: classes6.dex */
public final class C22414AlE implements MailboxCallback {

    /* renamed from: $t */
    public final int f893$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C22414AlE(Object obj, Object obj2, int i) {
        this.f893$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        switch (this.f893$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 4);
                str = "MCAMailboxAvatarsInfo";
                str2 = "AvatarsInfoValues";
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 46);
                str = "MCAMailboxFamilyCenterSupervision";
                str2 = "GetGuardianID";
                break;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) <= 0 || (string = ecsA0e.mResultSet.getString(0, 6)) == null) {
                    return;
                }
                UgcReviewBannerImplementation ugcReviewBannerImplementation = (UgcReviewBannerImplementation) this.A01;
                C273418w c273418w = (C273418w) this.A00;
                try {
                    Uri uriA04 = C0C4.A04(string);
                    if (uriA04 != null) {
                        ((C140926iV) C273418w.A0D(c273418w)).A0L(ugcReviewBannerImplementation.A00, uriA04, ugcReviewBannerImplementation.A01, EnumC93794aH.A05);
                        return;
                    }
                    return;
                } catch (SecurityException | UnsupportedOperationException unused) {
                    return;
                }
            case 3:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) == 0) {
                    return;
                }
                long jA06 = AbstractC22353AkE.A06(ecsA0n);
                C27800D4x.A00(((GroupChatUpgradeSeeCommunityBannerActionHandlerImplementation) this.A01).A00, (C27800D4x) this.A00, null, String.valueOf(jA06));
                return;
            case 4:
                MsysLiveLocationSharingRepository msysLiveLocationSharingRepository = (MsysLiveLocationSharingRepository) this.A01;
                AbstractC42681u7.A02(null, null, new C29043Dm5((InterfaceC36417HRx) this.A00, msysLiveLocationSharingRepository, (MailboxNullable) obj, null), AbstractC42831uN.A02(msysLiveLocationSharingRepository.A03), 3);
                return;
            case 5:
                ((Executor) AbstractC165617oR.A0o(this.A01)).execute(new RunnableC28732Dft((C25784CCw) AbstractC22359AkK.A0z(obj), (Function1) this.A00));
                return;
            case 6:
                C5RU c5ru = (C5RU) obj;
                C148506w7 c148506w7 = (C148506w7) this.A01;
                C24750yX.A0F(c5ru);
                C148506w7.A02(c5ru, ((C113935Wc) this.A00).A00, c148506w7, false);
                return;
            case 7:
                MailboxObservable mailboxObservable = (MailboxObservable) obj;
                Class clsA0z = AbstractC93734aB.A0z(mailboxObservable, 0);
                Map map = C08O.A03;
                C24750yX.A0G(clsA0z, 1);
                AbstractC069208n.A01(clsA0z);
                final C5Rt c5Rt = (C5Rt) this.A01;
                final Function1 function1 = (Function1) this.A00;
                mailboxObservable.addResultCallback(new MailboxCallback() { // from class: X.5SI
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public final void onCompletion(Object obj2) {
                        c5Rt.postValue(function1.invoke(obj2));
                    }
                });
                return;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                E91 e91 = (E91) this.A00;
                C24750yX.A0F(mailboxNullable);
                ECS ecs = (ECS) mailboxNullable.value;
                boolean z = false;
                if (ecs != null && C18N.A04(ecs) > 0) {
                    z = true;
                }
                e91.BwT(true, z);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, c22420AlKA01);
    }
}
