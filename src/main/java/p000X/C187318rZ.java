package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187318rZ implements Function {

    /* renamed from: $t */
    public final int f489$t;
    public final Object A00;

    @NeverInline
    public C187318rZ(Object obj, int i) {
        this.f489$t = i;
        this.A00 = obj;
    }

    public static void A00(AbstractC62992t9 abstractC62992t9, ListenableFuture listenableFuture, Function1 function1) {
        abstractC62992t9.setFuture(C2AA.A01(new C187318rZ(function1, 10), listenableFuture));
    }

    @Override // com.google.common.base.Function
    public final /* synthetic */ Object apply(Object obj) {
        HT4 ht4;
        HT4 ht42;
        HT4 ht4A0J;
        HT4 ht43;
        String strA0n;
        switch (this.f489$t) {
            case 11:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht42 = (HT4) ht4.A0T(C58462jc.class, -214589497)) == null || (((ht4A0J = C18N.A0J(ht42, C58462jc.class, 1048796968, 825607772)) == null || (strA0n = ht4A0J.A0n()) == null) && ((ht43 = (HT4) ht42.A0R(C58462jc.class, 1063862988)) == null || (strA0n = ht43.A0n()) == null))) {
                    return null;
                }
                try {
                    return C0C4.A04(strA0n);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    return null;
                }
            case 12:
            case 14:
            case 15:
            case 16:
            default:
                return ((Function1) this.A00).invoke(obj);
            case 13:
                if (obj instanceof C181488gO) {
                    return ((C181488gO) obj).A03;
                }
                return null;
            case 17:
                return ((OperationResult) obj).A09();
        }
    }

    public C187318rZ(Function1 function1, int i) {
        this.f489$t = i;
        this.A00 = function1;
    }
}
