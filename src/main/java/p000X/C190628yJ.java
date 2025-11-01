package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8yJ */
/* loaded from: classes5.dex */
public final class C190628yJ implements InterfaceC22256Aic, InterfaceC21932Acr {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public SurfaceTexture A04;
    public C21672AVs A05;
    public boolean A06;
    public int A07;
    public QPw A08;
    public final AbstractC198689a4 A0C;
    public final C9Y1 A0D;
    public final InterfaceC55637Rm0 A0E;
    public final InterfaceC22195AhT A0F;
    public final EnumC52169Pdz A0H;
    public final InterfaceC56158Rwx A0I;
    public final String A0J;
    public volatile boolean A0M;
    public volatile InterfaceC22161Agp A0O;
    public final C190648yL A0G = new C190648yL();
    public final AtomicInteger A0A = new AtomicInteger(0);
    public final Object A09 = new Object();
    public volatile QKB A0N = new QKB(0, 0, 0, 0);
    public final SurfaceTexture.OnFrameAvailableListener A0B = new C51049OjB(this, 0);
    public final boolean A0K = true;
    public volatile boolean A0L = true;

    public C190628yJ(AbstractC198689a4 abstractC198689a4, C9Y1 c9y1, InterfaceC55637Rm0 interfaceC55637Rm0, InterfaceC22195AhT interfaceC22195AhT, EnumC52169Pdz enumC52169Pdz, InterfaceC56158Rwx interfaceC56158Rwx, String str) {
        this.A0F = interfaceC22195AhT;
        this.A0E = interfaceC55637Rm0;
        this.A0C = abstractC198689a4;
        this.A0D = c9y1;
        this.A0H = enumC52169Pdz;
        this.A0J = str;
        this.A0I = interfaceC56158Rwx;
    }

