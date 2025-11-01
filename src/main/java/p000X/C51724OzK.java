package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OzK */
/* loaded from: classes10.dex */
public final class C51724OzK extends HVH {
    public final FbUserSession A00;
    public final /* synthetic */ C51752P0k A01;

    public C51724OzK(FbUserSession fbUserSession, C51752P0k c51752P0k) {
        this.A01 = c51752P0k;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C54396R3x.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        L0J l0j;
        C54396R3x c54396R3x = (C54396R3x) interfaceC21871Abq;
        C5UP c5up = (C5UP) ((C79Y) this.A01).A00.get(c54396R3x.A03);
        if (c5up == null || (l0j = c5up.A01) == null) {
            return;
        }
        int iIntValue = c54396R3x.A01.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                l0j.Bt5();
                return;
            } else if (iIntValue != 2) {
                return;
            }
        }
        l0j.BxF(c54396R3x.A02);
    }
}
