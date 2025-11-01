package p000X;

import android.graphics.Color;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8xu */
/* loaded from: classes5.dex */
public final class C190408xu extends C0RQ implements Function0 {
    public static final C190408xu A00 = new C190408xu();

    public C190408xu() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int[] iArr = C190398xt.A0N;
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        int i = 0;
        do {
            arrayListA0u.add(AbstractC16250gj.A1H(Integer.valueOf(Color.argb(iArr[i], 0, 0, 0)), Integer.valueOf(Color.argb(0, 0, 0, 0))));
            i++;
        } while (i < 4);
        return arrayListA0u;
    }
}
