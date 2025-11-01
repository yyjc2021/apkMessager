package p000X;

import android.graphics.PointF;
import java.io.EOFException;

/* renamed from: X.7bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158427bq implements InterfaceC161937hv {
    public static final C158427bq A00 = new C158427bq();

    @Override // p000X.InterfaceC161937hv
    public /* bridge */ /* synthetic */ Object CgR(C7BF c7bf, float f) throws EOFException {
        Integer numA0E = c7bf.A0E();
        if (numA0E == C0RG.A00 || numA0E == C0RG.A0C) {
            return AbstractC112055Mw.A02(c7bf, f);
        }
        if (numA0E != C0RG.A0u) {
            throw AbstractC10760Rg.A04("Cannot convert json to point. Next token is ", AbstractC52911PvZ.A00(numA0E));
        }
        PointF pointF = new PointF(((float) c7bf.A0B()) * f, ((float) c7bf.A0B()) * f);
        while (c7bf.A0Q()) {
            c7bf.A0N();
        }
        return pointF;
    }
}
