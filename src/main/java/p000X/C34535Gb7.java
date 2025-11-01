package p000X;

import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.user.model.User;

/* renamed from: X.Gb7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34535Gb7 implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f1805$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C34535Gb7(int i, Object obj, Object obj2, Object obj3) {
        this.f1805$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.f1805$t;
        Object obj = this.A01;
        if (i == 0) {
            C24750yX.A0F(menuItem);
            User user = (User) this.A02;
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            C24750yX.A0G(menuItem, 0);
            return C134896Ul.A02(menuItem, fbUserSession, ((C134936Up) obj).A00, user);
        }
        User user2 = (User) obj;
        C33967Fz1 c33967Fz1 = (C33967Fz1) this.A00;
        if (menuItem == null) {
            return false;
        }
        if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b0260) {
            if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b0261) {
                return false;
            }
            BlockMemberFragment.A08(c33967Fz1.A00, user2);
            return true;
        }
        BlockMemberFragment blockMemberFragment = c33967Fz1.A00;
        ThreadKey threadKey = blockMemberFragment.A03;
        if (threadKey == null) {
            return true;
        }
        C0X0 c0x0 = blockMemberFragment.mFragmentManager;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        AbstractC33246FmM.A00(user2, threadKey.A04).A0x(c0x0, "BanUserConfirmationFragment");
        return true;
    }
}
