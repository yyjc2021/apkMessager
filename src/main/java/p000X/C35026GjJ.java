package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GjJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35026GjJ implements HQX {
    public int A00;
    public Context A01;
    public C41644Jl0 A02;
    public FbUserSession A03;
    public C41681s6 A04;
    public LithoView A05;
    public GDI A06;
    public SingleMontageAd A07;
    public boolean A08;

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(FbUserSession fbUserSession) {
        LithoView lithoView = this.A05;
        lithoView.setVisibility(0);
        C41681s6 c41681s6 = this.A04;
        C31789EtQ c31789EtQA05 = C32036Exw.A05(c41681s6);
        Context context = this.A01;
        int i = GQL.A01((GQL) C28231Dh.A01(context, 101258)).A00;
        GQL gql = (GQL) C28231Dh.A01(context, 101258);
        int i2 = GQL.A01(gql).A00 - gql.A02;
        C41681s6 c41681s62 = this.A04;
        C32008ExU c32008ExU = new C32008ExU();
        C31793EtU c31793EtU = new C31793EtU(c32008ExU, c41681s62, 0, 0);
        c31793EtU.A03 = new String[]{"controllerCallback", "endPositionPx", "fbUserSession", "mediaInfo", "shouldShowAnimation", "startPositionPx"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c31793EtU.A02 = bitSetA1D;
        c31793EtU.A01 = c32008ExU;
        c31793EtU.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32008ExU.A02 = fbUserSession;
        bitSetA1D.set(2);
        MontageAdsMediaInfo montageAdsMediaInfo = (MontageAdsMediaInfo) this.A07.A04.get(this.A00);
        C32008ExU c32008ExU2 = c31793EtU.A01;
        c32008ExU2.A04 = montageAdsMediaInfo;
        BitSet bitSet = c31793EtU.A02;
        bitSet.set(3);
        c32008ExU2.A05 = this.A08;
        bitSet.set(4);
        c32008ExU2.A01 = i;
        bitSet.set(5);
        c32008ExU2.A00 = i2;
        bitSet.set(1);
        c32008ExU2.A03 = this.A06;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c31793EtU.A03, 6);
        c31793EtU.A0D();
        C32008ExU c32008ExU3 = c31793EtU.A01;
        c31789EtQA05.A00.A01 = AbstractC165627oS.A0U(c32008ExU3);
        c31789EtQA05.A02.set(0);
        c31789EtQA05.A00.A02 = this.A02.A01(this.A07);
        BitSet bitSet2 = c31789EtQA05.A02;
        bitSet2.set(1);
        AbstractC88894Cm.A00(bitSet2, c31789EtQA05.A03);
        c31789EtQA05.A0D();
        AbstractC165627oS.A1J(ComponentTree.A01(c31789EtQA05.A00, c41681s6), lithoView, false);
        this.A08 = false;
    }

    @Override // p000X.HQX
    public void BrI() {
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        this.A07 = singleMontageAd;
        if (this.A00 != i) {
            this.A00 = i;
            A00(this.A03);
        }
    }

    @Override // p000X.HQX
    public void CG1() {
        this.A08 = true;
        this.A05.setVisibility(8);
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
    }
}
