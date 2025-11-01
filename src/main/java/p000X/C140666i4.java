package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140666i4 extends ViewModel {
    public InterfaceC880948m A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final String A04;
    public final C0WC A05;
    public final C0WC A06;
    public final C0WF A07;
    public final C0WF A08;
    public final FbUserSession A09;

    public C140666i4(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(fbUserSession, threadKey);
        this.A09 = fbUserSession;
        this.A03 = threadKey;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68329);
        C0VW c0vw = new C0VW(new C22571Anq((Object) null, 19));
        this.A06 = c0vw;
        this.A08 = c0vw;
        C0VW c0vwA00 = AbstractC07270Ab.A00(C144906pa.A00);
        this.A05 = c0vwA00;
        this.A07 = c0vwA00;
        this.A02 = C273518x.A00(83102);
        this.A04 = C24750yX.A03(((C2JA) C271818c.A00(68515).get()).A01);
        AbstractC42681u7.A02(null, null, new C22411AlB(this, null, 45), ViewModelKt.getViewModelScope(this), 3);
    }
}
