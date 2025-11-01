package p000X;

import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.Tcy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58805Tcy implements U9O {
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ C57195SiR A01;
    public final /* synthetic */ TVm A02;

    public C58805Tcy(Bundle bundle, C57195SiR c57195SiR, TVm tVm) {
        this.A02 = tVm;
        this.A01 = c57195SiR;
        this.A00 = bundle;
    }

    @Override // p000X.U9O
    public /* bridge */ /* synthetic */ void CYH(Bundle bundle, Object obj) {
        TVm tVm = this.A02;
        C57235SjM c57235SjM = tVm.A0F;
        C57195SiR c57195SiR = this.A01;
        c57235SjM.A00(c57195SiR.A06);
        Bundle bundle2 = this.A00;
        AbstractC56226RyZ.A18(bundle2, tVm);
        bundle2.putString("family_device_id", tVm.A07.A00());
        if (bundle != null) {
            bundle2.putParcelable("matched_contact", bundle.getParcelable("matched_contact"));
        }
        Iterator it = tVm.A0A.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).BrG(bundle2);
        }
        TVm.A03(c57195SiR, tVm, C18N.A0g());
    }

    @Override // p000X.U9O
    public void onFailure(Throwable th) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("failure_reason", "upload_batch_fail");
        TVm tVm = this.A02;
        AbstractC56225RyY.A1A(bundleA0G, "family_device_id", tVm.A07.A00(), th);
        C57195SiR c57195SiR = this.A01;
        bundleA0G.putInt("num_of_retries", !c57195SiR.A07 ? 1 : 0);
        TGX tgx = tVm.A0A;
        TVm.A01(bundleA0G, tVm);
        Iterator it = tgx.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).BrF(bundleA0G);
        }
        if (!c57195SiR.A07) {
            c57195SiR.A07 = true;
            TVm.A02(c57195SiR, tVm);
        } else {
            tVm.A02++;
            tVm.A0C.A01("batch_upload_failed", String.valueOf(true));
            TVm.A03(c57195SiR, tVm, true);
        }
    }
}
