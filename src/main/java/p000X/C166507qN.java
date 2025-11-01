package p000X;

import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7qN */
/* loaded from: classes5.dex */
public final class C166507qN {
    public final C18U A00 = FbInjector.A00;

    public static final boolean A00() {
        ContentResolver contentResolver = FbInjector.A02.getContentResolver();
        C24750yX.A0C(contentResolver);
        return !ValueAnimator.areAnimatorsEnabled() || Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) == 0.0f;
    }

    @NeverInline
    public final boolean A01() {
        C1BN.A0A();
        return !A00() && C18N.A1X(C1CO.A03(), 72341186433653362L);
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return !A00() && C18N.A1X(C1CO.A03(), 72341186433522288L);
    }
}
