package p000X;

import android.content.Context;
import android.graphics.Paint;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jc8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41099Jc8 {
    public static KDR A00(Paint paint, float f, int i) {
        KDR kdr = new KDR();
        kdr.A04 = paint;
        kdr.A00 = f;
        Context contextA0D = C18N.A0D();
        kdr.A02 = contextA0D;
        kdr.A05 = AbstractC36435HSq.A0V(7);
        kdr.A03 = AbstractC36435HSq.A0T();
        kdr.A01 = C0CS.A00(contextA0D, i);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return kdr;
    }
}