    public static void A00(C190628yJ c190628yJ) {
        c190628yJ.A01++;
        if (c190628yJ.A03 == 0) {
            c190628yJ.A03 = SystemClock.elapsedRealtimeNanos();
        }
        c190628yJ.A06 = false;
        InterfaceC22161Agp interfaceC22161Agp = c190628yJ.A0O;
        if (interfaceC22161Agp != null) {
            interfaceC22161Agp.Blv(c190628yJ);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public InterfaceC55637Rm0 Aey() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC22256Aic
    public int Af8() {
        return this.A0N.A00;
    }

    @Override // p000X.InterfaceC22256Aic
    public C8DF Apq() {
        InterfaceC56158Rwx interfaceC56158Rwx;
        int i;
        int i2;
        Object obj = this.A08;
        if (obj == null || (obj = this.A04) == null) {
            AnonymousClass066.A00(obj);
            throw C0RU.createAndThrow();
        }
        int andSet = this.A0A.getAndSet(0);
        try {
            synchronized (this.A09) {
                try {
                    if (this.A0L) {
                        for (int i3 = 0; i3 < andSet; i3++) {
                            this.A04.updateTexImage();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (andSet > 0) {
                this.A07 = 0;
                if (this.A05 != null && (i = this.A01) >= 100) {
                    int i4 = this.A00;
                    int i5 = (i4 * 100) / (i + i4);
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    int i6 = (int) ((this.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) / ((jElapsedRealtimeNanos - this.A03) / 1000000));
                    this.A01 = 0;
                    this.A00 = 0;
                    this.A03 = jElapsedRealtimeNanos;
                    C21672AVs c21672AVs = this.A05;
                    synchronized (c21672AVs.A02) {
                        try {
                            A6J a6j = c21672AVs.A03;
                            InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
                            if (interfaceC22263Aij != null) {
                                List listB6z = interfaceC22263Aij.AdV().B6z();
                                if (!listB6z.isEmpty()) {
                                    ArrayList arrayListA0v = AnonymousClass001.A0v(listB6z);
                                    Collections.sort(arrayListA0v, c21672AVs);
                                    int i7 = c21672AVs.A00;
                                    int i8 = 0;
                                    if (i5 >= 25) {
                                        i7 = ((int[]) arrayListA0v.get(0))[1] / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                        int i9 = 1;
                                        while (i9 < arrayListA0v.size() && (i2 = ((int[]) arrayListA0v.get(i9))[1] / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) <= i6) {
                                            i9++;
                                            i7 = i2;
                                        }
                                    } else if (i5 == 0) {
                                        while (true) {
                                            if (i8 >= arrayListA0v.size()) {
                                                break;
                                            }
                                            int i10 = ((int[]) arrayListA0v.get(i8))[1] / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                            if (i10 > i7) {
                                                i7 = i10;
                                                break;
                                            }
                                            i8++;
                                        }
                                    }
                                    int i11 = c21672AVs.A01;
                                    if (i7 > i11) {
                                        i7 = i11;
                                    }
                                    if (i7 > 0 && i7 != i7) {
                                        c21672AVs.A00 = i7;
                                        InterfaceC22263Aij interfaceC22263Aij2 = a6j.A07;
                                        Map mapEmptyMap = Collections.emptyMap();
                                        Integer numValueOf = Integer.valueOf(c21672AVs.A00);
                                        if (numValueOf == null || numValueOf.intValue() <= 0) {
                                            numValueOf = null;
                                        }
                                        interfaceC22263Aij2.BkQ(new C53568QOk(null, null, null, null, null, null, null, null, null, numValueOf, null, mapEmptyMap, 0.0f, false, false));
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        } catch (RuntimeException e) {
            int i12 = this.A07 + 1;
            this.A07 = i12;
            if (i12 == 1 && (interfaceC56158Rwx = this.A0I) != null) {
                interfaceC56158Rwx.DBO("SurfaceVideoInput::getFrame", e, true);
            }
            if (this.A07 >= 10) {
                throw e;
            }
        }
        AbstractC56314S0i.A02("SurfaceVideoInput::updateTexImage", new Object[0]);
        C190648yL c190648yL = this.A0G;
        c190648yL.A05(this, this.A08);
        return c190648yL;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtG() {
        return this.A0N.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtR() {
        return this.A0N.A02;
    }

    @Override // p000X.InterfaceC22256Aic
    public String Ax5() {
        return this.A0J;
    }

    @Override // p000X.InterfaceC22256Aic
    public final long B6v() {
        if (this.A0M) {
            return this.A02;
        }
        SurfaceTexture surfaceTexture = this.A04;
        if (surfaceTexture == null) {
            return 0L;
        }
        AbstractC198689a4 abstractC198689a4 = this.A0C;
        long timestamp = surfaceTexture.getTimestamp();
        if (!(abstractC198689a4 instanceof C9C2)) {
            return timestamp;
        }
        C9C2 c9c2 = (C9C2) abstractC198689a4;
        if (c9c2.A00 < 0 && timestamp > 0) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            c9c2.A00 = jElapsedRealtimeNanos;
            c9c2.A01 = jElapsedRealtimeNanos - timestamp;
        }
        return timestamp + c9c2.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B73() {
        return this.A0N.A03;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B7D() {
        return this.A0N.A04;
    }

    @Override // p000X.InterfaceC22256Aic
    public final EnumC52169Pdz BAg() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC22256Aic
    public int BBH(int i) {
        return this.A0F.BBI();
    }

    @Override // p000X.InterfaceC22256Aic
    public final void BKs(float[] fArr) {
        SurfaceTexture surfaceTexture = this.A04;
        if (surfaceTexture == null) {
            Matrix.setIdentityM(fArr, 0);
        } else {
            surfaceTexture.getTransformMatrix(fArr);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean BRr() {
        return false;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BTK(InterfaceC22161Agp interfaceC22161Agp) {
        SurfaceTexture surfaceTexture;
        AnonymousClass066.A05(AnonymousClass001.A1T(this.A04));
        synchronized (this.A09) {
            interfaceC22161Agp.CzO(this.A0D, this);
            this.A06 = true;
            this.A03 = 0L;
            this.A01 = 0;
            this.A00 = 0;
            if (C53841Qh7.A00()) {
                C51740Ozi c51740Ozi = new C51740Ozi();
                this.A08 = c51740Ozi;
                c51740Ozi.A00(this.A0N.A02, this.A0N.A01);
                surfaceTexture = new SurfaceTexture(c51740Ozi.A00.A00);
            } else {
                C53901QiH c53901QiH = new C53901QiH();
                c53901QiH.A03 = 36197;
                QPw qPw = new QPw(c53901QiH);
                this.A08 = qPw;
                qPw.A00(this.A0N.A02, this.A0N.A01);
                surfaceTexture = new SurfaceTexture(this.A08.A00);
            }
            this.A04 = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(this.A0B);
            this.A0O = interfaceC22161Agp;
            this.A0L = true;
            this.A0F.CYa(this.A04);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean Cq7() {
        return this.A0K;
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean Cq8() {
        return !this.A0K;
    }

    @Override // p000X.InterfaceC21932Acr
    public void D3g(QKB qkb) {
        this.A0N = qkb;
        QPw qPw = this.A08;
        if (qPw != null) {
            qPw.A00(this.A0N.A02, this.A0N.A01);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public void destroy() {
        release();
        this.A0F.onDestroy();
    }

    @Override // p000X.InterfaceC22256Aic
    public void release() {
        synchronized (this.A09) {
            this.A0L = false;
            if (this.A04 != null) {
                AnonymousClass066.A00(this.A08);
                this.A0F.CYi();
                this.A04.setOnFrameAvailableListener(null);
                this.A04.release();
                this.A04 = null;
                this.A0A.set(0);
                this.A08.A01();
                this.A08 = null;
            }
        }
    }
}
