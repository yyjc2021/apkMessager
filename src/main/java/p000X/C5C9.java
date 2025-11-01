package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5C9 */
/* loaded from: classes4.dex */
public final class C5C9 extends AbstractC158997cu {
    public final int A00;
    public final long A01;
    public final long A02;
    public final EnumC41021qm A03;
    public final C42271tO A04;
    public final MigColorScheme A05;

    public C5C9(EnumC41021qm enumC41021qm, C42271tO c42271tO, InterfaceC165347no interfaceC165347no, MigColorScheme migColorScheme, int i, long j, long j2) {
        C18O.A1M(c42271tO, 2, enumC41021qm);
        super.A00 = interfaceC165347no;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c42271tO;
        this.A05 = migColorScheme;
        this.A03 = enumC41021qm;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
    }
}
