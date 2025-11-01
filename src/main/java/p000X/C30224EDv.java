package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.EDv */
/* loaded from: classes7.dex */
public final class C30224EDv implements EBY {
    public static final String __redex_internal_original_name = "ContactsTabMontageLoaderCoordinator";
    public EDU A00;
    public HP2 A01;
    public final InterfaceC36340HOp A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C30219EDq A06 = new C30219EDq(this, 0);
    public boolean A02 = true;

    public C30224EDv(Context context, FbUserSession fbUserSession, InterfaceC36340HOp interfaceC36340HOp) {
        this.A04 = context;
        this.A03 = interfaceC36340HOp;
        this.A05 = fbUserSession;
        EDV edv = new EDV();
        edv.A03 = EDW.A04;
        this.A00 = EDU.A00(edv, "montageLoaderState");
    }

    private final HP2 A00() {
        if (this.A01 == null) {
            synchronized (this) {
                this.A01 = (HP2) C273318u.A05(this.A04, 98306);
            }
        }
        HP2 hp2 = this.A01;
        if (hp2 != null) {
            return hp2;
        }
        C24750yX.A0O("montageListFetcher");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBY
    public void Bym() {
        HP2 hp2A00 = A00();
        EnumC476227t enumC476227t = EnumC476227t.A03;
        hp2A00.DC7(this.A05, this.A06, enumC476227t);
    }

    @Override // p000X.EBY
    public void init() {
    }

    @Override // p000X.EBY
    public void start() {
        FbUserSession fbUserSession = this.A05;
        AnonymousClass647 anonymousClass647 = (AnonymousClass647) AbstractC29061Hl.A06(fbUserSession, 100810);
        anonymousClass647.A03(this.A02);
        ((AnonymousClass643) AbstractC29061Hl.A06(fbUserSession, 100809)).A07(this.A02);
        AnonymousClass644 anonymousClass644DC7 = A00().DC7(fbUserSession, this.A06, EnumC476227t.A03);
        EDV edv = new EDV(this.A00);
        edv.A07 = anonymousClass644DC7;
        this.A00 = EDU.A00(edv, "montageListResult");
        ((AnonymousClass648) AbstractC29061Hl.A06(fbUserSession, 83033)).A01 = true;
        this.A03.CQY(this.A00);
        anonymousClass647.A01();
        this.A02 = false;
    }

    @Override // p000X.EBY
    public void stop() {
        FbUserSession fbUserSession = this.A05;
        ((AnonymousClass647) AbstractC29061Hl.A06(fbUserSession, 100810)).A02("left_surface");
        ((AnonymousClass643) AbstractC29061Hl.A06(fbUserSession, 100809)).A03();
        ((AnonymousClass648) AbstractC29061Hl.A06(fbUserSession, 83033)).A01 = false;
        this.A03.CQY(this.A00);
    }
}
