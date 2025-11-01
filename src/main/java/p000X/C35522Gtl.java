package p000X;

import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.Gtl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35522Gtl implements HPU {
    public final /* synthetic */ C30446ENl A00;

    public C35522Gtl(C30446ENl c30446ENl) {
        this.A00 = c30446ENl;
    }

    @Override // p000X.HPU
    public void CBZ() {
        C30446ENl c30446ENl = this.A00;
        int i = C30446ENl.A0E;
        HPW hpw = c30446ENl.A03;
        if (hpw == null) {
            C24750yX.A0O("actionListener");
            throw C0RU.createAndThrow();
        }
        hpw.CZY(106, null);
    }

    @Override // p000X.HPU
    public void CZq() {
        C30446ENl c30446ENl = this.A00;
        int i = C30446ENl.A0E;
        HPW hpw = c30446ENl.A03;
        if (hpw == null) {
            C24750yX.A0O("actionListener");
            throw C0RU.createAndThrow();
        }
        hpw.CZY(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, null);
    }
}
