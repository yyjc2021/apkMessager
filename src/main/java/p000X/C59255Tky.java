package p000X;

import com.facebook.graphql.enums.EnumHelper;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tky, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59255Tky implements InterfaceC60201UDg {
    public C56563SHu A00;
    public TE9 A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56563SHu c56563SHu = this.A00;
        return new C56632SMp(c56563SHu.A02, c56563SHu.A00);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            C56634SMr c56634SMr = new C56634SMr();
            c56634SMr.A00 = "MDCoreJoinRequestApprovalSettingDeltaApplicator";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c56634SMr;
        }
        C58433TFe c58433TFeA00 = this.A01.A00(obj);
        String str2 = this.A00.A01;
        C24750yX.A0G(str2, 0);
        c58433TFeA00.A00.A00((PhC) EnumHelper.A00(str2, PhC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), AbstractC50862Ofx.A00(93));
        return AbstractC56640SMx.A00(c58433TFeA00);
    }
}
