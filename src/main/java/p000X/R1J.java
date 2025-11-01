package p000X;

import android.graphics.Paint;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1J implements InterfaceC161927hu {
    public float A00;
    public C5N0 A01;
    public C5N0 A02;
    public C51570Ovc A03;
    public C112075My A04;
    public C51571Ovd A05;
    public C51571Ovd A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public String A0A;
    public List A0B;
    public boolean A0C;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        int iIntValue = this.A07.intValue();
        Paint.Cap cap = iIntValue != 0 ? iIntValue != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iIntValue2 = this.A09.intValue();
        C51566OvY c51566OvY = new C51566OvY(cap, iIntValue2 != 2 ? iIntValue2 != 0 ? iIntValue2 != 1 ? null : Paint.Join.ROUND : Paint.Join.MITER : Paint.Join.BEVEL, c5mc, this.A02, this.A01, this.A04, abstractC50929OhB, this.A0B, this.A00);
        c51566OvY.A02 = new AnonymousClass033();
        c51566OvY.A03 = new AnonymousClass033();
        c51566OvY.A01 = AbstractC36435HSq.A0a();
        c51566OvY.A08 = this.A0A;
        c51566OvY.A07 = this.A08;
        c51566OvY.A09 = this.A0C;
        c51566OvY.A00 = (int) (c5mc.A0D.A00() / 32.0f);
        AbstractC50930OhC abstractC50930OhCAJX = this.A03.AJX();
        c51566OvY.A04 = abstractC50930OhCAJX;
        abstractC50930OhCAJX.A0B(c51566OvY);
        abstractC50929OhB.A0A(abstractC50930OhCAJX);
        AbstractC50930OhC c127685zv = new C127685zv(this.A06.A00);
        c51566OvY.A06 = c127685zv;
        c127685zv.A0B(c51566OvY);
        abstractC50929OhB.A0A(c127685zv);
        AbstractC50930OhC c127685zv2 = new C127685zv(this.A05.A00);
        c51566OvY.A05 = c127685zv2;
        c127685zv2.A0B(c51566OvY);
        abstractC50929OhB.A0A(c127685zv2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51566OvY;
    }
}
