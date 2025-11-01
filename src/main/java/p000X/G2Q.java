package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G2Q {
    public C1Ae A00;
    public C273418w A01;
    public MigColorScheme A02;

    public static final void A00(Context context, FbUserSession fbUserSession, G2Q g2q, HNJ hnj, ImmutableList.Builder builder, String str, int i) {
        C47696Mmg c47696Mmg = (C47696Mmg) C1Y5.A00("com_facebook_messaging_nativepagereply_plugins_interfaces_toolstabiteminterface_ToolsTabItemInterfaceSpec", str, new Object[]{context, fbUserSession, hnj, g2q.A02, C273418w.A0D(g2q.A01)});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListAKp = c47696Mmg.A00.AKp();
        C24750yX.A0F(arrayListAKp);
        if (arrayListAKp.isEmpty()) {
            return;
        }
        C27789D4g c27789D4g = new C27789D4g();
        c27789D4g.A06 = C18N.A0t(context, i);
        c27789D4g.A03 = g2q.A02;
        builder.add(c27789D4g.A01());
        builder.addAll(arrayListAKp);
    }
}
