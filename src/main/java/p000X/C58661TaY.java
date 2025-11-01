package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TaY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58661TaY implements InterfaceC60085U7f {
    public static final C58661TaY A00 = new C58661TaY();

    @Override // p000X.InterfaceC60085U7f
    public AbstractC57225SjC ALI(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, long j) {
        float fCsv = interfaceC60178UCi.Csv(30.0f);
        TNO tno = new TNO(0.0f, -fCsv, AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j) + fCsv);
        S6R s6r = new S6R();
        s6r.A00 = tno;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s6r;
    }
}
