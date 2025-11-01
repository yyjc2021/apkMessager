package p000X;

import android.content.Context;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U2Y extends C0RQ implements Function1 {
    public static final U2Y A00 = new U2Y();

    public U2Y() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        S52 s52 = (S52) ((InterfaceC60064U5z) obj);
        TUZ.A05(AndroidCompositionLocals_androidKt.A00, s52);
        return ((Context) TUZ.A05(AndroidCompositionLocals_androidKt.A01, s52)).getResources();
    }
}
