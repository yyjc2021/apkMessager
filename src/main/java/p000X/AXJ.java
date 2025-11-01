package p000X;

import android.content.res.Resources;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AXJ extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $broadcastStateSyncForOnState;
    public final /* synthetic */ C207029ru $loggingInfo;
    public final /* synthetic */ boolean $showEffectTray;
    public final /* synthetic */ boolean $showSidebar;
    public final /* synthetic */ boolean $usePersonalizedAvatarIfAvailable;
    public final /* synthetic */ Boolean $videoOnInOffState;
    public final /* synthetic */ A5W this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXJ(C207029ru c207029ru, A5W a5w, Boolean bool, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.this$0 = a5w;
        this.$loggingInfo = c207029ru;
        this.$videoOnInOffState = bool;
        this.$showEffectTray = z;
        this.$usePersonalizedAvatarIfAvailable = z2;
        this.$broadcastStateSyncForOnState = z3;
        this.$showSidebar = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        A5W.A01(this.$loggingInfo, this.this$0, this.$videoOnInOffState, this.$showEffectTray, this.$usePersonalizedAvatarIfAvailable, this.$broadcastStateSyncForOnState);
        if (this.$showSidebar) {
            AbstractC165617oR.A0N(this.this$0.A01).A0A(C0RG.A00);
        }
        return C0Es.A00;
    }
}
