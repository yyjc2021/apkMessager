package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class GAN {
    public final C273418w A00 = C273318u.A00(100080);
    public final C273418w A02 = AbstractC165607oQ.A0N();
    public final C273418w A01 = C273318u.A00(100081);

    public final void A00(C0X0 c0x0, FbUserSession fbUserSession, EnumC28011By enumC28011By, InterfaceC36376HQb interfaceC36376HQb, ImmutableList immutableList, String str, int i, boolean z) throws JSONException {
        AbstractC93764aE.A13(fbUserSession, immutableList, c0x0);
        C24750yX.A0G(enumC28011By, 4);
        int size = immutableList.size();
        C0M4 c0m4 = this.A02.A00;
        String strA0r = AbstractC22360AkL.A0r((Resources) c0m4.get(), size, R.plurals._name_removed__res_0x7f12007e);
        C24750yX.A0C(strA0r);
        C34103G5k c34103G5k = new C34103G5k(immutableList, null, null, null, null, AbstractC93744aC.A0k((Resources) c0m4.get(), 2132025930), null, null, AbstractC93744aC.A0k((Resources) c0m4.get(), 2132025932), null, strA0r);
        C39A c39a = z ? C39A.NOTIFICATIONS : C39A.SETTINGS;
        GQQ gqq = (GQQ) C273418w.A0D(this.A00);
        ImmutableList immutableList2 = c34103G5k.A00;
        C24750yX.A0G(immutableList2, 0);
        GQQ.A01(enumC28011By, gqq, immutableList2, C18M.A00(1576), str);
        String strA0i = C18P.A0i();
        ((EN0) C273418w.A0D(this.A01)).A02(c39a, enumC28011By, strA0i, 4, immutableList2.size(), i);
        DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(c34103G5k);
        deleteThreadDialogFragmentA00.A05 = new GnZ(c39a, fbUserSession, enumC28011By, interfaceC36376HQb, c34103G5k, this, strA0i, str, i);
        deleteThreadDialogFragmentA00.A0x(c0x0, "delete_thread_dialog");
    }
}
