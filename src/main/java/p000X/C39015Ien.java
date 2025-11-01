package p000X;

import android.content.res.TypedArray;

/* renamed from: X.Ien, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39015Ien extends AbstractC40991JaL {
    public C39015Ien() {
        this.A00.A0G = false;
    }

    @Override // p000X.AbstractC40991JaL
    public /* bridge */ /* synthetic */ void A05(TypedArray typedArray) {
        super.A05(typedArray);
        if (typedArray.hasValue(2)) {
            C40832JUj c40832JUj = this.A00;
            c40832JUj.A05 = (typedArray.getColor(2, c40832JUj.A05) & 16777215) | (c40832JUj.A05 & (-16777216));
        }
        if (typedArray.hasValue(12)) {
            C40832JUj c40832JUj2 = this.A00;
            c40832JUj2.A09 = typedArray.getColor(12, c40832JUj2.A09);
        }
    }
}
