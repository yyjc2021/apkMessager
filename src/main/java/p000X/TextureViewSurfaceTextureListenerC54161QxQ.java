package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import java.util.List;

/* renamed from: X.QxQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC54161QxQ implements TextureView.SurfaceTextureListener {

    /* renamed from: $t */
    public final int f3141$t;
    public final Object A00;

    public TextureViewSurfaceTextureListenerC54161QxQ(Object obj, int i) {
        this.f3141$t = i;
        this.A00 = obj;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.f3141$t) {
            case 0:
                C51673OxQ c51673OxQ = (C51673OxQ) this.A00;
                C53777Qau c53777Qau = c51673OxQ.A07;
                c51673OxQ.A07 = null;
                if (c53777Qau != null) {
                    c53777Qau.A01();
                }
                C53777Qau c53777Qau2 = new C53777Qau(surfaceTexture, false);
                c51673OxQ.A07 = c53777Qau2;
                c51673OxQ.A04 = i;
                c51673OxQ.A03 = i2;
                List list = c51673OxQ.A02.A00;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    InterfaceC55933Rsk interfaceC55933Rsk = (InterfaceC55933Rsk) list.get(i3);
                    interfaceC55933Rsk.CMB(c53777Qau2);
                    interfaceC55933Rsk.CMD(c53777Qau2, i, i2);
                }
                break;
            case 1:
                C51771P2c c51771P2c = (C51771P2c) this.A00;
                C53777Qau c53777Qau3 = c51771P2c.A08;
                c51771P2c.A08 = null;
                if (c53777Qau3 != null) {
                    c53777Qau3.A01();
                }
                C53777Qau c53777Qau4 = new C53777Qau(surfaceTexture, false);
                c53777Qau4.A07 = c51771P2c.A00;
                c51771P2c.A08 = c53777Qau4;
                c51771P2c.A06 = i;
                c51771P2c.A05 = i2;
                List list2 = c51771P2c.A04.A00;
                int size2 = list2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((InterfaceC55933Rsk) list2.get(i4)).CMB(c53777Qau4);
                }
                C51771P2c.A02(c51771P2c, c53777Qau4, i, i2);
                break;
            case 2:
                C24750yX.A0G(surfaceTexture, 0);
                C51672OxP c51672OxP = (C51672OxP) this.A00;
                C53777Qau c53777Qau5 = c51672OxP.A07;
                c51672OxP.A07 = null;
                if (c53777Qau5 != null) {
                    c53777Qau5.A01();
                }
                C53777Qau c53777Qau6 = new C53777Qau(surfaceTexture, false);
                c51672OxP.A07 = c53777Qau6;
                c51672OxP.A05 = i;
                c51672OxP.A04 = i2;
                List list3 = c51672OxP.A00.A00;
                int iA0F = AbstractC50863Ofy.A0F(list3);
                for (int i5 = 0; i5 < iA0F; i5++) {
                    InterfaceC55933Rsk interfaceC55933Rsk2 = (InterfaceC55933Rsk) list3.get(i5);
                    interfaceC55933Rsk2.CMB(c53777Qau6);
                    interfaceC55933Rsk2.CMD(c53777Qau6, i, i2);
                }
                break;
            case 3:
                C201209gf c201209gf = (C201209gf) this.A00;
                QFA qfa = c201209gf.A06;
                if (qfa != null) {
                    C8KY.A01((C8KY) qfa.A00.A03.getValue());
                }
                C208869wE c208869wE = c201209gf.A02;
                if (c208869wE != null && i > 0 && i2 > 0) {
                    c208869wE.A00(i, i2);
                    break;
                }
                break;
            case 4:
                JXQ jxq = (JXQ) this.A00;
                JXQ.A00(jxq);
                boolean z = jxq.A0G;
                jxq.A0G = z;
                InterfaceC44622Kzg interfaceC44622Kzg = jxq.A09;
                if (interfaceC44622Kzg != null) {
                    interfaceC44622Kzg.D4e(z);
                }
                if (jxq.A0F) {
                    jxq.A01();
                    break;
                }
                break;
            case 5:
                R8V r8v = (R8V) this.A00;
                r8v.A04 = new Surface(surfaceTexture);
                r8v.A03 = i;
                r8v.A02 = i2;
                C54043Qmt c54043Qmt = r8v.A07;
                if (!c54043Qmt.A0H) {
                    c54043Qmt.A05();
                    QWR.A00(r8v.A07).CRf(surfaceTexture, i, i2);
                    break;
                }
                break;
            default:
                ((QRt) this.A00).A02();
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C53777Qau c53777Qau;
        switch (this.f3141$t) {
            case 0:
                C51673OxQ c51673OxQ = (C51673OxQ) this.A00;
                c53777Qau = c51673OxQ.A07;
                if (c53777Qau == null || c53777Qau.A0C != surfaceTexture) {
                    return true;
                }
                c51673OxQ.A07 = null;
                c51673OxQ.A04 = 0;
                c51673OxQ.A03 = 0;
                List list = c51673OxQ.A02.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC55933Rsk) list.get(i)).CMC(c53777Qau);
                }
                break;
                break;
            case 1:
                C51771P2c c51771P2c = (C51771P2c) this.A00;
                c53777Qau = c51771P2c.A08;
                if (c53777Qau == null || c53777Qau.A0C != surfaceTexture) {
                    return true;
                }
                c51771P2c.A08 = null;
                c51771P2c.A06 = 0;
                c51771P2c.A05 = 0;
                C51771P2c.A01(c51771P2c, c53777Qau);
                break;
                break;
            case 2:
                C24750yX.A0G(surfaceTexture, 0);
                C51672OxP c51672OxP = (C51672OxP) this.A00;
                c53777Qau = c51672OxP.A07;
                if (c53777Qau == null || c53777Qau.A0C != surfaceTexture) {
                    return true;
                }
                c51672OxP.A07 = null;
                c51672OxP.A05 = 0;
                c51672OxP.A04 = 0;
                List list2 = c51672OxP.A00.A00;
                int iA0F = AbstractC50863Ofy.A0F(list2);
                for (int i2 = 0; i2 < iA0F; i2++) {
                    ((InterfaceC55933Rsk) list2.get(i2)).CMC(c53777Qau);
                }
                break;
            case 3:
                QFA qfa = ((C201209gf) this.A00).A06;
                if (qfa == null) {
                    return false;
                }
                C8KY.A02((C8KY) qfa.A00.A03.getValue());
                return false;
            case 4:
                return false;
            case 5:
                ((R8V) this.A00).A07.A0E(new P3T(surfaceTexture, this, 12), "onSurfaceTextureDestroyed");
                return false;
            default:
                QRt qRt = (QRt) this.A00;
                if (!qRt.A04) {
                    return true;
                }
                qRt.A01();
                return true;
        }
        c53777Qau.A01();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.f3141$t) {
            case 0:
                C51673OxQ c51673OxQ = (C51673OxQ) this.A00;
                C53777Qau c53777Qau = c51673OxQ.A07;
                if (c53777Qau != null && c53777Qau.A0C == surfaceTexture) {
                    c51673OxQ.A04 = i;
                    c51673OxQ.A03 = i2;
                    List list = c51673OxQ.A02.A00;
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((InterfaceC55933Rsk) list.get(i3)).CMD(c53777Qau, i, i2);
                    }
                    break;
                }
                break;
            case 1:
                C51771P2c c51771P2c = (C51771P2c) this.A00;
                C53777Qau c53777Qau2 = c51771P2c.A08;
                if (c53777Qau2 != null && c53777Qau2.A0C == surfaceTexture) {
                    c51771P2c.A06 = i;
                    c51771P2c.A05 = i2;
                    C51771P2c.A02(c51771P2c, c53777Qau2, i, i2);
                    break;
                }
                break;
            case 2:
                C24750yX.A0G(surfaceTexture, 0);
                C51672OxP c51672OxP = (C51672OxP) this.A00;
                C53777Qau c53777Qau3 = c51672OxP.A07;
                if (c53777Qau3 != null && c53777Qau3.A0C == surfaceTexture) {
                    c51672OxP.A05 = i;
                    c51672OxP.A04 = i2;
                    List list2 = c51672OxP.A00.A00;
                    int iA0F = AbstractC50863Ofy.A0F(list2);
                    for (int i4 = 0; i4 < iA0F; i4++) {
                        ((InterfaceC55933Rsk) list2.get(i4)).CMD(c51672OxP.A07, c51672OxP.A05, c51672OxP.A04);
                    }
                    break;
                }
                break;
            case 3:
                C201209gf c201209gf = (C201209gf) this.A00;
                QFA qfa = c201209gf.A06;
                if (qfa != null) {
                    C8KY.A01((C8KY) qfa.A00.A03.getValue());
                }
                C208869wE c208869wE = c201209gf.A02;
                if (c208869wE != null && i > 0 && i2 > 0) {
                    c208869wE.A00(i, i2);
                    break;
                }
                break;
            case 5:
                R8V r8v = (R8V) this.A00;
                r8v.A03 = i;
                r8v.A02 = i2;
                C54043Qmt c54043Qmt = r8v.A07;
                if (!c54043Qmt.A0H) {
                    QWR.A00(c54043Qmt).CRe(i, i2);
                    r8v.A07.A07();
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.f3141$t) {
            case 0:
                C51673OxQ c51673OxQ = (C51673OxQ) this.A00;
                C53777Qau c53777Qau = c51673OxQ.A07;
                if (c53777Qau != null && c53777Qau.A0C == surfaceTexture) {
                    List list = c51673OxQ.A02.A00;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((InterfaceC55933Rsk) list.get(i)).CME();
                    }
                    break;
                }
                break;
            case 5:
                ((R8V) this.A00).A07.A0O.Blw();
                C53911QiT.A00().A03();
                break;
        }
    }
}
