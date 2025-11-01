package p000X;

import com.facebook.graphql.enums.EnumHelper;
import com.facebook.oauthaccountlinking.OAuthAccountLinkingActivityBase;

/* renamed from: X.O5z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49962O5z implements OYX {
    public final /* synthetic */ OAuthAccountLinkingActivityBase A00;

    public C49962O5z(OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase) {
        this.A00 = oAuthAccountLinkingActivityBase;
    }

    @Override // p000X.OYX
    public void C2u() {
        OAuthAccountLinkingActivityBase.A00(this.A00, C0RG.A0C, null, "NULL_LOGIN_URL", null);
    }

    @Override // p000X.OYX
    public void C2y(MZU mzu, String str) {
        EnumC46621MId enumC46621MId = (EnumC46621MId) EnumHelper.A00(str, EnumC46621MId.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (enumC46621MId != null) {
            OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase = this.A00;
            int iOrdinal = enumC46621MId.ordinal();
            OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, iOrdinal != 3 ? iOrdinal != 1 ? iOrdinal != 2 ? C0RG.A0B : C0RG.A1O : C0RG.A15 : C0RG.A1G, null, null, null);
        }
    }

    @Override // p000X.OYX
    public void CVn() {
        OAuthAccountLinkingActivityBase.A00(this.A00, C0RG.A07, null, null, null);
    }

    @Override // p000X.OYX
    public void CVo() {
        OAuthAccountLinkingActivityBase.A00(this.A00, C0RG.A03, null, null, null);
    }

    @Override // p000X.OYX
    public void CWB(String str) {
        EnumC46621MId enumC46621MId = (EnumC46621MId) EnumHelper.A00(str, EnumC46621MId.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (enumC46621MId != null) {
            OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase = this.A00;
            int iOrdinal = enumC46621MId.ordinal();
            OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, iOrdinal != 3 ? iOrdinal != 1 ? iOrdinal != 2 ? C0RG.A0B : C0RG.A0A : C0RG.A08 : C0RG.A09, null, null, null);
        }
    }
}
