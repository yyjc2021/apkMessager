package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C189498wG extends C0L1 implements Function2 {
    public static final C189498wG A00 = new C189498wG();

    public C189498wG() {
        super(2, AbstractC204609nO.class, "rsysAppModelReducer", "rsysAppModelReducer(Lcom/facebook/rp/platform/statemanagement/rpstate/RpState;Ljava/lang/Object;)Lcom/facebook/rp/platform/statemanagement/rpstate/RpState;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        C24750yX.A0G(obj2, 1);
        if (!(obj2 instanceof AbstractC186988qx)) {
            return c80023nd;
        }
        Map map = c80023nd.A01;
        C24750yX.A0G(map, 1);
        return new C80023nd((AbstractC186988qx) obj2, map);
    }
}
