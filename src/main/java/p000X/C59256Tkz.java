package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tkz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59256Tkz implements InterfaceC60201UDg {
    public TE9 A00;
    public C56560SHr A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56560SHr c56560SHr = this.A01;
        return new C56632SMp(c56560SHr.A02, c56560SHr.A01);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        LrA lrA;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return AbstractC22358AkJ.A0q("Thread data is null", "MDCoreRemoveParticipantFromGroupChatApplicator");
        }
        C56560SHr c56560SHr = this.A01;
        String str2 = c56560SHr.A02;
        List list = c56560SHr.A03;
        if (str == null || !list.contains(str)) {
            C58433TFe c58433TFeA00 = this.A00.A00(obj);
            c58433TFeA00.A01(c56560SHr.A00);
            lrA = new LrA(c58433TFeA00.A00(), null, "", null);
        } else {
            C24750yX.A0G(str2, 1);
            C56631SMo c56631SMo = new C56631SMo();
            c56631SMo.A00 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C56559SHq c56559SHq = new C56559SHq();
            c56559SHq.A00 = c56631SMo;
            c56559SHq.A01 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lrA = c56559SHq;
        }
        return new C56636SMt(C24750yX.A07(lrA));
    }
}
