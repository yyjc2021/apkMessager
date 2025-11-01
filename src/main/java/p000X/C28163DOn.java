package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.imagine.model.PromptParams;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DOn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28163DOn implements InterfaceC164227ln {
    public final /* synthetic */ C0X0 A00;

    public C28163DOn(C0X0 c0x0) {
        this.A00 = c0x0;
    }

    @Override // p000X.InterfaceC164227ln
    public void Bd5(Context context, FbUserSession fbUserSession, BSV bsv, ThreadKey threadKey, CKZ ckz, PromptParams promptParams, String str, Function1 function1, boolean z) {
        C18P.A1I(fbUserSession, ckz);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            c22367AkTA0G.A0A(context, this.A00, bsv, threadKey, ckz, promptParams, str, function1, false, z);
        }
    }

    @Override // p000X.InterfaceC164227ln
    public void BdI(Context context, FbUserSession fbUserSession, ThreadKey threadKey, CKZ ckz, String str, Function1 function1) {
        C24750yX.A0G(ckz, 2);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            c22367AkTA0G.A09(context, this.A00, fbUserSession, threadKey, ckz, str, function1);
        }
    }

    @Override // p000X.InterfaceC164227ln
    public void BdJ(Context context, FbUserSession fbUserSession, BSV bsv, ThreadKey threadKey, CKZ ckz, String str, Function1 function1) {
        C18P.A1J(fbUserSession, ckz);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            c22367AkTA0G.A0B(context, this.A00, bsv, threadKey, ckz, str, C18O.A0e(), C22595AoE.A00(function1, 45), false);
        }
    }
}
