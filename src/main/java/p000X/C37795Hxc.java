package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hxc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37795Hxc extends LL9 {
    public static final String __redex_internal_original_name = "WebsiteConnectionDialogFragment";
    public List A01 = AnonymousClass001.A0u(0);
    public Integer A00 = C0RG.A00;

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            return super.A0y(bundle);
        }
        LithoView lithoView = new LithoView(context);
        Integer num = this.A00;
        C24750yX.A0G(num, 2);
        IOQ ioq = new IOQ();
        ioq.A00 = context;
        ioq.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(ioq);
        String string = getString(R.string._name_removed__res_0x7f140038);
        C24750yX.A0C(string);
        DialogC37023HhI dialogC37023HhIA11 = A11(lithoView, string, false);
        return dialogC37023HhIA11 == null ? super.A0y(bundle) : dialogC37023HhIA11;
    }
}
