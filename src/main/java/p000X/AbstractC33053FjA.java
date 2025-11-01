package p000X;

import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;

/* renamed from: X.FjA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33053FjA {
    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(EJ2 ej2) {
        int i;
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = ej2.A06;
        if (unifiedPresenceViewLoggerItem != null) {
            i = unifiedPresenceViewLoggerItem.A00 == null ? 9 : 14;
        }
        EnumC32461FLd enumC32461FLd = ej2.A05;
        String strA00 = enumC32461FLd == EnumC32461FLd.A02 ? ej2.A00 != null ? C18M.A00(111) : "active_now" : "none";
        long jA09 = AbstractC93754aD.A09(ej2.A01);
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r("r", ej2.A09);
        c2l6A0v.A0o("u", enumC32461FLd.unitId);
        int i2 = ej2.A02;
        c2l6A0v.A0n("rp", i2);
        c2l6A0v.A0n("anrp", i2);
        c2l6A0v.A0n("ut", enumC32461FLd == EnumC32461FLd.A05 ? 68 : 1);
        c2l6A0v.A0n("tt", i);
        c2l6A0v.A0r("item_presence", strA00);
        c2l6A0v.A0o("last_active_time", jA09);
        return C24750yX.A03(c2l6A0v);
    }
}
