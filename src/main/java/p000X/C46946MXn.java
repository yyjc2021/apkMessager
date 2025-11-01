package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.MXn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46946MXn {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    public void A00() {
        C18O.A12(this.A01);
        C48c c48cA0V = C18P.A0V(this.A04);
        c48cA0V.Co4(AbstractC44815L6u.A0U(this.A02).A03(AbstractC28041Cc.A0B, "contacts_upload/contacts_upload_import_id"));
        c48cA0V.commit();
        ((AbstractC90724Lf) this.A03.get()).get().delete("phone_address_book_snapshot", null, null);
    }
}
