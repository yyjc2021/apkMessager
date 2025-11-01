package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.L7m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44830L7m {
    public Object A00;
    public final Context A01;
    public final Object A02 = AnonymousClass001.A0S();
    public final LinkedHashSet A03 = AbstractC165607oQ.A1B();
    public final InterfaceC161337gx A04;

    public AbstractC44830L7m(Context context, InterfaceC161337gx interfaceC161337gx) {
        this.A04 = interfaceC161337gx;
        this.A01 = AbstractC22353AkE.A08(context);
    }

    public abstract Object A00();

    public void A01() {
        AbstractC44829L7l abstractC44829L7l = (AbstractC44829L7l) this;
        C101804pE.A01();
        abstractC44829L7l.A01.registerReceiver(abstractC44829L7l.A00, abstractC44829L7l.A04());
    }

    public void A02() {
        AbstractC44829L7l abstractC44829L7l = (AbstractC44829L7l) this;
        C101804pE.A01();
        abstractC44829L7l.A01.unregisterReceiver(abstractC44829L7l.A00);
    }

    public final void A03(Object obj) {
        synchronized (this.A02) {
            Object obj2 = this.A00;
            if (obj2 == null || !obj2.equals(obj)) {
                this.A00 = obj;
                final List listA0m = AbstractC12100Xa.A0m(this.A03);
                ((C102044pc) this.A04).A02.execute(new Runnable(this) { // from class: X.O9r
                    public static final String __redex_internal_original_name = "ConstraintTracker$$ExternalSyntheticLambda0";
                    public final /* synthetic */ AbstractC44830L7m A00;

                    {
                        this.A00 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        List list = listA0m;
                        AbstractC44830L7m abstractC44830L7m = this.A00;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC50428OSh) it.next()).Bxj(abstractC44830L7m.A00);
                        }
                    }
                });
            }
        }
    }
}
