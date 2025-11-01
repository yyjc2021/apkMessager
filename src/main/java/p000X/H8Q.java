package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* loaded from: classes7.dex */
public final class H8Q implements C4LW {
    public final /* synthetic */ C34044G1o A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public H8Q(C34044G1o c34044G1o, String str, String str2, String str3, String str4, String str5) {
        this.A00 = c34044G1o;
        this.A03 = str;
        this.A02 = str2;
        this.A05 = str3;
        this.A04 = str4;
        this.A01 = str5;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        TreeJNI treeJNIA0L;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(2082772672, C30657EZs.class, 384043541)) == null || !treeJNIA0L.getBooleanValue(-1449512650)) {
            return;
        }
        C34044G1o c34044G1o = this.A00;
        c34044G1o.A02.add(Integer.valueOf(this.A03.hashCode()));
        G1Y g1y = (G1Y) C273418w.A0D(c34044G1o.A01);
        String str = this.A02;
        String str2 = this.A05;
        String str3 = this.A04;
        String str4 = this.A01;
        AbstractC93754aD.A1N(str, str2, 1);
        C18O.A1L(str3, 2, str4);
        C1BN.A0G(AbstractC272018e.A05(65552));
        if (str.length() == 0 || str.equals(ConstantsKt.CAMERA_ID_FRONT) || str2.length() == 0 || str3.length() == 0) {
            return;
        }
        long jA07 = AbstractC93734aB.A07(C273418w.A00(g1y.A00));
        C103044rj c103044rj = ((C103034ri) C273418w.A0D(g1y.A01)).A00;
        if (c103044rj != null) {
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
            try {
                c103044rj.A00.insertInstallReferrerEventV2(str, 2, str2, jA07, str3, 1);
                C103044rj.A00("savev2", str, str4, null, 2L);
            } catch (Exception e) {
                C103044rj.A00("savev2", str, str4, e.getMessage(), 2L);
            }
        }
    }
}
