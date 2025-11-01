package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75023cM extends C0RQ implements Function1 {
    public static final C75023cM A00 = new C75023cM();

    public C75023cM() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[PHI: r1
      PHI (r1v2 int) = (r1v1 int), (r1v4 int) binds: [B:6:0x0022, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        C24750yX.A0F(stackTrace);
        C24750yX.A0G(stackTrace, 0);
        int length = stackTrace.length;
        int i = length - 1;
        int i2 = 15 > i ? i : 15;
        int i3 = 25;
        if (25 > length) {
            i3 = length;
            if (i2 <= length) {
                while (true) {
                    sbA0k.append(stackTrace[i2]);
                    sbA0k.append('\n');
                    if (i2 == i3) {
                        break;
                    }
                    i2++;
                }
            }
        }
        map.put(Property.SYMBOL_Z_ORDER_SOURCE, sbA0k.toString());
        return C0Es.A00;
    }
}
