package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.DVn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28344DVn implements InterfaceC22334Ajv, InterfaceC21885Ac4 {

    /* renamed from: $t */
    public final int f1366$t;
    public final Object A00;

    public C28344DVn(Function3 function3, int i) {
        this.f1366$t = i;
        this.A00 = function3;
    }

    @Override // p000X.InterfaceC22334Ajv
    public final void BUj(C80023nd c80023nd, Object obj, Object obj2) {
        int i = this.f1366$t;
        C24750yX.A0G(c80023nd, 0);
        Function3 function3 = (Function3) this.A00;
        switch (i) {
            case 0:
                if (!(obj instanceof C189528wK)) {
                    obj = null;
                }
                if (!(obj2 instanceof C189528wK)) {
                    obj2 = null;
                    break;
                }
                break;
            case 1:
            case 2:
            default:
                if (!(obj instanceof Boolean)) {
                    obj = null;
                }
                if (!(obj2 instanceof Boolean)) {
                    obj2 = null;
                    break;
                }
                break;
            case 3:
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                if (!(obj2 instanceof Integer)) {
                    obj2 = null;
                    break;
                }
                break;
        }
        function3.invoke(c80023nd, obj, obj2);
    }
}
