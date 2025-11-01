package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hu4 */
/* loaded from: classes8.dex */
public final class C37630Hu4 extends AbstractC52837PuG {
    public C40617JLl A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC52837PuG
    public void A01(int i) {
        C37744Hvw c37744Hvw = this.A00.A00.A06;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            ImmutableList immutableList = C37744Hvw.A00(c37744Hvw).A09;
            if (i < 0 || i >= immutableList.size()) {
                return;
            }
            AbstractC37745Hvx.A07(c37744Hvw, ((LiveLocationSharer) immutableList.get(i)).A04, "SHARER_SELECTED");
        }
    }
}
