package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.engine.AREngineController;
import com.facebook.cameracore.mediapipeline.engine.provider.messenger.MessengerPluginConfigProvider;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.hybridlogsink.HybridLogSink;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174938Ep {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AREngineController A04;
    public HybridLogSink A05;
    public C174948Eq A06;
    public C174888Ek A07;
    public final C8EY A08;
    public final Context A09;
    public final AssetManager A0A;
    public final AndroidAsyncExecutorFactory A0B;
    public final AndroidAsyncExecutorFactory A0C;
    public volatile EffectServiceHost A0D;

    public C174938Ep(Context context, C174888Ek c174888Ek, C8EY c8ey, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2) {
        this.A08 = c8ey;
        this.A09 = context;
        this.A0A = context.getResources().getAssets();
        this.A0B = new AndroidAsyncExecutorFactory(scheduledExecutorService);
        this.A0C = new AndroidAsyncExecutorFactory(scheduledExecutorService2);
        this.A07 = c174888Ek;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.8Ep) */
    public static synchronized AREngineController A00(C174938Ep c174938Ep) {
        AREngineController aREngineController;
        synchronized (c174938Ep) {
            aREngineController = c174938Ep.A04;
            if (aREngineController == null) {
                AssetManager assetManager = c174938Ep.A0A;
                AndroidAsyncExecutorFactory androidAsyncExecutorFactory = c174938Ep.A0B;
                AndroidAsyncExecutorFactory androidAsyncExecutorFactory2 = c174938Ep.A0C;
                Context context = c174938Ep.A02().mContext;
                C201909i5 c201909i5 = MessengerPluginConfigProvider.Companion;
                C24750yX.A0G(context, 1);
                MessengerPluginConfigProvider messengerPluginConfigProvider = new MessengerPluginConfigProvider();
                messengerPluginConfigProvider.mHybridData = MessengerPluginConfigProvider.initHybrid(context);
                AbstractC93764aE.A0j(1, assetManager, androidAsyncExecutorFactory, androidAsyncExecutorFactory2);
                aREngineController = new AREngineController();
                synchronized (AREngineController.Companion) {
                    if (!AREngineController.isLibraryLoaded) {
                        AREngineController.isLibraryStartLoading = true;
                        C20050pB.loadLibrary("filters-native-android");
                        AREngineController.isLibraryLoaded = true;
                    }
                }
                aREngineController.mHybridData = AREngineController.initHybrid(assetManager, androidAsyncExecutorFactory, androidAsyncExecutorFactory2, messengerPluginConfigProvider);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c174938Ep.A04 = aREngineController;
            }
        }
        return aREngineController;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.8Ep) */
    public static synchronized void A01(C174938Ep c174938Ep) {
        synchronized (c174938Ep) {
            if (c174938Ep.A0D != null) {
                c174938Ep.A0D.destroy();
                c174938Ep.A0D = null;
            }
        }
    }

    public EffectServiceHost A02() {
        if (this.A0D == null) {
            synchronized (this) {
                if (this.A0D == null) {
                    this.A0D = this.A07.A00(this.A09.getApplicationContext());
                }
            }
        }
        return this.A0D;
    }

    public synchronized boolean A03(C8DS c8ds, Integer num, float[] fArr, float[] fArr2, float[] fArr3, long j, long j2, boolean z) {
        AREngineController aREngineControllerA00;
        int i;
        int i2;
        int i3;
        int i4;
        long j3;
        int i5;
        int i6;
        aREngineControllerA00 = A00(this);
        i = this.A00;
        i2 = this.A02;
        i3 = this.A03;
        i4 = this.A01;
        j3 = j * 1000;
        i5 = c8ds.A00.order;
        switch (c8ds.A01.intValue()) {
            case 1:
                i6 = 0;
                break;
            case 2:
                i6 = 1;
                break;
            case 3:
                i6 = 2;
                break;
            case 4:
                i6 = 3;
                break;
            case 5:
                i6 = 4;
                break;
            default:
                i6 = -1;
                break;
        }
        return aREngineControllerA00.doFrame(i, i2, i3, i4, fArr, fArr2, fArr3, j3, j2, i5, i6, z, num.intValue() != 0 ? 1 : 0);
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1139031947);
        A01(this);
        C0DX.A09(1757090259, iA03);
    }
}
