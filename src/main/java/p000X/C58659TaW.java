package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TaW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58659TaW implements InterfaceC60085U7f {
    public final /* synthetic */ UBQ A00;

    public C58659TaW(UBQ ubq) {
        this.A00 = ubq;
    }

    @Override // p000X.InterfaceC60085U7f
    public AbstractC57225SjC ALI(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv, long j) {
        UBQ ubq = this.A00;
        S6Q s6q = new S6Q();
        s6q.A00 = ubq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s6q;
    }
}
