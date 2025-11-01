package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.GkE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35080GkE implements C4Bx {
    public final /* synthetic */ C33750Fuz A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ Function1 A02;

    public C35080GkE(C33750Fuz c33750Fuz, ThreadKey threadKey, Function1 function1) {
        this.A00 = c33750Fuz;
        this.A01 = threadKey;
        this.A02 = function1;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        C24750yX.A0G(user, 0);
        C33750Fuz.A00(this.A00, this.A01, user, this.A02, false);
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0E("SecretConversationEducationNuxHelper", AbstractC10760Rg.A1C("failed to fetch other user, unable to open SC education bottom sheet ", th));
    }
}
