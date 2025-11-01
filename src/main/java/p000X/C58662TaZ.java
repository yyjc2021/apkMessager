package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TaZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58662TaZ implements InterfaceC60085U7f {
    public static final C58662TaZ A00 = new C58662TaZ();

    @Override // p000X.InterfaceC60085U7f
    public AbstractC57225SjC ALI(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, long j) {
        float fCsv = interfaceC60178UCi.Csv(30.0f);
        TNO tno = new TNO(-fCsv, 0.0f, AbstractC36440HSv.A00(j) + fCsv, AbstractC56224RyX.A03(j));
        S6R s6r = new S6R();
        s6r.A00 = tno;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s6r;
    }
}
