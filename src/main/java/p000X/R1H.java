package p000X;

import android.graphics.Paint;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1H implements InterfaceC161927hu {
    public float A00;
    public C5NN A01;
    public C5N0 A02;
    public C5N0 A03;
    public C112075My A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public List A08;
    public boolean A09;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        int iIntValue = this.A05.intValue();
        Paint.Cap cap = iIntValue != 0 ? iIntValue != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iIntValue2 = this.A06.intValue();
        C51565OvX c51565OvX = new C51565OvX(cap, iIntValue2 != 2 ? iIntValue2 != 0 ? iIntValue2 != 1 ? null : Paint.Join.ROUND : Paint.Join.MITER : Paint.Join.BEVEL, c5mc, this.A03, this.A02, this.A04, abstractC50929OhB, this.A08, this.A00);
        c51565OvX.A01 = abstractC50929OhB;
        c51565OvX.A02 = this.A07;
        c51565OvX.A03 = this.A09;
        AbstractC50930OhC c60b = new C60B(this.A01.A00);
        c51565OvX.A00 = c60b;
        c60b.A0B(c51565OvX);
        abstractC50929OhB.A0A(c60b);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51565OvX;
    }
}
