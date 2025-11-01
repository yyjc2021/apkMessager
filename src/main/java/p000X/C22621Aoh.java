package p000X;

import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Aoh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22621Aoh extends C0RQ implements Function0 {
    public final /* synthetic */ String $packName;
    public final /* synthetic */ int $pageSize = 500;
    public final /* synthetic */ String $templateName;
    public final /* synthetic */ String $userIdsValue;
    public final /* synthetic */ AvatarArtifactMsys this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22621Aoh(AvatarArtifactMsys avatarArtifactMsys, String str, String str2, String str3) {
        super(0);
        this.this$0 = avatarArtifactMsys;
        this.$packName = str;
        this.$templateName = str2;
        this.$userIdsValue = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        LAD lad = this.this$0.A01;
        String str = this.$packName;
        String str2 = this.$templateName;
        String str3 = this.$userIdsValue;
        int i = this.$pageSize;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(lad, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (!interfaceExecutorC879147rA0P.CtE(new C22623Aoj(new C22622Aoi(lad, interfaceExecutorC879147rA0P), lad, mailboxFutureImplA04, str, str2, str3, i))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
