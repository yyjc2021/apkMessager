package p000X;

import android.transition.AutoTransition;
import android.transition.Transition;

/* renamed from: X.NDb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48627NDb {
    public static final Transition A05;
    public final Transition A00;
    public final Transition A01;
    public final Transition A02;
    public final Transition A03;
    public final C82663sU[] A04 = (C82663sU[]) AnonymousClass001.A0u(0).toArray(new C82663sU[0]);

    static {
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setDuration(500L);
        A05 = autoTransition;
    }

    public C48627NDb(Transition transition, Transition transition2, Transition transition3, Transition transition4) {
        this.A00 = transition;
        this.A01 = transition2;
        this.A02 = transition3;
        this.A03 = transition4;
    }
}
