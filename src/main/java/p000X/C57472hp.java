package p000X;

import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;

/* renamed from: X.2hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57472hp {
    public final /* synthetic */ ZeroBalancePingController A00;

    public C57472hp(ZeroBalancePingController zeroBalancePingController) {
        this.A00 = zeroBalancePingController;
    }

    public void A00(EnumC57432hl enumC57432hl, String str) {
        ZeroBalancePingController zeroBalancePingController = this.A00;
        zeroBalancePingController.A02 = enumC57432hl;
        if (!"periodic".equals(str) || zeroBalancePingController.A06 || zeroBalancePingController.A04) {
            ZeroBalancePingController.A02(enumC57432hl, zeroBalancePingController, str);
        }
    }
}
