package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Tl3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59260Tl3 implements InterfaceC60201UDg {
    public TE9 A00;
    public BWC A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        BWC bwc = this.A01;
        return new C56633SMq(bwc.A05, bwc.A03);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return new C56637SMu(this.A01.A05);
        }
        C58433TFe c58433TFeA00 = this.A00.A00(obj);
        BWC bwc = this.A01;
        String str2 = bwc.A04;
        C24750yX.A0G(str2, 0);
        C51741Ozj c51741Ozj = c58433TFeA00.A00;
        C51742Ozk c51742OzkA00 = AbstractC57690StQ.A00();
        c51742OzkA00.setString(TraceFieldType.Uri, str2);
        String strA00 = AbstractC50862Ofx.A00(46);
        c51741Ozj.setTreeBuilder(strA00, strA00, strA00, c51742OzkA00);
        c58433TFeA00.A01(bwc.A02);
        return AbstractC56640SMx.A00(c58433TFeA00);
    }
}
