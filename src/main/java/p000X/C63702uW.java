package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2uW */
/* loaded from: classes2.dex */
public final class C63702uW implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f241$t;
    public final Object A00;

    public C63702uW(Object obj, int i) {
        this.f241$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        Map map;
        String str;
        switch (this.f241$t) {
            case 0:
                obj2 = this.A00;
                map = (Map) obj;
                str = Property.SYMBOL_Z_ORDER_SOURCE;
                map.put(str, obj2);
                return C0Es.A00;
            case 1:
                obj2 = this.A00;
                map = (Map) obj;
                str = "visibleRect";
                map.put(str, obj2);
                return C0Es.A00;
            case 2:
                ((Future) this.A00).cancel(false);
                return C0Es.A00;
            default:
                C2WO c2wo = (C2WO) this.A00;
                int iA01 = AnonymousClass001.A01(obj);
                return AbstractC10760Rg.A0k(c2wo.A08[iA01], ": ", c2wo.AlL(iA01).BD6());
        }
    }
}
