package p000X;

import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;

/* renamed from: X.DKs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28073DKs implements EA5 {
    public final /* synthetic */ C23337B4h A00;

    public C28073DKs(C23337B4h c23337B4h) {
        this.A00 = c23337B4h;
    }

    @Override // p000X.EA5
    public void Btr(CommunityCategory communityCategory) {
        C24750yX.A0G(communityCategory, 0);
        C23337B4h c23337B4h = this.A00;
        c23337B4h.A07 = communityCategory;
        C23337B4h.A08(c23337B4h);
    }

    @Override // p000X.EA5
    public void Cbz() {
        C23337B4h c23337B4h = this.A00;
        c23337B4h.A07 = null;
        C23337B4h.A08(c23337B4h);
    }

    @Override // p000X.EA5
    public void CcF() {
        this.A00.Bqr();
    }
}
