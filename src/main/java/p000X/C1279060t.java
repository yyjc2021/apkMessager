package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.60t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1279060t extends C0RQ implements C08Q {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $reason;
    public final /* synthetic */ C82823sl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1279060t(FbUserSession fbUserSession, C82823sl c82823sl, String str) {
        super(4);
        this.this$0 = c82823sl;
        this.$fbUserSession = fbUserSession;
        this.$reason = str;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) obj;
        String str2 = (String) obj2;
        C24750yX.A0I(str, str2);
        C82913sv c82913sv = this.this$0.A0I;
        String str3 = this.$reason;
        C82913sv.A02(c82913sv, null, C0RG.A0H, null, str, str2, null, str3, (String) obj3);
        return C0Es.A00;
    }
}
