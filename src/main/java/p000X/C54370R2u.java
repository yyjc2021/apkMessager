package p000X;

import java.util.List;

/* renamed from: X.R2u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54370R2u implements InterfaceC55633Rlv {
    public final /* synthetic */ List A00;
    public final /* synthetic */ boolean A01;

    public C54370R2u(List list, boolean z) {
        this.A00 = list;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC55633Rlv
    public final R6K AIu(int i) {
        return new R6K(new C54375R2z(this.A00, i, this.A01));
    }
}
