package p000X;

import com.facebook.facecast.display.debugoverlay.FacecastDebugCategoryView;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class OB5 implements Runnable {
    public static final String __redex_internal_original_name = "FacecastDebugCategoryView$InfoViewHolder$expireRunnable$1";
    public final /* synthetic */ C48018MsB A00;
    public final /* synthetic */ FacecastDebugCategoryView A01;

    public OB5(C48018MsB c48018MsB, FacecastDebugCategoryView facecastDebugCategoryView) {
        this.A01 = facecastDebugCategoryView;
        this.A00 = c48018MsB;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50404ORd interfaceC50404ORd;
        NFR nfr;
        FacecastDebugCategoryView facecastDebugCategoryView = this.A01;
        C48018MsB c48018MsB = this.A00;
        facecastDebugCategoryView.removeView(c48018MsB.A00);
        Map map = facecastDebugCategoryView.A04;
        map.values().remove(c48018MsB);
        if (!map.isEmpty() || (interfaceC50404ORd = facecastDebugCategoryView.A00) == null) {
            return;
        }
        M2I m2i = (M2I) interfaceC50404ORd;
        m2i.removeView(facecastDebugCategoryView);
        LinkedHashMap linkedHashMap = m2i.A05;
        linkedHashMap.values().remove(facecastDebugCategoryView);
        if (!linkedHashMap.isEmpty() || (nfr = m2i.A04) == null) {
            return;
        }
        C1BN.A09();
        C48c c48cA0A = C273418w.A0A(nfr.A05);
        c48cA0A.Ck8(NFR.A08, m2i.getPosition().x);
        c48cA0A.Ck8(NFR.A09, m2i.getPosition().y);
        c48cA0A.commit();
        if (nfr.A00 != null) {
            nfr.A03.unbindService(nfr.A04);
            nfr.A00 = null;
        }
    }
}
