package p000X;

import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function3;

/* renamed from: X.92D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C92D implements InterfaceC22334Ajv, InterfaceC21885Ac4 {

    /* renamed from: $t */
    public final int f632$t;
    public final Object A00;

    @NeverInline
    public C92D(Function3 function3, int i) {
        this.f632$t = i;
        this.A00 = function3;
    }

    @Override // p000X.InterfaceC22334Ajv
    public final void BUj(C80023nd c80023nd, Object obj, Object obj2) {
        int i = this.f632$t;
        C24750yX.A0G(c80023nd, 0);
        Function3 function3 = (Function3) this.A00;
        switch (i) {
            case 1:
                if (!(obj instanceof CryptoE2eeModel)) {
                    obj = null;
                }
                if (!(obj2 instanceof CryptoE2eeModel)) {
                    obj2 = null;
                    break;
                }
                break;
            case 2:
            default:
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                if (!(obj2 instanceof Integer)) {
                    obj2 = null;
                    break;
                }
                break;
            case 3:
                if (!(obj instanceof Boolean)) {
                    obj = null;
                }
                if (!(obj2 instanceof Boolean)) {
                    obj2 = null;
                    break;
                }
                break;
            case 4:
                if (!(obj instanceof C8CP)) {
                    obj = null;
                }
                if (!(obj2 instanceof C8CP)) {
                    obj2 = null;
                    break;
                }
                break;
        }
        function3.invoke(c80023nd, obj, obj2);
    }
}
