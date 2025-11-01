package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.AbstractCollection;
import java.util.Iterator;

/* renamed from: X.Gbx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34586Gbx implements InterfaceC36417HRx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ ThreadKey A02;

    public C34586Gbx(FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A01 = c273418w;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        ((C119555kK) C273418w.A0D(this.A01)).A00(null, this.A02.A0x());
    }

    @Override // p000X.InterfaceC36417HRx
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object next;
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        ThreadKey threadKey = this.A02;
        Iterator it = abstractCollection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (C24750yX.areEqual(((LiveLocationSession) next).A05, threadKey.toString())) {
                    break;
                }
            }
        }
        LiveLocationSession liveLocationSession = (LiveLocationSession) next;
        if (liveLocationSession != null) {
            ((C34964GiH) AbstractC29061Hl.A06(this.A00, 100930)).DDP(new C42329K3i(this.A01, threadKey, 3), liveLocationSession);
        }
    }
}
