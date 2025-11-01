package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29720DxD extends C0RQ implements Function1 {
    public final /* synthetic */ String $communityId;
    public final /* synthetic */ C41681s6 $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $groupId;
    public final /* synthetic */ String $threadId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29720DxD(FbUserSession fbUserSession, C41681s6 c41681s6, String str, String str2, String str3) {
        super(1);
        this.$context = c41681s6;
        this.$fbUserSession = fbUserSession;
        this.$communityId = str;
        this.$groupId = str2;
        this.$threadId = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AbstractC22355AkG.A12(82391);
        AbstractC165607oQ.A1O(this.$context);
        C27690Czz.A00(this.$fbUserSession, this.$communityId, this.$groupId, this.$threadId, AbstractC165597oP.A00(739), "suspend_member_sheet");
        return C0Es.A00;
    }
}
