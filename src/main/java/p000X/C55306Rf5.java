package p000X;

import android.util.Log;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rf5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55306Rf5 extends C0RQ implements Function0 {
    public static final C55306Rf5 A00 = new C55306Rf5();

    public C55306Rf5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean zA1X;
        try {
            C1BN.A0A();
            zA1X = C18N.A1X(C1CO.A08(), 2342167257035068878L);
        } catch (Exception e) {
            Log.e("FBWatchTimeTracker", AbstractC10760Rg.A1C("Error checking if watch time tracker reset is enabled: ", e), e);
            zA1X = false;
        }
        return Boolean.valueOf(zA1X);
    }
}
