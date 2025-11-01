package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GbZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34562GbZ implements Observer {
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ G3L A03;
    public final /* synthetic */ EnumC28021Bz A04;

    public C34562GbZ(LiveData liveData, FbUserSession fbUserSession, ThreadKey threadKey, G3L g3l, EnumC28021Bz enumC28021Bz) {
        this.A03 = g3l;
        this.A01 = fbUserSession;
        this.A04 = enumC28021Bz;
        this.A02 = threadKey;
        this.A00 = liveData;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
        if (threadSummaryA0j != null) {
            if (C2TH.A06(threadSummaryA0j)) {
                G3L g3l = this.A03;
                FbUserSession fbUserSession = this.A01;
                EnumC28021Bz enumC28021Bz = this.A04;
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(g3l.A03)).ACl("channel_identifier_fallback_used", 817894169);
                interfaceC09250JqACl.A8c(AbstractC93724aA.A00(1644), enumC28021Bz.name());
                interfaceC09250JqACl.report();
                ((C118315hS) C273418w.A0D(g3l.A00)).A0E(fbUserSession, EnumC28201Db.A0O, enumC28021Bz, AbstractC165607oQ.A12(this.A02), AbstractC50862Ofx.A00(41));
            } else if (C2TH.A09(threadSummaryA0j)) {
                C118315hS c118315hS = (C118315hS) C273418w.A0D(this.A03.A00);
                FbUserSession fbUserSession2 = this.A01;
                Long lA12 = AbstractC165607oQ.A12(this.A02);
                c118315hS.A0D(fbUserSession2, EnumC28201Db.A0O, this.A04, lA12);
            }
            this.A00.removeObserver(this);
        }
    }
}
