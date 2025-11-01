package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.groups.create.model.GroupCreationParams;

/* renamed from: X.FgT */
/* loaded from: classes7.dex */
public final class C32975FgT {
    public Context A00;
    public C1SJ A01;
    public FbUserSession A02;
    public C273418w A03;

    public final void A00(C2R7 c2r7) {
        c2r7.A0E("pigeon_reserved_keyword_module", "CreateGroupThreadDialogFragment");
        c2r7.A0E("sender_id", ((FbUserSessionImpl) this.A02).A00);
        C2R7.A01(c2r7);
        C35291fi c35291fiA08 = ECH.A08(this.A03);
        if (EPU.A00 == null) {
            synchronized (EPU.class) {
                if (EPU.A00 == null) {
                    EPU.A00 = new EPU(c35291fiA08);
                }
            }
        }
        EPU.A00.A03(c2r7);
    }

    public final void A01(GroupCreationParams groupCreationParams, int i) {
        C24750yX.A0G(groupCreationParams, 1);
        C06A c06aA0E = ECF.A0E(0);
        c06aA0E.put("has_photo", String.valueOf(AnonymousClass001.A1S(groupCreationParams.A06)));
        String str = groupCreationParams.A0A;
        if (str == null) {
            str = "";
        }
        c06aA0E.put("name", str);
        this.A01.A0E("CreateGroupThreadDialogFragment", "click", this.A00.getResources().getResourceEntryName(i), c06aA0E);
    }
}
