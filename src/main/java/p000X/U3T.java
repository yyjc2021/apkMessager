package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3T extends C0RQ implements Function2 {
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $forceDarkMode = false;
    public final /* synthetic */ String $surfaceName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3T(FbUserSession fbUserSession, String str, Function2 function2) {
        super(2);
        this.$fbUserSession = fbUserSession;
        this.$surfaceName = str;
        this.$content = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            TNp.A01(interfaceC10960Sg, this.$fbUserSession, this.$surfaceName, this.$content, 0, 0, this.$forceDarkMode);
        }
        return C0Es.A00;
    }
}
