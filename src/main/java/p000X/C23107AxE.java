package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;
import com.facebook.messaging.encryptedbackups.utils.lce.MaybeRetryableError;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.AxE */
/* loaded from: classes6.dex */
public final class C23107AxE extends AndroidViewModel {
    public String A00;
    public String A01;
    public final C25730CAu A02;
    public final C273418w A03;
    public final C0WC A04;
    public final C0WC A05;
    public final C0WC A06;
    public final C0WC A07;
    public final C0WF A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23107AxE(Application application, FbUserSession fbUserSession, C25730CAu c25730CAu) {
        super(application);
        C18Q.A0W(application, fbUserSession, c25730CAu);
        this.A02 = c25730CAu;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82208);
        Lce.Loading loading = Lce.Loading.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(loading);
        this.A04 = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A07 = c0vwA002;
        C0VW c0vwA003 = AbstractC07270Ab.A00(loading);
        this.A05 = c0vwA003;
        this.A06 = AbstractC22352AkD.A10(C18N.A0g());
        this.A01 = String.valueOf(AbstractC08010Dg.A01.A03());
        AnonymousClass188 anonymousClass188A00 = C0BB.A00(new C29059DmR(4, null), c0vwA00, c0vwA002, c0vwA003);
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(this);
        C0KO c0ko = C07320Ag.A00;
        C24750yX.A0G(loading, 1);
        BVP bvp = new BVP();
        bvp.A00 = loading;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = AbstractC07350Aj.A02(bvp, viewModelScope, anonymousClass188A00, c0ko);
    }

    public static final Object A00(C23107AxE c23107AxE, InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        D4Q.A00((D4Q) C273418w.A0D(c23107AxE.A03), "FETCH_SENDER_DEVICE_KEYS_START");
        C25730CAu c25730CAu = c23107AxE.A02;
        String str2 = c23107AxE.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c25730CAu.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28286DTg(c25730CAu, mailboxFutureImplA04, str2, 1), false);
        mailboxFutureImplA04.addResultCallback(new C22463Am3(c23107AxE, (InterfaceC89104Dm) c42811uK, 47));
        return c42811uK.A0F();
    }

    public static final void A01(C23107AxE c23107AxE) {
        C0WC c0wc = c23107AxE.A05;
        Application application = c23107AxE.application;
        C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        String string = application.getString(2132035132, Arrays.copyOf(new Object[0], 0));
        C24750yX.A0C(string);
        MaybeRetryableError maybeRetryableError = new MaybeRetryableError(string, true);
        Lce.Error error = new Lce.Error();
        error.A00 = maybeRetryableError;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22356AkH.A1U(c0wc, error);
    }
}
