package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class KJV implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C58472je A03;
    public final /* synthetic */ C42010Jtj A04;
    public final /* synthetic */ L02 A05;
    public final /* synthetic */ C118825ig A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ List A08;

    public KJV(C58472je c58472je, C42010Jtj c42010Jtj, L02 l02, C118825ig c118825ig, List list, List list2, int i, int i2, int i3) {
        this.A04 = c42010Jtj;
        this.A01 = i;
        this.A05 = l02;
        this.A03 = c58472je;
        this.A06 = c118825ig;
        this.A00 = i2;
        this.A02 = i3;
        this.A08 = list;
        this.A07 = list2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) {
        boolean z;
        C42010Jtj c42010Jtj = this.A04;
        int i = this.A01;
        L02 l02 = this.A05;
        C42010Jtj.A00(c42010Jtj, l02, "query_finished", i);
        if (C18960nH.A01.BYv(5)) {
            C18960nH.A09(C42010Jtj.class, "NTAsync Failure Response for: %s", th, this.A03);
        }
        C118825ig c118825ig = this.A06;
        int i2 = this.A00;
        AbstractC41934Js0.A03(c118825ig, "asyncQueryFailure");
        AbstractC42032JuC.A01(c118825ig).A00(L6G.class);
        List list = this.A07;
        int i3 = this.A02;
        C42033JuD.A05();
        if (i3 == c42010Jtj.A00 - 1) {
            c42010Jtj.A03 = null;
        }
        AbstractC36439HSu.A1W(c42010Jtj.A02, i3);
        L02 l02A09 = AbstractC42032JuC.A00(c118825ig, "NTAsyncActionController").A09(c118825ig, "NTAsyncActionController.handleFailure", i2);
        if (l02A09 != null) {
            z = l02A09.getBoolean(38, false);
        }
        boolean z2 = i3 < c42010Jtj.A00 - 1;
        if (!z && (c42010Jtj.A04 || !z2)) {
            C42010Jtj.A03(c118825ig, list);
        }
        C42010Jtj.A02(c42010Jtj, l02, th, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        boolean z2;
        ImmutableList immutableListA0c;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        C42010Jtj c42010Jtj = this.A04;
        int i = this.A01;
        L02 l02 = this.A05;
        C42010Jtj.A00(c42010Jtj, l02, "query_finished", i);
        if (C18960nH.A01.BYv(5)) {
            C18960nH.A0C(C42010Jtj.class, "NTAsync Success Response for: %s", this.A03);
        }
        C118825ig c118825ig = this.A06;
        int i2 = this.A00;
        AbstractC41934Js0.A03(c118825ig, "asyncQuerySuccess");
        AbstractC42032JuC.A01(c118825ig).A00(L6G.class);
        if (abstractC1519679d != null) {
            Summary summary = abstractC1519679d.A02;
            if (summary != null) {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(c42010Jtj.A09);
                int i3 = l02.getInt(51, 62717953);
                C24750yX.A0G(lightweightQuickPerformanceLoggerA0U, 0);
                if ("cache".equals(summary.source)) {
                    LDN.A01(summary, lightweightQuickPerformanceLoggerA0U, null, i3, i);
                } else {
                    LDN.A00(summary, lightweightQuickPerformanceLoggerA0U, null, i3, i);
                }
            }
            HT4 ht4 = (HT4) abstractC1519679d.A03;
            int i4 = this.A02;
            List list = this.A08;
            C42033JuD.A05();
            if (i4 == c42010Jtj.A00 - 1) {
                c42010Jtj.A03 = null;
            }
            L02 l02A09 = AbstractC42032JuC.A00(c118825ig, "NTAsyncActionController").A09(c118825ig, "NTAsyncActionController.handleSuccess", i2);
            if (l02A09 != null) {
                z = l02A09.getBoolean(38, false);
            }
            boolean zA1W = AbstractC22357AkI.A1W(i4, c42010Jtj.A00 - 1);
            if (z || (!c42010Jtj.A04 && zA1W)) {
                AbstractC36439HSu.A1W(c42010Jtj.A02, i4);
                C42010Jtj.A01(c42010Jtj, l02, "action cancelled after success", i);
                return;
            }
            if (c42010Jtj.A05) {
                ArrayList arrayList = c42010Jtj.A02;
                z2 = (arrayList.isEmpty() || AnonymousClass001.A01(arrayList.get(0)) == i4) ? false : true;
            }
            AbstractC36439HSu.A1W(c42010Jtj.A02, i4);
            if (ht4 != null && (immutableListA0c = ht4.A0c(2091818132, I8R.class, -962909262)) != null) {
                if (z2) {
                    c42010Jtj.A01.put(i4, ht4);
                } else {
                    AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43146KZq(c42010Jtj, l02, c118825ig, list, immutableListA0c, i4, i));
                }
            }
            C18N.A0V(c42010Jtj.A09).markerEnd(l02.getInt(51, 62717953), i, (short) 2);
        }
    }
}
