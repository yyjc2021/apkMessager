package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: X.8t5, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8t5 extends Drawable {
    public static final C865641e A05 = C865641e.A01();
    public int A00;
    public boolean A01;
    public boolean A02;
    public final Context A03;
    public final C113475Ty A04;

    public C8t5(Context context, C865641e c865641e, C113465Tw c113465Tw) {
        C24750yX.A0G(c865641e, 3);
        this.A03 = context;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A0A(new HU3() { // from class: X.860
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty2) {
                this.A00.invalidateSelf();
            }
        });
        c113475Ty.A06(0.0d);
        c113475Ty.A05 = true;
        c113475Ty.A09(c865641e);
        this.A04 = c113475Ty;
        this.A02 = true;
        this.A01 = true;
        this.A00 = -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onLevelChange(int i) {
        boolean z;
        float f = i / 10000.0f;
        boolean z2 = false;
        if (this.A02) {
            z = f >= ((float) this.A04.A09.A00);
        }
        if (this.A01 && f < ((float) this.A04.A09.A00)) {
            z2 = true;
        }
        if (z || z2) {
            this.A04.A07(f);
            return true;
        }
        C113475Ty c113475Ty = this.A04;
        c113475Ty.A06(f);
        c113475Ty.A02();
        return true;
    }
}
