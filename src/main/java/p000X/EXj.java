package p000X;

import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class EXj extends C36821iQ {

    /* renamed from: $t */
    public final int f1712$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EXj(int i, Object obj, Object obj2, Object obj3) {
        this.f1712$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        if (1 - this.f1712$t == 0) {
            C18960nH.A0N(C34667GdL.__redex_internal_original_name, "Failed to load group thread: %s", obj2);
            ECH.A1W(this.A01);
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        if (this.f1712$t != 0) {
            ThreadKey threadKeyA00 = ((C32842Fd9) obj2).A00();
            Object obj3 = this.A01;
            if (threadKeyA00 != null) {
                ECF.A1Z(obj3, threadKeyA00);
                return;
            }
            C34667GdL c34667GdL = (C34667GdL) this.A00;
            ImmutableList immutableList = (ImmutableList) this.A02;
            C51X c51x = (C51X) C272118f.A01(68224);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ((AbstractC62992t9) obj3).setFuture(ECI.A0o(c34667GdL.A04, ECW.A00(c34667GdL, 59), ((GDZ) c34667GdL.A02.get()).A01(c34667GdL.A01, new CreateCustomizableGroupParams(null, null, null, null, null, null, null, null, null, immutableList, null, null, null, null, null, null, null, null, ECJ.A0m(immutableList, "participants", hashSetA0x, hashSetA0x), c51x.A02(), false, false, false, false), false)));
            return;
        }
        C58462jc c58462jc = (C58462jc) obj2;
        C24750yX.A0G(c58462jc, 1);
        C32780Fbb c32780Fbb = (C32780Fbb) AbstractC29061Hl.A06(((MessengerKidsProfileSetting) this.A02).A01, 99063);
        C58462jc c58462jc2 = c32780Fbb.A02;
        c32780Fbb.A03 = c58462jc2;
        c32780Fbb.A02 = c58462jc;
        if (c58462jc2 != null) {
            ArrayList arrayListA01 = GKS.A01(c58462jc2);
            if (GKS.A01(c58462jc).size() != arrayListA01.size() || (!C18N.A0y(arrayListA01).equals(C18N.A0y(r2)))) {
                c32780Fbb.A04 = GKS.A01(c58462jc);
                ((InterfaceC36308HNj) this.A01).DJE();
            }
        }
    }
}
