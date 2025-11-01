package p000X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.facebook.wearable.common.comms.rtc.hera.video.util.VideoSize;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.QxF */
/* loaded from: classes10.dex */
public final class SurfaceHolderCallbackC54153QxF implements SurfaceHolder.Callback {

    /* renamed from: $t */
    public final int f3140$t;
    public final Object A00;

    public SurfaceHolderCallbackC54153QxF(Object obj, int i) {
        this.f3140$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0094 A[Catch: all -> 0x00a9, LOOP:0: B:83:0x0092->B:84:0x0094, LOOP_END, TryCatch #0 {, blocks: (B:77:0x0069, B:79:0x006d, B:81:0x0073, B:85:0x00a0, B:82:0x0076, B:84:0x0094), top: B:91:0x0069 }] */
    @Override // android.view.SurfaceHolder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        int size;
        int i4;
        switch (this.f3140$t) {
            case 0:
                C51771P2c c51771P2c = (C51771P2c) this.A00;
                Surface surface = surfaceHolder.getSurface();
                AnonymousClass066.A00(surface);
                synchronized (c51771P2c) {
                    C53777Qau c53777Qau = c51771P2c.A08;
                    if (c53777Qau == null) {
                        AnonymousClass066.A00(surface);
                        c53777Qau = new C53777Qau(surface, false);
                        c53777Qau.A09 = c51771P2c.A01;
                        c53777Qau.A07 = c51771P2c.A00;
                        c51771P2c.A08 = c53777Qau;
                        List list = c51771P2c.A04.A00;
                        size = list.size();
                        for (i4 = 0; i4 < size; i4++) {
                            ((InterfaceC55933Rsk) list.get(i4)).CMB(c53777Qau);
                        }
                        c51771P2c.A06 = i2;
                        c51771P2c.A05 = i3;
                        C51771P2c.A02(c51771P2c, c53777Qau, i2, i3);
                    } else {
                        if (c53777Qau.A00() != surface) {
                            c53777Qau.A01();
                            AnonymousClass066.A00(surface);
                            c53777Qau = new C53777Qau(surface, false);
                            c53777Qau.A09 = c51771P2c.A01;
                            c53777Qau.A07 = c51771P2c.A00;
                            c51771P2c.A08 = c53777Qau;
                            List list2 = c51771P2c.A04.A00;
                            size = list2.size();
                            while (i4 < size) {
                            }
                        }
                        c51771P2c.A06 = i2;
                        c51771P2c.A05 = i3;
                        C51771P2c.A02(c51771P2c, c53777Qau, i2, i3);
                    }
                }
                return;
            case 1:
                C201209gf c201209gf = (C201209gf) this.A00;
                QFA qfa = c201209gf.A06;
                if (qfa != null && surfaceHolder.isCreating()) {
                    C8KY.A01((C8KY) qfa.A00.A03.getValue());
                }
                C208869wE c208869wE = c201209gf.A02;
                if (c208869wE == null || i2 <= 0 || i3 <= 0) {
                    return;
                }
                c208869wE.A00(i2, i3);
                return;
            case 2:
                R8U r8u = (R8U) this.A00;
                C54043Qmt c54043Qmt = r8u.A05;
                if (c54043Qmt.A0H || !r8u.A07) {
                    return;
                }
                QWR.A00(c54043Qmt).CRe(i2, i3);
                r8u.A05.A07();
                return;
            default:
                C51215On6 c51215On6 = (C51215On6) this.A00;
                VideoSize videoSize = new VideoSize(i2, i3);
                c51215On6.A02 = videoSize;
                Function3 onSinkParamsChanged = c51215On6.getOnSinkParamsChanged();
                if (onSinkParamsChanged != null) {
                    onSinkParamsChanged.invoke(null, videoSize, null);
                    return;
                }
                return;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        switch (this.f3140$t) {
            case 2:
                R8U r8u = (R8U) this.A00;
                C54043Qmt c54043Qmt = r8u.A05;
                if (!c54043Qmt.A0H) {
                    if (!r8u.A07) {
                        r8u.A07 = true;
                        QWR.A00(c54043Qmt).CRg(surfaceHolder.getSurface(), r8u.A03.getWidth(), r8u.A03.getHeight());
                    }
                    if (r8u.A06) {
                        r8u.A06 = false;
                        r8u.A05.A05();
                        break;
                    }
                }
                break;
            case 3:
                C24750yX.A0G(surfaceHolder, 0);
                C51215On6 c51215On6 = (C51215On6) this.A00;
                c51215On6.A00 = surfaceHolder.getSurface();
                Function1 function1 = c51215On6.A06;
                if (function1 != null) {
                    function1.invoke(surfaceHolder.getSurface());
                }
                Iterator it = c51215On6.A05.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(surfaceHolder.getSurface());
                }
                break;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        switch (this.f3140$t) {
            case 0:
                C51771P2c c51771P2c = (C51771P2c) this.A00;
                C53777Qau c53777Qau = c51771P2c.A08;
                if (c53777Qau != null && c53777Qau.A00() == surfaceHolder.getSurface()) {
                    c51771P2c.A08 = null;
                    c51771P2c.A06 = 0;
                    c51771P2c.A05 = 0;
                    C51771P2c.A01(c51771P2c, c53777Qau);
                    c53777Qau.A01();
                    break;
                }
                break;
            case 1:
                QFA qfa = ((C201209gf) this.A00).A06;
                if (qfa != null) {
                    C8KY.A02((C8KY) qfa.A00.A03.getValue());
                    break;
                }
                break;
            case 2:
                R8U r8u = (R8U) this.A00;
                if (r8u.A07) {
                    r8u.A07 = false;
                    QWR.A00(r8u.A05).CRi(surfaceHolder.getSurface());
                    break;
                }
                break;
            default:
                C51215On6 c51215On6 = (C51215On6) this.A00;
                c51215On6.A00 = null;
                Function1 function1 = c51215On6.A06;
                if (function1 != null) {
                    function1.invoke(null);
                }
                Iterator it = c51215On6.A05.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(null);
                }
                break;
        }
    }
}
