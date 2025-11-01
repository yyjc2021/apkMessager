package p000X;

import java.util.List;

/* renamed from: X.Nge, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49108Nge implements OTH {
    public final /* synthetic */ NG9 A00;
    public final /* synthetic */ BTP A01;

    public C49108Nge(NG9 ng9, BTP btp) {
        this.A00 = ng9;
        this.A01 = btp;
    }

    @Override // p000X.OTH
    public void CQR(List list) {
        NG9 ng9 = this.A00;
        BTK btk = ng9.A07.A0K;
        List listA05 = C100314mH.A05(ng9, list);
        C24750yX.A0G(listA05, 0);
        btk.A01 = listA05;
        N4Q.A00(ng9, this.A01, null);
    }
}
