package p000X;

import com.facebook.common.network.FbNetworkManager;
import java.util.HashMap;

/* renamed from: X.TdP */
/* loaded from: classes11.dex */
public final class C58831TdP implements C4EN {
    public final /* synthetic */ SAD A00;

    public C58831TdP(SAD sad) {
        this.A00 = sad;
    }

    @Override // p000X.C4EN
    public void Btt(C77453ij c77453ij) {
        C58574TVu c58574TVu;
        SAD sad = this.A00;
        Long lValueOf = Long.valueOf(c77453ij.A05);
        String str = c77453ij.A09;
        String str2 = c77453ij.A06;
        Integer numValueOf = Integer.valueOf(c77453ij.A00);
        Integer numValueOf2 = Integer.valueOf(c77453ij.A01);
        TFx tFx = new TFx();
        tFx.A02 = lValueOf;
        tFx.A04 = str;
        tFx.A03 = str2;
        tFx.A00 = numValueOf;
        tFx.A01 = numValueOf2;
        SAE sae = sad.A05;
        synchronized (sae) {
            if (!sae.A0H.isEmpty() && (c58574TVu = sae.A02) != null) {
                C57278SkC c57278SkC = c58574TVu.A01;
                c57278SkC.A08.A0E.post(new RunnableC59638TuT(tFx, c57278SkC));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd A[PHI: r5
      0x00bd: PHI (r5v1 int) = (r5v0 int), (r5v4 int) binds: [B:34:0x000d, B:39:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C4EN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Btv(C57032gx c57032gx) {
        int iA01;
        C58574TVu c58574TVu;
        SAD sad = this.A00;
        FbNetworkManager fbNetworkManager = sad.A0E;
        if (fbNetworkManager != null) {
            if (!fbNetworkManager.A0P()) {
                HashMap mapA0w = AnonymousClass001.A0w();
                sad.A0D.A00().A0U(mapA0w);
                Object obj = mapA0w.get(C18M.A00(1237));
                iA01 = obj != null ? AnonymousClass001.A01(obj) : -1;
                Object obj2 = mapA0w.get(C18M.A00(2210));
                iA01 = obj2 != null ? AnonymousClass001.A01(obj2) : -1;
            }
            Long lValueOf = Long.valueOf(c57032gx.A0E);
            String str = c57032gx.A0F;
            Integer numValueOf = Integer.valueOf(iA01);
            Integer numValueOf2 = Integer.valueOf(iA01);
            Integer numValueOf3 = Integer.valueOf(c57032gx.A01);
            Integer numValueOf4 = Integer.valueOf(c57032gx.A02);
            Integer numValueOf5 = Integer.valueOf(c57032gx.A03);
            Integer numValueOf6 = Integer.valueOf(c57032gx.A0A);
            Integer numValueOf7 = Integer.valueOf(c57032gx.A0B);
            Integer numValueOf8 = Integer.valueOf(c57032gx.A0C);
            Integer numValueOf9 = Integer.valueOf(c57032gx.A06);
            Integer numValueOf10 = Integer.valueOf(c57032gx.A07);
            Integer numValueOf11 = Integer.valueOf(c57032gx.A09);
            Integer numValueOf12 = Integer.valueOf(c57032gx.A08);
            Integer numValueOf13 = Integer.valueOf(c57032gx.A00);
            TG7 tg7 = new TG7();
            tg7.A0D = lValueOf;
            tg7.A0E = str;
            tg7.A04 = numValueOf;
            tg7.A05 = numValueOf2;
            tg7.A01 = numValueOf3;
            tg7.A02 = numValueOf4;
            tg7.A03 = numValueOf5;
            tg7.A0A = numValueOf6;
            tg7.A0B = numValueOf7;
            tg7.A0C = numValueOf8;
            tg7.A06 = numValueOf9;
            tg7.A07 = numValueOf10;
            tg7.A09 = numValueOf11;
            tg7.A08 = numValueOf12;
            tg7.A00 = numValueOf13;
            SAE sae = sad.A05;
            synchronized (sae) {
                if (!sae.A0H.isEmpty() && (c58574TVu = sae.A02) != null) {
                    C57281SkF c57281SkF = c58574TVu.A02;
                    c57281SkF.A0I.A0E.post(new RunnableC59639TuU(tg7, c57281SkF));
                }
            }
        }
    }
}
