package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.8za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191378za extends AAV {

    /* renamed from: $t */
    public final int f602$t;
    public final Object A00;

    public C191378za(Object obj, int i) {
        this.f602$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22094Afc
    public void CC5() {
        switch (this.f602$t) {
            case 0:
                C175478Hb c175478Hb = (C175478Hb) this.A00;
                ImmutableList immutableListM410of = c175478Hb.A01;
                if (immutableListM410of == null) {
                    C175478Hb.A00(c175478Hb, immutableListM410of);
                    immutableListM410of = ImmutableList.m410of();
                }
                C175478Hb.A00(c175478Hb, immutableListM410of);
                break;
            case 1:
                ((C8HU) this.A00).A08();
                break;
            default:
                C8JB c8jb = (C8JB) this.A00;
                C8JB.A04(c8jb.A0E(), c8jb);
                break;
        }
    }
}
