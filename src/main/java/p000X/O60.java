package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public final class O60 implements OYX {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ String A02;

    public O60(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str) {
        this.A02 = str;
        this.A00 = c36624HaZ;
        this.A01 = interfaceC44543KyP;
    }

    @Override // p000X.OYX
    public void C2u() {
    }

    @Override // p000X.OYX
    public void C2y(MZU mzu, String str) {
        Uri uriA0F = AbstractC93734aB.A0F(AbstractC10760Rg.A15(this.A02, "://third_party_oauth?state=", mzu.A02, "&code=", mzu.A00, "&error=", mzu.A01));
        AbstractC44812L6r.A1R(this.A00, AbstractC44810L6p.A0Y(), this.A01, uriA0F.toString());
    }

    @Override // p000X.OYX
    public void CVn() {
    }

    @Override // p000X.OYX
    public void CVo() {
    }

    @Override // p000X.OYX
    public void CWB(String str) {
    }
}
