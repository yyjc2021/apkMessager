package p000X;

import com.google.android.gms.common.ConnectionResult;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79263mI extends Exception {
    public final ConnectionResult zza;

    @NeverInline
    public C79263mI(ConnectionResult connectionResult) {
        C1ZW.A08(connectionResult.A01(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.zza = connectionResult;
    }
}
