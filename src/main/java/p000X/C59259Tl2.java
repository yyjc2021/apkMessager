package p000X;

import com.facebook.graphql.enums.EnumHelper;
import java.util.Locale;

/* renamed from: X.Tl2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59259Tl2 implements InterfaceC60201UDg {
    public TE9 A00;
    public C56561SHs A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56561SHs c56561SHs = this.A01;
        return new C56633SMq(c56561SHs.A02, c56561SHs.A00);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return AbstractC22358AkJ.A0q("Thread data is null", "MDCoreThreadFolderUpdateDeltaApplicator");
        }
        C58433TFe c58433TFeA00 = this.A00.A00(obj);
        C56561SHs c56561SHs = this.A01;
        String str2 = c56561SHs.A03;
        C24750yX.A0G(str2, 0);
        C51741Ozj c51741Ozj = c58433TFeA00.A00;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        C24750yX.A0C(upperCase);
        SXV sxv = (SXV) EnumHelper.A00(upperCase, SXV.A02);
        C24750yX.A0C(sxv);
        c51741Ozj.A00(sxv, "folder");
        return new C56636SMt(C24750yX.A07(new LrA(c58433TFeA00.A00(), null, c56561SHs.A01, str2)));
    }
}
