package p000X;

import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GnF implements HNE {
    public final /* synthetic */ C35418Gri A00;

    public GnF(C35418Gri c35418Gri) {
        this.A00 = c35418Gri;
    }

    @Override // p000X.HNE
    public final void Bwj(ImmutableList immutableList) {
        C35418Gri c35418Gri = this.A00;
        c35418Gri.A01 = C18O.A1U(immutableList.size(), 10);
        if (immutableList.isEmpty()) {
            return;
        }
        Long l = ((MessageSearchThreadModel) AbstractC12100Xa.A0W(immutableList)).A07;
        c35418Gri.A00 = l != null ? l.longValue() : Long.MAX_VALUE;
        c35418Gri.A02.DGA(immutableList);
    }
}
