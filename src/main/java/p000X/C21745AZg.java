package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AZg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21745AZg extends C0RQ implements Function1 {
    public final /* synthetic */ long $bannerPk;
    public final /* synthetic */ C142566lf $clientBannerModel;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C142886mD $proactiveWarningMsysBannerManager;
    public final /* synthetic */ ThreadKey $threadKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21745AZg(FbUserSession fbUserSession, ThreadKey threadKey, C142886mD c142886mD, C142566lf c142566lf, long j) {
        super(1);
        this.$threadKey = threadKey;
        this.$clientBannerModel = c142566lf;
        this.$bannerPk = j;
        this.$proactiveWarningMsysBannerManager = c142886mD;
        this.$fbUserSession = fbUserSession;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey = this.$threadKey;
        if (threadKey != null) {
            this.$proactiveWarningMsysBannerManager.A06(this.$fbUserSession, threadKey);
        }
        InterfaceC22035AeX interfaceC22035AeX = this.$clientBannerModel.A07;
        if (interfaceC22035AeX != null) {
            interfaceC22035AeX.Br7(this.$bannerPk);
        }
        return C0Es.A00;
    }
}
