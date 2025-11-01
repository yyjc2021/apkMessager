package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.CeY */
/* loaded from: classes6.dex */
public abstract class AbstractC26499CeY {
    public static final DialogC39082Ift A00(Context context, MigColorScheme migColorScheme, ImmutableList immutableList, String str, String str2, List list, boolean z) {
        C18O.A1N(context, 0, migColorScheme);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C25395Bvv c25395Bvv = new C25395Bvv();
        C24026BXz c24026BXz = new C24026BXz(c25395Bvv, c41681s6A0L, 0, 0);
        c24026BXz.A03 = new String[]{"actionListItems", "fbUserSession", "subtitle", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24026BXz.A02 = bitSetA1D;
        c24026BXz.A01 = c25395Bvv;
        c24026BXz.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25395Bvv.A00 = fbUserSessionA08;
        bitSetA1D.set(1);
        c25395Bvv.A04 = str;
        bitSetA1D.set(3);
        c25395Bvv.A03 = str2;
        bitSetA1D.set(2);
        c25395Bvv.A02 = immutableList;
        bitSetA1D.set(0);
        c25395Bvv.A01 = migColorScheme;
        if (list != null && !list.isEmpty()) {
            c24026BXz.A01.A05 = list;
        }
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context, 0);
        dialogC39082Ift.A09(K61.A00);
        dialogC39082Ift.A0B(false);
        if (!z) {
            dialogC39082Ift.setCancelable(false);
            dialogC39082Ift.setCanceledOnTouchOutside(false);
        }
        dialogC39082Ift.A06 = null;
        AbstractC88894Cm.A05(c24026BXz.A02, c24026BXz.A03, 4);
        c24026BXz.A0D();
        dialogC39082Ift.setContentView(LithoView.A04(c41681s6A0L, ComponentTree.A01(c24026BXz.A01, c41681s6A0L).A00()));
        return dialogC39082Ift;
    }
}
