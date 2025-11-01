package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.base.Preconditions;

/* renamed from: X.572, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass572 {
    public InterfaceC78183kB A02;
    public C53292Zf A05 = AbstractC53282Ze.A06;
    public MigColorScheme A06 = LightColorScheme.A00();
    public int A00 = 0;
    public boolean A03 = false;
    public EnumC53302Zg A01 = EnumC53302Zg.CIRCULAR;
    public boolean A04 = true;

    public AnonymousClass573 A00() {
        InterfaceC78183kB interfaceC78183kB = this.A02;
        if (interfaceC78183kB != null) {
            C53292Zf c53292Zf = this.A05;
            MigColorScheme migColorScheme = this.A06;
            int i = this.A00;
            boolean z = this.A03;
            EnumC53302Zg enumC53302Zg = this.A01;
            boolean z2 = this.A04;
            Boolean boolValueOf = Boolean.valueOf(z2);
            if (boolValueOf != null) {
                return new AnonymousClass573(c53292Zf, enumC53302Zg, migColorScheme, interfaceC78183kB, i, z, z2);
            }
            Preconditions.checkNotNull(boolValueOf);
        } else {
            Preconditions.checkNotNull(interfaceC78183kB);
        }
        throw C0RU.createAndThrow();
    }

    public void A01(C53292Zf c53292Zf) {
        this.A05 = c53292Zf;
    }

    public void A02(MigColorScheme migColorScheme) {
        if (migColorScheme != null) {
            this.A06 = migColorScheme;
        } else {
            Preconditions.checkNotNull(migColorScheme);
            throw C0RU.createAndThrow();
        }
    }

    public void A03(InterfaceC78183kB interfaceC78183kB) {
        if (interfaceC78183kB != null) {
            this.A02 = interfaceC78183kB;
        } else {
            Preconditions.checkNotNull(interfaceC78183kB);
            throw C0RU.createAndThrow();
        }
    }
}
