package p000X;

import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DQ1 implements C45J {
    public final /* synthetic */ C23338B4i A00;
    public final /* synthetic */ Integer A01;

    public DQ1(C23338B4i c23338B4i, Integer num) {
        this.A00 = c23338B4i;
        this.A01 = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    @Override // p000X.C45J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Buc() {
        C23338B4i c23338B4i = this.A00;
        c23338B4i.A0M = true;
        C23338B4i.A05(c23338B4i);
        String str = "fbUserSession";
        if (c23338B4i.A00 < c23338B4i.A0I.size()) {
            C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c23338B4i.A0W);
            if (c23338B4i.A02 != null) {
                ArrayList arrayList = c23338B4i.A0I;
                List listSubList = arrayList.subList(c23338B4i.A00, arrayList.size());
                C24750yX.A0C(listSubList);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listSubList);
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    AbstractC22364AkP.A1C(arrayListA1R, it);
                }
                c34441GSb.A09(arrayListA1R, c23338B4i.A00);
                c23338B4i.A00 = c23338B4i.A0I.size();
                AbstractC272018e.A05(81953);
                if (c23338B4i.A02 != null) {
                    InterfaceC875145m interfaceC875145m = c23338B4i.A03;
                    if (interfaceC875145m == null) {
                        str = "contentViewManager";
                    } else {
                        ThreadKey threadKey = c23338B4i.A0C;
                        if (threadKey != null) {
                            CommunityExtraData communityExtraDataA1X = c23338B4i.A1X();
                            String str2 = communityExtraDataA1X != null ? communityExtraDataA1X.A07 : null;
                            if (str2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String str3 = c23338B4i.A0H;
                            if (str3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Integer num = this.A01;
                            ThreadSummary threadSummary = c23338B4i.A0D;
                            Community community = c23338B4i.A07;
                            AbstractC33027Fif.A00(interfaceC875145m, community != null ? community.A0L : null, threadKey, threadSummary, num, str2, str3, AbstractC22355AkG.A0v(num, 5), AnonymousClass001.A0t(), false);
                            return;
                        }
                        str = "threadKey";
                    }
                }
            }
        } else {
            c23338B4i.A00 = c23338B4i.A0I.size();
            AbstractC272018e.A05(81953);
            if (c23338B4i.A02 != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
