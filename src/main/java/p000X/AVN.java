package p000X;

import android.os.Handler;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes5.dex */
public final class AVN implements Runnable {
    public static final String __redex_internal_original_name = "RecordingControllerImpl$MessageHandlerCallback$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC22013AeB A01;
    public final /* synthetic */ C8EB A02;
    public final /* synthetic */ Object A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ CountDownLatch A05;

    public AVN(InterfaceC22013AeB interfaceC22013AeB, C8EB c8eb, Object obj, String str, CountDownLatch countDownLatch, int i) {
        this.A02 = c8eb;
        this.A04 = str;
        this.A05 = countDownLatch;
        this.A00 = i;
        this.A01 = interfaceC22013AeB;
        this.A03 = obj;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        C8E4 c8e4;
        List list;
        C21122A9e c21122A9e;
        String str = this.A04;
        this.A05.countDown();
        try {
            int i = this.A00;
            if (i != 4) {
                C8E8 c8e8 = this.A02.A02;
                if (c8e8.A0D.get()) {
                    InterfaceC22331Ajs interfaceC22331Ajs = c8e8.A04;
                    if (interfaceC22331Ajs != null && interfaceC22331Ajs.BXU(118) && (i == 2 || i == 3)) {
                        c8e8.A0C.set(false);
                        Object obj = this.A03;
                        if (obj == null) {
                            throw AnonymousClass001.A0T("RecordingCallback not available");
                        }
                        c8e8.A0B.A0C = (InterfaceC22228Ai6) (i == 2 ? ((Object[]) obj)[1] : ((Object[]) obj)[3]);
                    }
                    this.A01.C61();
                    return;
                }
            }
            C8E8 c8e82 = this.A02.A02;
            InterfaceC22013AeB interfaceC22013AeB = this.A01;
            Object obj2 = this.A03;
            if (i == 1) {
                Object[] objArr = (Object[]) obj2;
                c8e4 = c8e82.A0B;
                list = (List) objArr[0];
                c21122A9e = new C21122A9e((Handler) objArr[3], (InterfaceC22086AfT) objArr[2], (C203519kw) objArr[1], interfaceC22013AeB, c8e4, list);
            } else {
                if (i == 2) {
                    Object[] objArr2 = (Object[]) obj2;
                    C8E4 c8e42 = c8e82.A0B;
                    C52667PrK c52667PrK = (C52667PrK) objArr2[0];
                    if (obj2 == null) {
                        throw AnonymousClass001.A0T("RecordingCallback not available");
                    }
                    c8e42.A09(interfaceC22013AeB, c52667PrK, (InterfaceC22228Ai6) objArr2[1]);
                    return;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unknown Recording Operation: ", i));
                        }
                        c8e82.A0B.A07(interfaceC22013AeB);
                        return;
                    }
                    c8e82.A0B.A08(interfaceC22013AeB);
                    c8e82.A0D.set(false);
                    InterfaceC22331Ajs interfaceC22331Ajs2 = c8e82.A04;
                    if (interfaceC22331Ajs2 == null || !interfaceC22331Ajs2.BXU(118)) {
                        return;
                    }
                    c8e82.A0C.set(false);
                    return;
                }
                Object[] objArr3 = (Object[]) obj2;
                c8e4 = c8e82.A0B;
                list = (List) objArr3[0];
                C203519kw c203519kw = (C203519kw) objArr3[1];
                C52667PrK c52667PrK2 = (C52667PrK) objArr3[2];
                if (obj2 == null) {
                    throw AnonymousClass001.A0T("RecordingCallback not available");
                }
                c21122A9e = new C21122A9e(c8e4.A02, new C21119A9b(interfaceC22013AeB, c52667PrK2, (InterfaceC22228Ai6) objArr3[3], c8e4), c203519kw, null, c8e4, list);
            }
            C8E4.A00(c21122A9e, c8e4, list);
        } catch (Exception e) {
            C18960nH.A0H("RecordingControllerImpl", String.format(null, "Exception during operation %s", str), e);
            C8EB c8eb = this.A02;
            InterfaceC22229Ai7 interfaceC22229Ai7 = c8eb.A00;
            C8E8 c8e83 = c8eb.A02;
            long jA06 = AbstractC165607oQ.A06(c8e83);
            C8E4 c8e43 = c8e83.A0B;
            interfaceC22229Ai7.Bgo(new C9TU(e), "recording_controller_error", "RecordingControllerImpl", c8e43.A04(), "high", str, jA06);
            if (this.A00 == 4) {
                c8e43.A04.A02();
            }
            throw e;
        }
    }
}
