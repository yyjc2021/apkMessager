package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Xo */
/* loaded from: classes5.dex */
public final class C9Xo extends C9Xp {
    public Long A00;
    public String A01;
    public final InterfaceC17960lN A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ConcurrentHashMap A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9Xo() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(16494);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        super(lightweightQuickPerformanceLogger, null, null, null, 24, true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = C273518x.A00(16494);
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A02 = c17980lP;
        this.A06 = new ConcurrentHashMap();
        this.A04 = AbstractC165607oQ.A0P();
        this.A03 = C273518x.A00(68515);
    }

    @NeverInline
    public static final QuickPerformanceLogger A00(C9Xo c9Xo) {
        return C273418w.A0C(c9Xo.A05);
    }

    public static final void A01(C9Xo c9Xo, int i, int i2) {
        C273418w.A0C(c9Xo.A05).markerAnnotate(814299525, i, "chunk_count", i2);
    }

    public final void A09() {
        this.A00 = Long.valueOf(C273418w.A01(this.A04));
    }

    public final void A0A(Integer num, Integer num2, String str, int i) {
        if (str == null) {
            C273418w.A0C(this.A05).markerPoint(814299525, i, "authoritative_xma_rendered", (String) null);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("response_xma_");
        sbA0k.append(num2);
        PointEditor pointEditor = C273418w.A0C(this.A05).withMarker(814299525, i).pointEditor(AnonymousClass001.A0e("_rendered", sbA0k));
        C24750yX.A0C(pointEditor);
        if (num != null) {
            pointEditor.addPointData(TraceFieldType.ContentType, String.valueOf(num.intValue()));
            pointEditor.markerEditingCompleted();
        }
    }

    @Override // com.meta.foa.performancelogging.FOAMessagingPerformanceLogger
    public EnumC142226l3 getMarkerStatus() {
        return EnumC142226l3.A05;
    }
}
