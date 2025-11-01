package p000X;

import android.media.AudioManager;

/* renamed from: X.7ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158287ba implements C6ML {
    public float A00;
    public int A01;
    public AudioManager A02;
    public Qpe A03;
    public InterfaceC161147ge A04;

    public static void A00(C158287ba c158287ba, int i) {
        InterfaceC161147ge interfaceC161147ge = c158287ba.A04;
        if (interfaceC161147ge != null) {
            C132586Ll c132586Ll = ((TextureViewSurfaceTextureListenerC132596Lm) interfaceC161147ge).A00;
            C132586Ll.A0E(c132586Ll);
            boolean z = c132586Ll.A0G.A0F;
            int i2 = 1;
            if (z && i != 1) {
                i2 = 2;
            }
            C132586Ll.A0G(c132586Ll, i, i2, z);
        }
    }

    public static void A01(C158287ba c158287ba, int i) {
        if (c158287ba.A01 != i) {
            c158287ba.A01 = i;
            float f = i == 3 ? 0.2f : 1.0f;
            if (c158287ba.A00 != f) {
                c158287ba.A00 = f;
                InterfaceC161147ge interfaceC161147ge = c158287ba.A04;
                if (interfaceC161147ge != null) {
                    C132586Ll c132586Ll = ((TextureViewSurfaceTextureListenerC132596Lm) interfaceC161147ge).A00;
                    C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
                    C132586Ll.A0J(c132586Ll, Float.valueOf(c132586Ll.A00 * c132586Ll.A0k.BOP()), 1, 2);
                }
            }
        }
    }

    @Override // p000X.C6ML
    public float BOP() {
        return this.A00;
    }

    @Override // p000X.C6ML
    public int DHb(boolean z) {
        if (this.A01 != 0) {
            A01(this, 0);
        }
        return z ? 1 : -1;
    }

    @Override // p000X.C6ML
    public void release() {
        this.A04 = null;
        if (this.A01 != 0) {
            A01(this, 0);
        }
    }
}
