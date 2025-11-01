package p000X;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5gi */
/* loaded from: classes4.dex */
public final class C117965gi {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Context A03;
    public final C117955gh A04;
    public final C80403oH A05;
    public final C80403oH A06;
    public final C80413oI A07;
    public final C117945gg A08;
    public final Executor A09;
    public final AtomicBoolean A0A = new AtomicBoolean(false);
    public final boolean A0B;

    public C117965gi(Application application, C117955gh c117955gh, C117945gg c117945gg, Executor executor, int i, int i2, int i3, boolean z) {
        C80403oH c80403oH;
        C80413oI c80413oI;
        this.A08 = c117945gg;
        this.A09 = executor;
        this.A04 = c117955gh;
        this.A03 = application.getApplicationContext();
        C80473oP c80473oPA00 = C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00();
        synchronized (c80473oPA00) {
            c80403oH = c80473oPA00.A0E;
        }
        this.A06 = c80403oH;
        C80473oP c80473oPA002 = C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00();
        synchronized (c80473oPA002) {
            c80413oI = c80473oPA002.A0F;
        }
        this.A07 = c80413oI;
        this.A05 = (C80473oP.A0a != null ? C80473oP.A0a : C80473oP.A00()).A0D;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A0B = z;
    }
}
