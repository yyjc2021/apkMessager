package p000X;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Aa5, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21768Aa5 extends C0RQ implements Function1 {
    public static final C21768Aa5 A00 = new C21768Aa5();

    public C21768Aa5() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) obj;
        C24750yX.A0G(sidecarDisplayFeature, 0);
        if (sidecarDisplayFeature.getRect().left != 0) {
            z = sidecarDisplayFeature.getRect().top == 0;
        }
        return Boolean.valueOf(z);
    }
}
