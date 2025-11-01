package p000X;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class RDC implements C45K {
    public final C0M4 A01 = C271918d.A00(65997);
    public final ConcurrentHashMap A03 = AbstractC50863Ofy.A15();
    public final C0M4 A00 = C271818c.A00(16518);
    public final Object A02 = AnonymousClass001.A0S();

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(RDC rdc, String str) {
        boolean z;
        for (EnumC52153Pdd enumC52153Pdd : EnumC52153Pdd.values()) {
            if (!rdc.A03.containsKey(enumC52153Pdd)) {
                return;
            }
        }
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) rdc.A00.get(), "external_zero_balance_detection");
        ConcurrentHashMap concurrentHashMap = rdc.A03;
        if (concurrentHashMap.get(EnumC52153Pdd.ZERO_BALANCE_DETECTION) == EnumC57432hl.FULL_BALANCE) {
            z = concurrentHashMap.get(EnumC52153Pdd.EXTERNAL_BALANCE_DETECTION) == EnumC57432hl.NO_BALANCE;
        }
        String strA06 = ((C36881iW) rdc.A01.get()).A06();
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("step", AbstractC53260Q9m.A00(C0RG.A0Y));
            c62112rgA0A.A5N("is_special_pricing", Boolean.valueOf(z));
            AbstractC50866Og1.A1F(c62112rgA0A, str, strA06);
        }
        concurrentHashMap.clear();
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        synchronized (this.A02) {
            String strA06 = ((C36881iW) this.A01.get()).A06();
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A00.get(), "external_zero_balance_detection");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("step", AbstractC53260Q9m.A00(C0RG.A0C));
                c62112rgA0A.A7f("zero_balance_result", enumC57432hl.logEvent);
                AbstractC50866Og1.A1F(c62112rgA0A, str, strA06);
            }
            this.A03.put(EnumC52153Pdd.ZERO_BALANCE_DETECTION, enumC57432hl);
            AbstractC44812L6r.A1F(context);
            A00(this, str);
        }
    }
}
