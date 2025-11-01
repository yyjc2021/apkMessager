package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Ogq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50910Ogq implements InterfaceC56121RwM {
    public InterfaceC56121RwM A00;
    public ColorFilter A01;
    public Rect A02;

    @Override // p000X.InterfaceC56121RwM
    public boolean APh(Canvas canvas, Drawable drawable, int i) {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        return interfaceC56121RwM != null && interfaceC56121RwM.APh(canvas, drawable, i);
    }

    @Override // p000X.InterfaceC55951Rt7
    public int Apt(int i) {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return 0;
        }
        return interfaceC56121RwM.Apt(i);
    }

    @Override // p000X.InterfaceC56121RwM
    public int AuK() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return -1;
        }
        return interfaceC56121RwM.AuK();
    }

    @Override // p000X.InterfaceC56121RwM
    public int AuN() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return -1;
        }
        return interfaceC56121RwM.AuN();
    }

    @Override // p000X.InterfaceC55951Rt7
    public int AxV() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return 0;
        }
        return interfaceC56121RwM.AxV();
    }

    @Override // p000X.InterfaceC55951Rt7
    public int BSB() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return 0;
        }
        return interfaceC56121RwM.BSB();
    }

    @Override // p000X.InterfaceC56121RwM
    public void CiO() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.CiO();
        }
    }

    @Override // p000X.InterfaceC56121RwM
    public void Cw8(int i) {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.Cw8(i);
        }
    }

    @Override // p000X.InterfaceC56121RwM
    public void CwB(C47716Mn1 c47716Mn1) {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.CwB(c47716Mn1);
        }
    }

    @Override // p000X.InterfaceC56121RwM
    public void Cwj(Rect rect) {
        C24750yX.A0G(rect, 0);
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.Cwj(rect);
        }
        this.A02 = rect;
    }

    @Override // p000X.InterfaceC55951Rt7
    public int DLn() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return 0;
        }
        return interfaceC56121RwM.DLn();
    }

    @Override // p000X.InterfaceC56121RwM
    public void clear() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.clear();
        }
    }

    @Override // p000X.InterfaceC55951Rt7
    public int getFrameCount() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return 0;
        }
        return interfaceC56121RwM.getFrameCount();
    }

    @Override // p000X.InterfaceC55951Rt7
    public int getLoopCount() {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM == null) {
            return 0;
        }
        return interfaceC56121RwM.getLoopCount();
    }

    @Override // p000X.InterfaceC56121RwM
    public void setColorFilter(ColorFilter colorFilter) {
        InterfaceC56121RwM interfaceC56121RwM = this.A00;
        if (interfaceC56121RwM != null) {
            interfaceC56121RwM.setColorFilter(colorFilter);
        }
        this.A01 = colorFilter;
    }
}
