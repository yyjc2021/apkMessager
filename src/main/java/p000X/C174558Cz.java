package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Debug;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8Cz */
/* loaded from: classes5.dex */
public final class C174558Cz implements InterfaceC22225Ai3, CallerContextable {
    public static final String __redex_internal_original_name = "FbBitmapUtil";
    public final C86093zc A00;
    public final Handler A01;
    public final C8D0 A02;
    public final C2DT A03;

    public C174558Cz() {
        Handler handler = (Handler) AbstractC272018e.A05(16396);
        this.A01 = handler;
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        this.A03 = c2dt;
        this.A00 = (C86093zc) C272118f.A01(131129);
        CallerContext callerContext = C8D0.A03;
        this.A02 = new C8D0(handler, c2dt, (ExecutorService) C272118f.A01(16422));
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AIc(Bitmap bitmap) {
        return this.A02.AIc(bitmap);
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AJa(int i, int i2) {
        return this.A02.AJa(i, i2);
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AJb(Bitmap bitmap, Matrix matrix, int i, int i2, int i3, int i4) {
        return this.A02.AJb(bitmap, matrix, i, i2, i3, i4);
    }

    @Override // p000X.InterfaceC22225Ai3
    public Bitmap AMg(byte[] bArr, int i) {
        return this.A02.AMg(bArr, i);
    }

    @Override // p000X.InterfaceC22225Ai3
    public boolean APG(C174378Ce c174378Ce) {
        return ((float) (this.A00.A00().A00 - Debug.getNativeHeapAllocatedSize())) >= ((1.0f * 4.0f) * ((float) c174378Ce.A01)) * ((float) c174378Ce.A00);
    }

    @Override // p000X.InterfaceC22225Ai3
    public C174378Ce ASz(byte[] bArr) {
        return this.A02.ASz(bArr);
    }

    @Override // p000X.InterfaceC22225Ai3
    public void Clh(Bitmap bitmap) {
        this.A02.Clh(bitmap);
    }
}
