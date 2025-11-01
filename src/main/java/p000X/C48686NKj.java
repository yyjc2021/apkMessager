package p000X;

import androidx.compose.p002ui.text.font.AsyncTypefaceCache;
import androidx.compose.p002ui.text.font.C0005x6d95c97a;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.NKj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48686NKj {
    public static final CoroutineExceptionHandler A02 = new C0005x6d95c97a(CoroutineExceptionHandler.Key);
    public C4D0 A00;
    public final AsyncTypefaceCache A01;

    public C48686NKj(AsyncTypefaceCache asyncTypefaceCache, InterfaceC09530Lf interfaceC09530Lf) {
        this.A01 = asyncTypefaceCache;
        this.A00 = AbstractC42831uN.A02(A02.plus(AbstractC47464MiZ.A00).plus(interfaceC09530Lf).plus(new C42451tj((InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00))));
    }

    public C48686NKj() {
        this(new AsyncTypefaceCache(), C0AR.A00);
    }
}
