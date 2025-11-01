package p000X;

import com.meta.wearable.warp.core.api.transport.acdc.Device;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KoW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43979KoW extends C0RQ implements Function1 {
    public static final C43979KoW A00 = new C43979KoW();

    public C43979KoW() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        Object key = entry.getKey();
        Device device = (Device) entry.getValue();
        String strA02 = C0CQ.A02(device.A0I.B02().A03, 4);
        String strA03 = C0CQ.A03(C24750yX.A03(key), 4);
        String strValueOf = (device.A0S != EnumC39827IvY.A06 || device.A01 == null) ? String.valueOf(device.A0S) : "Connecting HIGH";
        JUI jui = device.A05;
        if (jui == null || (str = jui.A07) == null) {
            JUa jUa = device.A03;
            str = jUa != null ? jUa.A0A : device.A0T;
        }
        return AbstractC10760Rg.A12("  ", strA02, strA03, ": ", AbstractC10760Rg.A0k(strValueOf, " - ", str));
    }
}
