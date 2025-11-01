package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import java.util.concurrent.Executor;

/* renamed from: X.40v */
/* loaded from: classes3.dex */
public abstract class AbstractC864840v implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "UnrestrictedResultPaymentsNetworkOperation";
    public C92724Vx A00;
    public Class A01;

    public C2AH A00(Parcelable parcelable) {
        C92724Vx c92724Vx = this.A00;
        String strA0X = AnonymousClass001.A0X(this);
        String strA01 = A01();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(strA0X, parcelable);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A01(bundleA0G, C1BN.A08(AbstractC272018e.A09(c92724Vx.A03, 65552)), CallerContext.A06(c92724Vx.getClass()), (BlueServiceOperationFactory) c92724Vx.A02.get(), strA01, 0, -1434060407), true);
        Class cls = this.A01;
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A09(c92724Vx.A03, 65552));
        return C2AA.A02(Parcelable.class.isAssignableFrom(cls) ? C92724Vx.A04 : new C4XA(c92724Vx, cls, 1), c1ezA00, (Executor) c92724Vx.A01.get());
    }

    public abstract String A01();

    public String toString() {
        return A01();
    }
}
