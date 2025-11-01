package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GQC {
    public static final FLD A03 = FLD.A05;
    public final C0M4 A00 = C271818c.A00(65723);
    public final C0M4 A01 = C271818c.A00(99932);
    public final C0M4 A02 = C271818c.A00(99863);

    public static Intent A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, FLD fld, Boolean bool) {
        HRX hrx = (HRX) AbstractC272018e.A05(99865);
        AbstractC272018e.A05(99862);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        boolean zBooleanValue = bool.booleanValue();
        boolean zA0V = C24750yX.A0V(fbUserSession, fld);
        GLM glm = new GLM();
        glm.A03(fld);
        glm.A0J = zA0V;
        glm.A0L = zA0V;
        glm.A00 = threadKey;
        glm.A02(2132027066);
        glm.A01(2132027067);
        glm.A0T = threadKey.A14();
        glm.A0P = zBooleanValue;
        return hrx.B3A(context, new M4OmnipickerParam(glm), immutableListM410of);
    }

    public void A01(Context context, AbstractC10740Re abstractC10740Re, FbUserSession fbUserSession, ThreadKey threadKey, FLD fld) {
        if (threadKey.A11()) {
            C32144Ezk c32144Ezk = (C32144Ezk) this.A01.get();
            c32144Ezk.A02(AbstractC93744aC.A0O(c32144Ezk.A00), "act_adding_user_to_group");
        }
        C35291fi c35291fi = (C35291fi) this.A00.get();
        if (C30474EPc.A00 == null) {
            synchronized (C30474EPc.class) {
                if (C30474EPc.A00 == null) {
                    C30474EPc.A00 = new C30474EPc(c35291fi);
                }
            }
        }
        C30474EPc c30474EPc = C30474EPc.A00;
        C2R7 c2r7A0H = ECF.A0H("click");
        c2r7A0H.A0E("pigeon_reserved_keyword_obj_type", "button");
        c2r7A0H.A0E("pigeon_reserved_keyword_obj_id", "add_person");
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "GroupContactCard");
        c2r7A0H.A0A(threadKey, "thread_key");
        c30474EPc.A03(c2r7A0H);
        if (abstractC10740Re != null) {
            G9S g9s = (G9S) this.A02.get();
            if (threadKey.A1L() && C18N.A1X((C4A5) C273418w.A0D(g9s.A00), 72341431246723987L)) {
                abstractC10740Re.A01(A00(context, fbUserSession, threadKey, fld, true));
                return;
            }
        }
        Intent intentA00 = A00(context, fbUserSession, threadKey, fld, C18N.A0g());
        intentA00.setFlags(268435456);
        AbstractC10200Or.A09(context, intentA00);
    }
}
