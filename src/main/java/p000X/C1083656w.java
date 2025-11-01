package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;

/* renamed from: X.56w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1083656w {
    public long A00;
    public InterfaceC162267iS A01;
    public InterfaceC162297iV A02;
    public E7D A03;
    public UBW A04;
    public InterfaceC22004Ae1 A05;
    public InterfaceC78183kB A08;
    public CharSequence A0A;
    public InterfaceC162287iU A0D;
    public ImmutableList A09 = ImmutableList.m410of();
    public final LinkedList A0E = new LinkedList();
    public EnumC1083756x A06 = EnumC1083756x.MEDIUM;
    public MigColorScheme A07 = LightColorScheme.A00();
    public boolean A0C = true;
    public Integer A0B = null;

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4 A[PHI: r0 r1
      0x00c4: PHI (r0v17 java.lang.String) = (r0v2 java.lang.String), (r0v20 java.lang.String) binds: [B:21:0x0030, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r1v10 boolean) = (r1v2 boolean), (r1v12 boolean) binds: [B:21:0x0030, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163557ke A00() {
        E7D e7dA00;
        LinkedList linkedList;
        if (this.A06 == EnumC1083756x.MEDIUM) {
            boolean z = this.A09.size() <= 2;
            String str = "The medium style only supports up to 2 accessories.";
            if (z) {
                if (this.A0C) {
                    Object c57a = this.A01;
                    if (c57a != null) {
                        linkedList = this.A0E;
                    } else {
                        UBW ubw = this.A04;
                        if (ubw != null) {
                            LinkedList linkedList2 = this.A0E;
                            InterfaceC22004Ae1 interfaceC22004Ae1 = this.A05;
                            MigColorScheme migColorScheme = this.A07;
                            String strA01 = AbstractC114355Yz.A01(this.A03, this.A09);
                            E7D e7d = this.A03;
                            if (!(AbstractC12100Xa.A0Z(this.A09) instanceof AbstractC156937Xd)) {
                                boolean z2 = e7d instanceof AbstractC156937Xd;
                                linkedList2.add(C5Z0.A00(ubw, interfaceC22004Ae1, migColorScheme, this.A0A, null, strA01, z2, AbstractC114355Yz.A02(this.A03, this.A09)));
                            }
                        } else {
                            InterfaceC22004Ae1 interfaceC22004Ae12 = this.A05;
                            if (interfaceC22004Ae12 != null) {
                                linkedList = this.A0E;
                                MigColorScheme migColorScheme2 = this.A07;
                                c57a = new C57A(AbstractC50172Iv.A02(migColorScheme2, 0.0f), null, interfaceC22004Ae12, this.A0A, null, AbstractC36434HSp.A00(94), migColorScheme2.hashCode(), false, false);
                            }
                        }
                    }
                    linkedList.add(c57a);
                }
                long j = this.A00;
                InterfaceC78183kB interfaceC78183kB = this.A08;
                if (interfaceC78183kB != null) {
                    z = this.A03 == null;
                    str = "Only one tile type is supported.";
                    if (z) {
                        if (interfaceC78183kB != null) {
                            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                            anonymousClass572.A02 = interfaceC78183kB;
                            anonymousClass572.A02(this.A07);
                            e7dA00 = anonymousClass572.A00();
                        } else {
                            e7dA00 = this.A03;
                        }
                        InterfaceC162287iU interfaceC162287iU = this.A0D;
                        if (interfaceC162287iU != null) {
                            return AnonymousClass575.A00(new AnonymousClass574(interfaceC162287iU, this.A02, e7dA00, this.A06, this.A07, this.A09, this.A0A, this.A0B, j, this.A0C), this.A0E);
                        }
                        Preconditions.checkNotNull(interfaceC162287iU);
                    } else {
                        Preconditions.checkArgument(z, str);
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public final void A01() {
        this.A06 = EnumC1083756x.REGULAR;
    }

    public void A02(InterfaceC162267iS interfaceC162267iS) {
        if (interfaceC162267iS instanceof C57A) {
            this.A01 = interfaceC162267iS;
        } else if (interfaceC162267iS != null) {
            this.A0E.add(interfaceC162267iS);
        }
    }

    public void A03(InterfaceC162287iU interfaceC162287iU) {
        if (interfaceC162287iU != null) {
            this.A0D = interfaceC162287iU;
        } else {
            Preconditions.checkNotNull(interfaceC162287iU);
            throw C0RU.createAndThrow();
        }
    }

    public void A04(EnumC1083756x enumC1083756x) {
        if (enumC1083756x != null) {
            this.A06 = enumC1083756x;
        } else {
            Preconditions.checkNotNull(enumC1083756x);
            throw C0RU.createAndThrow();
        }
    }

    public void A05(MigColorScheme migColorScheme) {
        if (migColorScheme != null) {
            this.A07 = migColorScheme;
        } else {
            Preconditions.checkNotNull(migColorScheme);
            throw C0RU.createAndThrow();
        }
    }

    public void A06(ImmutableList immutableList) {
        if (immutableList != null) {
            this.A09 = immutableList;
        } else {
            Preconditions.checkNotNull(immutableList);
            throw C0RU.createAndThrow();
        }
    }

    public void A07(CharSequence charSequence) {
        this.A02 = AbstractC29281Ij.A0A(charSequence) ? null : AnonymousClass570.A00(charSequence);
    }

    public void A08(CharSequence charSequence) {
        C1083956z c1083956zA00 = AbstractC1083856y.A00(charSequence);
        if (c1083956zA00 != null) {
            this.A0D = c1083956zA00;
        } else {
            Preconditions.checkNotNull(c1083956zA00);
            throw C0RU.createAndThrow();
        }
    }
}
