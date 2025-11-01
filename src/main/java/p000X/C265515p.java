package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.15p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C265515p implements InterfaceC09660Lx, InterfaceC264315c {
    public int A00;
    public Context A01;
    public C11T A02;
    public C0FG A03;
    public SimpleDateFormat A04;
    public ArrayList A05;
    public CountDownLatch A06;
    public ScheduledExecutorService A07;
    public ScheduledFuture A08;

    public static void A00(C265515p c265515p, boolean z) throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList;
        ScheduledFuture scheduledFuture;
        synchronized (c265515p) {
            arrayList = c265515p.A05;
            c265515p.A05 = AnonymousClass001.A0t();
            if (z && (scheduledFuture = c265515p.A08) != null) {
                scheduledFuture.cancel(false);
            }
            c265515p.A08 = null;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            c265515p.A06.await();
        } catch (InterruptedException e) {
            C18960nH.A0H("FbnsLiteFlytrapLogger", "Waiting for current file index fetch in getFlytrapFiles was interrupted", e);
        }
        Context context = c265515p.A01;
        File fileA0F = AnonymousClass001.A0F(context.getCacheDir(), AbstractC10760Rg.A0V("fbnslite_log", c265515p.A00));
        try {
            FileWriter fileWriter = new FileWriter(fileA0F, true);
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fileWriter.write(AbstractC10760Rg.A0M(AnonymousClass001.A0h(it), '\n'));
                }
                fileWriter.close();
            } finally {
            }
        } catch (IOException unused) {
        }
        if (fileA0F.length() >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
            c265515p.A00 = c265515p.A00 != 0 ? 0 : 1;
            AnonymousClass001.A0F(context.getCacheDir(), AbstractC10760Rg.A0V("fbnslite_log", c265515p.A00)).delete();
            C11S c11sAQE = c265515p.A02.AQE();
            c11sAQE.Ck9("CurrentFile", c265515p.A00);
            c11sAQE.AGz();
        }
    }

    @Override // p000X.InterfaceC264315c
    public void APD(Context context, Bundle bundle) {
        throw AnonymousClass001.A0L("not implemented for FbnsLiteFlytrapLogger");
    }

    @Override // p000X.InterfaceC09660Lx
    public void Bet(String str, String str2) {
        Bes(AbstractC10760Rg.A0x("[", str, "] ", str2));
    }

    @Override // p000X.InterfaceC09660Lx
    public void Beu(String str, Map map) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            sbA0k.append(AnonymousClass001.A0j(entryA13));
            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sbA0k.append(AnonymousClass001.A0i(entryA13));
            sbA0k.append("; ");
        }
        Bes(AbstractC10760Rg.A0L(sbA0k, "[", str, "] "));
    }

    @Override // p000X.InterfaceC264315c
    public Bundle AP9(Context context, Bundle bundle) throws ExecutionException, IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
        try {
            this.A06.await();
        } catch (InterruptedException e) {
            C18960nH.A0H("FbnsLiteFlytrapLogger", "Waiting for current file index fetch in getFlytrapFiles was interrupted", e);
        }
        C0FG c0fg = this.A03;
        if (c0fg != null) {
            Beu("DumpSys", c0fg.A00());
        } else {
            Bes("SystemDumper not connected");
        }
        try {
            this.A07.submit(new Runnable() { // from class: X.15n
                public static final String __redex_internal_original_name = "FbnsLiteFlytrapLogger$1";

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
                    C265515p.A00(this.A00, true);
                }
            }).get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        boolean zA1O = AnonymousClass001.A1O(this.A00);
        Context context2 = this.A01;
        File fileA0F = AnonymousClass001.A0F(context2.getCacheDir(), AbstractC10760Rg.A0V("fbnslite_log", zA1O ? 1 : 0));
        if (fileA0F.exists()) {
            arrayListA0t2.add(fileA0F);
        }
        File fileA0F2 = AnonymousClass001.A0F(context2.getCacheDir(), AbstractC10760Rg.A0V("fbnslite_log", this.A00));
        if (fileA0F2.exists()) {
            arrayListA0t2.add(fileA0F2);
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(file);
                while (true) {
                    try {
                        String line = bufferedReaderA0E.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayListA0t.add(line);
                    } catch (Throwable th) {
                        try {
                            bufferedReaderA0E.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                }
                bufferedReaderA0E.close();
            } catch (IOException e2) {
                arrayListA0t.add(AbstractC10760Rg.A0L(e2, "Error reading file ", file.getName(), " - "));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("flytrap", arrayListA0t);
        return bundle2;
    }

    @Override // p000X.InterfaceC09660Lx
    public void Bes(String str) {
        String strA0k = AbstractC10760Rg.A0k(this.A04.format(new Date(System.currentTimeMillis())), " ", str);
        synchronized (this) {
            if (strA0k.length() > 500) {
                strA0k = AnonymousClass001.A0d(strA0k, 500);
            }
            this.A05.add(strA0k);
            if (this.A08 == null) {
                this.A08 = this.A07.schedule(new Runnable() { // from class: X.15o
                    public static final String __redex_internal_original_name = "FbnsLiteFlytrapLogger$2";

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
                        C265515p.A00(this.A00, false);
                    }
                }, 60000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // p000X.InterfaceC09660Lx
    public void D58(C0FG c0fg) {
        this.A03 = c0fg;
    }
}
