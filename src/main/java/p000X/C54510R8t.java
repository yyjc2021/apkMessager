package p000X;

import android.graphics.Bitmap;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.spectrum.BitmapTarget;
import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.SpectrumHybrid;
import com.facebook.spectrum.SpectrumResult;
import com.facebook.spectrum.facebook.FacebookSpectrumLogger;
import com.facebook.spectrum.image.ImageFormat;
import com.facebook.spectrum.options.DecodeOptions;
import com.facebook.spectrum.options.EncodeOptions;
import com.facebook.spectrum.options.TranscodeOptions;
import com.facebook.spectrum.plugins.SpectrumPlugin;
import com.facebook.spectrum.plugins.SpectrumPluginJpeg;
import com.facebook.spectrum.plugins.SpectrumPluginPng;
import com.facebook.spectrum.plugins.SpectrumPluginWebp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.R8t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54510R8t implements InterfaceC55940Rsr {
    public C54509R8s A00;
    public final C0M4 A01 = C271818c.A00(16494);

    /* JADX WARN: Finally extract failed */
    private C54509R8s A00() {
        C54509R8s c54509R8s;
        SpectrumPluginWebp spectrumPluginWebp;
        SpectrumPluginPng spectrumPluginPng;
        C54509R8s c54509R8s2 = this.A00;
        if (c54509R8s2 != null) {
            return c54509R8s2;
        }
        synchronized (this) {
            if (this.A00 == null) {
                C0M4 c0m4 = this.A01;
                ((QuickPerformanceLogger) c0m4.get()).markerStart(35192833);
                try {
                    FacebookSpectrumLogger facebookSpectrumLogger = (FacebookSpectrumLogger) C272118f.A01(148485);
                    Configuration configuration = (Configuration) C272118f.A01(148484);
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(35192833, "start_plugins");
                    Set setA0A = AbstractC272018e.A0A(389);
                    ArrayList arrayListA0u = AnonymousClass001.A0u(setA0A.size() + 3);
                    synchronized (SpectrumPluginWebp.class) {
                        try {
                            spectrumPluginWebp = SpectrumPluginWebp.sInstance;
                            if (spectrumPluginWebp == null) {
                                SpectrumPluginWebp spectrumPluginWebp2 = new SpectrumPluginWebp();
                                SpectrumPluginWebp.sInstance = spectrumPluginWebp2;
                                spectrumPluginWebp2.ensureLoadedAndInitialized();
                                spectrumPluginWebp = SpectrumPluginWebp.sInstance;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    arrayListA0u.add(spectrumPluginWebp);
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(35192833, "webp_loaded");
                    arrayListA0u.add(SpectrumPluginJpeg.get());
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(35192833, "jpeg_loaded");
                    synchronized (SpectrumPluginPng.class) {
                        try {
                            spectrumPluginPng = SpectrumPluginPng.sInstance;
                            if (spectrumPluginPng == null) {
                                SpectrumPluginPng spectrumPluginPng2 = new SpectrumPluginPng();
                                SpectrumPluginPng.sInstance = spectrumPluginPng2;
                                spectrumPluginPng2.ensureLoadedAndInitialized();
                                spectrumPluginPng = SpectrumPluginPng.sInstance;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    arrayListA0u.add(spectrumPluginPng);
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(35192833, "png_loaded");
                    Iterator it = setA0A.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("getPlugin");
                    }
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(35192833, "end_plugins");
                    SpectrumPlugin[] spectrumPluginArr = (SpectrumPlugin[]) arrayListA0u.toArray(new SpectrumPlugin[0]);
                    C54509R8s c54509R8s3 = new C54509R8s();
                    SpectrumHybrid spectrumHybrid = new SpectrumHybrid();
                    if (configuration == null) {
                        throw new NullPointerException();
                    }
                    spectrumHybrid.mConfiguration = configuration;
                    if (spectrumPluginArr == null) {
                        throw new NullPointerException();
                    }
                    spectrumHybrid.mPlugins = spectrumPluginArr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c54509R8s3.A00 = spectrumHybrid;
                    if (facebookSpectrumLogger == null) {
                        throw new NullPointerException();
                    }
                    c54509R8s3.A01 = facebookSpectrumLogger;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c54509R8s3;
                    ((QuickPerformanceLogger) c0m4.get()).markerEnd(35192833, this.A00 == null ? (short) 3 : (short) 2);
                } catch (Throwable th3) {
                    ((QuickPerformanceLogger) c0m4.get()).markerEnd(35192833, this.A00 == null ? (short) 3 : (short) 2);
                    throw th3;
                }
            }
            c54509R8s = this.A00;
        }
        return c54509R8s;
    }

    @Override // p000X.InterfaceC55940Rsr
    public SpectrumResult AMe(BitmapTarget bitmapTarget, RJQ rjq, DecodeOptions decodeOptions, Object obj) {
        C1BN.A0B();
        return A00().AMe(bitmapTarget, rjq, decodeOptions, obj);
    }

    @Override // p000X.InterfaceC55940Rsr
    public SpectrumResult AQo(Bitmap bitmap, RJN rjn, EncodeOptions encodeOptions, Object obj) {
        C1BN.A0B();
        return A00().AQo(bitmap, rjn, encodeOptions, obj);
    }

    @Override // p000X.InterfaceC55940Rsr
    public boolean BVY() {
        try {
            return SpectrumPluginJpeg.get() != null;
        } catch (Throwable th) {
            AbstractC19000nL.A04("FacebookSpectrum", "Failed to verify Spectrum plugin availability", th);
            return false;
        }
    }

    @Override // p000X.InterfaceC55940Rsr
    public boolean BYE(ImageFormat imageFormat) {
        C1BN.A0B();
        return A00().BYE(imageFormat);
    }

    @Override // p000X.InterfaceC55940Rsr
    public SpectrumResult DFU(RJN rjn, RJQ rjq, TranscodeOptions transcodeOptions, Object obj) {
        C1BN.A0B();
        return A00().DFU(rjn, rjq, transcodeOptions, obj);
    }
}
