package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.6bS */
/* loaded from: classes4.dex */
public final class C137006bS {
    public C179938d4 A00;
    public ImmutableList A01;
    public final HashMap A02 = new HashMap();

    public final ImmutableList A00() {
        ImmutableList immutableListA00 = this.A01;
        if (immutableListA00 == null) {
            C179938d4 c179938d4 = this.A00;
            if (c179938d4 == null) {
                immutableListA00 = C18N.A0c();
            } else {
                String[] strArrA00 = InterfaceC1518878t.A00(c179938d4);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (String str : strArrA00) {
                    C24750yX.A0F(str);
                    if (AbstractC180488eH.A00(c179938d4, str, this.A02)) {
                        arrayListA0t.add(str);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C180058dK c180058dKAfS = c179938d4.A00.A00.AfS(AnonymousClass001.A0h(it));
                    if (c180058dKAfS != null) {
                        arrayListA0t2.add(c180058dKAfS);
                    }
                }
                immutableListA00 = AbstractC07670Bu.A00(AbstractC12100Xa.A0s(arrayListA0t2, new C187398ri(4)));
            }
            this.A01 = immutableListA00;
        }
        return immutableListA00;
    }

    public final void A01() {
        C179938d4 c179938d4 = this.A00;
        if (c179938d4 != null) {
            C09U c09uA00 = C09T.A00(InterfaceC1518878t.A00(c179938d4));
            while (c09uA00.hasNext()) {
                String str = (String) c09uA00.next();
                C24750yX.A0F(str);
                if (AbstractC180488eH.A00(c179938d4, str, this.A02)) {
                    c179938d4.A00.A00.CFu(str);
                }
                c179938d4.A00.A00.CFv(str);
            }
        }
    }

    public final void A02(C180058dK c180058dK) {
        C179938d4 c179938d4 = this.A00;
        if (c179938d4 != null) {
            String str = c180058dK.A06;
            if (AbstractC180488eH.A00(c179938d4, str, this.A02)) {
                c179938d4.A00.A00.Buo(str);
            }
        }
    }

    public final boolean A03() {
        C179938d4 c179938d4 = this.A00;
        if (c179938d4 == null) {
            return false;
        }
        for (String str : c179938d4.A00.A00.B1f()) {
            if (str == null) {
                C24750yX.A0F(str);
            }
            if (AbstractC180488eH.A00(c179938d4, str, this.A02)) {
                return true;
            }
        }
        return false;
    }
}
