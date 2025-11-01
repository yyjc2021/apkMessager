package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.6Uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134856Uh {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final InterfaceC164247lp A0A;
    public final InterfaceC164467mE A0B;
    public final InterfaceC165037nE A0C;
    public final InterfaceC163717ku A0D;
    public final InterfaceC162567iw A0E;
    public final InterfaceC1519378y A0F;
    public final C273418w A07 = C273518x.A00(131141);
    public final C273418w A08 = C273318u.A00(68278);
    public final C273418w A09 = C273318u.A00(148176);
    public final C273418w A06 = C273318u.A00(68400);

    public C134856Uh(Context context, FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A0F = interfaceC1519378y;
        this.A0B = interfaceC164467mE;
        this.A0D = interfaceC163717ku;
        this.A0C = interfaceC165037nE;
        this.A04 = C273318u.A01(context, 65790);
        this.A05 = C273318u.A01(context, 67068);
        C273418w c273418wA00 = C273318u.A00(174);
        this.A03 = c273418wA00;
        this.A02 = C273318u.A00(100163);
        this.A0A = new InterfaceC164247lp() { // from class: X.6Ui
            @Override // p000X.InterfaceC164247lp
            public void Bs1(User user) {
                C134856Uh c134856Uh = this.A00;
                InterfaceC162567iw interfaceC162567iw = c134856Uh.A0E;
                FbUserSession fbUserSession2 = c134856Uh.A01;
                interfaceC162567iw.DAk(c134856Uh.A0B.getContext(), fbUserSession2, user);
                InterfaceC1519378y interfaceC1519378y2 = c134856Uh.A0F;
                if (C2TH.A08(InterfaceC1519378y.A00(interfaceC1519378y2))) {
                    C272118f.A01(100340);
                    ThreadKey threadKeyBIw = interfaceC1519378y2.BIw();
                    C30185ECc.A06(fbUserSession2, threadKeyBIw != null ? Long.valueOf(threadKeyBIw.A04) : null, 13, AbstractC93734aB.A09(user.A17), ((C113355Tl) C273418w.A0D(c134856Uh.A02)).A09(InterfaceC1519378y.A00(interfaceC1519378y2)));
                }
            }

            @Override // p000X.InterfaceC164247lp
            public void CBT() {
                C22367AkT c22367AkTA0G = C18O.A0G();
                C134856Uh c134856Uh = this.A00;
                View view = c134856Uh.A0C.Api().mView;
                if (c22367AkTA0G == null || view == null) {
                    return;
                }
                c22367AkTA0G.A08(c134856Uh.A0B.getContext(), c134856Uh.A0D.BH4(), C2ON.A0R, AbstractC44921yC.A00(view), false, false);
            }

            @Override // p000X.InterfaceC164247lp
            public void CIP(User user) {
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                String strA00 = AbstractC165597oP.A00(752);
                C134856Uh c134856Uh = this.A00;
                InterfaceC1519378y interfaceC1519378y2 = c134856Uh.A0F;
                ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(interfaceC1519378y2.BIw(), immutableMap, strA00, "user_tile", false);
                C8VI c8vi = (C8VI) C273418w.A0D(c134856Uh.A04);
                FbUserSession fbUserSession2 = c134856Uh.A01;
                c8vi.A03(c134856Uh.A0B.getContext(), c134856Uh.A0D.getChildFragmentManager(), fbUserSession2, interfaceC1519378y2.BIw(), user, contextualProfileLoggingData);
                if (C2TH.A08(InterfaceC1519378y.A00(interfaceC1519378y2))) {
                    C272118f.A01(100340);
                    ThreadKey threadKeyBIw = interfaceC1519378y2.BIw();
                    C30185ECc.A08(fbUserSession2, threadKeyBIw != null ? Long.valueOf(threadKeyBIw.A04) : null, 13, AbstractC93734aB.A09(user.A17), ((C113355Tl) C273418w.A0D(c134856Uh.A02)).A09(InterfaceC1519378y.A00(interfaceC1519378y2)));
                }
            }
        };
        AbstractC272018e.A0F((C4MP) c273418wA00.A00.get());
        try {
            C6UI c6ui = new C6UI(interfaceC163717ku, interfaceC1519378y);
            AbstractC272018e.A0D();
            this.A0E = c6ui;
            C0M4 c0m4 = this.A08.A00;
            C134876Uj c134876Uj = (C134876Uj) c0m4.get();
            C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(this.A00, 49309);
            Resources resources = this.A0B.getContext().getResources();
            C24750yX.A0C(resources);
            C24750yX.A0G(c125865w9, 1);
            c134876Uj.A00 = new C134886Uk(resources, c125865w9);
            C134896Ul c134896Ul = (C134896Ul) this.A05.A00.get();
            C134876Uj c134876Uj2 = (C134876Uj) c0m4.get();
            InterfaceC164247lp interfaceC164247lp = this.A0A;
            C0X0 childFragmentManager = this.A0D.getChildFragmentManager();
            HO2 ho2 = new HO2() { // from class: X.6Uq
                @Override // p000X.HO2
                public final void DAf(ThreadKey threadKey, int i, boolean z) {
                    this.A00.A0C.CgB(i);
                }
            };
            c134896Ul.A04 = c134876Uj2;
            c134896Ul.A03 = interfaceC164247lp;
            c134896Ul.A00 = childFragmentManager;
            c134896Ul.A05 = ho2;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
