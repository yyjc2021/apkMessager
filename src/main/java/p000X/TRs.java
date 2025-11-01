package p000X;

import android.app.AlarmManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.internal.gtm.zzcj;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRs {
    public static volatile TRs A0F;
    public final Context A00;
    public final Context A01;
    public final SRI A02;
    public final C58400TDc A03;
    public final U75 A04;
    public final C56683SRm A05;
    public final C56675SRe A06;
    public final C56676SRf A07;
    public final C56679SRi A08;
    public final C57262Sju A09;
    public final C56674SRd A0A;
    public final C56680SRj A0B;
    public final C56681SRk A0C;
    public final C56678SRh A0D;
    public final C56677SRg A0E;

    public TRs(Context context, Context context2) throws XmlPullParserException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, NumberFormatException {
        C1ZW.A03(context, "Application context can't be null");
        C1ZW.A02(context2);
        this.A00 = context;
        this.A01 = context2;
        this.A04 = C59376TnG.A00;
        C57262Sju c57262Sju = new C57262Sju();
        c57262Sju.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c57262Sju;
        C56681SRk c56681SRk = new C56681SRk(this);
        c56681SRk.A0M();
        ((AbstractC56687SRq) c56681SRk).A00 = true;
        this.A0C = c56681SRk;
        A01(c56681SRk);
        String str = T97.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str) + 134);
        sbA0l.append("Google Analytics ");
        sbA0l.append(str);
        TVA.A0F(c56681SRk, AnonymousClass001.A0e(" is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4", sbA0l), 4);
        C56678SRh c56678SRh = new C56678SRh(this);
        c56678SRh.A00 = -1L;
        c56678SRh.A02 = new TL0(c56678SRh, AnonymousClass001.A07(AbstractC58317T9i.A09.A00));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56678SRh.A0M();
        ((AbstractC56687SRq) c56678SRh).A00 = true;
        this.A0D = c56678SRh;
        C56677SRg c56677SRg = new C56677SRg(this);
        c56677SRg.A0M();
        ((AbstractC56687SRq) c56677SRg).A00 = true;
        this.A0E = c56677SRg;
        C56675SRe c56675SRe = new C56675SRe(this);
        C56685SRo c56685SRo = new C56685SRo(this);
        zzcj zzcjVar = new zzcj();
        zzcjVar.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56685SRo.A05 = zzcjVar;
        C56686SRp c56686SRp = new C56686SRp(this);
        U75 u75 = ((TVA) c56686SRp).A00.A04;
        c56686SRp.A01 = new C58422TEq(u75);
        c56686SRp.A02 = new C58422TEq(u75);
        c56686SRp.A00 = new C56348S2d(this.A00, c56686SRp);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56685SRo.A02 = c56686SRp;
        C56684SRn c56684SRn = new C56684SRn(this);
        c56684SRn.A01 = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleAnalytics", str, Build.VERSION.RELEASE, TNw.A01(Locale.getDefault()), Build.MODEL, Build.ID);
        U75 u752 = this.A04;
        c56684SRn.A00 = new C58422TEq(u752);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56685SRo.A06 = c56684SRn;
        C56682SRl c56682SRl = new C56682SRl(this);
        c56682SRl.A03 = new C58422TEq(u752);
        c56682SRl.A00 = new TWY(c56682SRl);
        c56682SRl.A01 = new C56688SRr(this, c56682SRl);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56685SRo.A01 = c56682SRl;
        c56685SRo.A07 = new C58422TEq(((TVA) c56685SRo).A00.A04);
        c56685SRo.A03 = new C56689SRs(this, c56685SRo);
        c56685SRo.A04 = new C56690SRt(this, c56685SRo);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56675SRe.A00 = c56685SRo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C56679SRi c56679SRi = new C56679SRi(this);
        C56683SRm c56683SRm = new C56683SRm(this);
        c56683SRm.A03 = false;
        c56683SRm.A01 = AnonymousClass001.A0S();
        c56683SRm.A00 = new C58422TEq(u752);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C56676SRf c56676SRf = new C56676SRf(this);
        c56676SRf.A00 = new SRV();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C56674SRd c56674SRd = new C56674SRd(this);
        C1ZW.A02(context);
        if (C58400TDc.A06 == null) {
            synchronized (C58400TDc.class) {
                if (C58400TDc.A06 == null) {
                    C58400TDc c58400TDc = new C58400TDc();
                    Context applicationContext = context.getApplicationContext();
                    C1ZW.A02(applicationContext);
                    c58400TDc.A00 = applicationContext;
                    c58400TDc.A02 = new C55243RdF(c58400TDc);
                    c58400TDc.A04 = new CopyOnWriteArrayList();
                    c58400TDc.A01 = new C59375TnF();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C58400TDc.A06 = c58400TDc;
                }
            }
        }
        C58400TDc c58400TDc2 = C58400TDc.A06;
        c58400TDc2.A03 = new C59747Twi(this);
        this.A03 = c58400TDc2;
        SRI sri = new SRI(this);
        sri.A00 = AnonymousClass001.A0x();
        c56679SRi.A0M();
        ((AbstractC56687SRq) c56679SRi).A00 = true;
        this.A08 = c56679SRi;
        c56683SRm.A0M();
        ((AbstractC56687SRq) c56683SRm).A00 = true;
        this.A05 = c56683SRm;
        c56676SRf.A0M();
        ((AbstractC56687SRq) c56676SRf).A00 = true;
        this.A07 = c56676SRf;
        c56674SRd.A0M();
        ((AbstractC56687SRq) c56674SRd).A00 = true;
        this.A0A = c56674SRd;
        C56680SRj c56680SRj = new C56680SRj(this);
        c56680SRj.A00 = (AlarmManager) ((TVA) c56680SRj).A00.A00.getSystemService("alarm");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56680SRj.A0M();
        ((AbstractC56687SRq) c56680SRj).A00 = true;
        this.A0B = c56680SRj;
        c56675SRe.A0M();
        ((AbstractC56687SRq) c56675SRe).A00 = true;
        this.A06 = c56675SRe;
        C56677SRg c56677SRg2 = ((SRW) sri).A01.A0E;
        A01(c56677SRg2);
        c56677SRg2.A0N();
        c56677SRg2.A0N();
        if (c56677SRg2.A04) {
            c56677SRg2.A0N();
            sri.A02 = c56677SRg2.A05;
        }
        c56677SRg2.A0N();
        sri.A01 = true;
        this.A02 = sri;
        C56685SRo c56685SRo2 = c56675SRe.A00;
        c56685SRo2.A0N();
        C1ZW.A09(!c56685SRo2.A08, "Analytics backend already started");
        c56685SRo2.A08 = true;
        TVA.A0A(c56685SRo2).A02.submit(new RunnableC59623TuA(c56685SRo2));
    }

    public static TRs A00(Context context) {
        C1ZW.A02(context);
        if (A0F == null) {
            synchronized (TRs.class) {
                if (A0F == null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C1ZW.A02(context);
                    Context applicationContext = context.getApplicationContext();
                    C1ZW.A03(applicationContext, "Application context can't be null");
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    TRs tRs = new TRs(applicationContext, applicationContext);
                    A0F = tRs;
                    synchronized (SRI.class) {
                        List list = SRI.A03;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            SRI.A03 = null;
                        }
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    Long l = (Long) AbstractC58317T9i.A0A.A00;
                    if (jElapsedRealtime2 > l.longValue()) {
                        C56681SRk c56681SRk = tRs.A0C;
                        A01(c56681SRk);
                        c56681SRk.A0L("Slow initialization (ms)", Long.valueOf(jElapsedRealtime2), l);
                    }
                }
            }
        }
        return A0F;
    }

    public static void A01(AbstractC56687SRq abstractC56687SRq) {
        C1ZW.A03(abstractC56687SRq, "Analytics service not created/initialized");
        C1ZW.A08(AnonymousClass001.A1N(abstractC56687SRq.A00 ? 1 : 0), "Analytics service not initialized");
    }
}
