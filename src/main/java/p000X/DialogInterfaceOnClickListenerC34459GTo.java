package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.ParseException;
import java.util.List;

/* renamed from: X.GTo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34459GTo implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1765$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final boolean A07;

    public DialogInterfaceOnClickListenerC34459GTo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, int i, boolean z) {
        this.f1765$t = i;
        this.A05 = obj5;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A04 = obj6;
        this.A03 = obj4;
        this.A06 = str;
        this.A07 = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws ParseException {
        switch (this.f1765$t) {
            case 0:
                GS6 gs6 = (GS6) this.A05;
                GS6.A02((Context) this.A00, (C0X0) this.A02, (FbUserSession) this.A01, (InterfaceC36337HOm) this.A03, gs6, (ThreadSummary) this.A04, this.A06, this.A07);
                break;
            case 1:
                GS6 gs62 = (GS6) this.A05;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                C0X0 c0x0 = (C0X0) this.A02;
                ThreadSummary threadSummary = (ThreadSummary) this.A04;
                C33734Fuj c33734Fuj = (C33734Fuj) this.A03;
                String str = this.A06;
                if (this.A07) {
                    C273418w.A0G(gs62.A05);
                    C22369AkV.A05(C24750yX.areEqual(str, "thread_settings") ? CO7.A0U : CO7.A0M, null, ECI.A15("mute_level", "UNTIL_CHANGED"), 14, 114, 3);
                } else {
                    GS6.A03(gs62, threadSummary, "mute_chat_button", "channel_level_mute_all_notif", "leave_chat_options", str);
                }
                C35511Gta c35511GtaA00 = ((GCY) C273418w.A0D(gs62.A0A)).A00(C0RG.A0j);
                if (c35511GtaA00 != null) {
                    ((GRc) C273418w.A0D(gs62.A0B)).A05(fbUserSession, threadSummary.A0i, c35511GtaA00);
                    if (c33734Fuj != null) {
                        c33734Fuj.A00.A07.C13("close_button");
                    }
                    List listA0B = c0x0.A0U.A0B();
                    C24750yX.A0C(listA0B);
                    Fragment fragment = (Fragment) AbstractC12100Xa.A0X(listA0B);
                    if ((fragment != null ? fragment.getActivity() : null) == null) {
                        Object obj = threadSummary.A1s;
                        if (obj == null) {
                            obj = 2132019858;
                        }
                        AbstractC165607oQ.A1G(context, C18O.A0f(context, obj, 2132028960), 0);
                        break;
                    } else {
                        C93834aM c93834aM = (C93834aM) C273418w.A0D(gs62.A09);
                        View viewA0B = ECF.A0B(fragment.requireActivity());
                        C24750yX.A0C(viewA0B);
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(gs62.A02);
                        Object obj2 = threadSummary.A1s;
                        if (obj2 == null) {
                            obj2 = 2132019858;
                        }
                        c93834aM.A03(viewA0B, migColorSchemeA0o, AbstractC165627oS.A14(context, obj2, 2132028960));
                        break;
                    }
                }
                break;
        }
    }
}
