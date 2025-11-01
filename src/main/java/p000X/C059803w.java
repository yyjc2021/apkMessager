package p000X;

import android.app.Application;
import android.os.Handler;
import com.facebook.acra.anr.ANRReportProvider;
import com.facebook.acra.anr.multisignal.MultiSignalANRDetector;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.03w */
/* loaded from: classes.dex */
public final class C059803w {
    public static final Object A0B = new Object();
    public int A00;
    public int A01;
    public Application A02;
    public InterfaceC19420o2 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public MultiSignalANRDetector A00(AbstractC09290Jw abstractC09290Jw, C060003y c060003y, String str) {
        Application application = this.A02;
        String path = application.getDir("traces", 0).getPath();
        Handler handlerA09 = AnonymousClass001.A09();
        boolean z = this.A07;
        boolean z2 = this.A05;
        boolean z3 = this.A04;
        int i = this.A01;
        boolean z4 = this.A06;
        boolean z5 = this.A08;
        int i2 = this.A00;
        AnonymousClass041 anonymousClass041 = new AnonymousClass041();
        anonymousClass041.A04 = application;
        anonymousClass041.A0A = str;
        anonymousClass041.A07 = c060003y;
        anonymousClass041.A06 = abstractC09290Jw;
        anonymousClass041.A05 = handlerA09;
        anonymousClass041.A00 = 6;
        anonymousClass041.A0J = z;
        anonymousClass041.A0H = z2;
        anonymousClass041.A0G = z3;
        anonymousClass041.A03 = i;
        anonymousClass041.A0I = z4;
        anonymousClass041.A0D = true;
        anonymousClass041.A08 = "";
        anonymousClass041.A09 = "";
        anonymousClass041.A0C = path;
        anonymousClass041.A0B = ".stacktrace";
        anonymousClass041.A01 = 5;
        anonymousClass041.A0E = true;
        anonymousClass041.A0F = z5;
        anonymousClass041.A02 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        final MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.getInstance(anonymousClass041, this.A03);
        multiSignalANRDetector.setANRReportProvider(new ANRReportProvider() { // from class: X.04B
            public C04B() {
            }

            @Override // com.facebook.acra.anr.ANRReportProvider
            public boolean shouldCollectAndUploadANRReports() {
                return this.A00.A09;
            }

            @Override // com.facebook.acra.anr.ANRReportProvider
            public void reportSoftError(String str2, Throwable th) {
                HashMap mapA0w = AnonymousClass001.A0w();
                AbstractC23000uN.A01("anr_error_msg", str2, mapA0w).C3q("ANRReportProvider", th, mapA0w);
            }
        });
        Runnable runnable = new Runnable() { // from class: X.0tM
            public static final String __redex_internal_original_name = "MultiSignalAnrFactory$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                MultiSignalANRDetector multiSignalANRDetector2 = multiSignalANRDetector;
                try {
                    synchronized (C059803w.A0B) {
                        C20050pB.loadLibrary("sigquit");
                    }
                    multiSignalANRDetector2.nativeLibraryLoaded(true);
                } catch (UnsatisfiedLinkError e) {
                    C18960nH.A0R("lacrima", e, "Failed to load sigquit");
                    AbstractC23000uN.A00().C3q("LoadSigQuit", e, null);
                }
            }
        };
        if (this.A0A) {
            runnable.run();
            return multiSignalANRDetector;
        }
        new Thread(runnable).start();
        return multiSignalANRDetector;
    }
}
