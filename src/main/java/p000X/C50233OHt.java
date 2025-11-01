package p000X;

import androidx.lifecycle.CoroutineLiveData;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OHt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50233OHt implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3028$t;
    public final Object A00;

    public C50233OHt(Object obj, int i) {
        this.f3028$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3028$t) {
            case 0:
                ((CoroutineLiveData) this.A00).blockRunner = null;
                return C0Es.A00;
            case 1:
                return ((C5KH) this.A00).CfC(":memory:");
            default:
                C06T c06t = (C06T) this.A00;
                return c06t != null ? C3D5.A00(c06t).get("extra") : "";
        }
    }
}
