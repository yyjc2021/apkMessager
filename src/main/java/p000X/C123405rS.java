package p000X;

import android.view.animation.Interpolator;
import java.util.ArrayList;

/* renamed from: X.5rS */
/* loaded from: classes4.dex */
public final class C123405rS extends C79Q {
    public final int A00;
    public final Interpolator A01;
    public final C123395rR A02;

    public C123405rS(Interpolator interpolator, C123395rR c123395rR, int i) {
        this.A00 = i;
        this.A02 = c123395rR;
        this.A01 = interpolator;
    }

    @Override // p000X.AbstractC56261RzD
    public void A0A(ArrayList arrayList) {
        arrayList.add(this.A02);
    }
}
