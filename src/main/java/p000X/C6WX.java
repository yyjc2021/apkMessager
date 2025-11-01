package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;

/* renamed from: X.6WX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6WX {
    public final /* synthetic */ C6WT A00;

    public C6WX(C6WT c6wt) {
        this.A00 = c6wt;
    }

    public void A00() {
        C6XI c6xi;
        C6WT c6wt = this.A00;
        AbstractC93744aC.A17(c6wt.A03);
        ImmutableList immutableListA03 = c6wt.A03();
        if (immutableListA03.size() == 1) {
            c6wt.A05((C201569hP) C18N.A0p(immutableListA03));
            return;
        }
        if (immutableListA03.size() <= 1 || (c6xi = c6wt.A01) == null) {
            return;
        }
        EnumC32538FOo enumC32538FOo = EnumC32538FOo.A04;
        C6SR c6sr = c6xi.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        ((C135466Wr) c6sr.A2U.get()).A01(EDJ.A02(null, null, EnumC32436FKd.A04, enumC32538FOo, c6sr.A0g, null, null, -1, -1, 2132034507, false, false, true));
    }

    public void A01() {
        C6WT c6wt = this.A00;
        AbstractC93744aC.A17(c6wt.A03);
        if (c6wt.A03().size() == 1) {
            c6wt.A04((C201569hP) C18N.A0p(c6wt.A03()));
        }
    }

    public void A02(boolean z) {
        C6WT c6wt = this.A00;
        AbstractC93744aC.A17(c6wt.A03);
        if (z) {
            c6wt.A09.A00(C6WT.A01(c6wt, null), C0RG.A00);
        }
        Iterator itA10 = AnonymousClass001.A10(C6WT.A02(c6wt));
        while (itA10.hasNext()) {
            AnonymousClass001.A13(itA10).getValue();
        }
    }
}
