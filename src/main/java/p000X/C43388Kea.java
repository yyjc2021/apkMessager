package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kea */
/* loaded from: classes8.dex */
public final class C43388Kea extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2552$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43388Kea(int i, long j, long j2, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f2552$t = i;
        this.A04 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A03 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        QuickPerformanceLogger quickPerformanceLogger;
        switch (this.f2552$t) {
            case 0:
                KGN kgn = (KGN) this.A04;
                BTS btsA00 = kgn.A02;
                List list = ((C42317K2w) btsA00.A01).A02;
                JXF jxf = kgn.A0A;
                if (list != jxf.A07) {
                    btsA00 = JDD.A00((C41681s6) this.A02, kgn.A04, jxf, kgn.A0C, kgn.A0G, kgn.A0H, kgn.A0F, kgn.A0I);
                    List list2 = (List) btsA00.A00;
                    if (list2 != null) {
                        AnonymousClass476 anonymousClass476 = kgn.A05;
                        long j = this.A00;
                        long j2 = jxf.A04;
                        IEx iEx = kgn.A07;
                        if (this.A01 != AbstractC41815Jo8.A02(new JU9(anonymousClass476, iEx.A07, list2, jxf.A01, j, j2, AbstractC93754aD.A1R(iEx.A03), iEx.A0A))) {
                            kgn.A0E.invoke();
                        }
                    }
                }
                JDC.A00(btsA00, (C41681s6) this.A02, kgn.A05, kgn.A06, (J52) this.A03, kgn.A09, jxf, kgn.A0D, kgn.A0J, 0);
                kgn.A03.A01(false);
                return AbstractC165627oS.A0S(5);
            case 1:
                DAS das = (DAS) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                long j3 = this.A01;
                DAS.A03(fbUserSession, das, String.valueOf(j3), new C29732DxP(0, this.A00, j3, das, fbUserSession, this.A02));
                break;
            default:
                RGt rGt = (RGt) this.A04;
                C142236l4 c142236l4 = (C142236l4) this.A02;
                if (rGt.A06(EnumC142226l3.A06, c142236l4)) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = rGt.A00;
                    if ((lightweightQuickPerformanceLogger instanceof QuickPerformanceLogger) && (quickPerformanceLogger = (QuickPerformanceLogger) lightweightQuickPerformanceLogger) != null) {
                        int i = c142236l4.A08.A00;
                        int i2 = c142236l4.A06;
                        Long l = c142236l4.A02;
                        long jLongValue = l != null ? l.longValue() : this.A00;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        C85633yo c85633yo = (C85633yo) this.A03;
                        quickPerformanceLogger.markerStartWithCancelPolicy(i, false, i2, jLongValue, timeUnit, c85633yo.A01);
                        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
                        C24750yX.A0C(markerEditorWithMarker);
                        AbstractC85653yq.A00(markerEditorWithMarker, c85633yo);
                        markerEditorWithMarker.setSurviveUserSwitch(false);
                        rGt.A03.add(Integer.valueOf(i));
                        rGt.addMarkerPointsForStart(c142236l4, this.A01, this.A00);
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}
