package p000X;

import android.util.SparseArray;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Hxw */
/* loaded from: classes8.dex */
public final class C37814Hxw extends C45I {

    /* renamed from: $t */
    public final int f2223$t;
    public final int A00;
    public final Object A01;

    public C37814Hxw(int i, int i2, Object obj) {
        this.f2223$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        JW4 jw4;
        if (this.f2223$t == 0) {
            GraphQLResult graphQLResult = (GraphQLResult) obj;
            C41636Jks c41636Jks = (C41636Jks) this.A01;
            int i = this.A00;
            synchronized (c41636Jks) {
                jw4 = c41636Jks.A05;
            }
            QuickPerformanceLogger quickPerformanceLogger = c41636Jks.A06;
            quickPerformanceLogger.markerAnnotate(9043996, i, "data_freshness", ((AbstractC1519679d) graphQLResult).A01.name());
            quickPerformanceLogger.markerEnd(9043996, i, ((AbstractC1519679d) graphQLResult).A03 != null ? (short) 2 : (short) 33);
            if (jw4 != null) {
                jw4.A00(graphQLResult);
                return;
            } else {
                synchronized (c41636Jks) {
                    c41636Jks.A08.add(graphQLResult);
                }
                return;
            }
        }
        C2D2 c2d2 = (C2D2) obj;
        if (c2d2 != null && c2d2.A0A() && (c2d2.A09() instanceof C2D5)) {
            C42015Jtq c42015Jtq = (C42015Jtq) this.A01;
            int i2 = this.A00;
            C02M.A05("ScrubberPreviewThumbnailController.addThumbnailSprite", -2036595053);
            try {
                SparseArray sparseArray = c42015Jtq.A03;
                Object objA09 = c2d2.A09();
                C24750yX.A0K(objA09, ECE.A00(16));
                sparseArray.append(i2, (C2D5) objA09);
                C02M.A00(926579750);
            } catch (Throwable th) {
                C02M.A00(1207552122);
                throw th;
            }
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        JW4 jw4;
        C44101wk c44101wk;
        InterfaceC140006gt interfaceC140006gt;
        if (this.f2223$t == 0) {
            C41636Jks c41636Jks = (C41636Jks) this.A01;
            int i = this.A00;
            synchronized (c41636Jks) {
                jw4 = c41636Jks.A05;
            }
            QuickPerformanceLogger quickPerformanceLogger = c41636Jks.A06;
            if (th == null) {
                throw AnonymousClass001.A0R("freshness");
            }
            quickPerformanceLogger.markerEnd(9043996, i, (short) 3);
            if (jw4 != null) {
                synchronized (jw4) {
                    c44101wk = jw4.A01;
                    interfaceC140006gt = jw4.A00;
                }
                if (c44101wk != null) {
                    if (interfaceC140006gt != null) {
                        interfaceC140006gt.ATA(th.getMessage());
                    }
                    EnumC46569MFw enumC46569MFw = EnumC46569MFw.DOWNLOAD_ERROR;
                    EnumC36982HgW enumC36982HgW = EnumC36982HgW.UNSET;
                    if (c44101wk.A0V() != null) {
                        c44101wk.A0T(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null, enumC36982HgW, null, th}, 0), "updateState:GraphQLRootQuerySection.updateState");
                    }
                    AbstractC90174Ip.A0L(c44101wk, C0RG.A0N, null, true);
                }
            }
        }
    }
}
