package com.mapbox.mapboxsdk.maps.renderer.egl;

import android.opengl.GLSurfaceView;
import android.os.Build;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.utils.Compare;
import java.util.ArrayList;
import java.util.Collections;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class EGLConfigChooser implements GLSurfaceView.EGLConfigChooser {
    public static final int EGL_CONFORMANT = 12354;
    public static final int EGL_OPENGL_ES2_BIT = 4;
    public static final String TAG = "Mbgl-EGLConfigChooser";
    public boolean translucentSurface;

    /* renamed from: com.mapbox.mapboxsdk.maps.renderer.egl.EGLConfigChooser$1Config */
    public class C1Config implements Comparable {
        public final BufferFormat bufferFormat;
        public final EGLConfig config;
        public final DepthStencilFormat depthStencilFormat;
        public final int index;
        public final boolean isCaveat;
        public final boolean isNotConformant;

        public C1Config(BufferFormat bufferFormat, DepthStencilFormat depthStencilFormat, boolean z, boolean z2, int i, EGLConfig eGLConfig) {
            this.bufferFormat = bufferFormat;
            this.depthStencilFormat = depthStencilFormat;
            this.isNotConformant = z;
            this.isCaveat = z2;
            this.index = i;
            this.config = eGLConfig;
        }

        @Override // java.lang.Comparable
        public int compareTo(C1Config c1Config) {
            int iCompare = Compare.compare(this.bufferFormat.value, c1Config.bufferFormat.value);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Compare.compare(this.depthStencilFormat.value, c1Config.depthStencilFormat.value);
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Compare.compare(this.isNotConformant, c1Config.isNotConformant);
            if (iCompare3 != 0) {
                return iCompare3;
            }
            int iCompare4 = Compare.compare(this.isCaveat, c1Config.isCaveat);
            if (iCompare4 != 0) {
                return iCompare4;
            }
            int iCompare5 = Compare.compare(this.index, c1Config.index);
            if (iCompare5 == 0) {
                return 0;
            }
            return iCompare5;
        }
    }

    public enum BufferFormat {
        Format16Bit(3),
        Format32BitNoAlpha(1),
        Format32BitAlpha(2),
        Format24Bit(0),
        Unknown(4);

        public int value;

        BufferFormat(int i) {
            this.value = i;
        }
    }

    public enum DepthStencilFormat {
        Format16Depth8Stencil(1),
        Format24Depth8Stencil(0);

        public int value;

        DepthStencilFormat(int i) {
            this.value = i;
        }
    }

    public EGLConfigChooser(boolean z) {
        this.translucentSurface = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0093 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EGLConfig chooseBestMatchConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        boolean z;
        BufferFormat bufferFormat;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        for (EGLConfig eGLConfig : eGLConfigArr) {
            i++;
            int configAttr = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12327);
            int configAttr2 = getConfigAttr(egl10, eGLDisplay, eGLConfig, EGL_CONFORMANT);
            int configAttr3 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12320);
            int configAttr4 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12324);
            int configAttr5 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12323);
            int configAttr6 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12322);
            int configAttr7 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12321);
            getConfigAttr(egl10, eGLDisplay, eGLConfig, 12350);
            int configAttr8 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12325);
            int configAttr9 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12326);
            int configAttr10 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12338);
            int configAttr11 = getConfigAttr(egl10, eGLDisplay, eGLConfig, 12337);
            if (configAttr8 != 24) {
                z = configAttr8 == 16;
            }
            boolean zA1P = z & AnonymousClass001.A1P(configAttr9, 8) & AnonymousClass001.A1O(configAttr10);
            if (configAttr11 == 0 && (zA1P & true)) {
                if (configAttr3 == 16) {
                    bufferFormat = (configAttr4 == 5 && configAttr5 == 6 && configAttr6 == 5 && configAttr7 == 0) ? BufferFormat.Format16Bit : BufferFormat.Unknown;
                    DepthStencilFormat depthStencilFormat = (configAttr8 == 16 && configAttr9 == 8) ? DepthStencilFormat.Format16Depth8Stencil : DepthStencilFormat.Format24Depth8Stencil;
                    boolean zA1U = AbstractC93754aD.A1U(configAttr2 & 4, 4);
                    boolean zA1U2 = AbstractC93754aD.A1U(configAttr, 12344);
                    if (bufferFormat == BufferFormat.Unknown) {
                        arrayListA0t.add(new C1Config(bufferFormat, depthStencilFormat, zA1U, zA1U2, i, eGLConfig));
                    }
                } else if (configAttr3 != 32) {
                    if (configAttr3 == 24 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 8 && configAttr7 == 0) {
                        bufferFormat = BufferFormat.Format24Bit;
                    }
                    if (configAttr8 == 16) {
                    }
                } else if (configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 8) {
                    if (configAttr7 == 0) {
                        bufferFormat = BufferFormat.Format32BitNoAlpha;
                    } else if (configAttr7 == 8) {
                        bufferFormat = BufferFormat.Format32BitAlpha;
                    }
                    if (configAttr8 == 16) {
                        boolean zA1U3 = AbstractC93754aD.A1U(configAttr2 & 4, 4);
                        boolean zA1U22 = AbstractC93754aD.A1U(configAttr, 12344);
                        if (bufferFormat == BufferFormat.Unknown) {
                        }
                    }
                }
            }
        }
        Collections.sort(arrayListA0t);
        if (arrayListA0t.size() == 0) {
            throw new EGLConfigException("No matching configurations after filtering");
        }
        C1Config c1Config = (C1Config) arrayListA0t.get(0);
        if (c1Config.isCaveat) {
            Logger.m437w(TAG, "Chosen config has a caveat.");
        }
        if (c1Config.isNotConformant) {
            Logger.m437w(TAG, "Chosen config is not conformant.");
        }
        return c1Config.config;
    }

    private int getConfigAttr(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr = new int[1];
        if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, iArr)) {
            return iArr[0];
        }
        Logger.m431e(TAG, String.format(MapboxConstants.MAPBOX_LOCALE, "eglGetConfigAttrib(%d) returned error %d", AnonymousClass001.A1a(Integer.valueOf(i), egl10.eglGetError())));
        throw new EGLConfigException("eglGetConfigAttrib() failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] getConfigAttributes() {
        boolean z;
        if (!inEmulator()) {
            z = Build.MANUFACTURER.contains("Genymotion");
        }
        Logger.m433i(TAG, String.format("In emulator: %s", Boolean.valueOf(z)));
        int i = this.translucentSurface ? 8 : 0;
        int i2 = EGL_CONFORMANT;
        if (z) {
            i2 = 12344;
        }
        return new int[]{12327, 12344, 12339, 4, 12320, 16, 12324, 5, 12323, 6, 12322, 5, 12321, i, 12325, 16, 12326, 8, i2, 4, z ? 12344 : 12351, 12430, 12352, 4, 12344};
    }

    private int[] getNumberOfConfigurations(EGL10 egl10, EGLDisplay eGLDisplay, int[] iArr) {
        int[] iArr2 = new int[1];
        if (egl10.eglChooseConfig(eGLDisplay, iArr, null, 0, iArr2)) {
            return iArr2;
        }
        Logger.m431e(TAG, String.format(MapboxConstants.MAPBOX_LOCALE, "eglChooseConfig(NULL) returned error %d", AnonymousClass001.A1Z(egl10.eglGetError())));
        throw new EGLConfigException("eglChooseConfig() failed");
    }

    private EGLConfig[] getPossibleConfigurations(EGL10 egl10, EGLDisplay eGLDisplay, int[] iArr, int[] iArr2) {
        int iA0G = AbstractC50863Ofy.A0G(iArr2);
        EGLConfig[] eGLConfigArr = new EGLConfig[iA0G];
        if (egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, iA0G, iArr2)) {
            return eGLConfigArr;
        }
        Logger.m431e(TAG, String.format(MapboxConstants.MAPBOX_LOCALE, "eglChooseConfig() returned error %d", AnonymousClass001.A1Z(egl10.eglGetError())));
        throw new EGLConfigException("eglChooseConfig() failed");
    }

    private boolean inEmulator() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith(XplatRemoteAsset.UNKNOWN) || Build.MODEL.contains("google_sdk")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("Emulator") || str2.contains(AnonymousClass000.A00(93))) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT) || System.getProperty("ro.kernel.qemu") != null;
    }

    private boolean inGenymotion() {
        return Build.MANUFACTURER.contains("Genymotion");
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] configAttributes = getConfigAttributes();
        int[] numberOfConfigurations = getNumberOfConfigurations(egl10, eGLDisplay, configAttributes);
        if (AbstractC50863Ofy.A0G(numberOfConfigurations) < 1) {
            Logger.m431e(TAG, "eglChooseConfig() returned no configs.");
            throw new EGLConfigException("eglChooseConfig() failed");
        }
        EGLConfig eGLConfigChooseBestMatchConfig = chooseBestMatchConfig(egl10, eGLDisplay, getPossibleConfigurations(egl10, eGLDisplay, configAttributes, numberOfConfigurations));
        if (eGLConfigChooseBestMatchConfig != null) {
            return eGLConfigChooseBestMatchConfig;
        }
        Logger.m431e(TAG, "No config chosen");
        throw new EGLConfigException("No config chosen");
    }

    public EGLConfigChooser() {
        this(false);
    }
}
