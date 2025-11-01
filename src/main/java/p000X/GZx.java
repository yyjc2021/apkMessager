package p000X;

import android.content.Context;
import android.content.Intent;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GZx implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f1777$t;
    public final Object A00;

    public GZx(Object obj, int i) {
        this.f1777$t = i;
        this.A00 = obj;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        if (this.f1777$t == 0) {
            EO9 eo9 = (EO9) this.A00;
            FbUserSession fbUserSession = eo9.A00;
            boolean zA1X = C18N.A1X(C1CO.A08(), 36322538422291532L);
            boolean zA1Y = AbstractC93754aD.A1Y(eo9.A04);
            if (zA1X && zA1Y) {
                Context context = eo9.getContext();
                C24750yX.A0C(context);
                HXU.A00(context);
                Context context2 = eo9.getContext();
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(0);
                mapA0w.put("hide_navbar", false);
                C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
                HashMap mapA01 = C3K5.A01(mapA0w);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w4.putAll(mapA0w3);
                L7Y.A02(context2, c49946O5f, "com.bloks.www.messenger.bloks.contact_management", arrayListA0t, mapA0w4, mapA0w2, mapA01);
            } else {
                ((MXD) eo9.A01.get()).A00();
            }
            C35291fi c35291fi = (C35291fi) eo9.A03.get();
            if (EPh.A00 == null) {
                synchronized (EPh.class) {
                    if (EPh.A00 == null) {
                        EPh.A00 = new EPh(c35291fi);
                    }
                }
            }
            EPh ePh = EPh.A00;
            C2R7 c2r7A0H = ECF.A0H("click");
            c2r7A0H.A0E("pigeon_reserved_keyword_module", "orca_neue_pref");
            c2r7A0H.A0E("pigeon_reserved_keyword_obj_type", "button");
            c2r7A0H.A0E(C18M.A00(15), ((C24S) eo9.A02.get()).A00(eo9.getContext()));
            c2r7A0H.A0E("pigeon_reserved_keyword_obj_id", "orca_preferences_manage_contacts_clicked");
            ePh.A03(c2r7A0H);
            ((C32965Fg9) AbstractC29061Hl.A06(fbUserSession, 99070)).A01(100);
            return true;
        }
        ReqContext reqContextA04 = C03H.A04(EOA.__redex_internal_original_name, 0);
        EOA eoa = (EOA) this.A00;
        try {
            Intent intentA0E = C18N.A0E(eoa.getContext(), NeueNuxActivity.class);
            intentA0E.setFlags(131072);
            intentA0E.putExtra("flow_param", AbstractC44809L6o.A00(381));
            C18O.A0M().A0B(eoa.getContext(), intentA0E);
            ((C32965Fg9) AbstractC165617oR.A0m(eoa.A01, C1BN.A03(), 99070)).A01(1);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            return true;
        } finally {
        }
    }
}
