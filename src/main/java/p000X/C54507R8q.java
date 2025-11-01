package p000X;

import android.graphics.Rect;

/* renamed from: X.R8q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54507R8q implements InterfaceC55985Rtm {
    public boolean A00;
    public boolean A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;
    public final Rect A09 = AbstractC36435HSq.A0Y();
    public final Rect A07 = AbstractC36435HSq.A0Y();
    public final Rect A08 = AbstractC36435HSq.A0Y();
    public final Rect A0A = AbstractC36435HSq.A0Y();

    @Override // p000X.InterfaceC55985Rtm
    public void Anl(Rect rect) {
        C24750yX.A0G(rect, 0);
        rect.set(this.A07);
    }

    @Override // p000X.InterfaceC55985Rtm
    public void Anm(Rect rect) {
        C24750yX.A0G(rect, 0);
        rect.set(this.A08);
    }

    @Override // p000X.InterfaceC55985Rtm
    public void Ann(Rect rect) {
        C24750yX.A0G(rect, 0);
        rect.set(this.A09);
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXN() {
        return this.A01 && this.A00;
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXO() {
        return !this.A00 && this.A01;
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXP() {
        return this.A01 && this.A00 && this.A06;
    }

    @Override // p000X.InterfaceC55985Rtm
    public boolean BXQ() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55985Rtm
    public void C4D(Rect rect) {
        if (rect == null) {
            this.A01 = false;
            this.A00 = false;
            return;
        }
        this.A01 = true;
        AbstractC54009Qli.A03(rect, this.A05, this.A04, this.A03, this.A02);
        Rect rect2 = this.A07;
        rect2.set(rect);
        Rect rect3 = this.A08;
        rect3.left = rect2.left;
        rect3.right = rect2.right;
        rect3.top = rect2.top;
        rect3.bottom = rect2.bottom;
        QT2.A00(rect3, 0.2f, 0.15f, 0.15f);
        boolean zContains = (this.A00 ? this.A0A : this.A09).contains(rect3);
        this.A00 = zContains;
        this.A06 = zContains && rect3.width() < 200 && rect3.height() < 300;
    }

    @Override // p000X.InterfaceC55985Rtm
    public void CMF(int i, int i2, int i3, int i4) {
        if (this.A03 == i && this.A02 == i2 && this.A05 == i3 && this.A04 == i4) {
            return;
        }
        this.A03 = i;
        this.A02 = i2;
        this.A05 = i3;
        this.A04 = i4;
        QT2.A01(this.A09, i3, i4);
        this.A0A.set(0, 0, this.A05, this.A04);
    }
}
