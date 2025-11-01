package p000X;

import android.content.Context;
import com.facebook.common.util.TriState;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.G9z */
/* loaded from: classes7.dex */
public final class C34162G9z {
    public final Context A00 = C18N.A0D();
    public final C273418w A01 = AbstractC165607oQ.A0P();
    public final Map A02 = AnonymousClass001.A0w();

    public final C34226GDj A00(String str) {
        Object obj;
        C34226GDj c34226GDj;
        if (str != null) {
            C1BN.A0A();
            C0M4 c0m4 = this.A01.A00;
            long jNow = ((C0Js) c0m4.get()).now();
            Map map = this.A02;
            synchronized (map) {
                obj = map.get(str);
                if (obj != null && jNow - ((FU5) obj).A00 > C18N.A0B(C1CO.A08(), 36596819329289722L)) {
                    map.remove(str);
                    obj = null;
                }
            }
            FU5 fu5 = (FU5) obj;
            if (fu5 != null && (c34226GDj = fu5.A01) != null) {
                return c34226GDj;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(new SsoSource(1, C18M.A00(42)));
            ArrayList arrayListA03 = C56X.A03(this.A00.getApplicationContext(), arrayListA0t);
            if (!arrayListA03.isEmpty() && arrayListA03.get(0) != null) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) arrayListA03.get(0);
                TriState triState = TriState.UNSET;
                String str2 = firstPartySsoSessionInfo.A08;
                boolean zEquals = str.equals(str2);
                if (!zEquals) {
                    triState = str2 != null ? TriState.YES : TriState.NO;
                }
                C34226GDj c34226GDj2 = new C34226GDj(triState, zEquals, false, false, false, false, false, false);
                synchronized (map) {
                    long jNow2 = ((C0Js) c0m4.get()).now();
                    FU5 fu52 = new FU5();
                    fu52.A01 = c34226GDj2;
                    fu52.A00 = jNow2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(str, fu52);
                }
                return c34226GDj2;
            }
        }
        return GQM.A0G;
    }
}
