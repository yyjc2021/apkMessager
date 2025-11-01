package p000X;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.076, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass076 {
    public final SavedStateRegistry A00;
    public final C32231Yq A01;

    public final void A00() {
        this.A01.A02();
    }

    public final void A01(Bundle bundle) {
        this.A01.A03(bundle);
    }

    public final void A02(Bundle bundle) {
        this.A01.A04(bundle);
    }

    public /* synthetic */ AnonymousClass076(C32231Yq c32231Yq, DefaultConstructorMarker defaultConstructorMarker) {
        this(c32231Yq);
    }

    public AnonymousClass076(C32231Yq c32231Yq) {
        this.A01 = c32231Yq;
        this.A00 = new SavedStateRegistry(c32231Yq);
    }
}
