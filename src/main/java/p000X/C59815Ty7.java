package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ty7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59815Ty7 implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3428$t;

    public C59815Ty7(int i) {
        this.f3428$t = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object tzc;
        switch (this.f3428$t) {
            case 0:
                return C58582TYd.A00;
            case 1:
                long j = TVs.A01;
                TZB tzb = new TZB();
                tzb.A02 = 0.0f;
                tzb.A03 = 0.0f;
                tzb.A01 = 0.0f;
                tzb.A00 = 0.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C57310Sky c57310Sky = new C57310Sky();
                c57310Sky.A00 = 4284900966L << 32;
                c57310Sky.A01 = tzb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c57310Sky;
            case 2:
                tzc = new TZC();
                break;
            case 3:
                C58709TbL c58709TbL = AbstractC57744SuS.A00;
                U9A u9a = LazyListState.A0O;
                return new LazyListState(TZH.A01(), 0, 0);
            case 4:
            case 7:
            case 10:
            case 11:
            case 12:
                return null;
            case 5:
            case 6:
                C58542TMw c58542TMw = new C58542TMw();
                c58542TMw.A00 = 0L;
                tzc = c58542TMw;
                break;
            case 8:
                AbstractC11020Sm.A0I("Unexpected call to default provider");
                throw C0RU.createAndThrow();
            case 9:
                return new C58626TZz(new LinkedHashMap());
            case 13:
                S4M s4m = AbstractC57778Sv0.A00;
                throw AnonymousClass001.A0P("CompositionLocal LocalLifecycleOwner not present");
            case 14:
                S4M s4m2 = AbstractC57780Sv2.A00;
                throw AnonymousClass001.A0P("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 15:
                return C0Es.A00;
            case 16:
                C0K4 c0k4 = TK9.A00;
                return AnonymousClass001.A09();
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tzc;
    }
}
