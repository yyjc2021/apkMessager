package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RhA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55394RhA extends RZH {
    public final QNR A00;
    public final Rl4 A01;

    public C55394RhA(List list) {
        super.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = super.AVZ();
        this.A00 = super.Cga();
    }

    @Override // p000X.RZH, p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        return this.A01;
    }

    @Override // p000X.RZH, p000X.InterfaceC55845Rqs
    public QNR Cga() {
        return this.A00;
    }
}
