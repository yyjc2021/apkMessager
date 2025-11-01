package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cxb */
/* loaded from: classes6.dex */
public final class C27562Cxb {
    public Context A00;
    public MutableLiveData A01;
    public CL3 A02;
    public FbUserSession A03;
    public C23J A04;
    public C23J A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C26836CkL A0G;
    public AbstractC26031CPa A0H;
    public String A0I;
    public C0K4 A0J;
    public C0K4 A0K;
    public C0K4 A0L;
    public C0K4 A0M;
    public boolean A0N;
    public boolean A0O;

    public static final void A00(C27562Cxb c27562Cxb, String str) {
        C22G c22gA0G = AbstractC22357AkI.A0G(c27562Cxb.A0A);
        C23J c23j = c27562Cxb.A05;
        C24750yX.A0G(str, 1);
        ViewState.SomeError someError = new ViewState.SomeError();
        someError.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22gA0G.A01(c23j, someError);
        c27562Cxb.A0N = true;
    }

    public final String A01() {
        ViewState viewState = (ViewState) this.A05.getValue();
        if (viewState instanceof ViewState.SomeError) {
            return ((ViewState.SomeError) viewState).A00;
        }
        if (viewState instanceof ViewState.LockedOutError) {
            return ((ViewState.LockedOutError) viewState).A00;
        }
        if (viewState instanceof ViewState.RequestLimitError) {
            return ((ViewState.RequestLimitError) viewState).A02;
        }
        return null;
    }
}
