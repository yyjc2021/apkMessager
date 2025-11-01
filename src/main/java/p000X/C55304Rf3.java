package p000X;

import android.util.Log;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rf3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55304Rf3 extends C0RQ implements Function0 {
    public static final C55304Rf3 A00 = new C55304Rf3();

    public C55304Rf3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean zA1X;
        try {
            C1BN.A0A();
            zA1X = C18N.A1X(C1CO.A08(), 36324247821112779L);
        } catch (Exception e) {
            Log.e("FBAdsWatchTimeTracker", AbstractC10760Rg.A1C("Error checking if full screen duration tracking is enabled: ", e), e);
            zA1X = false;
        }
        return Boolean.valueOf(zA1X);
    }
}
