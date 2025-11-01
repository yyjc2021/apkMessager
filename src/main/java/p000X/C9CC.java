package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.9CC */
/* loaded from: classes5.dex */
public final class C9CC extends AbstractC190668yN implements InterfaceC22299AjM, InterfaceC22298AjL {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public RectF A04;
    public SurfaceTexture A05;
    public C199729cI A06;
    public QPw A07;
    public Surface A0A;
    public final InterfaceC22225Ai3 A0B;
    public final ThreadPoolExecutor A0C;
    public boolean A09 = false;
    public WeakReference A08 = AbstractC93734aB.A1C(null);

    public C9CC(InterfaceC22225Ai3 interfaceC22225Ai3) {
        this.A0B = interfaceC22225Ai3;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 3, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.A0C = threadPoolExecutor;
        threadPoolExecutor.prestartCoreThread();
    }

    public static boolean A00(Bitmap bitmap, C9CC c9cc, File file, boolean z) {
        try {
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream((file instanceof C38161kz ? (C38161kz) file : new C38161kz(file.getPath())).BP7());
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, bufferedOutputStream);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (!z) {
                    return true;
                }
                c9cc.A0B.Clh(bitmap);
                return true;
            } catch (IOException e) {
                C18960nH.A0H("PhotoOutput", "Unable to create FileOutputStream", e);
                if (!z) {
                    return false;
                }
                c9cc.A0B.Clh(bitmap);
                return false;
            }
        } catch (Throwable th) {
            if (z) {
                c9cc.A0B.Clh(bitmap);
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC22299AjM
    public Integer ApZ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return null;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return "DefaultPhotoOutput";
    }

    @Override // p000X.InterfaceC22298AjL
    public InterfaceC55820RqG B9j() {
        return new AHM();
    }

    @Override // p000X.InterfaceC22298AjL
    public InterfaceC55820RqG B9k() {
        return new AHO();
    }

    @Override // p000X.InterfaceC22299AjM
    public int BBr() {
        return 1;
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return C8DT.A03;
    }

    @Override // p000X.InterfaceC22252AiY
    public void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        int i;
        QPw qPw = new QPw(new C53901QiH());
        this.A07 = qPw;
        SurfaceTexture surfaceTexture = new SurfaceTexture(qPw.A00);
        this.A05 = surfaceTexture;
        Surface surface = new Surface(surfaceTexture);
        this.A0A = surface;
        interfaceC22088AfV.DEL(surface, this);
        int i2 = this.A02;
        if (i2 > 0 && (i = this.A01) > 0) {
            this.A03 = i2;
            this.A00 = i;
            SurfaceTexture surfaceTexture2 = this.A05;
            if (surfaceTexture2 != null) {
                surfaceTexture2.setDefaultBufferSize(i2, i);
            }
            QPw qPw2 = this.A07;
            if (qPw2 != null) {
                qPw2.A00(this.A03, this.A00);
            }
            this.A09 = true;
        }
        this.A05.setDefaultBufferSize(this.A03, this.A00);
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void CYg() {
        int i;
        int i2;
        if (!this.A09 && (i = this.A02) > 0 && (i2 = this.A01) > 0) {
            this.A03 = i;
            this.A00 = i2;
            SurfaceTexture surfaceTexture = this.A05;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(i, i2);
            }
            QPw qPw = this.A07;
            if (qPw != null) {
                qPw.A00(this.A03, this.A00);
            }
            this.A09 = true;
            return;
        }
        C199729cI c199729cI = this.A06;
        if (c199729cI != null) {
            this.A06 = null;
            RectF rectF = this.A04;
            if (rectF == null) {
                rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                this.A04 = rectF;
            }
            float f = rectF.left;
            float f2 = this.A03;
            int i3 = (int) (f * f2);
            float f3 = rectF.top;
            float f4 = this.A00;
            Rect rect = new Rect(i3, (int) (f3 * f4), (int) (rectF.right * f2), (int) (rectF.bottom * f4));
            int iWidth = rect.width();
            int iHeight = rect.height();
            try {
                Buffer bufferAllocateDirect = (Buffer) this.A08.get();
                if (bufferAllocateDirect == null) {
                    bufferAllocateDirect = ByteBuffer.allocateDirect(rect.width() * rect.height() * 4);
                    this.A08 = AbstractC93734aB.A1C(bufferAllocateDirect);
                }
                bufferAllocateDirect.rewind();
                GLES20.glReadPixels(rect.left, rect.top, rect.width(), rect.height(), 6408, 5121, bufferAllocateDirect);
                AbstractC56314S0i.A02("glReadPixels", C18N.A1Z());
                this.A0C.execute(new RunnableC21653AUz(c199729cI, this, bufferAllocateDirect, iWidth, iHeight));
            } catch (Throwable th) {
                C18960nH.A0H("PhotoOutput", "Unable to create ByteBuffer", th);
                C209389xU c209389xU = c199729cI.A00;
                NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R("Failed to get pixels from Surface");
                if (c209389xU != null) {
                    c209389xU.A01(nullPointerExceptionA0R);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22252AiY
    public void destroy() {
        release();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getWidth() {
        return this.A03;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void release() {
        Surface surface = this.A0A;
        if (surface != null) {
            surface.release();
            this.A0A = null;
        }
        SurfaceTexture surfaceTexture = this.A05;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.A05 = null;
        }
        QPw qPw = this.A07;
        if (qPw != null) {
            qPw.A01();
            this.A07 = null;
        }
        super.release();
    }
}
