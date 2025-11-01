package p000X;

import android.net.Uri;

/* renamed from: X.NfK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49029NfK implements InterfaceC50505OVw {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ C44871L9k A01;

    public C49029NfK(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        this.A00 = c36624HaZ;
        this.A01 = c44871L9k;
    }

    @Override // p000X.InterfaceC50505OVw
    public void C4h(Integer num) {
        C24750yX.A0G(num, 0);
        if (C0RG.A0C == num) {
            C36624HaZ c36624HaZ = this.A00;
            Object objA0e = AbstractC44810L6p.A0e(this.A01, 1);
            if (objA0e instanceof LDQ) {
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) objA0e).A00;
                AbstractC48586NBb.A00 = c36624HaZ;
                AbstractC36680HbT.A00(c36624HaZ, AbstractC44812L6r.A0v(), interfaceC44543KyP);
            }
        }
    }

    @Override // p000X.InterfaceC50505OVw
    public void CXe(Uri uri) {
        C24750yX.A0G(uri, 0);
        AbstractC48607NBz.A01(uri, this.A00, this.A01);
    }
}
