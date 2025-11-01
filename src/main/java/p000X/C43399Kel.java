package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kel */
/* loaded from: classes8.dex */
public final class C43399Kel extends C0RQ implements Function0 {
    public final /* synthetic */ AbstractC40099J0n $accessQplHelper = null;
    public final /* synthetic */ C41968Jsf $actionHelper;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C41870Jqq $eventLogger;
    public final /* synthetic */ boolean $isSingleProfile;
    public final /* synthetic */ Function0 $onLoginFinished;
    public final /* synthetic */ Function0 $onLoginStarted;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ IK9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43399Kel(Context context, C479229a c479229a, IK9 ik9, C41870Jqq c41870Jqq, C41968Jsf c41968Jsf, Function0 function0, Function0 function02, boolean z) {
        super(0);
        this.$isSingleProfile = z;
        this.$eventLogger = c41870Jqq;
        this.this$0 = ik9;
        this.$actionHelper = c41968Jsf;
        this.$context = context;
        this.$this_render = c479229a;
        this.$onLoginStarted = function0;
        this.$onLoginFinished = function02;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C41870Jqq.A01("aymh_profiles_loaded_after_filtering");
        this.this$0.A00.A01.run();
        AbstractC41130Jcf.A01(this.$isSingleProfile ? "SINGLE_PROFILE_AYMH_SCREEN" : "MULTI_PROFILE_AYMH_SCREEN");
        C41968Jsf c41968Jsf = this.$actionHelper;
        Context context = this.$context;
        C24750yX.A0G(context, 0);
        AnonymousClass001.A09().post(new RunnableC43035KVj(context, c41968Jsf));
        AbstractC41130Jcf.A00(this.$this_render, this.$eventLogger, this.$actionHelper, this.$isSingleProfile ? "SINGLE_PROFILE_AYMH_SCREEN" : "MULTI_PROFILE_AYMH_SCREEN", this.$onLoginStarted, this.$onLoginFinished);
        return C0Es.A00;
    }
}
