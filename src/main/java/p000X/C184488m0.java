package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184488m0 extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ EnumC28021Bz $entrypoint;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ Map $extra;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C83W $lsActionCategory;
    public final /* synthetic */ EnumC125845w6 $lsTargetType;
    public final /* synthetic */ Message $message;
    public final /* synthetic */ EnumC125855w8 $xmaEvent;
    public final /* synthetic */ C5w7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C184488m0(Context context, C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, FbUserSession fbUserSession, C5w7 c5w7, Message message, EnumC28021Bz enumC28021Bz, String str, Map map) {
        super(1);
        this.this$0 = c5w7;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$xmaEvent = enumC125855w8;
        this.$message = message;
        this.$lsActionCategory = c83w;
        this.$lsTargetType = enumC125845w6;
        this.$entrypoint = enumC28021Bz;
        this.$errorMsg = str;
        this.$extra = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C5w7 c5w7 = this.this$0;
        C03R c03rA08 = C5w7.A08(this.$fbUserSession, c5w7, (List) obj);
        String str = (String) c03rA08.first;
        Boolean bool = (Boolean) c03rA08.second;
        C5w7 c5w72 = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        C5w7.A0C(this.$lsActionCategory, this.$lsTargetType, this.$xmaEvent, fbUserSession, c5w72, this.$message, this.$entrypoint, bool, str, this.$errorMsg, this.$extra);
        return C0Es.A00;
    }
}
