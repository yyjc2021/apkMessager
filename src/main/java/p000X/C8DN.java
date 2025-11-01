package p000X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.view.Surface;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.8DN */
/* loaded from: classes5.dex */
public final class C8DN {
    public int A01;
    public EGLConfig A02;
    public final int A06;
    public final Object A07;
    public EGLDisplay A04 = EGL14.EGL_NO_DISPLAY;
    public EGLContext A03 = EGL14.EGL_NO_CONTEXT;
    public final Map A08 = new HashMap();
    public int A00 = 0;
    public C8DO A05 = new C8DO(this);

    public C8DN(Object obj, int i) {
        this.A07 = obj;
        this.A06 = i;
    }

    public static EGLConfig A00(EGLDisplay eGLDisplay, int[] iArr, int i) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0) && (eGLConfig = eGLConfigArr[0]) != null) {
            return eGLConfig;
        }
        AbstractC56314S0i.A01("eglChooseConfig");
        throw new GLException(-1, AbstractC10760Rg.A0i("unable to find EGL config with flags = ", ", no GL Errors", i));
    }

    public static EGLConfig A01(C8DN c8dn, int i) {
        char c;
        int i2;
        Map map = c8dn.A08;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            return (EGLConfig) map.get(numValueOf);
        }
        int i3 = (i & 4) != 0 ? 16 : 0;
        int i4 = i & 32;
        int i5 = 8;
        int i6 = 8;
        if (i4 != 0) {
            i5 = 2;
            i6 = 10;
        }
        int[] iArr = {12324, i6, 12323, i6, 12322, i6, 12321, i5, 12325, i3, 12352, 4, 12344, 0, 12344, 0, 12344, 0, 12344, 0, 12344, 0, 12344};
        if ((i & 1) != 0) {
            iArr[20] = 12610;
            iArr[21] = 1;
        }
        if ((i & 64) != 0) {
            iArr[14] = 12339;
            iArr[15] = 1;
        }
        if ((i & 128) != 0) {
            iArr[14] = 12339;
            iArr[15] = 4;
        }
        if (i4 == 0 || (i & 4096) == 0) {
            if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                iArr[12] = 12327;
                c = '\r';
                i2 = -1;
            } else if ((i & 512) != 0) {
                iArr[12] = 12327;
                c = '\r';
                i2 = 12368;
            } else if ((i & 1024) != 0) {
                iArr[12] = 12327;
                c = '\r';
                i2 = 12369;
            } else if ((i & 256) != 0) {
                iArr[12] = 12327;
                iArr[13] = 12344;
            }
            iArr[c] = i2;
        }
        try {
            EGLConfig eGLConfigA00 = A00(c8dn.A04, iArr, i);
            if (i4 != 0 && (i & 4096) != 0) {
                int[] iArr2 = new int[1];
                EGL14.eglGetConfigAttrib(c8dn.A04, eGLConfigA00, 12327, iArr2, 0);
                iArr[12] = 12327;
                iArr[13] = iArr2[0];
                eGLConfigA00 = A00(c8dn.A04, iArr, i);
            }
            map.put(numValueOf, eGLConfigA00);
            return eGLConfigA00;
        } catch (GLException e) {
            throw e;
        }
    }

    public static EGLSurface A02(EGLConfig eGLConfig, Surface surface, C8DN c8dn) {
        int[] iArr = {12344};
        int i = c8dn.A00;
        if ((i & 32) != 0 && (i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && EGL14.eglQueryString(c8dn.A04, 12373) != null && EGL14.eglQueryString(c8dn.A04, 12373).contains("KHR_gl_colorspace") && EGL14.eglQueryString(c8dn.A04, 12373) != null && EGL14.eglQueryString(c8dn.A04, 12373).contains("EXT_gl_colorspace_bt2020")) {
            iArr = new int[]{12445, 13632, 12344};
        }
        if (!surface.isValid()) {
            throw new C55182Rc2(-1, "Surface is invalid while createWindowSurface");
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(c8dn.A04, eGLConfig, surface, iArr, 0);
        AbstractC56314S0i.A01("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new NullPointerException();
    }

    public static C51737Ozf A03(C8DN c8dn) {
        C51737Ozf c51737Ozf = new C51737Ozf(c8dn);
        C8DN c8dn2 = c51737Ozf.A01;
        c51737Ozf.A00 = EGL14.eglCreatePbufferSurface(c8dn2.A04, c8dn2.A02, new int[]{12375, 8, 12374, 8, 12344}, 0);
        AbstractC56314S0i.A01("eglCreatePbufferSurface");
        if (c51737Ozf.A00 != null) {
            return c51737Ozf;
        }
        throw new NullPointerException();
    }

    private void A04() {
        EGLDisplay eGLDisplay = this.A04;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        }
    }

    private void A05() {
        if (this.A04 != EGL14.EGL_NO_DISPLAY) {
            EGLContext eGLContext = this.A03;
            if (eGLContext == EGL14.EGL_NO_CONTEXT || !eGLContext.equals(EGL14.eglGetCurrentContext())) {
                EGL14.eglDestroyContext(this.A04, this.A03);
            } else {
                A04();
                EGL14.eglDestroyContext(this.A04, this.A03);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(this.A04);
            }
        }
        this.A04 = EGL14.EGL_NO_DISPLAY;
        this.A03 = EGL14.EGL_NO_CONTEXT;
        this.A02 = null;
        this.A08.clear();
        this.A00 = 0;
        C8DO c8do = this.A05;
        if (c8do != null) {
            C21056A0i c21056A0i = C21056A0i.A02;
            synchronized (c21056A0i) {
                c21056A0i.A01.remove(c8do);
            }
            C8DO c8do2 = this.A05;
            List list = c8do2.A00;
            list.remove(Integer.valueOf(hashCode()));
            if (list.isEmpty()) {
                c8do2.A01.clear();
            }
            list.isEmpty();
        }
        this.A05 = null;
    }

    private void A06(EGLContext eGLContext, int i) {
        String str;
        this.A00 = i;
        this.A04 = EGL14.eglGetDisplay(0);
        AbstractC56314S0i.A01("eglGetDisplay");
        EGLDisplay eGLDisplay = this.A04;
        if (eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new IllegalStateException();
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplay, iArr, 0, iArr, 1)) {
            AbstractC56314S0i.A01("eglInitialize");
            throw new GLException(-1, "unable to initialize EGL14, no GL Errors");
        }
        EGLConfig eGLConfigA01 = A01(this, i);
        this.A02 = eGLConfigA01;
        int i2 = this.A06;
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.A04, eGLConfigA01, eGLContext, new int[]{12440, i2, 12344}, 0);
        this.A03 = eGLContextEglCreateContext;
        if (i2 == 3 && (eGLContextEglCreateContext == null || eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT || EGL14.eglGetError() != 12288)) {
            this.A03 = EGL14.eglCreateContext(this.A04, this.A02, eGLContext, new int[]{12440, 2, 12344}, 0);
            str = "eglCreateContext Version 2 fallback";
        } else {
            str = String.format(null, "eglCreateContext Version %d", AnonymousClass001.A1Z(i2));
        }
        AbstractC56314S0i.A01(str);
        if (this.A03 == null) {
            throw new NullPointerException();
        }
        C21056A0i c21056A0i = C21056A0i.A02;
        C8DO c8do = this.A05;
        synchronized (c21056A0i) {
            if (c8do != null) {
                c21056A0i.A01.add(c8do);
            }
        }
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.A04, this.A03, 12440, iArr2, 0);
        this.A01 = iArr2[0];
    }

    public static boolean A07(EGLSurface eGLSurface, EGLSurface eGLSurface2, C8DN c8dn) {
        boolean zEquals = c8dn.A03.equals(EGL14.eglGetCurrentContext());
        boolean zEquals2 = c8dn.A04.equals(EGL14.EGL_NO_DISPLAY);
        boolean zEquals3 = eGLSurface.equals(EGL14.eglGetCurrentSurface(12377));
        boolean zEquals4 = eGLSurface2.equals(EGL14.eglGetCurrentSurface(12378));
        if ((!zEquals || !zEquals3 || !zEquals4) && !EGL14.eglMakeCurrent(c8dn.A04, eGLSurface, eGLSurface2, c8dn.A03)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("eglMakeCurrent, contextWasAlreadyCurrent=");
            sbA0k.append(zEquals);
            sbA0k.append(" isDisplayNoDisplay=");
            sbA0k.append(zEquals2);
            sbA0k.append(" drawSurfaceWasAlreadyCurrent=");
            sbA0k.append(zEquals3);
            sbA0k.append(" readSurfaceWasAlreadyCurrent=");
            sbA0k.append(zEquals4);
            AbstractC56314S0i.A01(sbA0k.toString());
            if (!EGL14.eglMakeCurrent(c8dn.A04, eGLSurface, eGLSurface2, c8dn.A03)) {
                StringBuilder sbA0n = AnonymousClass001.A0n("eglMakeCurrent, contextWasAlreadyCurrent=");
                sbA0n.append(zEquals);
                sbA0n.append(" isDisplayNoDisplay=");
                sbA0n.append(zEquals2);
                sbA0n.append(" drawSurfaceWasAlreadyCurrent=");
                sbA0n.append(zEquals3);
                sbA0n.append(" readSurfaceWasAlreadyCurrent=");
                sbA0n.append(zEquals4);
                AbstractC56314S0i.A01(sbA0n.toString());
                return false;
            }
        }
        return true;
    }

    public C193819Cy A08(Surface surface) {
        C193819Cy c193819Cy;
        Object obj = this.A07;
        if (obj == null) {
            C193819Cy c193819Cy2 = new C193819Cy(this);
            C8DN c8dn = c193819Cy2.A01;
            c193819Cy2.A00 = A02(c8dn.A02, surface, c8dn);
            return c193819Cy2;
        }
        synchronized (obj) {
            c193819Cy = new C193819Cy(this);
            C8DN c8dn2 = c193819Cy.A01;
            c193819Cy.A00 = A02(c8dn2.A02, surface, c8dn2);
        }
        return c193819Cy;
    }

    public void A09() {
        Object obj = this.A07;
        if (obj == null) {
            A04();
        } else {
            synchronized (obj) {
                A04();
            }
        }
    }

    public void A0A() {
        Object obj = this.A07;
        if (obj == null) {
            A05();
        } else {
            synchronized (obj) {
                A05();
            }
        }
    }

    public void A0B(EGLContext eGLContext, int i) {
        Object obj = this.A07;
        if (obj == null) {
            A06(eGLContext, i);
        } else {
            synchronized (obj) {
                A06(eGLContext, i);
            }
        }
    }

    public void A0C(C8DN c8dn, int i) {
        this.A05 = c8dn.A05;
        A0B(c8dn.A03, i);
        C8DO c8do = this.A05;
        if (c8do != null) {
            c8do.A00.add(Integer.valueOf(hashCode()));
        } else {
            this.A05 = new C8DO(this);
        }
    }
}
