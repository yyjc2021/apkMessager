package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.shortlink.ThirdPartyShortlinkIntentHandler;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class GxS implements MailboxCallback {

    /* renamed from: $t */
    public final int f1981$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public GxS(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1981$t = i;
        this.A01 = obj3;
        this.A00 = j;
        this.A02 = obj4;
        this.A03 = obj;
        this.A04 = obj2;
        this.A05 = obj5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Object obj2;
        ListenableFuture listenableFutureA00;
        switch (this.f1981$t) {
            case 0:
                int i = ((C5RU) obj).A00;
                DAS das = (DAS) this.A05;
                if (i != 0) {
                    DAS.A00(das).A02(Long.valueOf(this.A00), (Long) this.A02, "failed_to_fetch_community_join_info");
                    Function0 function0 = (Function0) this.A04;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    AbstractC22358AkJ.A12(das.A00, das.A0J, 2132023306);
                    break;
                } else {
                    DAS.A00(das).A03("fetch_join_flow_data_with_community_id_succeed");
                    AbstractC22352AkD.A1R(this.A01);
                    break;
                }
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ThreadKey threadKey = (ThreadKey) this.A04;
                C4H5 c4h5 = (C4H5) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                String strValueOf = String.valueOf(this.A00);
                ECS ecs = (ECS) mailboxNullable.value;
                C209889yj.A00(fbUserSession, threadKey, c4h5, strValueOf, ecs != null ? AbstractC22357AkI.A0s(ecs, 0) : null);
                break;
            case 2:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C56332fO c56332fO = (C56332fO) this.A02;
                C24750yX.A0F(c56332fO);
                EnumC198449Za enumC198449Za = (EnumC198449Za) this.A01;
                if (mailboxNullable2 == null || (obj2 = mailboxNullable2.value) == null || (string = obj2.toString()) == null) {
                    string = "-1";
                }
                TTy.A02(c56332fO, (EnumC77263iL) this.A04, enumC198449Za, (EnumC56823SXl) this.A03, string, this.A00);
                break;
            default:
                C35934H7y c35934H7y = (C35934H7y) this.A01;
                long j = this.A00;
                C83493uC c83493uC = (C83493uC) this.A02;
                Context context = (Context) this.A03;
                Intent intent = (Intent) this.A04;
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A05;
                try {
                    if (((Boolean) obj).booleanValue()) {
                        ((ThirdPartyShortlinkIntentHandler) c35934H7y.A00).A0D.get();
                        listenableFutureA00 = c83493uC.A0C(context, intent, ThreadKey.A0A(j));
                    } else {
                        listenableFutureA00 = GCX.A00(((ThirdPartyShortlinkIntentHandler) c35934H7y.A00).A0F);
                    }
                    abstractC62992t9.set(listenableFutureA00.get());
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                    ECG.A1S(abstractC62992t9, false);
                    return;
                }
        }
    }
}
