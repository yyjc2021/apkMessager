package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.AuU */
/* loaded from: classes6.dex */
public final class C22957AuU extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22945AuI A01;

    public static C22945AuI A06(C22957AuU c22957AuU) {
        c22957AuU.A0D();
        C22945AuI c22945AuI = c22957AuU.A01;
        C24750yX.A0C(c22945AuI);
        return c22945AuI;
    }

    public static void A07(C22957AuU c22957AuU, ImmutableList.Builder builder) {
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        c22957AuU.A2O(immutableListBuild);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        A0D();
        return this.A01;
    }

    public void A2O(ImmutableList immutableList) {
        if (immutableList != null) {
            C22945AuI c22945AuI = this.A01;
            List listA0t = c22945AuI.A03;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c22945AuI.A03 = listA0t;
            }
            listA0t.add(immutableList);
        }
    }

    public void A2P(List list) {
        if (list != null) {
            C22945AuI c22945AuI = this.A01;
            if (c22945AuI.A03.isEmpty()) {
                c22945AuI.A03 = list;
            } else {
                c22945AuI.A03.addAll(list);
            }
        }
    }
}
