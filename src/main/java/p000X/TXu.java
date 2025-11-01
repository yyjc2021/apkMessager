package p000X;

import android.view.DragEvent;
import android.view.View;
import java.util.Iterator;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TXu implements View.OnDragListener {
    public C0SN A00;
    public UCC A01;
    public S6M A02;
    public Function3 A03;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        C57096Sdn c57096Sdn = new C57096Sdn();
        c57096Sdn.A00 = dragEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z = false;
        switch (dragEvent.getAction()) {
            case 1:
                S6M s6m = this.A02;
                C0BN c0bn = new C0BN();
                C29972E3n c29972E3n = new C29972E3n(0, c57096Sdn, c0bn, s6m);
                if (c29972E3n.invoke(s6m) == SUC.A03) {
                    AbstractC58545TNe.A02(s6m, c29972E3n);
                }
                z = c0bn.element;
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                return z;
            case 2:
                this.A02.A0G(c57096Sdn);
                return false;
            case 3:
                return this.A02.A0H(c57096Sdn);
            case 4:
                S6M s6m2 = this.A02;
                U3P u3pA00 = U3P.A00(c57096Sdn, 6);
                if (u3pA00.invoke(s6m2) == SUC.A03) {
                    AbstractC58545TNe.A02(s6m2, u3pA00);
                }
                this.A00.clear();
                return false;
            case 5:
            default:
                return z;
            case 6:
                this.A02.A0F(c57096Sdn);
                return false;
        }
    }
}
