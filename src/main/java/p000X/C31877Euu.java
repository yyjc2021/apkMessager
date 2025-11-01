package p000X;

import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Euu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31877Euu extends AbstractC88894Cm {
    public C41681s6 A00;
    public C31989Ewt A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2O(ImmutableList immutableList) {
        if (immutableList != null) {
            C31989Ewt c31989Ewt = this.A01;
            List listA0t = c31989Ewt.A02;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c31989Ewt.A02 = listA0t;
            }
            listA0t.add(immutableList);
        }
    }
}
