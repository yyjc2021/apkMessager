package p000X;

import android.content.Context;
import android.os.BatteryManager;

/* renamed from: X.04V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04V implements InterfaceC13230bV {
    public Context A00;

    public static BatteryManager A00(Context context) {
        return (BatteryManager) context.getSystemService("batterymanager");
    }

    public static void A01(BatteryManager batteryManager, C19700oY c19700oY) {
        C19700oY.A02(AbstractC19630oQ.A1V, c19700oY, batteryManager.getIntProperty(4));
        C19700oY.A02(AbstractC19630oQ.A1W, c19700oY, batteryManager.getIntProperty(1));
        C19700oY.A02(AbstractC19630oQ.A1X, c19700oY, batteryManager.getIntProperty(3));
        C19700oY.A02(AbstractC19630oQ.A1Y, c19700oY, batteryManager.getIntProperty(2));
        c19700oY.A09(AbstractC19630oQ.A1Z, Long.valueOf(batteryManager.getLongProperty(5)));
    }

    public static void A02(BatteryManager batteryManager, C19700oY c19700oY) {
        C19700oY.A02(AbstractC19630oQ.A1a, c19700oY, batteryManager.getIntProperty(6));
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A13;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        BatteryManager batteryManagerA00 = A00(this.A00);
        if (batteryManagerA00 != null) {
            A01(batteryManagerA00, c19700oY);
            A02(batteryManagerA00, c19700oY);
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
