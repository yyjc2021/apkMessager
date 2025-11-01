package p000X;

import java.util.ArrayList;
import java.util.Date;

/* renamed from: X.Tkv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59252Tkv implements InterfaceC60201UDg {
    public TE9 A00;
    public BWD A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        BWD bwd = this.A01;
        return new C56633SMq(bwd.A06, bwd.A00);
    }

    @Override // p000X.InterfaceC60201UDg
    public /* bridge */ /* synthetic */ U8T AzE() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        BWD bwd = this.A01;
        String str2 = bwd.A03;
        String str3 = bwd.A06;
        String str4 = bwd.A04;
        long j = bwd.A01;
        BTH bth = new BTH(bwd.A02, str2, str3, str4, new Date(j));
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return new C56637SMu(str3);
        }
        C58433TFe c58433TFeA00 = this.A00.A00(obj);
        c58433TFeA00.A01(j);
        arrayListA0t.add(new LrA(c58433TFeA00.A00(), bth, str4, null));
        return new C56636SMt(arrayListA0t);
    }
}
