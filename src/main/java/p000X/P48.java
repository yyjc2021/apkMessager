package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* loaded from: classes10.dex */
public final class P48 extends AnonymousClass493 {
    public final /* synthetic */ QL4 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P48(QL4 ql4, String... strArr) {
        super(strArr);
        this.A00 = ql4;
    }

    @Override // p000X.AnonymousClass493
    public void A01(AbstractC82143rW abstractC82143rW) {
        boolean zA1W = C18O.A1W(Thread.currentThread(), AbstractC36437HSs.A15());
        if (zA1W) {
            if (abstractC82143rW instanceof C91774Qf) {
                Map map = abstractC82143rW.A04;
                C52845PuP c52845PuP = (C52845PuP) map.get(TraceFieldType.Duration);
                String str = abstractC82143rW.A03;
                if (str.equals("RenderCore.RenderTreeMounted")) {
                    QL4 ql4 = this.A00;
                    long j = ql4.A06;
                    if (j != -1) {
                        ql4.A06 = 1 + j;
                    }
                    long j2 = ql4.A08;
                    if (j2 != -1) {
                        ql4.A08 = j2 + c52845PuP.A00;
                    }
                    if (ql4.A07 != -1) {
                        ql4.A07 += AnonymousClass001.A01(map.get("numMountableOutputs"));
                        return;
                    }
                    return;
                }
                if (str.equals("RenderCore.MountItem.Mount")) {
                    QL4 ql42 = this.A00;
                    long j3 = ql42.A04;
                    if (j3 != -1) {
                        ql42.A04 = 1 + j3;
                    }
                    long j4 = ql42.A05;
                    if (j4 != -1) {
                        ql42.A05 = j4 + c52845PuP.A00;
                    }
                    if (!(ql42.A01 == -1 && ql42.A02 == -1) && map.get("description").equals("HostComponent")) {
                        long j5 = ql42.A01;
                        if (j5 != -1) {
                            ql42.A01 = 1 + j5;
                        }
                        long j6 = ql42.A02;
                        if (j6 != -1) {
                            ql42.A02 = j6 + c52845PuP.A00;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (str.equals(C18M.A00(64))) {
                    QL4 ql43 = this.A00;
                    long j7 = ql43.A0C;
                    if (j7 != -1) {
                        ql43.A0C = 1 + j7;
                    }
                    long j8 = ql43.A0D;
                    if (j8 != -1) {
                        ql43.A0D = j8 + c52845PuP.A00;
                        return;
                    }
                    return;
                }
                if (str.equals(C18M.A00(138))) {
                    QL4 ql44 = this.A00;
                    long j9 = ql44.A0A;
                    if (j9 != -1) {
                        ql44.A0A = 1 + j9;
                    }
                    long j10 = ql44.A0B;
                    if (j10 != -1) {
                        ql44.A0B = j10 + c52845PuP.A00;
                        return;
                    }
                    return;
                }
            } else if ((abstractC82143rW instanceof C81993rC) && abstractC82143rW.A03.equals("RenderCore.IncrementalMount.End")) {
                QL4 ql45 = this.A00;
                if (ql45.A03 != -1) {
                    ql45.A03 += AnonymousClass001.A01(abstractC82143rW.A04.get(C18M.A00(1928)));
                    return;
                }
                return;
            }
        }
        if ((abstractC82143rW instanceof C81993rC) && abstractC82143rW.A03.equals("Litho.StateUpdateEnqueued")) {
            QL4 ql46 = this.A00;
            long j11 = ql46.A09;
            if (j11 != -1) {
                if (zA1W) {
                    ql46.A09 = 1 + j11;
                } else {
                    ql46.A0F.post(new Runnable() { // from class: X.RM4
                        public static final String __redex_internal_original_name = "ResponsivenessOperationalLogger$1$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            QL4 ql47 = this.A00.A00;
                            ql47.A09 = 1 + ql47.A09;
                        }
                    });
                }
            }
        }
    }
}
