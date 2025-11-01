package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;

@Deprecated
/* renamed from: X.3nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79803nG implements InterfaceC53942ai {
    public final int A00;
    public final int A01;
    public final int A02;

    public C79803nG(int i, int i2, int i3) {
        this.A00 = i3;
        this.A01 = i;
        this.A02 = i2;
    }

    @Override // p000X.InterfaceC53942ai
    public Drawable AJZ(Context context, C53612aB c53612aB) {
        Drawable drawable;
        int i = this.A01;
        if (i == 0 || (drawable = context.getDrawable(i)) == null) {
            return null;
        }
        int i2 = this.A02;
        return (i2 == 0 && (i2 = c53612aB.A05) == 0) ? drawable : C45801zo.A00(context.getResources(), drawable, i2);
    }

    @Override // p000X.InterfaceC53942ai
    public int Ab1() {
        return this.A00;
    }

    @Override // p000X.InterfaceC53942ai
    public float Ab2() {
        return 0.0f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C79803nG c79803nG = (C79803nG) obj;
                if (this.A00 != c79803nG.A00 || this.A01 != c79803nG.A01 || this.A02 != c79803nG.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + this.A00) * 31) + this.A01) * 31) + this.A02;
    }
}
