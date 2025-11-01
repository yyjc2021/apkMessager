package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.JnM */
/* loaded from: classes8.dex */
public abstract class AbstractC41776JnM {
    public final Context A06;
    public final Set A07;
    public final Set A08;
    public static final InterfaceC44586Kz6 A0B = new C37859Hyy(0);
    public static final NullPointerException A09 = AnonymousClass001.A0R("No image request was specified!");
    public static final AtomicLong A0A = new AtomicLong();
    public Object A01 = null;
    public Object A02 = null;
    public Object A03 = null;
    public Object[] A05 = null;
    public InterfaceC44586Kz6 A00 = null;
    public boolean A04 = false;

    public AbstractC41776JnM(Context context, Set set, Set set2) {
        this.A06 = context;
        this.A07 = set;
        this.A08 = set2;
    }

    public InterfaceC90384Js A00(InterfaceC44505Kxn interfaceC44505Kxn, Integer num, Object obj, String str) {
        if (!(this instanceof C37855Hyu)) {
            return new C42353K4h(this, interfaceC44505Kxn, num, obj, this.A01, str, 0);
        }
        C37855Hyu c37855Hyu = (C37855Hyu) this;
        return new C42352K4g(interfaceC44505Kxn, num.intValue() != 0 ? EnumC49242Fa.BITMAP_MEMORY_CACHE : EnumC49242Fa.FULL_FETCH, (C2CD) obj, c37855Hyu.A06, ((AbstractC41776JnM) c37855Hyu).A01);
    }

    public void A01(K5N k5n) {
        Set set = this.A07;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                k5n.A0H((InterfaceC44586Kz6) it.next());
            }
        }
        Set set2 = this.A08;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                k5n.A06.A00((InterfaceC90284Je) it2.next());
            }
        }
        InterfaceC44586Kz6 interfaceC44586Kz6 = this.A00;
        if (interfaceC44586Kz6 != null) {
            k5n.A0H(interfaceC44586Kz6);
        }
        if (this.A04) {
            k5n.A0H(A0B);
        }
    }

    public void A02(K5N k5n) {
        if (k5n.A05 == null) {
            Context context = this.A06;
            C40232J5v c40232J5v = new C40232J5v();
            c40232J5v.A02 = AbstractC36437HSs.A08(context);
            c40232J5v.A04 = null;
            c40232J5v.A05 = false;
            c40232J5v.A06 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            k5n.A05 = c40232J5v;
            c40232J5v.A04 = k5n;
        }
    }
}
