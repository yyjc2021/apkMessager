package p000X;

import android.location.LocationListener;
import android.location.LocationManager;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes9.dex */
public final class MYM {
    public long A00;
    public long A01;
    public LocationListener A02;
    public LocationManager A03;
    public C0Js A04;
    public C99214kJ A05;
    public NRL A06;
    public MYM A07;
    public C59522mu A08;
    public C42B A09;
    public NNS A0A;
    public List A0B;
    public CopyOnWriteArrayList A0C;
    public ScheduledExecutorService A0D;
    public ScheduledFuture A0E;
    public ScheduledFuture A0F;
    public boolean A0G;

    public synchronized void A00() {
        if (this.A0G) {
            long jNow = this.A04.now() - this.A00;
            LocationManager locationManager = this.A03;
            locationManager.removeNmeaListener(this.A06);
            AbstractC12440a2.A01(this.A02, locationManager);
            this.A02 = null;
            this.A06 = null;
            this.A0G = false;
            ScheduledFuture scheduledFuture = this.A0E;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.A0E.cancel(true);
            }
            this.A09.A00("FbNmeaCollector", jNow);
            this.A0E = null;
            this.A0F = null;
        }
    }
}
