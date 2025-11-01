package p000X;

import android.util.Log;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rf4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55305Rf4 extends C0RQ implements Function0 {
    public static final C55305Rf4 A00 = new C55305Rf4();

    public C55305Rf4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean zA1X;
        try {
            C1BN.A0A();
            zA1X = C18N.A1X(C1CO.A08(), 36324247821309389L);
        } catch (Exception e) {
            Log.e("FBWatchTimeTracker", AbstractC10760Rg.A1C("Error checking if watch time tracking is enabled: ", e), e);
            zA1X = false;
        }
        return Boolean.valueOf(zA1X);
    }
}
