package p000X;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aa2, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21765Aa2 extends C0RQ implements Function1 {
    public static final C21765Aa2 A00 = new C21765Aa2();

    public C21765Aa2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) obj;
        C24750yX.A0G(sidecarDisplayFeature, 0);
        boolean z = true;
        if (sidecarDisplayFeature.getType() != 1 && sidecarDisplayFeature.getType() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
