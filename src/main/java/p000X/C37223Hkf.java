package p000X;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.Iterator;

/* renamed from: X.Hkf */
/* loaded from: classes8.dex */
public final class C37223Hkf extends OrientationEventListener {
    public long A00;
    public EnumC39923Ix6 A01;
    public final /* synthetic */ C40265J7g A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37223Hkf(Context context, C40265J7g c40265J7g) {
        super(context, 2);
        this.A02 = c40265J7g;
    }

    private final void A00(EnumC39923Ix6 enumC39923Ix6) {
        C40265J7g c40265J7g = this.A02;
        c40265J7g.A03 = enumC39923Ix6;
        Iterator it = c40265J7g.A07.iterator();
        while (it.hasNext()) {
            ((InterfaceC44267Kto) it.next()).C0R(c40265J7g.A03);
        }
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (i != -1) {
            C40265J7g c40265J7g = this.A02;
            if (c40265J7g.A03 == null) {
                A00(AbstractC41092Jc1.A00(i));
                return;
            }
            int iAbs = (int) Math.abs(r0.degrees - i);
            if (AbstractC36435HSq.A08(iAbs, 360 - iAbs) > 65) {
                EnumC39923Ix6 enumC39923Ix6A00 = AbstractC41092Jc1.A00(i);
                if (this.A01 != enumC39923Ix6A00) {
                    this.A01 = enumC39923Ix6A00;
                    this.A00 = C273418w.A00(c40265J7g.A02) + 300;
                    return;
                } else if (C273418w.A00(c40265J7g.A02) < this.A00) {
                    return;
                } else {
                    A00(this.A01);
                }
            }
            this.A01 = null;
        }
    }
}
