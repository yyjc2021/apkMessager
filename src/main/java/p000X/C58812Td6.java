package p000X;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Td6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58812Td6 implements InterfaceC60144UAm {
    public int A00;
    public final Resources A01;
    public final /* synthetic */ C56319S0n A02;

    public C58812Td6(C56319S0n c56319S0n) {
        this.A02 = c56319S0n;
        int i = C56319S0n.A1m;
        this.A01 = c56319S0n.A0E.getResources();
        DHl();
    }

    @Override // p000X.InterfaceC60144UAm
    public int Ast(float f, float f2) {
        return 0;
    }

    @Override // p000X.InterfaceC60144UAm
    public PointF B36(int i) {
        float f = i * this.A00;
        if (this.A02.A00 <= 0.5f) {
            f = -f;
        }
        return new PointF(C56319S0n.A01(r3) + f, C56319S0n.A02(r3));
    }

    @Override // p000X.InterfaceC60144UAm
    public PointF B37(int i) {
        C56319S0n c56319S0n = this.A02;
        PointF pointFB36 = B36(i);
        int i2 = C56319S0n.A1m;
        Rect rect = c56319S0n.A0G;
        pointFB36.offset(-rect.left, -rect.top);
        return pointFB36;
    }

    @Override // p000X.InterfaceC60144UAm
    public void DHl() {
        this.A00 = this.A01.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001f);
    }

    @Override // p000X.InterfaceC60144UAm
    public C2XC DIo(List list) {
        SettableFuture settableFutureA05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C56319S0n c56319S0n = this.A02;
        float fA01 = C56319S0n.A01(c56319S0n);
        float fA02 = C56319S0n.A02(c56319S0n);
        Iterator it = list.iterator();
        C36748Hcc c36748Hcc = null;
        while (it.hasNext()) {
            C36748Hcc c36748Hcc2 = (C36748Hcc) it.next();
            if (c36748Hcc == null) {
                C36748Hcc.A00(c36748Hcc2, fA01, fA02);
                C36748Hcc.A02(c36748Hcc2);
                settableFutureA05 = c36748Hcc2.A05;
            } else {
                boolean zA1T = C18O.A1T((c56319S0n.A00 > 0.5f ? 1 : (c56319S0n.A00 == 0.5f ? 0 : -1)));
                int i = this.A00;
                if (!zA1T) {
                    i = -i;
                }
                settableFutureA05 = c36748Hcc2.A05(c36748Hcc, i, 0.0f);
            }
            arrayListA0t.add(settableFutureA05);
            c36748Hcc = c36748Hcc2;
        }
        return C1E6.A00(arrayListA0t);
    }
}
