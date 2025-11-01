package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;

/* renamed from: X.Igf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39107Igf extends AH3 {
    public final /* synthetic */ ContentSearchResultItemView A00;
    public final /* synthetic */ C37529HsO A01;

    public C39107Igf(ContentSearchResultItemView contentSearchResultItemView, C37529HsO c37529HsO) {
        this.A01 = c37529HsO;
        this.A00 = contentSearchResultItemView;
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void BrZ() {
        if (this.A01.A0F.size() == 0) {
            ContentSearchResultItemView contentSearchResultItemView = this.A00;
            contentSearchResultItemView.A02.setVisibility(4);
            AbstractC36441HSw.A0R(contentSearchResultItemView.A05, contentSearchResultItemView, 0);
            if (contentSearchResultItemView.A05 != null) {
                contentSearchResultItemView.A02.setVisibility(4);
                AbstractC36441HSw.A0R(contentSearchResultItemView.A05, contentSearchResultItemView, 0);
                contentSearchResultItemView.A05.Cgd(EnumC105054wK.A09);
            }
        }
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void C3E(FbUserSession fbUserSession, C6IJ c6ij) {
        this.A00.A06.A04();
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void C6F() {
        C37529HsO.A00(this.A01);
        this.A00.A06.A03();
    }
}
