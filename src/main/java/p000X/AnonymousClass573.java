package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;

/* renamed from: X.573, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass573 implements E7D {
    public final int A00;
    public final C53292Zf A01;
    public final EnumC53302Zg A02;
    public final MigColorScheme A03;
    public final InterfaceC78183kB A04;
    public final boolean A05;
    public final boolean A06;

    public AnonymousClass573(C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, MigColorScheme migColorScheme, InterfaceC78183kB interfaceC78183kB, int i, boolean z, boolean z2) {
        this.A04 = interfaceC78183kB;
        this.A01 = c53292Zf;
        this.A03 = migColorScheme;
        this.A00 = i;
        this.A05 = z;
        this.A02 = enumC53302Zg;
        this.A06 = z2;
    }

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        if (e7d.getClass() != AnonymousClass573.class) {
            return false;
        }
        AnonymousClass573 anonymousClass573 = (AnonymousClass573) e7d;
        return Objects.equal(this.A04, anonymousClass573.A04) && Objects.equal(this.A01, anonymousClass573.A01) && Objects.equal(this.A03, anonymousClass573.A03) && this.A00 == anonymousClass573.A00 && this.A05 == anonymousClass573.A05 && this.A02 == anonymousClass573.A02 && this.A06 == anonymousClass573.A06;
    }
}
