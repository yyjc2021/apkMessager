package p000X;

import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes9.dex */
public final class OBD implements Runnable {
    public static final String __redex_internal_original_name = "GooglePlayFbLocationManager$ClientCallback$3";
    public final /* synthetic */ O2E A00;
    public final /* synthetic */ ConnectionResult A01;

    public OBD(O2E o2e, ConnectionResult connectionResult) {
        this.A00 = o2e;
        this.A01 = connectionResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46175Lsk c46175Lsk = this.A00.A00;
        ConnectionResult connectionResult = this.A01;
        synchronized (c46175Lsk) {
            c46175Lsk.A0E("end_reason", "client connection failed");
            c46175Lsk.A0G((short) 3);
            if (c46175Lsk.A06) {
                C46175Lsk.A00(c46175Lsk, false);
                C18960nH.A0O("GooglePlayFbLocationManager", "Client connection failed: %s", connectionResult);
                c46175Lsk.A0D(new MM9(MGF.UNKNOWN_ERROR));
            }
        }
    }
}
