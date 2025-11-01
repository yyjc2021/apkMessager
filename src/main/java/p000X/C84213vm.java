package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.3vm */
/* loaded from: classes3.dex */
public final class C84213vm {
    public static final List A07 = new ArrayList(0);
    public static final C84213vm A06 = new C84213vm();
    public final C06A A02 = new C06A(0);
    public final C06A A01 = new C06A(0);
    public final C84223vn A03 = C84223vn.A00;
    public final Handler A00 = new Handler(AbstractC29461Jl.A00);
    public final C84233vo A04 = C84233vo.A05;
    public volatile InterfaceC50849OfL A05 = new C84253vq();

    public static C92174Sq A00(C84213vm c84213vm, AbstractC120455m1 abstractC120455m1) {
        boolean z;
        C92174Sq c92174Sq;
        InterfaceC164817mo interfaceC164817mo;
        C4N1 c4n1;
        O0T o0t = (O0T) c84213vm.A02.get(abstractC120455m1.A0E());
        boolean z2 = true;
        if (o0t == null) {
            C118815if c118815ifA06 = c84213vm.A04.A06(abstractC120455m1);
            if (c118815ifA06 == null || (interfaceC164817mo = c118815ifA06.A03) == null || (c4n1 = interfaceC164817mo.AiV().A01) == null || !c4n1.A03().equals(abstractC120455m1.A03())) {
                z2 = false;
            } else {
                c4n1.A09(abstractC120455m1);
            }
            c92174Sq = new C92174Sq();
            c92174Sq.A01 = z2;
            c92174Sq.A00 = null;
            c92174Sq.A02 = false;
        } else {
            AbstractC120455m1 abstractC120455m12 = o0t.A0R;
            if (abstractC120455m12.A03().equals(abstractC120455m1.A03())) {
                abstractC120455m12.A09(abstractC120455m1);
                z = false;
            } else {
                z = true;
            }
            c92174Sq = new C92174Sq();
            c92174Sq.A01 = !z;
            c92174Sq.A00 = o0t;
            c92174Sq.A02 = true;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92174Sq;
    }

    public void A01(C4N1 c4n1, boolean z) {
        C118815if c118815ifA07;
        List list;
        if (c4n1 instanceof AbstractC120455m1) {
            A02(((AbstractC120455m1) c4n1).A0E());
        }
        C84223vn c84223vn = this.A03;
        synchronized (c84223vn) {
            c118815ifA07 = this.A04.A07(c4n1);
        }
        if (c118815ifA07 != null) {
            c118815ifA07.A03.destroy();
        }
        if (z) {
            String strA03 = c4n1.A03();
            synchronized (c84223vn) {
                C06A c06a = this.A01;
                if (c06a.containsKey(strA03)) {
                    list = (List) c06a.remove(strA03);
                    C06D.A02(list);
                } else {
                    list = A07;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A01((C4N1) it.next(), true);
            }
        }
    }

    @NeverInline
    public void A02(String str) {
        O0T o0t;
        synchronized (this.A03) {
            C118935ir c118935ir = C118935ir.A03;
            synchronized (c118935ir.A02) {
                c118935ir.A01.remove(str);
            }
            o0t = (O0T) this.A02.remove(str);
        }
        if (o0t != null) {
            o0t.A05();
            o0t.A04();
        }
    }
}
