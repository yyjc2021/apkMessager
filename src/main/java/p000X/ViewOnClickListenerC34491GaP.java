package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsrow.RestrictThreadSettingsRow;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;

/* renamed from: X.GaP */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34491GaP implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1792$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;

    public ViewOnClickListenerC34491GaP(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        this.f1792$t = i;
        this.A02 = obj6;
        this.A01 = obj2;
        this.A00 = obj;
        this.A04 = obj4;
        this.A05 = obj5;
        this.A06 = z;
        this.A03 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00bd  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        switch (this.f1792$t) {
            case 0:
                iA05 = C0DX.A05(63879095);
                C8V9.A07((C41681s6) this.A00, (ThreadKey) this.A04, (User) this.A03, (C0X0) this.A02, (C8VC) this.A05, this.A06, (FbUserSession) this.A01, view);
                i = 1451578358;
                break;
            case 1:
                iA05 = C0DX.A05(1285532081);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C41681s6 c41681s6 = (C41681s6) this.A00;
                Object obj = this.A04;
                User user = (User) this.A05;
                C0X0 c0x0 = (C0X0) this.A02;
                InterfaceC30148EAi interfaceC30148EAi = (InterfaceC30148EAi) this.A03;
                boolean z = this.A06;
                C271918d c271918dA00 = C271918d.A00(82533);
                Context contextA00 = C41681s6.A00(c41681s6);
                C27801Bb c27801BbA0U = ECF.A0U(contextA00, 100128);
                String str = user.A17;
                C21209ACq c21209ACq = new C21209ACq(c41681s6, 0);
                C35249Goi c35249Goi = new C35249Goi(c41681s6);
                ((C34218GDb) c27801BbA0U.get()).A03(null, null, null, str, "one_on_one_null_thread");
                if (C1CQ.CAN_REQUEST == obj) {
                    ((C34218GDb) c27801BbA0U.get()).A01(fbUserSession, "ADD_FRIEND");
                    C273418w.A0G(C196949Pn.A0A);
                    boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36321408848381483L);
                    DAU dau = (DAU) c271918dA00.get();
                    String string = Pj5.A03.toString();
                    C2KN c2kn = C2KN.A0W;
                    C2KO c2ko = C2KO.A1H;
                    if (zA1X) {
                        dau.A05(contextA00, c2kn, c2ko, fbUserSession, c35249Goi, c21209ACq, interfaceC30148EAi, user, string, z);
                    } else {
                        dau.A07(contextA00, c2kn, c2ko, fbUserSession, c21209ACq, interfaceC30148EAi, user, string, z);
                    }
                } else if (C1CQ.OUTGOING_REQUEST == obj) {
                    C273418w.A0G(C196949Pn.A0A);
                    boolean zA1X2 = C18N.A1X(C1CO.A0A(fbUserSession), 36321408848381483L);
                    DAU dau2 = (DAU) c271918dA00.get();
                    String string2 = Pj5.A03.toString();
                    C2KN c2kn2 = C2KN.A0W;
                    C2KO c2ko2 = C2KO.A1H;
                    if (zA1X2) {
                        dau2.A04(contextA00, c2kn2, c2ko2, fbUserSession, c35249Goi, c21209ACq, interfaceC30148EAi, user, string2, z);
                    } else {
                        dau2.A06(contextA00, c2kn2, c2ko2, fbUserSession, c21209ACq, interfaceC30148EAi, user, string2, z);
                    }
                } else if (C1CQ.INCOMING_REQUEST == obj) {
                    ((C34218GDb) c27801BbA0U.get()).A01(fbUserSession, "RESPOND_FRIEND");
                    ((DAU) c271918dA00.get()).A08(c0x0, Pj5.A03, C2KN.A0W, C2KO.A1H, fbUserSession, c21209ACq, interfaceC30148EAi, user, (C34218GDb) c27801BbA0U.get(), z);
                } else if (C1CQ.ARE_FRIENDS == obj) {
                    DAU dau3 = (DAU) c271918dA00.get();
                    C24750yX.A0F(str);
                    long j = Long.parseLong(str);
                    c27801BbA0U.get();
                    dau3.A09(c0x0, C2KN.A0W, C2KO.A1H, fbUserSession, c21209ACq, j, z);
                }
                i = -308779788;
                break;
            case 2:
                iA05 = C0DX.A05(-41603569);
                C8V9.A07((C41681s6) this.A00, (ThreadKey) this.A04, (User) this.A03, (C0X0) this.A02, (C8VC) this.A05, this.A06, (FbUserSession) this.A01, view);
                i = -1363965626;
                break;
            default:
                iA05 = C0DX.A05(85012236);
                User user2 = (User) this.A02;
                if (user2 != null) {
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    Context context = (Context) this.A00;
                    ThreadKey threadKey = (ThreadKey) this.A04;
                    ThreadSummary threadSummary = (ThreadSummary) this.A05;
                    boolean z2 = this.A06;
                    C273418w c273418w = (C273418w) this.A03;
                    C24750yX.A0F(view);
                    GLK glk = (GLK) C273418w.A0D(c273418w);
                    AbstractC272018e.A05(101073);
                    if (C180958fI.A01()) {
                        FNA fna = FNA.A0c;
                        GBl gBl = (GBl) AbstractC272018e.A05(100604);
                        C27551CxK c27551CxK = new C27551CxK(context, fbUserSession2, threadKey, fna, gBl.A01(fbUserSession2, threadKey), null, AbstractC33444Fpj.A00(user2), threadSummary != null ? threadSummary.A1Y : null);
                        C24750yX.A0G(view, 0);
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                        if (interfaceC875145mA00.Baj()) {
                            c27551CxK.A00(null, interfaceC875145mA00);
                        }
                    } else {
                        AbstractC272018e.A05(82146);
                        if (!user2.A0r.A00(66)) {
                            if (((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC22356AkH.A0a(C28061Ce.A01, AbstractC28041Cc.A0B.A06("restrict/").A06("restrict_nux_shown"), fbUserSession2), false)) {
                                RestrictThreadSettingsRow.A01(threadKey, threadSummary, glk, user2, z2);
                            } else {
                                AbstractC272018e.A05(82147);
                                GGI.A00(view, new C35606Gvh(threadKey, threadSummary, glk, user2), user2);
                            }
                        }
                    }
                }
                i = -690139930;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
