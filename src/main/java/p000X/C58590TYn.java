package p000X;

import androidx.compose.foundation.gestures.ScrollingLogic;

/* renamed from: X.TYn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58590TYn implements U7M {
    public final /* synthetic */ U7K A00;
    public final /* synthetic */ ScrollingLogic A01;

    public C58590TYn(U7K u7k, ScrollingLogic scrollingLogic) {
        this.A01 = scrollingLogic;
        this.A00 = u7k;
    }

    @Override // p000X.U7M
    public float Cu9(float f) {
        ScrollingLogic scrollingLogic = this.A01;
        boolean zA1O = AnonymousClass001.A1O(AbstractC165627oS.A1a(scrollingLogic.A09) ? 1 : 0);
        if (Math.abs(f) != 0.0f && zA1O) {
            throw new S4E();
        }
        float fA01 = scrollingLogic.A01(this.A00.CuB(scrollingLogic.A03(scrollingLogic.A02(f)), 2));
        return scrollingLogic.A0C ? fA01 * (-1.0f) : fA01;
    }
}
