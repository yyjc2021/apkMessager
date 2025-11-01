package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.EditDisplayNameResult;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.user.model.Name;

/* loaded from: classes7.dex */
public final class HDD implements Runnable {
    public static final String __redex_internal_original_name = "ChangeDisplayNameSettingsFragment$submitNameChange$1";
    public final /* synthetic */ ChangeDisplayNameSettingsFragment A00;
    public final /* synthetic */ Name A01;

    public HDD(ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment, Name name) {
        this.A00 = changeDisplayNameSettingsFragment;
        this.A01 = name;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = this.A00;
        C32913Feg c32913Feg = changeDisplayNameSettingsFragment.A08;
        if (c32913Feg == null) {
            C24750yX.A0O("changeNameMutationHandler");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = changeDisplayNameSettingsFragment.A02;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        EditDisplayNameResult editDisplayNameResultA00 = c32913Feg.A00(fbUserSession, this.A01);
        C1CP c1cpA0j = ECH.A0j(C18P.A0Y());
        c1cpA0j.A0S = new Name(editDisplayNameResultA00.A00, editDisplayNameResultA00.A01, null);
        ((C44T) C273418w.A0D(changeDisplayNameSettingsFragment.A0C)).Ctl(ECF.A11(c1cpA0j));
    }
}
