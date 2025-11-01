package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58v */
/* loaded from: classes4.dex */
public final class C1087458v implements InterfaceC163557ke {
    public static final C27420Cul A05 = new C27420Cul();
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final MigColorScheme A04;

    public C1087458v(MigColorScheme migColorScheme, int i, int i2, int i3, int i4) {
        this.A01 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = i4;
        this.A04 = migColorScheme;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C1087458v)) {
            return false;
        }
        C1087458v c1087458v = (C1087458v) interfaceC163557ke;
        return this.A01 == c1087458v.A01 && this.A02 == c1087458v.A02 && this.A00 == c1087458v.A00 && this.A03 == c1087458v.A03 && C24750yX.areEqual(this.A04, c1087458v.A04);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1087458v.class.hashCode();
    }
}
