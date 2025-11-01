package p000X;

import android.view.ViewStructure;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJ3 extends ViewStructure.HtmlInfo.Builder {
    public final List A00 = AnonymousClass001.A0t();

    @Override // android.view.ViewStructure.HtmlInfo.Builder
    public ViewStructure.HtmlInfo.Builder addAttribute(String str, String str2) {
        if (str != null) {
            List list = this.A00;
            if (str2 == null) {
                str2 = "";
            }
            list.add(AbstractC36435HSq.A0e(str, str2));
        }
        return this;
    }

    @Override // android.view.ViewStructure.HtmlInfo.Builder
    public ViewStructure.HtmlInfo build() {
        List list = this.A00;
        LJ4 lj4 = new LJ4();
        lj4.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lj4;
    }
}
