package p000X;

import android.app.PendingIntent;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes9.dex */
public final class MCX extends M8L {
    public final /* synthetic */ PendingIntent A00;
    public final /* synthetic */ LocationRequest A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MCX(PendingIntent pendingIntent, L7H l7h, LocationRequest locationRequest) {
        super(M86.A01, l7h);
        this.A00 = pendingIntent;
        this.A01 = locationRequest;
    }
}
