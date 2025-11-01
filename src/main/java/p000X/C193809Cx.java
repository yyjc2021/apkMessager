package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.9Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193809Cx extends AbstractC36459HTy {

    /* renamed from: $t */
    public final int f667$t;

    public C193809Cx(int i) {
        this.f667$t = i;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        if (this.f667$t == 0) {
            C209559xq c209559xq = (C209559xq) AbstractC272018e.A05(69109);
            C0M4 c0m4 = c209559xq.A01.A00;
            if (C18N.A0W(c0m4).isMarkerOn(610211794)) {
                C18N.A0W(c0m4).markerPoint(610211794, c209559xq.A00, "memory viewer launch with image loaded end");
                C18N.A0W(c0m4).markerEnd(610211794, (short) 2);
            }
        }
    }
}
