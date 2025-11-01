package p000X;

import androidx.compose.foundation.gestures.DragGestureNode;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Diy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28923Diy implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f1403$t;
    public final Object A00;

    @NeverInline
    public C28923Diy(Object obj, int i) {
        this.f1403$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f1403$t) {
            case 0:
                InterfaceC43091uq interfaceC43091uq = ((DragGestureNode) this.A00).A05;
                if (interfaceC43091uq != null) {
                    interfaceC43091uq.DGA(C23062AwQ.A00);
                }
                return C0Es.A00;
            case 1:
                return new List[2];
            case 2:
                return new Object[3];
            case 3:
                return new Object[6];
            case 4:
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                InterfaceC44521Ky3 interfaceC44521Ky3 = c41999JtV.A0Q;
                if (interfaceC44521Ky3 == null) {
                    return null;
                }
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC26587CgC.A00(interfaceC44521Ky3.Apn(), new DYS(c41999JtV, 1));
                return null;
            case 5:
                return new Object[((InterfaceC17500kW[]) this.A00).length];
            case 6:
                return ((ECS) this.A00).mResultSet.getString(0, 0);
            case 7:
                return ((ECS) this.A00).mResultSet.getString(0, 84);
            default:
                return new C86A[((InterfaceC17500kW[]) this.A00).length];
        }
    }
}
