package p000X;

import android.os.Bundle;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GmR implements InterfaceC36297HMy {
    public final /* synthetic */ G9Y A00;

    public GmR(G9Y g9y) {
        this.A00 = g9y;
    }

    @Override // p000X.InterfaceC36297HMy
    public void DKD(Bundle bundle) {
        String string;
        C24750yX.A0G(bundle, 0);
        String string2 = bundle.getString("thread_id");
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("item_type")) == null || string.length() == 0) {
            C0NH c0nhA06 = C273418w.A06(this.A00.A00);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("event=");
            sbA0k.append("story_interactive_item");
            sbA0k.append("\n");
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                boolean zEquals = AbstractC50862Ofx.A00(47).equals(strA0h);
                sbA0k.append("  ");
                sbA0k.append(strA0h);
                if (zEquals) {
                    sbA0k.append("=>");
                    sbA0k.append("(omitted for printout)");
                } else {
                    sbA0k.append("=>");
                    sbA0k.append(bundle.get(strA0h));
                }
                sbA0k.append("\n");
            }
            c0nhA06.DBR("InteractiveItemLogger", AbstractC10760Rg.A0Z("Validation failed: ", C24750yX.A03(sbA0k)));
        }
    }
}
