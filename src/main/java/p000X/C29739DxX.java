package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29739DxX extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ CKR $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $messageId;
    public final /* synthetic */ String $messageText;
    public final /* synthetic */ InterfaceC44496Kxd $metaAIFragmentVisibilityCallback;
    public final /* synthetic */ InterfaceC44492KxZ $onResult;
    public final /* synthetic */ ThreadKey $threadKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29739DxX(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC44492KxZ interfaceC44492KxZ, InterfaceC44496Kxd interfaceC44496Kxd, CKR ckr, String str, String str2) {
        super(1);
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$messageText = str;
        this.$messageId = str2;
        this.$entryPoint = ckr;
        this.$metaAIFragmentVisibilityCallback = interfaceC44496Kxd;
        this.$onResult = interfaceC44492KxZ;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        boolean z = false;
        C24750yX.A0G(str, 0);
        Context context = this.$context;
        FbUserSession fbUserSession = this.$fbUserSession;
        ThreadKey threadKey = this.$threadKey;
        String str2 = this.$messageText;
        String str3 = this.$messageId;
        CKR ckr = this.$entryPoint;
        InterfaceC44496Kxd interfaceC44496Kxd = this.$metaAIFragmentVisibilityCallback;
        InterfaceC44492KxZ interfaceC44492KxZ = this.$onResult;
        String str4 = null;
        C24750yX.A0G(fbUserSession, 0);
        int i = 256031;
        AbstractC26618Cgi.A00(context, null, interfaceC44492KxZ, new C39671Isz(fbUserSession, interfaceC44496Kxd, new C40982JaC(ckr, new C41779JnP(0.0f, 2047, z, z), str4, str3, str2, str, str4, i, threadKey.A19(), threadKey.A16())));
        return C0Es.A00;
    }
}
