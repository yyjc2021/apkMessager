package p000X;

import com.facebook.litho.ComponentsSystrace;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4Gn */
/* loaded from: classes3.dex */
public class C89744Gn implements C4BK, C4BZ {
    public C1GF A00;
    public final int A01;
    public final C1GE A02;
    public final Object[] A03;

    public C89744Gn(C1GF c1gf, C1GE c1ge, Object[] objArr, int i) {
        this.A01 = i;
        this.A02 = c1ge;
        this.A00 = c1gf;
        this.A03 = objArr;
    }

    public Object A00(final Object obj) {
        if (AnonymousClass050.isEventHandlerRebindLoggingEnabled) {
            final C1GF c1gf = this.A00;
            if (!c1gf.A02 && this.A02 != C1GE.A02) {
                AbstractC82113rT.A00(C1HA.A02, "UnboundEventHandler", new Function1() { // from class: X.4YE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        C89744Gn c89744Gn = this;
                        Object obj3 = obj;
                        C1GF c1gf2 = c1gf;
                        Map map = (Map) obj2;
                        map.put("event", C29Z.A00(obj3.getClass()));
                        map.put(Property.SYMBOL_Z_ORDER_SOURCE, c89744Gn.toString());
                        map.put("hasDispatchInfo", Boolean.valueOf(AnonymousClass001.A1S(c1gf2)));
                        return C0Es.A00;
                    }
                }, -1);
            }
            if (this.A02 == C1GE.A03 && !C2IO.A03()) {
                AbstractC82113rT.A00(C1HA.A02, "EventHandlingViolation", new Function1() { // from class: X.4YD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        C89744Gn c89744Gn = this.A00;
                        Object obj3 = obj;
                        Map map = (Map) obj2;
                        map.put("error", "DispatchedOnWrongThread");
                        map.put("event", C29Z.A00(obj3.getClass()));
                        map.put(Property.SYMBOL_Z_ORDER_SOURCE, c89744Gn.toString());
                        return C0Es.A00;
                    }
                }, -1);
            }
        }
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01(AnonymousClass001.A0Z(this, "onEvent:", AnonymousClass001.A0k()));
        }
        C4AQ c4aq = this.A00.A01;
        if (c4aq == null) {
            C06D.A02(c4aq);
            throw C0RU.createAndThrow();
        }
        Object objAOy = c4aq.Amq().AOy(this, obj);
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        return objAOy;
    }

    @Override // p000X.C4BZ
    /* renamed from: A01 */
    public boolean isEquivalentTo(C89744Gn c89744Gn) {
        int length;
        if (this != c89744Gn) {
            if (c89744Gn != null && c89744Gn.getClass() == getClass() && this.A01 == c89744Gn.A01 && this.A02 == c89744Gn.A02 && this.A00 == c89744Gn.A00) {
                Object[] objArr = this.A03;
                Object[] objArr2 = c89744Gn.A03;
                if (objArr != objArr2) {
                    if (objArr != null && objArr2 != null && (length = objArr.length) == objArr2.length) {
                        for (int i = 0; i < length; i++) {
                            Object obj = objArr[i];
                            Object obj2 = objArr2[i];
                            if (obj == null) {
                                if (obj2 == null) {
                                }
                            } else if (obj.equals(obj2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C4BK
    public /* bridge */ /* synthetic */ void ADH(Object[] objArr) {
        A00(objArr[0]);
    }

    public String toString() {
        C4AQ c4aq = this.A00.A01;
        return C29Z.A00((c4aq == null || c4aq == this) ? getClass() : c4aq.getClass());
    }
}
