package p000X;

import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GnG implements HNF {
    public final /* synthetic */ C32165F3d A00;

    public GnG(C32165F3d c32165F3d) {
        this.A00 = c32165F3d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HNF
    public final void Bwi(FXx fXx) {
        C32165F3d c32165F3d = this.A00;
        c32165F3d.A05 = AbstractC22358AkJ.A1a(fXx.A01);
        c32165F3d.A03 = fXx.A02;
        ImmutableList immutableListA0c = fXx.A00;
        if (immutableListA0c == null) {
            immutableListA0c = C18N.A0c();
        }
        C33896Fxl c33896Fxl = c32165F3d.A02;
        if (c33896Fxl != null) {
            C32166F3e c32166F3e = c33896Fxl.A00;
            ImmutableList immutableList = c32166F3e.A05;
            ImmutableList.Builder builder = ImmutableList.builder();
            int i = 0;
            int i2 = 0;
            while (i < immutableList.size() && i2 < immutableListA0c.size()) {
                MessageSearchThreadModel messageSearchThreadModel = (MessageSearchThreadModel) immutableList.get(i);
                MessageSearchThreadModel messageSearchThreadModel2 = (MessageSearchThreadModel) immutableListA0c.get(i2);
                if (messageSearchThreadModel.A01 >= messageSearchThreadModel2.A01) {
                    builder.add((Object) messageSearchThreadModel);
                    i++;
                } else {
                    builder.add((Object) messageSearchThreadModel2);
                    i2++;
                }
            }
            while (i < immutableList.size()) {
                ECF.A1V(builder, immutableList, i);
                i++;
            }
            while (i2 < immutableListA0c.size()) {
                ECF.A1V(builder, immutableListA0c, i2);
                i2++;
            }
            c32166F3e.A09 = true;
            c32166F3e.A04(C1C4.A01(builder));
        }
    }
}
