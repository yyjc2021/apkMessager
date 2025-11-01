package p000X;

import android.content.res.Resources;
import android.opengl.GLES20;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.orca.R;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.CharBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.8D5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8D5 implements InterfaceC55907Rs9 {
    public final Resources A00;

    public C8D5(Resources resources) {
        this.A00 = resources;
    }

    private String A00(int i) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(this.A00.openRawResource(i));
        try {
            try {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                CharBuffer charBufferAllocate = CharBuffer.allocate(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                while (inputStreamReader.read(charBufferAllocate) != -1) {
                    charBufferAllocate.flip();
                    sbA0k.append((CharSequence) charBufferAllocate);
                    charBufferAllocate.clear();
                }
                return sbA0k.toString();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } finally {
            try {
                inputStreamReader.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC55907Rs9
    public C51047Oj9 AIw(int i, int i2) {
        return AIy(A00(i), A00(i2), true);
    }

    @Override // p000X.InterfaceC55907Rs9
    public C51047Oj9 AIx(int i, int i2, boolean z) throws IOException {
        return AIy(A00(i), A00(i2), z);
    }

    @Override // p000X.InterfaceC55907Rs9
    public C51047Oj9 AIy(String str, String str2, boolean z) {
        String string;
        if (!z) {
            String[] strArrSplit = str2.split("\n");
            String str3 = strArrSplit[0];
            if (str3.equals("#extension GL_OES_EGL_image_external : require")) {
                string = str2.substring(str3.length() + 1);
            } else {
                if (!str3.equals("#version 300 es")) {
                    throw AnonymousClass001.A0P("Fragment shader's first line must be:\n#extension GL_OES_EGL_image_external : require");
                }
                if (!strArrSplit[2].equals("#extension GL_OES_EGL_image_external : require")) {
                    throw AnonymousClass001.A0P("Fragment shader's fourth line must be:\n#extension GL_OES_EGL_image_external : require");
                }
                StringBuilder sb = new StringBuilder("");
                for (int i = 0; i < strArrSplit.length; i++) {
                    if (i != 2) {
                        sb.append(strArrSplit[i]);
                        sb.append('\n');
                    }
                }
                string = sb.toString();
            }
            str2 = string.replaceFirst(AbstractC50862Ofx.A00(284), "sampler2D").replaceFirst("__samplerExternal2DY2YEXT", "sampler2D");
        }
        C51047Oj9 c51047Oj9 = new C51047Oj9();
        c51047Oj9.A06 = AnonymousClass001.A0w();
        c51047Oj9.A05 = AnonymousClass001.A0w();
        c51047Oj9.A04 = AnonymousClass001.A0w();
        c51047Oj9.A00 = GLES20.glCreateProgram();
        c51047Oj9.A03 = str;
        c51047Oj9.A02 = str2;
        int iGlCreateShader = GLES20.glCreateShader(35633);
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glAttachShader(c51047Oj9.A00, iGlCreateShader);
        GLES20.glAttachShader(c51047Oj9.A00, iGlCreateShader2);
        C51047Oj9.A00(iGlCreateShader, str);
        C51047Oj9.A00(iGlCreateShader2, str2);
        GLES20.glLinkProgram(c51047Oj9.A00);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(c51047Oj9.A00, 35714, iArr, 0);
        if (iArr[0] == 0) {
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(c51047Oj9.A00);
            c51047Oj9.A02();
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("Failed to link program: ", strGlGetProgramInfoLog));
        }
        if (iGlCreateShader != 0) {
            GLES20.glDetachShader(c51047Oj9.A00, iGlCreateShader);
            GLES20.glDeleteShader(iGlCreateShader);
        }
        if (iGlCreateShader2 != 0) {
            GLES20.glDetachShader(c51047Oj9.A00, iGlCreateShader2);
            GLES20.glDeleteShader(iGlCreateShader2);
        }
        c51047Oj9.A01 = new C51046Oj8(c51047Oj9);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51047Oj9;
    }

    @Override // p000X.InterfaceC55907Rs9
    public C51047Oj9 AJQ(int[] iArr) throws IOException {
        String strA00 = A00(R.raw.overlay_hdr_fs);
        String strA002 = A00(R.raw.overlay_300_vs);
        String strA003 = A00(iArr[0]);
        return AIy(AbstractC10760Rg.A0k(strA002, "\n", strA003), AbstractC10760Rg.A0k(strA00, "\n", strA003), false);
    }
}
