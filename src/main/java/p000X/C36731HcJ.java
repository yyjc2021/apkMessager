package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HcJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36731HcJ {
    public HYT A00;
    public final C36724HcC A01;
    public final C36729HcH A02;
    public final C36729HcH A03;
    public final Object A04 = AnonymousClass001.A0S();

    public C36731HcJ(C36724HcC c36724HcC, C36729HcH c36729HcH, C36729HcH c36729HcH2) {
        this.A02 = c36729HcH;
        this.A03 = c36729HcH2;
        this.A01 = c36724HcC;
    }

    @NeverInline
    public final C36729HcH A00(AbstractC36875Hek abstractC36875Hek) {
        C36729HcH c36729HcH = this.A03;
        C36724HcC c36724HcC = this.A01;
        return (c36724HcC == null || c36724HcC.A00.A01(abstractC36875Hek.A02) == null) ? this.A02 : c36729HcH;
    }
}
