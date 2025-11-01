package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.AbstractCollection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DcH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28527DcH implements C4LW {

    /* renamed from: $t */
    public final int f1391$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C28527DcH(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1391$t = i;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A04 = obj5;
        this.A01 = obj3;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f1391$t) {
            case 0:
                C273418w.A06(((CUQ) this.A04).A02).softReport("GamingLoginOpenProfileSelectorBottomSheetHelper", "Fetch failed for NT Gaming Profile Profile Selector Bottom Sheet", th);
                AbstractC165617oR.A1Z((Function1) this.A03, false);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C120065lK.A02(AbstractC22358AkJ.A0i(((D9D) this.A04).A04), (MemoryViewModel) this.A03, null, 22L, false);
                C18960nH.A0J("MemoryViewerListenerImpl", CLJ.A07.message, th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Function1 function1;
        boolean z;
        Object obj2;
        HT4 ht4A0J;
        switch (this.f1391$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C58462jc c58462jc = null;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
                    function1 = (Function1) this.A03;
                    z = false;
                } else {
                    CUQ cuq = (CUQ) this.A04;
                    Context context = (Context) this.A00;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    C28293DTn c28293DTn = (C28293DTn) this.A02;
                    HT4 ht4 = (HT4) obj2;
                    if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C23426B7v.class, 1416589871, -1815305392)) != null) {
                        c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J, C58462jc.class, -650232105, -988564847);
                    }
                    function1 = (Function1) this.A03;
                    if (c58462jc == null) {
                        AbstractC165617oR.A1Z(function1, false);
                    } else {
                        C40266J7h c40266J7hA01 = cuq.A04.A01(fbUserSession, c58462jc.A0t(642643451));
                        c40266J7hA01.A03 = c28293DTn;
                        new C42607KEb(c58462jc, c40266J7hA01.A00(context)).A00();
                    }
                    z = true;
                }
                AbstractC165617oR.A1Z(function1, z);
                return;
            case 1:
                ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(obj);
                D9D.A00((Context) this.A00, (Uri) this.A02, (FbUserSession) this.A01, (MemoryViewModel) this.A03, (D9D) this.A04, threadKeyA0V);
                return;
            case 2:
                List list = (List) obj;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        AbstractCollection abstractCollection = (AbstractCollection) list.get(i);
                        if (abstractCollection != null) {
                            C18N.A1N(((C28565Dct) AbstractC22352AkD.A0o(this.A00, i)).A03.A0n.f3830id, (Map) this.A03, abstractCollection.size());
                        }
                    }
                    B61 b61 = (B61) this.A04;
                    C1CI c1ci = b61.A01;
                    if (c1ci == null) {
                        C24750yX.A0O("threadUtil");
                        throw C0RU.createAndThrow();
                    }
                    c1ci.A06(new RunnableC28879DiG((CSR) this.A01, (ThreadKey) this.A02, b61, (List) this.A00, (Map) this.A03));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
