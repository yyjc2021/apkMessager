package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import java.io.Closeable;

/* renamed from: X.HTk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36450HTk extends HTj implements Closeable, C7n7, Drawable.Callback, InterfaceC44418KwM, InterfaceC162107iC, InterfaceC162117iD {
    public static final C066307b A02 = new C066307b(0, 3);
    public Rect A00;
    public InterfaceC44419KwN A01;

    public AbstractC36450HTk() {
        super(new Drawable[4], 1);
    }

    public abstract int A07();

    public final void A08() {
        ((HTj) this).A02++;
        boolean[] zArr = this.A0A;
        zArr[0] = false;
        int[] iArr = this.A08;
        iArr[0] = 0;
        invalidateSelf();
        zArr[2] = false;
        iArr[2] = 0;
        invalidateSelf();
        A06(1);
        A04();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A09(float f) {
        Animatable animatable;
        Animatable animatable2;
        Drawable drawableA02 = A02(2);
        if (drawableA02 != 0) {
            boolean z = drawableA02 instanceof Animatable;
            if (f >= 0.999f) {
                if (z && (animatable2 = (Animatable) drawableA02) != null) {
                    animatable2.stop();
                }
            } else if (z && (animatable = (Animatable) drawableA02) != null) {
                animatable.start();
            }
            drawableA02.setLevel(Math.round(f * 10000.0f));
        }
    }

    public final void A0A(int i) {
        ((HTj) this).A01 = i;
        if (((HTj) this).A03 == 1) {
            ((HTj) this).A03 = 0;
        }
        ((HTj) this).A02++;
        ((HTj) this).A03 = 0;
        boolean[] zArr = this.A0A;
        zArr[0] = false;
        invalidateSelf();
        ((HTj) this).A03 = 0;
        zArr[2] = false;
        invalidateSelf();
        ((HTj) this).A03 = 0;
        zArr[1] = true;
        invalidateSelf();
        A04();
    }

    @Override // p000X.C7n7
    public boolean BRS() {
        return A02(1) != null;
    }

    @Override // p000X.C7n7
    public void D2R(Drawable drawable) {
        A03(drawable, 3);
        A06(3);
    }

    @Override // p000X.C7n7
    public void D6g(InterfaceC44419KwN interfaceC44419KwN) {
        this.A01 = interfaceC44419KwN;
    }

    public void close() {
        Animatable animatable;
        Object objA02 = A02(0);
        if ((objA02 instanceof Animatable) && (animatable = (Animatable) objA02) != null) {
            animatable.stop();
        }
        C066307b c066307b = A02;
        int i = c066307b.A00;
        int i2 = c066307b.A01;
        if (i > i2) {
            return;
        }
        while (true) {
            A03(null, i);
            if (i == i2) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // p000X.HTi, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        InterfaceC44419KwN interfaceC44419KwN = this.A01;
        if (interfaceC44419KwN != null) {
            interfaceC44419KwN.CeN(z);
        }
        return super.setVisible(z, z2);
    }
}
