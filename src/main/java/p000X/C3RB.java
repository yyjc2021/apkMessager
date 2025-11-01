package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;

/* renamed from: X.3RB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3RB implements InterfaceC75743dY {
    public final float A00;
    public final Integer A01;

    public C3RB(Integer num, float f) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = f;
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        C24750yX.A0G(anonymousClass205, 1);
        if (this.A01.intValue() != 0) {
            float f = this.A00;
            C2G8 c2g8A01 = AnonymousClass205.A01(anonymousClass205);
            c2g8A01.A04 |= 4096;
            c2g8A01.A01 = f;
            return;
        }
        float f2 = this.A00;
        C2G8 c2g8A012 = AnonymousClass205.A01(anonymousClass205);
        c2g8A012.A04 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        c2g8A012.A00 = f2;
    }
}
