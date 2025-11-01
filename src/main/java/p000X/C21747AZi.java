package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AZi */
/* loaded from: classes5.dex */
public final class C21747AZi extends C0RQ implements Function1 {

    /* renamed from: $c */
    public final /* synthetic */ C44101wk f845$c;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C5W2 $message;
    public final /* synthetic */ InterfaceC21908AcS $renderableMessage;
    public final /* synthetic */ int $textColor;
    public final /* synthetic */ C6BA $vc;
    public final /* synthetic */ C169287vh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C21747AZi(FbUserSession fbUserSession, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, C5W2 c5w2, C169287vh c169287vh, int i) {
        super(1);
        this.this$0 = c169287vh;
        this.$fbUserSession = fbUserSession;
        this.f845$c = c44101wk;
        this.$message = c5w2;
        this.$vc = c6ba;
        this.$renderableMessage = interfaceC21908AcS;
        this.$textColor = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        C24750yX.A0G(charSequence, 0);
        C169287vh c169287vh = this.this$0;
        return C169287vh.A00(this.$fbUserSession, this.f845$c, this.$vc, this.$renderableMessage, this.$message, c169287vh, charSequence, this.$textColor);
    }
}
