package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Axz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23147Axz extends ViewModel {
    public final LiveData A00;
    public final Observer A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final BTF A05;
    public final ThreadKey A06;
    public final MXJ A07;
    public final C0WC A08;
    public final C0WF A09;

    public C23147Axz(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(fbUserSession, threadKey);
        this.A02 = fbUserSession;
        this.A06 = threadKey;
        this.A05 = new BTF();
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BTF());
        this.A08 = c0vwA10;
        this.A09 = AbstractC22352AkD.A0z(c0vwA10);
        this.A07 = (MXJ) C1C7.A02(null, fbUserSession, 131547);
        this.A03 = C273318u.A00(67734);
        this.A04 = C273318u.A00(68481);
        this.A00 = ((E9N) C271818c.A00(65894).get()).AU8(fbUserSession, threadKey);
        this.A01 = new DGJ(this, 23);
        C22589Ao8.A09(this, ViewModelKt.getViewModelScope(this), 14);
    }

    public static final boolean A00(BTF btf, BTF btf2, C23147Axz c23147Axz) {
        boolean zA1X = C18N.A1X(C273418w.A09(c23147Axz.A03), 36325609324173978L);
        int i = btf.A00;
        return zA1X ? (i == btf2.A00 && C24750yX.areEqual(btf.A01, btf2.A01)) ? false : true : i != btf2.A00;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A00.removeObserver(this.A01);
    }
}
