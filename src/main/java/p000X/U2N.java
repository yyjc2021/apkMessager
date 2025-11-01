package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U2N extends C0RQ implements Function1 {
    public static final U2N A00 = new U2N();

    public U2N() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C58726Tbd c58726Tbd = (C58726Tbd) obj;
        if (c58726Tbd.BcT()) {
            AbstractC56446S6v abstractC56446S6v = c58726Tbd.A01;
            if (!abstractC56446S6v.A04) {
                Function1 function1BBU = c58726Tbd.A00.BBU();
                C42121sv c42121sv = abstractC56446S6v.A00;
                if (function1BBU != null) {
                    AbstractC56446S6v.A03(abstractC56446S6v, c58726Tbd, 9223372034707292159L, 0L);
                    abstractC56446S6v.A02 = function1BBU;
                } else if (c42121sv != null) {
                    Object[] objArr = c42121sv.A04;
                    long[] jArr = c42121sv.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128) {
                                        AbstractC56446S6v.A01((C2JQ) AbstractC56224RyX.A0g(objArr, i, i2), abstractC56446S6v);
                                    }
                                    j >>= 8;
                                }
                                if (iA06 != 8) {
                                    break;
                                }
                                if (i == length) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                    c42121sv.A0B();
                }
            }
        }
        return C0Es.A00;
    }
}
