package p000X;

import android.content.Context;
import android.os.BaseBundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4J extends C0RQ implements Function2 {
    public final /* synthetic */ Function0 $addMentionsCallback;
    public final /* synthetic */ EnumC25928CKa $consentSurface;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ Fragment $fragment;
    public final /* synthetic */ Function0 $onDismissCallback;
    public final /* synthetic */ C143036mS this$0;
    public final /* synthetic */ String $acceptKey = "ai_bot_mentions_nux_accepted_key";
    public final /* synthetic */ String $requestKey = "ai_bot_mentions_nux_request_key";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4J(Context context, Fragment fragment, FbUserSession fbUserSession, C143036mS c143036mS, EnumC25928CKa enumC25928CKa, Function0 function0, Function0 function02) {
        super(2);
        this.this$0 = c143036mS;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$consentSurface = enumC25928CKa;
        this.$addMentionsCallback = function0;
        this.$onDismissCallback = function02;
        this.$fragment = fragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 function0;
        BaseBundle baseBundle = (BaseBundle) obj2;
        C24750yX.A0G(baseBundle, 1);
        if (baseBundle.getBoolean(this.$acceptKey)) {
            C143036mS c143036mS = this.this$0;
            FbUserSession fbUserSession = this.$fbUserSession;
            C24750yX.A0G(fbUserSession, 0);
            C143036mS.A03(c143036mS);
            CQ1 cq1A04 = C34781ei.A04(fbUserSession);
            this.this$0.A0P(this.$context, this.$fbUserSession, this.$consentSurface, cq1A04, false, true);
            function0 = this.$addMentionsCallback;
        } else {
            function0 = this.$onDismissCallback;
        }
        function0.invoke();
        AbstractC12000Wq.A00(this.$fragment, this.$requestKey);
        return C0Es.A00;
    }
}
