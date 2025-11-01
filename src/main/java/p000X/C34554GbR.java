package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Map;

/* renamed from: X.GbR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34554GbR implements LifecycleObserver {
    public Context A00;
    public LifecycleOwner A01;
    public ViewModelStoreOwner A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public G7f A06;
    public G7g A07;
    public G5p A08;
    public ThreadSummary A09;
    public Integer A0A;
    public Long A0B;
    public String A0C;
    public Map A0D;
    public Map A0E;
    public C0K4 A0F;
    public boolean A0G;

    public static C30460EOi A00(C34554GbR c34554GbR) {
        return (C30460EOi) c34554GbR.A0F.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str, String str2) {
        boolean z;
        ThreadKey threadKey;
        this.A0C = str == null ? "" : str;
        if (str == null || str.length() == 0 || this.A08 == null) {
            return;
        }
        C30460EOi c30460EOiA00 = A00(this);
        MutableLiveData mutableLiveData = c30460EOiA00.A01;
        if (!C24750yX.areEqual(mutableLiveData.getValue(), str)) {
            AbstractC22360AkL.A13(mutableLiveData, c30460EOiA00.A03, str);
        }
        G5p g5p = this.A08;
        if (g5p == null) {
            C24750yX.A0O("resource");
            throw C0RU.createAndThrow();
        }
        G7g g7g = this.A07;
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A04).A00("353464328990974");
        C24750yX.A0G(g7g, 2);
        g5p.A0A = str;
        g5p.A05 = g7g;
        if (g5p.A07 == null) {
            C35628Gwd c35628Gwd = new C35628Gwd(g7g, g5p);
            g5p.A07 = c35628Gwd;
            AbstractC45281yp.A00(c35628Gwd, (C4GJ) AbstractC29061Hl.A04(g5p.A01, g5p.A02, 16585));
        }
        FbUserSession fbUserSession = g5p.A02;
        C1070651d c1070651d = (C1070651d) AbstractC29061Hl.A04(g5p.A01, fbUserSession, 99116);
        C1289065j c1289065j = C1289065j.A00;
        long j = g5p.A00;
        if (c1289065j.A03(j)) {
            z = g5p.A08 != C0RG.A01;
        }
        Integer num = g5p.A08;
        Integer numValueOf = Integer.valueOf(AbstractC33070FjS.A00(num));
        Long lValueOf = Long.valueOf(j);
        Long lA0j = null;
        if (num != C0RG.A0Y && num != C0RG.A0j && num != C0RG.A01 && (threadKey = g5p.A06) != null) {
            lA0j = AbstractC165617oR.A0j(threadKey);
        }
        Long l = g5p.A09;
        C35650Gwz c35650Gwz = new C35650Gwz(g5p, fbUserSession, g7g, str, 3);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "issueSimpleSearchQuery");
        c1070751eA07.D4A(c35650Gwz);
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new Gy2(c1070751eA07, privacyContextA00, c1070651d, numValueOf, lValueOf, lA0j, l, str, str2, null, null, null, iA03, true, true, z, false, false, false, false, false, false, false, false), false), iA03);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void clearSearchTables() {
        G5p g5p = this.A08;
        if (g5p == null) {
            C24750yX.A0O("resource");
            throw C0RU.createAndThrow();
        }
        ((C1070651d) AbstractC29061Hl.A04(g5p.A01, g5p.A02, 99116)).A05();
    }
}
