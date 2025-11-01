package p000X;

import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;

/* renamed from: X.DKr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28072DKr implements EA5 {
    public final /* synthetic */ C23336B4g A00;

    public C28072DKr(C23336B4g c23336B4g) {
        this.A00 = c23336B4g;
    }

    @Override // p000X.EA5
    public void Btr(CommunityCategory communityCategory) {
        C24750yX.A0G(communityCategory, 0);
        C23336B4g c23336B4g = this.A00;
        if (C23336B4g.A08(c23336B4g)) {
            c23336B4g.A06 = communityCategory;
            C23336B4g.A01(c23336B4g).A05(Long.valueOf(communityCategory.A00));
        }
    }

    @Override // p000X.EA5
    public void Cbz() {
        C23336B4g c23336B4g = this.A00;
        if (C23336B4g.A08(c23336B4g)) {
            c23336B4g.A06 = null;
            C23336B4g.A01(c23336B4g).A05(null);
        }
    }

    @Override // p000X.EA5
    public void CcF() {
        this.A00.Bqr();
    }
}
