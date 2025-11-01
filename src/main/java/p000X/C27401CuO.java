package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;

/* renamed from: X.CuO */
/* loaded from: classes6.dex */
public final class C27401CuO {
    public void A00(C0X0 c0x0, EnumC131656Hr enumC131656Hr, FbUserSession fbUserSession, ThreadKey threadKey, User user) {
        AbstractC93764aE.A13(fbUserSession, c0x0, user);
        C24750yX.A0G(enumC131656Hr, 4);
        C22583Ao2 c22583Ao2 = (C22583Ao2) AbstractC272018e.A05(82505);
        long jA0B = AbstractC22358AkJ.A0B(user);
        String strA0z = threadKey != null ? threadKey.A0z() : null;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c22583Ao2.A00), "messenger_friending_event");
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC22360AkL.A14(C2KN.A0B, c23278B0k);
            c23278B0k.A01(enumC131656Hr, "entry_point");
            C23282B0o c23282B0o = new C23282B0o();
            c23282B0o.A06("id", Long.valueOf(jA0B));
            C23281B0n c23281B0n = new C23281B0n();
            c23281B0n.A07("id", strA0z);
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22352AkD.A1A(C2KS.A0I, c23280B0m);
            c23280B0m.A02(c23282B0o, "user");
            c23280B0m.A02(c23281B0n, "message_thread");
            AbstractC22362AkN.A1F(c23278B0k, c23280B0m, c62112rgA0A);
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("user_object", user);
        bundleA0G.putParcelable("thread_key", threadKey);
        bundleA0G.putString("entry_point", enumC131656Hr.toString());
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = new ImmersiveProfileBottomSheetFragment();
        immersiveProfileBottomSheetFragment.setArguments(bundleA0G);
        if (c0x0.A1S()) {
            return;
        }
        immersiveProfileBottomSheetFragment.A0x(c0x0, "ImmersiveProfileBottomSheetFragment");
    }
}
