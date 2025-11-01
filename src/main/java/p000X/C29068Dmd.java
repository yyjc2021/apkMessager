package p000X;

import android.graphics.Paint;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29068Dmd extends C0L1 implements Function2 {
    public static final C29068Dmd A00 = new C29068Dmd();

    public C29068Dmd() {
        super(2, C23018AvX.class, AbstractC93724aA.A00(1578), AbstractC93724aA.A00(1579), 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23018AvX c23018AvX = (C23018AvX) obj;
        int iA06 = AbstractC22360AkL.A06(obj2, c23018AvX);
        Paint paint = c23018AvX.A03;
        if (paint.getColor() != iA06) {
            paint.setColor(iA06);
            c23018AvX.A02 = true;
            c23018AvX.invalidateSelf();
        }
        return C0Es.A00;
    }
}
