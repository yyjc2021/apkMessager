package p000X;

import com.facebook.quicklog.MarkerEditor;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5M5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5M5 {
    public final /* synthetic */ MarkerEditor A00;

    public C5M5(MarkerEditor markerEditor) {
        this.A00 = markerEditor;
    }

    @NeverInline
    public void A00(String str, int i) {
        C24750yX.A0G(str, 0);
        this.A00.annotate(str, i);
    }

    @NeverInline
    public void A01(String str, long j) {
        C24750yX.A0G(str, 0);
        this.A00.annotate(str, j);
    }

    public void A02(String str, long j) {
        C24750yX.A0G(str, 0);
        this.A00.point(str, j);
    }

    public void A03(String str, String str2) {
        C24750yX.A0G(str, 0);
        this.A00.annotate(str, str2);
    }

    public void A04(String str, boolean z) {
        C24750yX.A0G(str, 0);
        this.A00.annotate(str, z);
    }
}
