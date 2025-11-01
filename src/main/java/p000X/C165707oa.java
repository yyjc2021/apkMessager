package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165707oa extends C0RQ implements Function0 {
    public final /* synthetic */ C0K4 $customReactionIcon;
    public final /* synthetic */ boolean $isSearchEnabled = true;
    public final /* synthetic */ C0K4 $loggingHelper;
    public final /* synthetic */ C165697oZ $reactionsV2Gating;
    public final /* synthetic */ C0K4 $recentEmojisManager;
    public final /* synthetic */ C0K4 $searchEmojisManager;
    public final /* synthetic */ C140626hx $this_messengerReactionsFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165707oa(C165697oZ c165697oZ, C140626hx c140626hx, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44) {
        super(0);
        this.$this_messengerReactionsFeature = c140626hx;
        this.$recentEmojisManager = c0k4;
        this.$searchEmojisManager = c0k42;
        this.$loggingHelper = c0k43;
        this.$customReactionIcon = c0k44;
        this.$reactionsV2Gating = c165697oZ;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) AbstractC29061Hl.A06(this.$this_messengerReactionsFeature.Ao4(), 66588);
        InterfaceC90084Ig interfaceC90084IgAr1 = this.$this_messengerReactionsFeature.Ar1();
        C169537w7 c169537w7 = (C169537w7) this.$recentEmojisManager.getValue();
        C146636st c146636st = (C146636st) this.$searchEmojisManager.getValue();
        InterfaceC22284Aj4 interfaceC22284Aj4 = (InterfaceC22284Aj4) this.$loggingHelper.getValue();
        Context contextAZ5 = this.$this_messengerReactionsFeature.AZ5();
        Object value = this.$customReactionIcon.getValue();
        C24750yX.A0C(value);
        C140626hx c140626hx = this.$this_messengerReactionsFeature;
        return new C169547w8(contextAZ5, (Drawable) value, this.$reactionsV2Gating, interfaceC22284Aj4, c140626hx.Af7(), c169537w7, c146636st, interfaceC22346Ak7, interfaceC90084IgAr1, this.$isSearchEnabled, c140626hx.BIw().A15());
    }
}
