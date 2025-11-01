package p000X;

import java.util.HashMap;

/* renamed from: X.A2f, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC21080A2f {
    public static final void A00(AbstractC52316PkX abstractC52316PkX, InterfaceC56158Rwx interfaceC56158Rwx, Integer num, String str, String str2, int i) {
        HashMap map;
        C24750yX.A0G(interfaceC56158Rwx, 0);
        C24750yX.A0G(abstractC52316PkX, 4);
        if (num != null) {
            map = new HashMap(1);
            map.put("photo_capture_type", AbstractC203499ku.A00(num));
        } else {
            map = null;
        }
        interfaceC56158Rwx.BfI(abstractC52316PkX, "photo_capture_failed", str, str2, str, map, i);
    }

    public static final void A01(InterfaceC56158Rwx interfaceC56158Rwx, Integer num, String str, int i) {
        HashMap map;
        C24750yX.A0G(interfaceC56158Rwx, 0);
        if (num != null) {
            map = new HashMap(1);
            map.put("photo_capture_type", AbstractC203499ku.A00(num));
        } else {
            map = null;
        }
        interfaceC56158Rwx.BfJ("photo_capture_finished", str, map, i);
    }

    public static final void A02(InterfaceC56158Rwx interfaceC56158Rwx, Integer num, String str, int i) {
        C24750yX.A0G(interfaceC56158Rwx, 0);
        C24750yX.A0G(num, 3);
        HashMap map = new HashMap(1);
        map.put("photo_capture_type", AbstractC203499ku.A00(num));
        interfaceC56158Rwx.BfJ("photo_capture_requested", str, map, i);
    }
}
