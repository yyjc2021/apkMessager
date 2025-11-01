package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.6nU */
/* loaded from: classes4.dex */
public final class C143616nU implements InterfaceC22283Aj3 {
    public Integer A00;
    public final C273418w A01 = C273518x.A00(16494);

    @Override // p000X.InterfaceC22283Aj3
    public void Bfc(boolean z, String str) {
        Integer num;
        if (str != null && (num = this.A00) != null) {
            ((QuickPerformanceLogger) this.A01.A00.get()).markerAnnotate(1072640337, num.intValue(), "fail_reason", str);
        }
        Integer num2 = this.A00;
        if (num2 != null) {
            ((QuickPerformanceLogger) this.A01.A00.get()).markerEnd(1072640337, num2.intValue(), z ? (short) 2 : (short) 3);
            this.A00 = null;
        }
    }

    @Override // p000X.InterfaceC22283Aj3
    public void Bgb(String str, String str2) {
        Integer num = this.A00;
        if (num != null) {
            ((QuickPerformanceLogger) this.A01.A00.get()).markerPoint(1072640337, num.intValue(), str, str2);
        }
    }
}
