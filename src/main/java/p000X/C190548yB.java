package p000X;

import com.facebook.rsys.state.gen.State;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function3;

/* renamed from: X.8yB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190548yB implements InterfaceC22334Ajv, InterfaceC21885Ac4 {

    /* renamed from: $t */
    public final int f582$t;
    public final Object A00;

    public C190548yB(Function3 function3, int i) {
        this.f582$t = i;
        this.A00 = function3;
    }

    @Override // p000X.InterfaceC22334Ajv
    public final void BUj(C80023nd c80023nd, Object obj, Object obj2) {
        int i = this.f582$t;
        C24750yX.A0G(c80023nd, 0);
        Function3 function3 = (Function3) this.A00;
        switch (i) {
            case 1:
                if (!(obj instanceof C9v0)) {
                    obj = null;
                }
                if (!(obj2 instanceof C9v0)) {
                    obj2 = null;
                    break;
                }
                break;
            case 2:
            case 4:
                if (!(obj instanceof Boolean)) {
                    obj = null;
                }
                if (!(obj2 instanceof Boolean)) {
                    obj2 = null;
                    break;
                }
                break;
            case 3:
                if (!(obj instanceof List)) {
                    obj = null;
                }
                if (!(obj2 instanceof List)) {
                    obj2 = null;
                    break;
                }
                break;
            case 5:
                if (!(obj instanceof C189528wK)) {
                    obj = null;
                }
                if (!(obj2 instanceof C189528wK)) {
                    obj2 = null;
                    break;
                }
                break;
            case 6:
                if (!(obj instanceof AbstractC191478zr)) {
                    obj = null;
                }
                if (!(obj2 instanceof AbstractC191478zr)) {
                    obj2 = null;
                    break;
                }
                break;
            case 7:
                if (!(obj instanceof Set)) {
                    obj = null;
                }
                if (!(obj2 instanceof Set)) {
                    obj2 = null;
                    break;
                }
                break;
            case 8:
            default:
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                if (!(obj2 instanceof Integer)) {
                    obj2 = null;
                    break;
                }
                break;
            case 9:
                if (!(obj instanceof State)) {
                    obj = null;
                }
                if (!(obj2 instanceof State)) {
                    obj2 = null;
                    break;
                }
                break;
        }
        function3.invoke(c80023nd, obj, obj2);
    }
}
