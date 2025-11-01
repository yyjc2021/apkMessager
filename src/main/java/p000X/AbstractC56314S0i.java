package p000X;

import android.opengl.EGL14;
import android.opengl.GLES20;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.S0i */
/* loaded from: classes11.dex */
public abstract class AbstractC56314S0i {
    public static String A00(String str, String str2, int i) {
        return String.format(null, "%s: GL error 0x%04x %s occurred, see logcat output", str, Integer.valueOf(i), str2);
    }

    public static void A01(String str) {
        boolean z = false;
        int i = 12288;
        while (true) {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                break;
            }
            z = true;
            i = iEglGetError;
        }
        if (z) {
            switch (i) {
                case 12289:
                    throw new SBG(12289, A00(str, "EGL_NOT_INITIALIZED", i));
                case 12290:
                    throw new SB3(12290, A00(str, "EGL_BAD_ACCESS", i));
                case 12291:
                    throw new SB4(12291, A00(str, "EGL_BAD_ALLOC", i));
                case 12292:
                    throw new SB5(12292, A00(str, "EGL_BAD_ATTRIBUTE", i));
                case 12293:
                    throw new SB6(12293, A00(str, "EGL_BAD_CONFIG", i));
                case 12294:
                    throw new SB7(12294, A00(str, "EGL_BAD_CONTEXT", i));
                case 12295:
                    throw new SB8(12295, A00(str, "EGL_BAD_CURRENT_SURFACE", i));
                case 12296:
                    throw new SB9(12296, A00(str, "EGL_BAD_DISPLAY", i));
                case 12297:
                    throw new SBA(12297, A00(str, "EGL_BAD_MATCH", i));
                case 12298:
                    throw new SBB(12298, A00(str, "EGL_BAD_NATIVE_PIXMAP", i));
                case 12299:
                    throw new SBC(12299, A00(str, "EGL_BAD_NATIVE_WINDOW", i));
                case 12300:
                    throw new SBD(12300, A00(str, "EGL_BAD_PARAMETER", i));
                case 12301:
                    throw new SBE(12301, A00(str, "EGL_BAD_SURFACE", i));
                case 12302:
                    throw new SBF(12302, A00(str, "EGL_CONTEXT_LOST", i));
                default:
                    throw new C55182Rc2(i, A00(str, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, i));
            }
        }
    }

    public static void A02(String str, Object... objArr) {
        boolean z = false;
        int i = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            z = true;
            i = iGlGetError;
        }
        if (z) {
            String str2 = String.format(str, objArr);
            switch (i) {
                case 1280:
                    throw new SBH(1280, A00(str2, "GL_INVALID_ENUM", i));
                case 1281:
                    throw new SBK(1281, A00(str2, "GL_INVALID_VALUE", i));
                case 1282:
                    throw new SBJ(1282, A00(str2, "GL_INVALID_OPERATION", i));
                case 1283:
                case 1284:
                default:
                    throw new C55182Rc2(i, A00(str2, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, i));
                case 1285:
                    throw new SBL(1285, A00(str2, "GL_OUT_OF_MEMORY", i));
                case 1286:
                    throw new SBI(1286, A00(str2, "GL_INVALID_FRAMEBUFFER_OPERATION", i));
            }
        }
    }
}
