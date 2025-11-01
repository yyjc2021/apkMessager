package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;
import redex.C$StoreFenceHelper;

/* renamed from: X.579, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass579 implements InterfaceC165347no {
    public S2B A00;
    public MigColorScheme A01;
    public Integer A02;
    public String A03;
    public boolean A04;

    public static AnonymousClass579 A00(S2B s2b, MigColorScheme migColorScheme, Integer num, String str) {
        AnonymousClass579 anonymousClass579 = new AnonymousClass579();
        anonymousClass579.A02 = num;
        anonymousClass579.A04 = true;
        AnonymousClass066.A00(migColorScheme);
        anonymousClass579.A01 = migColorScheme;
        anonymousClass579.A03 = str;
        anonymousClass579.A00 = s2b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass579;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (interfaceC162277iT.getClass() != AnonymousClass579.class) {
            return false;
        }
        AnonymousClass579 anonymousClass579 = (AnonymousClass579) interfaceC162277iT;
        return this.A02 == anonymousClass579.A02 && this.A04 == anonymousClass579.A04 && Objects.equal(this.A01, anonymousClass579.A01) && Objects.equal(this.A03, anonymousClass579.A03);
    }
}
