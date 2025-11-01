package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.Ay1 */
/* loaded from: classes6.dex */
public final class C23149Ay1 extends ViewModel {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C143036mS A07;
    public ThreadKey A08;
    public C70z A09;
    public BRD A0A;
    public CU2 A0B;
    public C6SQ A0C;
    public String A0D;
    public C0WC A0E;
    public C0WC A0F;
    public C0WC A0G;
    public C0WF A0H;
    public C0WF A0I;
    public boolean A0J;
    public boolean A0K;

    public static final void A00(Context context, BRD brd, C23149Ay1 c23149Ay1) {
        Object value;
        List list;
        c23149Ay1.A0A = brd;
        CU2 cu2 = c23149Ay1.A0B;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23149Ay1);
        FbUserSession fbUserSession = c23149Ay1.A00;
        ThreadKey threadKey = c23149Ay1.A08;
        C70z c70z = c23149Ay1.A09;
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c23149Ay1, 46);
        C24750yX.A0G(fbUserSession, 2);
        C18O.A1N(brd, 3, c70z);
        C0WC c0wc = cu2.A02;
        do {
            value = c0wc.getValue();
            list = (List) ((BTN) value).A00;
            C24750yX.A0G(list, 1);
        } while (!c0wc.AH4(value, new BTN(true, list, 12)));
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C43337Kde(cu2, context, c22433AlXA0v, threadKey, fbUserSession, brd, c70z, null, 6), viewModelScope, 2);
    }

    public static final void A01(Context context, C23149Ay1 c23149Ay1, String str) {
        AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(c23149Ay1.A02);
        C70z c70z = c23149Ay1.A09;
        anonymousClass804.A05(context, c23149Ay1.A00, c23149Ay1.A08, c70z, str, c23149Ay1.A0C.A00.toString(), 27);
    }

    public final BTO A02() {
        return (BTO) AbstractC12100Xa.A0a(((C23937BRo) this.A0F.getValue()).A04, AnonymousClass001.A01(this.A0G.getValue()));
    }
}
