package p000X;

import android.view.View;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.ACv */
/* loaded from: classes5.dex */
public final class C21214ACv implements InterfaceC164457mD {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C134826Ue A01;
    public final /* synthetic */ C181488gO A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C21214ACv(View view, C134826Ue c134826Ue, C181488gO c181488gO, Integer num, boolean z, boolean z2) {
        this.A04 = z;
        this.A05 = z2;
        this.A01 = c134826Ue;
        this.A03 = num;
        this.A02 = c181488gO;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC164457mD
    public void C0c() {
        if (this.A04) {
            if (!this.A05) {
                C134826Ue c134826Ue = this.A01;
                c134826Ue.A02 = new AQV(c134826Ue);
            }
            C134826Ue c134826Ue2 = this.A01;
            C273418w.A07(c134826Ue2.A05).A04(new AQW(c134826Ue2));
        }
        C134826Ue c134826Ue3 = this.A01;
        Iterator it = ((C207129s5) c134826Ue3.A0D.get()).A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onHighlightChanged");
        }
        c134826Ue3.A01 = null;
        c134826Ue3.A00 = null;
        c134826Ue3.A0A.DCX(false);
        if (this.A03 == C0RG.A01) {
            InterfaceC165037nE interfaceC165037nE = c134826Ue3.A08;
            Message message = this.A02.A03;
            interfaceC165037nE.DAL(new C6CV(message.A1f, message.A1q));
        }
    }

    @Override // p000X.InterfaceC164457mD
    public void C1E() {
        C134826Ue c134826Ue = this.A01;
        C6TO c6toAzF = c134826Ue.A0B.AzF();
        if (c6toAzF != null) {
            c6toAzF.A00 = C6CV.A02;
        }
        c134826Ue.A08.DIP(c134826Ue.A0C.BBL(), null);
        CX0();
    }

    @Override // p000X.InterfaceC164457mD
    public void CX0() {
        if (this.A05) {
            this.A01.A0A.DCX(false);
        }
    }

    @Override // p000X.InterfaceC164457mD
    public void D3q(String str) {
        C8Z7 c8z7 = this.A02.A06;
        Integer num = C0RG.A00;
        ImmutableList immutableList = C2A7.A06;
        UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
        if (userKey == null) {
            C2N6.A07(userKey, "userKey");
            throw C0RU.createAndThrow();
        }
        ReactionMetaData reactionMetaData = new ReactionMetaData(userKey, num, 0L, str);
        synchronized (c8z7) {
            c8z7.A01 = reactionMetaData;
        }
    }
}
