package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tku, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59251Tku implements InterfaceC60201UDg {
    public C56563SHu A00;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        return null;
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        String str2 = this.A00.A02;
        C24750yX.A0G(str2, 1);
        C56631SMo c56631SMo = new C56631SMo();
        c56631SMo.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C56559SHq c56559SHq = new C56559SHq();
        c56559SHq.A00 = c56631SMo;
        c56559SHq.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C56636SMt(C24750yX.A07(c56559SHq));
    }
}
