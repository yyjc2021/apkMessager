package p000X;

import com.facebook.messaging.business.plugins.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ABT implements EA4 {
    public final /* synthetic */ IceBreakerReEngagementDataLoad A00;
    public final /* synthetic */ String A01;

    public ABT(IceBreakerReEngagementDataLoad iceBreakerReEngagementDataLoad, String str) {
        this.A00 = iceBreakerReEngagementDataLoad;
        this.A01 = str;
    }

    @Override // p000X.EA4
    public void C4R() {
    }

    @Override // p000X.EA4
    public void CD1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.EA4
    public void CXm(C99H c99h) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C58462jc c58462jc = (C58462jc) c99h.A0T(C58462jc.class, -370149678);
        if (c58462jc != null) {
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c58462jc.A1F());
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) c58462jc.A1G());
            C24750yX.A0F(immutableListCopyOf);
            C24750yX.A0F(immutableListCopyOf2);
            boolean z = false;
            if (!immutableListCopyOf.isEmpty() && immutableListCopyOf.size() == immutableListCopyOf2.size()) {
                int size = immutableListCopyOf.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        z = true;
                        break;
                    }
                    HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListCopyOf, i);
                    HT4 ht4A0G2 = AbstractC165607oQ.A0G(immutableListCopyOf2, i);
                    if (ht4A0G.A0t(-786701938) == null || ht4A0G.A0t(-303550220) == null || !C24750yX.areEqual(ht4A0G.A0t(-303550220), ht4A0G2.A0t(1851392783))) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            int i2 = 0;
            for (int i3 = 0; i3 < immutableListCopyOf.size() && i2 < 4; i3++) {
                HT4 ht4A0G3 = AbstractC165607oQ.A0G(immutableListCopyOf, i3);
                String strA0t = ht4A0G3.A0t(-303550220);
                String strA0t2 = ht4A0G3.A0t(-872779225);
                if (strA0t != null && strA0t.length() != 0 && strA0t2 != null && strA0t2.length() != 0) {
                    C8Y3 c8y3 = new C8Y3();
                    c8y3.A0B = strA0t;
                    c8y3.A0A = strA0t2;
                    c8y3.A02 = C8Y2.TEXT;
                    c8y3.A03 = C8Y4.DEFAULT_QUICK_REPLY;
                    c8y3.A0D = c58462jc.getBooleanValue(-1015661335);
                    if (z) {
                        c8y3.A00 = AbstractC121895oX.A00((C121885oW) immutableListCopyOf2.get(i3));
                    }
                    builderA0x.add((Object) new QuickReplyItem(c8y3));
                    i2++;
                }
            }
            C180548eO c180548eO = this.A00.A05;
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            String str = this.A01;
            boolean z2 = !c99h.getBooleanValue(-76871022);
            C182978jK c182978jK = new C182978jK();
            c182978jK.A00 = immutableListA01;
            c182978jK.A01 = str;
            c182978jK.A02 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c180548eO.A02(c182978jK);
        }
    }
}
