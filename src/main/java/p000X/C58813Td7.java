package p000X;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Td7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58813Td7 implements InterfaceC60144UAm {
    public int A00;
    public int A01;
    public final Resources A02;
    public final /* synthetic */ C56319S0n A03;

    public C58813Td7(C56319S0n c56319S0n) throws Resources.NotFoundException {
        this.A03 = c56319S0n;
        int i = C56319S0n.A1m;
        this.A02 = c56319S0n.A0E.getResources();
        DHl();
    }

    @Override // p000X.InterfaceC60144UAm
    public int Ast(float f, float f2) {
        int iA05;
        int i;
        if (this.A01 > 0) {
            C56319S0n c56319S0n = this.A03;
            iA05 = (C56319S0n.A05(c56319S0n) - c56319S0n.A04) - ((int) f);
            i = this.A01;
        } else {
            C56319S0n c56319S0n2 = this.A03;
            int i2 = C56319S0n.A1m;
            iA05 = ((int) f2) - c56319S0n2.A0G.top;
            i = this.A00;
        }
        return (iA05 + (i / 2)) / i;
    }

    @Override // p000X.InterfaceC60144UAm
    public PointF B36(int i) {
        C56319S0n c56319S0n = this.A03;
        return new PointF((C56319S0n.A05(c56319S0n) - c56319S0n.A04) - (this.A01 * i), c56319S0n.A0G.top + (i * this.A00));
    }

    @Override // p000X.InterfaceC60144UAm
    public PointF B37(int i) {
        C56319S0n c56319S0n = this.A03;
        PointF pointFB36 = B36(i);
        int i2 = C56319S0n.A1m;
        Rect rect = c56319S0n.A0G;
        pointFB36.offset(-rect.left, -rect.top);
        return pointFB36;
    }

    @Override // p000X.InterfaceC60144UAm
    public void DHl() throws Resources.NotFoundException {
        C56319S0n c56319S0n = this.A03;
        int iA05 = C56319S0n.A05(c56319S0n);
        Rect rect = c56319S0n.A0G;
        Rect rect2 = new Rect(0, 0, (iA05 - rect.left) - rect.right, (C56319S0n.A04(c56319S0n) - rect.top) - rect.bottom);
        Resources resources = this.A02;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000d);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000e);
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000b);
        int dimensionPixelOffset4 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000c);
        int dimensionPixelOffset5 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190085);
        int dimensionPixelOffset6 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190085);
        this.A01 = (((int) Math.signum(dimensionPixelOffset)) * (rect2.width() - dimensionPixelOffset5)) / (c56319S0n.A07 - 1);
        int iSignum = (((int) Math.signum(dimensionPixelOffset2)) * (rect2.height() - dimensionPixelOffset6)) / (c56319S0n.A07 - 1);
        this.A00 = iSignum;
        this.A01 = Math.max(dimensionPixelOffset, Math.min(this.A01, dimensionPixelOffset3));
        this.A00 = Math.max(dimensionPixelOffset2, Math.min(iSignum, dimensionPixelOffset4));
    }

    @Override // p000X.InterfaceC60144UAm
    public C2XC DIo(List list) {
        EGS egs;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C56319S0n c56319S0n = this.A03;
        int iA05 = C56319S0n.A05(c56319S0n) - c56319S0n.A04;
        int i = c56319S0n.A0G.top;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C36748Hcc c36748Hcc = (C36748Hcc) it.next();
            if (!c56319S0n.A1f || (egs = c56319S0n.A1L) == null || ((AbstractC56627SMd) egs).A00 != c36748Hcc) {
                C36748Hcc.A00(c36748Hcc, iA05, i);
                C36748Hcc.A02(c36748Hcc);
                arrayListA0t.add(c36748Hcc.A05);
            }
            iA05 -= this.A01;
            i += this.A00;
        }
        return C1E6.A00(arrayListA0t);
    }
}
