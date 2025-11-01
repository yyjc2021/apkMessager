package p000X;

import android.animation.Animator;
import android.content.Context;
import android.net.Uri;

/* renamed from: X.5LK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5LK extends C4DG {
    public final float A00;
    public final int A01;
    public final Animator.AnimatorListener A02;
    public final Uri A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final C29X A09;

    public C5LK(Animator.AnimatorListener animatorListener, Uri uri, C29X c29x, Integer num, Integer num2, String str, String str2, float f, int i, boolean z) {
        this.A05 = num;
        this.A03 = uri;
        this.A01 = i;
        this.A00 = f;
        this.A08 = z;
        this.A02 = animatorListener;
        this.A04 = num2;
        this.A09 = c29x;
        this.A07 = str;
        this.A06 = str2;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        if (this.A05 == null && this.A03 == null) {
            throw AnonymousClass001.A0T("Either rawRes or uri must be provided to LottieComponent");
        }
        return new C2G1(this.A09, C5LO.A00, new C49402Fq(new C2TK(C49382Fo.A00, new InterfaceC90334Jk() { // from class: X.5LP
            @Override // p000X.InterfaceC90334Jk
            public /* bridge */ /* synthetic */ Object A8C(Context context) {
                C24750yX.A0G(context, 0);
                return new C5M7(context);
            }
        }, 3, true), new C186608qJ(this, 5), c49352Fl.A02()));
    }

    public C5LK() {
        this(null, null, null, null, null, null, null, 1.0f, -1, true);
    }
}
