package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.User;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class Gk0 implements U9U {

    /* renamed from: $t */
    public final int f1850$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public Gk0(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1850$t = i;
        this.A00 = obj5;
        this.A01 = obj;
        this.A02 = obj4;
        this.A04 = obj3;
        this.A03 = obj2;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
        if (this.f1850$t == 0) {
            C24750yX.A0G(th, 0);
            GIQ giq = (GIQ) this.A03;
            ThreadSummary threadSummary = (ThreadSummary) this.A04;
            int iA03 = C18O.A03(threadSummary.A0i);
            GIQ.A00(giq, iA03);
            C273418w.A0C(giq.A01).markerEnd(5512986, iA03, (short) 3);
            C18960nH.A0R("OpenChatHeadsMenuItemImplementation", th, "Failed to load users and show warnings");
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            ((C48192Aj) C272118f.A01(67856)).A04((C0X0) this.A02, fbUserSession, threadSummary);
        }
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.f1850$t != 0) {
            User user = (User) obj;
            C32777FbY c32777FbY = (C32777FbY) this.A00;
            C0M4 c0m4 = c32777FbY.A00;
            c0m4.get();
            Context context = (Context) this.A01;
            FFv fFvA01 = C34395GLy.A01(context);
            MenuItemC42184Jz3 menuItemC42184Jz3Add = fFvA01.add(2132020757);
            menuItemC42184Jz3Add.A02(C01892.msgr_ic_message);
            menuItemC42184Jz3Add.A04 = new DEg(this, user, 0);
            if (!((C1YA) this.A04).A00() && !user.A05 && !user.A2E) {
                MenuItemC42184Jz3 menuItemC42184Jz3Add2 = fFvA01.add(2132035311);
                c32777FbY.A01.get();
                menuItemC42184Jz3Add2.A02(C01892.msgr_ic_facebook);
                menuItemC42184Jz3Add2.A04 = new Ga3(this, user);
            }
            c0m4.get();
            C34395GLy.A00(context, fFvA01).show();
            return;
        }
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        GIQ giq = (GIQ) this.A03;
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        ThreadSummary threadSummary = (ThreadSummary) this.A04;
        int iA03 = C18O.A03(threadSummary.A0i);
        GIQ.A00(giq, iA03);
        C273418w.A0C(giq.A01).markerEnd(5512986, iA03, (short) 2);
        ArrayList arrayListA1R = AnonymousClass177.A1R(abstractCollection);
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            C24750yX.A0F(userA0Z);
            C24750yX.A0G(userA0Z, 0);
            ParticipantInfo participantInfo = new ParticipantInfo(userA0Z);
            C2ME c2me = new C2ME();
            c2me.A05 = participantInfo;
            ECG.A1I(c2me, arrayListA1R);
        }
        Context context2 = (Context) this.A00;
        C0X0 c0x0 = (C0X0) this.A02;
        if (AbstractC134076Rg.A00(context2, fbUserSession, threadSummary)) {
            ((C35509GtY) AbstractC272018e.A05(98533)).A01(context2, c0x0, fbUserSession, threadSummary, 4);
        } else if (((C1722582r) AbstractC272018e.A05(67542)).A01(fbUserSession, threadSummary)) {
            AbstractC22355AkG.A0H(631).A16(context2, c0x0, fbUserSession, threadSummary, new C32228F6h(context2, c0x0, fbUserSession, threadSummary)).A00(true);
        } else {
            ((C48192Aj) C272118f.A01(67856)).A04(c0x0, fbUserSession, threadSummary);
        }
    }
}
