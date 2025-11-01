package p000X;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aa4, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21767Aa4 extends C0RQ implements Function1 {
    public static final C21767Aa4 A00 = new C21767Aa4();

    public C21767Aa4() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) obj;
        C24750yX.A0G(sidecarDisplayFeature, 0);
        boolean z = true;
        if (sidecarDisplayFeature.getType() == 1 && sidecarDisplayFeature.getRect().width() != 0 && sidecarDisplayFeature.getRect().height() != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
