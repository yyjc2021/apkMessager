package p000X;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aa3, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21766Aa3 extends C0RQ implements Function1 {
    public static final C21766Aa3 A00 = new C21766Aa3();

    public C21766Aa3() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) obj;
        C24750yX.A0G(sidecarDisplayFeature, 0);
        if (sidecarDisplayFeature.getRect().width() == 0) {
            z = sidecarDisplayFeature.getRect().height() != 0;
        }
        return Boolean.valueOf(z);
    }
}
