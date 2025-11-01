package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollEnded;
import com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollStarted;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8yV */
/* loaded from: classes5.dex */
public final class C190748yV extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f584$t;
    public final Object A00;

    @NeverInline
    public C190748yV(Object obj, int i) {
        this.f584$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C144586p4 c144586p4;
        InterfaceC872644c onThreadScrollEnded;
        switch (this.f584$t) {
            case 0:
                if (i == 2 || i == 1) {
                    C7YY c7yy = (C7YY) this.A00;
                    RecyclerView recyclerView2 = c7yy.A00;
                    recyclerView2.A1K(this);
                    recyclerView2.A0L = null;
                    c7yy.A01.A04(recyclerView2);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(recyclerView, 0);
                if (i == 0) {
                    c144586p4 = (C144586p4) this.A00;
                    onThreadScrollEnded = new OnThreadScrollEnded(c144586p4.A0L);
                } else if (i == 1) {
                    c144586p4 = (C144586p4) this.A00;
                    onThreadScrollEnded = new OnThreadScrollStarted(c144586p4.A0L);
                }
                c144586p4.A0W.Cjl(onThreadScrollEnded);
                break;
            case 2:
                C24750yX.A0G(recyclerView, 0);
                boolean z = false;
                if (i != 0) {
                    z = true;
                    if (i != 1) {
                    }
                }
                ((C144586p4) this.A00).A0l.CS1(z);
                break;
            default:
                C134476Sv c134476Sv = (C134476Sv) this.A00;
                C6ZA c6za = c134476Sv.A0M;
                if (c6za != null) {
                    c6za.A00(i);
                }
                InterfaceC22119Ag1 interfaceC22119Ag1 = c134476Sv.A0I;
                if (interfaceC22119Ag1 != null) {
                    if (i != 1) {
                        if (i == 0) {
                            interfaceC22119Ag1.C5v();
                            break;
                        }
                    } else {
                        interfaceC22119Ag1.CW6();
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        if (3 - this.f584$t == 0) {
            C134476Sv c134476Sv = (C134476Sv) this.A00;
            if (c134476Sv.A07.mStackFromEnd) {
                i2 = -i2;
            }
            C134476Sv.A05(c134476Sv, i2);
        }
    }
}
