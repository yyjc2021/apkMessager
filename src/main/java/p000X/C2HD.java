package p000X;

import com.facebook.yoga.YogaNodeJNIBase;

/* renamed from: X.2HD */
/* loaded from: classes2.dex */
public final class C2HD extends C2H3 {
    @Override // p000X.C2H3
    public /* bridge */ /* synthetic */ C29G A03() {
        C29G c29g = this.A01;
        C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
        return c29g;
    }

    @Override // p000X.C2H3
    public void A04() {
        super.A04();
        C2H3 c2h3 = this.A02.A05;
        if (c2h3 != null) {
            c2h3.A04();
        }
    }

    @Override // p000X.C2H3, p000X.InterfaceC44614KzY
    public int BPA(int i) {
        if (i > 0) {
            throw AnonymousClass001.A0L("Deferred Node Result has only one child");
        }
        C2H3 c2h3 = this.A02.A05;
        if (c2h3 == null) {
            return 0;
        }
        float[] fArr = ((YogaNodeJNIBase) c2h3.A02.A0M).arr;
        return (int) (fArr != null ? fArr[3] : 0.0f);
    }

    @Override // p000X.C2H3, p000X.InterfaceC44614KzY
    public int BPY(int i) {
        if (i > 0) {
            throw AnonymousClass001.A0L("Deferred Node Result has only one child");
        }
        C2H3 c2h3 = this.A02.A05;
        if (c2h3 == null) {
            return 0;
        }
        float[] fArr = ((YogaNodeJNIBase) c2h3.A02.A0M).arr;
        return (int) (fArr != null ? fArr[4] : 0.0f);
    }
}
