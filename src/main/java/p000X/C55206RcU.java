package p000X;

import android.graphics.Matrix;

/* renamed from: X.RcU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55206RcU extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Matrix get() {
        Object obj = super.get();
        C24750yX.A0F(obj);
        Matrix matrix = (Matrix) obj;
        matrix.reset();
        return matrix;
    }

    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        return AbstractC36435HSq.A0T();
    }
}
