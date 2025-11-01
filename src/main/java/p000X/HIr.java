package p000X;

import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity.ReachabilitySettingsActivity;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class HIr extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f2081$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIr(Object obj, int i) {
        super(2, obj, ReachabilitySettingsActivity.class, "attachFragment", "attachFragment(Lcom/facebook/base/fragment/FbFragment;Z)V", 0);
        this.f2081$t = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C62082rd c62082rd = (C62082rd) obj;
        boolean zA1U = AnonymousClass001.A1U(obj2);
        C24750yX.A0G(c62082rd, 0);
        ((MessengerSettingActivity) this.receiver).A3H(c62082rd, zA1U);
        return C0Es.A00;
    }
}
