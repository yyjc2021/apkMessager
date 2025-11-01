package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.874, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass874 extends C0RQ implements Function1 {
    public final /* synthetic */ List $contentList;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ EnumC28021Bz $entrypoint;
    public final /* synthetic */ String $errorMsg = null;
    public final /* synthetic */ Map $extra;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C83W $lsActionCategory;
    public final /* synthetic */ EnumC125845w6 $lsTargetType;
    public final /* synthetic */ C113955Wf $message;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ EnumC125855w8 $xmaEvent;
    public final /* synthetic */ C5w7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass874(Context context, C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, FbUserSession fbUserSession, C5w7 c5w7, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, C113955Wf c113955Wf, List list, Map map) {
        super(1);
        this.this$0 = c5w7;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$xmaEvent = enumC125855w8;
        this.$message = c113955Wf;
        this.$threadKey = threadKey;
        this.$lsActionCategory = c83w;
        this.$lsTargetType = enumC125845w6;
        this.$entrypoint = enumC28021Bz;
        this.$extra = map;
        this.$contentList = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C5w7 c5w7 = this.this$0;
        C03R c03rA08 = C5w7.A08(this.$fbUserSession, c5w7, (List) obj);
        String str = (String) c03rA08.first;
        Boolean bool = (Boolean) c03rA08.second;
        C5w7 c5w72 = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        EnumC125855w8 enumC125855w8 = this.$xmaEvent;
        C113955Wf c113955Wf = this.$message;
        ThreadKey threadKey = this.$threadKey;
        C5w7.A0D(this.$lsActionCategory, this.$lsTargetType, enumC125855w8, fbUserSession, c5w72, threadKey, this.$entrypoint, c113955Wf, bool, str, this.$errorMsg, this.$contentList, this.$extra);
        return C0Es.A00;
    }
}
