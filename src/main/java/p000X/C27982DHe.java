package p000X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.DHe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27982DHe implements C48Y {

    /* renamed from: $t */
    public final int f1216$t;
    public final Object A00;
    public final String A01;

    public C27982DHe(String str, Object obj, int i) {
        this.f1216$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        if (this.f1216$t != 0) {
            if (!(obj instanceof C93844aN)) {
                C18960nH.A0E("NetworkVerificationDisplayQrCodeViewData", "ListenForPakeMessages Fail");
                return;
            }
            C18960nH.A0E("NetworkVerificationDisplayQrCodeViewData", "ListenForPakeMessages Success");
            C26166CVo c26166CVo = (C26166CVo) this.A00;
            ((C22A) AbstractC29061Hl.A06(c26166CVo.A03, 66213)).A0I(Long.parseLong(this.A01), false);
            MutableLiveData mutableLiveData = c26166CVo.A02;
            C23933BRk c23933BRk = (C23933BRk) mutableLiveData.getValue();
            if (c23933BRk == null) {
                c23933BRk = new C23933BRk(null, null, null, null, true, false, false);
            }
            AbstractC22357AkI.A0G(c26166CVo.A04).A00(mutableLiveData, new C23933BRk(c23933BRk.A00, c23933BRk.A01, c23933BRk.A03, c23933BRk.A02, c23933BRk.A06, c23933BRk.A05, true));
            return;
        }
        CP8 cp8 = (CP8) obj;
        boolean z = cp8 instanceof C23227AzL;
        C27856DAm c27856DAm = (C27856DAm) this.A00;
        C27130CpM c27130CpM = c27856DAm.A0D;
        if (!z) {
            AbstractC93744aC.A0O(c27130CpM.A01).flowMarkPoint(c27130CpM.A00, "DELETE_BACKUP_SUCCESS");
            c27856DAm.A07(this.A01);
            return;
        }
        AbstractC93744aC.A0O(c27130CpM.A01).flowMarkPoint(c27130CpM.A00, "DELETE_BACKUP_FAILED");
        Exception exc = ((C23227AzL) cp8).A00;
        if (exc != null) {
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            C27856DAm.A02(c27856DAm, message);
        }
    }
}
