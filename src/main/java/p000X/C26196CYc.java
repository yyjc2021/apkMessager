package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.data.repository.sharedmedia.ThreadKeyAndMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.CYc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26196CYc {
    public Context A00;
    public LiveData A01;
    public LiveData A02;
    public MediatorLiveData A03;
    public MutableLiveData A04;
    public FbUserSession A05;
    public C273418w A06;
    public User A07;
    public ImmutableList A08;

    public final void A00() {
        SharedMediaDataModel sharedMediaDataModel;
        C28099DLt c28099DLt;
        Object value = this.A04.getValue();
        if (value == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) value;
        FbUserSession fbUserSession = this.A05;
        CWE cwe = (CWE) AbstractC29061Hl.A06(fbUserSession, 82934);
        synchronized (cwe) {
            C24750yX.A0G(threadKey, 0);
            C19 c19 = (C19) cwe.A00.get(threadKey);
            if (c19 != null && (c28099DLt = (C28099DLt) c19.getValue()) != null && C24750yX.areEqual(c28099DLt.A01, "LOADING")) {
                C27555CxQ c27555CxQ = (C27555CxQ) C273418w.A0D(c19.A02);
                Object obj = ((AbstractC23113AxP) c19).A01;
                C24750yX.A0B(obj);
                ThreadKey threadKey2 = (ThreadKey) obj;
                C24750yX.A0G(threadKey2, 0);
                ((C5LB) C273418w.A0D(((CUG) C273418w.A0D(c27555CxQ.A02)).A03)).A06(threadKey2.A0z());
                ImmutableList immutableList = c28099DLt.A00;
                C24750yX.A0C(immutableList);
                ImmutableList.m410of();
                c19.A00(new C28099DLt(immutableList, "CANCELLED", false));
            }
        }
        C4GG c4ggA0e = C18N.A0e(this.A08);
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            C200969g9 c200969g9 = (C200969g9) AbstractC29061Hl.A06(fbUserSession, 69389);
            C24750yX.A0F(strA0h);
            ThreadKeyAndMedia threadKeyAndMediaA00 = AbstractC26367CcJ.A00(threadKey, strA0h);
            synchronized (c200969g9) {
                C197169Qk c197169Qk = (C197169Qk) c200969g9.A01.get(threadKeyAndMediaA00);
                if (c197169Qk != null && (sharedMediaDataModel = (SharedMediaDataModel) c197169Qk.getValue()) != null && C24750yX.areEqual(sharedMediaDataModel.A03, "LOADING")) {
                    Object obj2 = ((AbstractC23113AxP) c197169Qk).A01;
                    C208179uU c208179uU = (C208179uU) C273418w.A0D(c197169Qk.A02);
                    ThreadKeyAndMedia threadKeyAndMedia = (ThreadKeyAndMedia) obj2;
                    ThreadKey threadKey3 = threadKeyAndMedia.A00;
                    C24750yX.A0C(threadKey3);
                    ((C1738589w) C273418w.A0D(c208179uU.A02)).A05.A06(threadKey3.A0z());
                    ImmutableList immutableList2 = sharedMediaDataModel.A00;
                    C24750yX.A0C(immutableList2);
                    String str = threadKeyAndMedia.A01;
                    C24750yX.A0C(str);
                    ImmutableList.m410of();
                    c197169Qk.A00(new SharedMediaDataModel(immutableList2, str, "CANCELLED"));
                }
            }
        }
    }

    public final void A01(String str) {
        C200969g9 c200969g9 = (C200969g9) AbstractC29061Hl.A06(this.A05, 69389);
        Object value = this.A04.getValue();
        if (value == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKeyAndMedia threadKeyAndMediaA00 = AbstractC26367CcJ.A00((ThreadKey) value, str);
        synchronized (c200969g9) {
            C197169Qk c197169Qk = (C197169Qk) c200969g9.A01.get(threadKeyAndMediaA00);
            if (c197169Qk != null) {
                c197169Qk.A01(true);
            }
        }
    }
}
