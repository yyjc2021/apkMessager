package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import redex.C$StoreFenceHelper;

/* renamed from: X.8n1 */
/* loaded from: classes5.dex */
public final class C185018n1 {
    public Context A00;
    public DialogInterfaceC37358Hog A01;
    public ThreadKey A02;
    public C145066pr A03;
    public C197979Vu A04;
    public String A05;
    public String A06;

    /* JADX WARN: Removed duplicated region for block: B:109:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0154 A[PHI: r13
      0x0154: PHI (r13v4 boolean) = (r13v1 boolean), (r13v5 boolean) binds: [B:87:0x0152, B:85:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c2 A[PHI: r13
      0x01c2: PHI (r13v2 boolean) = (r13v1 boolean), (r13v4 boolean), (r13v4 boolean) binds: [B:87:0x0152, B:89:0x015b, B:93:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, C145066pr c145066pr) throws Resources.NotFoundException {
        String strA01;
        boolean z;
        boolean z2;
        boolean z3;
        C9A2 c9a2;
        ?? A0V = C24750yX.A0V(fbUserSession, context);
        this.A00 = context;
        ThreadKey threadKey = threadSummary.A0i;
        this.A02 = threadKey;
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C205849pd c205849pd = new C205849pd(this);
        C24750yX.A0G(migColorSchemeA0Y, 5);
        C197979Vu c197979Vu = new C197979Vu(context);
        c197979Vu.A03 = fbUserSession;
        c197979Vu.A0B = threadSummary;
        c197979Vu.A0C = c205849pd;
        c197979Vu.A0E = migColorSchemeA0Y;
        c197979Vu.A09 = AbstractC29061Hl.A02(fbUserSession, 16785);
        c197979Vu.A06 = C273318u.A00(49381);
        c197979Vu.A07 = C273518x.A00(65608);
        c197979Vu.A08 = C273318u.A01(context, 100106);
        c197979Vu.A05 = C273318u.A00(67836);
        c197979Vu.A04 = C273318u.A00(67833);
        if (ThreadKey.A0q(threadKey)) {
            UserKey userKeyA0R = ThreadKey.A0R(threadKey);
            if (userKeyA0R == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c197979Vu.A0F = userKeyA0R;
            ThreadParticipant threadParticipantA03 = C2P5.A03(threadSummary, userKeyA0R);
            if (threadParticipantA03 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c197979Vu.A0A = threadParticipantA03;
        } else {
            if (!ThreadKey.A0W(threadKey)) {
                throw AnonymousClass001.A0L("Only 1:1 Messenger threads are supported");
            }
            ThreadParticipant threadParticipantA08 = ((C2NJ) C1C7.A05(fbUserSession, 16774)).A08(threadSummary);
            if (threadParticipantA08 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c197979Vu.A0A = threadParticipantA08;
            c197979Vu.A0F = threadParticipantA08.A05.A0G;
        }
        c197979Vu.A0E(C01932._name_removed__res_0x7f1e0634);
        c197979Vu.A0G = (UserTileView) AbstractC07540Bh.A02(c197979Vu, R.id._name_removed__res_0x7f0b1808);
        c197979Vu.A02 = (TextView) AbstractC07540Bh.A02(c197979Vu, R.id._name_removed__res_0x7f0b1803);
        c197979Vu.A01 = (TextView) AbstractC07540Bh.A02(c197979Vu, R.id._name_removed__res_0x7f0b1802);
        c197979Vu.A00 = (ListView) AbstractC07540Bh.A02(c197979Vu, R.id._name_removed__res_0x7f0b1126);
        ((C126735xu) C273418w.A0D(c197979Vu.A08)).A02(threadSummary);
        C51282Os c51282Os = (C51282Os) C273418w.A0D(c197979Vu.A09);
        UserKey userKey = c197979Vu.A0F;
        C24750yX.A0G(c197979Vu.A0A, 0);
        C53512a1 c53512a1A01 = c51282Os.A01(userKey);
        C24750yX.A0C(c53512a1A01);
        c197979Vu.A0G.A03(c53512a1A01);
        TextView textView = c197979Vu.A02;
        textView.setText(C2NN.A01(c197979Vu.A0A));
        textView.setTextColor(c197979Vu.A0E.B7S());
        C46M c46m = (C46M) C273418w.A0D(c197979Vu.A07);
        UserKey userKey2 = c197979Vu.A0F;
        Long lAvK = c46m.AvK(userKey2);
        C56K c56kB6u = ((DefaultPresenceManager) ((C46M) C273418w.A0D(c197979Vu.A07))).B6u(userKey2, -1);
        C1517578f c1517578f = (C1517578f) C273418w.A0D(c197979Vu.A06);
        FbUserSession fbUserSession2 = c197979Vu.A03;
        Integer num = C0RG.A00;
        if (lAvK == null) {
            if (c56kB6u.A06 == num) {
                strA01 = c1517578f.A00.getResources().getString(2132030925);
            }
            c197979Vu.A01.setVisibility(8);
            ThreadParticipant threadParticipant = c197979Vu.A0A;
            C24750yX.A0G(threadParticipant, 0);
            z = threadParticipant.A05.A0N;
            if (!z) {
                z2 = true;
                if (!C18P.A1P(66155)) {
                    z2 = false;
                    if (!z) {
                        if (C18P.A1P(66156)) {
                            if (((C125315v5) C273418w.A0D(c197979Vu.A05)).A01(c197979Vu.A03, c197979Vu.A0B.A0i)) {
                                C273418w.A0G(c197979Vu.A04);
                                C1BN.A0A();
                                if (C18N.A1X(C1CO.A08(), 36313570532007273L)) {
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        }
                    }
                }
            }
            Context contextA0B = AbstractC93734aB.A0B(c197979Vu);
            MigColorScheme migColorScheme = c197979Vu.A0E;
            UserKey userKey3 = c197979Vu.A0F;
            C24750yX.A0J(migColorScheme, userKey3);
            C9A2 c9a22 = new C9A2(contextA0B, 0);
            c9a22.A00 = migColorScheme;
            c9a22.A01 = userKey3;
            c9a22.A03 = z2;
            c9a22.A02 = z3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c197979Vu.A0D = c9a22;
            ListView listView = c197979Vu.A00;
            listView.setAdapter((ListAdapter) c9a22);
            listView.setOnItemClickListener(new A8M(c197979Vu));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9a2 = c197979Vu.A0D;
            if (c9a2 == null) {
                C24750yX.A0O("phonePickerAdapter");
                throw C0RU.createAndThrow();
            }
            if (c9a2.getCount() >= A0V) {
                this.A06 = "inbox_cta";
                this.A05 = "inbox_cta_video";
                this.A03 = c145066pr;
                this.A04 = c197979Vu;
                AbstractC272018e.A05(68401);
                C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
                c23061AwO.A0I(c197979Vu);
                c23061AwO.A06(new DialogInterfaceOnCancelListenerC42076Jv4(this, 0));
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                this.A01 = dialogInterfaceC37358HogA0L;
                dialogInterfaceC37358HogA0L.show();
                return;
            }
            return;
        }
        long jLongValue = lAvK.longValue();
        Integer num2 = c56kB6u.A06;
        if (jLongValue > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (num2 == num) {
                jLongValue = System.currentTimeMillis();
            } else if (jCurrentTimeMillis > 345600000) {
                jLongValue = 0;
            }
            strA01 = c1517578f.A01(fbUserSession2, jLongValue);
        }
        ThreadParticipant threadParticipant2 = c197979Vu.A0A;
        C24750yX.A0G(threadParticipant2, 0);
        z = threadParticipant2.A05.A0N;
        if (!z) {
        }
        Context contextA0B2 = AbstractC93734aB.A0B(c197979Vu);
        MigColorScheme migColorScheme2 = c197979Vu.A0E;
        UserKey userKey32 = c197979Vu.A0F;
        C24750yX.A0J(migColorScheme2, userKey32);
        C9A2 c9a222 = new C9A2(contextA0B2, 0);
        c9a222.A00 = migColorScheme2;
        c9a222.A01 = userKey32;
        c9a222.A03 = z2;
        c9a222.A02 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197979Vu.A0D = c9a222;
        ListView listView2 = c197979Vu.A00;
        listView2.setAdapter((ListAdapter) c9a222);
        listView2.setOnItemClickListener(new A8M(c197979Vu));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9a2 = c197979Vu.A0D;
        if (c9a2 == null) {
        }
        if (strA01 == null || strA01.length() == 0) {
            c197979Vu.A01.setVisibility(8);
        } else {
            TextView textView2 = c197979Vu.A01;
            textView2.setText(strA01);
            textView2.setTextColor(c197979Vu.A0E.BCT());
        }
        ThreadParticipant threadParticipant22 = c197979Vu.A0A;
        C24750yX.A0G(threadParticipant22, 0);
        z = threadParticipant22.A05.A0N;
        if (!z) {
        }
        Context contextA0B22 = AbstractC93734aB.A0B(c197979Vu);
        MigColorScheme migColorScheme22 = c197979Vu.A0E;
        UserKey userKey322 = c197979Vu.A0F;
        C24750yX.A0J(migColorScheme22, userKey322);
        C9A2 c9a2222 = new C9A2(contextA0B22, 0);
        c9a2222.A00 = migColorScheme22;
        c9a2222.A01 = userKey322;
        c9a2222.A03 = z2;
        c9a2222.A02 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197979Vu.A0D = c9a2222;
        ListView listView22 = c197979Vu.A00;
        listView22.setAdapter((ListAdapter) c9a2222);
        listView22.setOnItemClickListener(new A8M(c197979Vu));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9a2 = c197979Vu.A0D;
        if (c9a2 == null) {
        }
    }
}
