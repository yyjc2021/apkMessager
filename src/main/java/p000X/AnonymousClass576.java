package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.576, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass576 implements InterfaceC165347no {
    public int A00;
    public EnumC34141dR A01;
    public C2JK A02;
    public EnumC45781zm A03;
    public EnumC79033lr A04;
    public S2B A05;
    public MigColorScheme A06;
    public Integer A07;
    public String A08;
    public boolean A09;

    public AnonymousClass576(EnumC34141dR enumC34141dR, C2JK c2jk, EnumC45781zm enumC45781zm, S2B s2b, MigColorScheme migColorScheme, Integer num, String str, int i, boolean z) {
        C24750yX.A0G(num, 5);
        EnumC79033lr enumC79033lr = EnumC79033lr.A02;
        if (enumC34141dR == EnumC34141dR.A1v) {
            throw C18N.A0k();
        }
        this.A01 = enumC34141dR;
        this.A02 = c2jk;
        this.A09 = z;
        this.A06 = migColorScheme;
        this.A07 = num;
        this.A08 = str;
        this.A05 = s2b == null ? S2B.A01 : s2b;
        this.A00 = i;
        this.A04 = enumC79033lr;
        this.A03 = enumC45781zm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162277iT, 0), AnonymousClass576.class)) {
            return false;
        }
        AnonymousClass576 anonymousClass576 = (AnonymousClass576) interfaceC162277iT;
        return this.A01 == anonymousClass576.A01 && this.A02 == anonymousClass576.A02 && this.A09 == anonymousClass576.A09 && C24750yX.areEqual(this.A06, anonymousClass576.A06) && this.A07 == anonymousClass576.A07 && this.A00 == anonymousClass576.A00 && this.A04 == anonymousClass576.A04 && this.A03 == anonymousClass576.A03;
    }
}
