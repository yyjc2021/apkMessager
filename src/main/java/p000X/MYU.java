package p000X;

import android.content.Context;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public abstract class MYU {
    public final MfaPlatformCredentialManager A00(Context context, NKm nKm, Integer num) {
        C24750yX.A0I(context, num);
        return (MfaPlatformCredentialManager) A01().invoke(context, nKm);
    }

    public abstract Function2 A01();
}
