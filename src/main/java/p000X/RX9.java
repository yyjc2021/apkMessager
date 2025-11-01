package p000X;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* loaded from: classes10.dex */
public final class RX9 implements Comparator {

    /* renamed from: $t */
    public final int f3208$t;
    public final Object A00;

    public RX9(Object obj, int i) {
        this.f3208$t = i;
        this.A00 = obj;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f3208$t) {
            case 0:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 1:
            default:
                return AnonymousClass001.A01(((Function2) this.A00).invoke(obj, obj2));
            case 2:
            case 3:
                return C53992Qki.A00((C53992Qki) obj) - C53992Qki.A00((C53992Qki) obj2);
        }
    }

    public RX9(Function2 function2, int i) {
        this.f3208$t = i;
        this.A00 = function2;
    }
}
