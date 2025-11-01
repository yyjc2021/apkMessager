package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7oc */
/* loaded from: classes5.dex */
public final class C165727oc {
    public final C273418w A00;
    public final C165737od A01;
    public final FbUserSession A02;

    public C165727oc(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
        this.A01 = new C165737od(fbUserSession);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 131545);
    }

    public final void A00(InterfaceC30128E9o interfaceC30128E9o, boolean z) {
        try {
            C165737od c165737od = this.A01;
            EnumC165757of enumC165757of = EnumC165757of.A02;
            ((H6M) AbstractC29061Hl.A06(c165737od.A00, 99520)).A02(new C22400Al0(21, this, interfaceC30128E9o, z), enumC165757of.f393id, z);
        } catch (Exception unused) {
            interfaceC30128E9o.C4R();
        }
        FbUserSession fbUserSession = this.A02;
        C48c c48cEdit = C18P.A0W().edit();
        c48cEdit.Co4(((C29071Hm) C1C7.A05(fbUserSession, 131496)).A00("odnc_defaulted_on"));
        c48cEdit.commit();
    }
}
