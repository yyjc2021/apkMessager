package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.browser.lite.extensions.autofill.model.AutofillSettings;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.4kg */
/* loaded from: classes4.dex */
public final class C99414kg {
    public C99454kk A00;
    public C99444kj A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C99454kk A04;
    public final C99424kh A05;
    public final AtomicBoolean A06;
    public final AnonymousClass497 A07;

    public C99414kg(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1I(fbUserSession, str);
        String str2 = ((FbUserSessionImpl) fbUserSession).A02;
        C99424kh c99424kh = new C99424kh();
        C99434ki c99434ki = new C99434ki(AbstractC93754aD.A0K());
        C99424kh c99424kh2 = new C99424kh();
        C99444kj c99444kj = new C99444kj();
        c99444kj.A03 = fbUserSession;
        c99444kj.A00 = context;
        c99444kj.A04 = str;
        c99444kj.A02 = c99434ki;
        c99444kj.A01 = c99424kh2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c99424kh;
        this.A01 = c99444kj;
        this.A00 = new C99454kk(str2, fbUserSession);
        this.A06 = AbstractC93744aC.A10();
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A04 = new C99454kk(str2, fbUserSession);
        this.A07 = (AnonymousClass497) C272118f.A01(65648);
    }

    public final void A00(final LA4 la4) throws Exception {
        if (la4 == null && this.A06.getAndSet(true)) {
            return;
        }
        try {
            C99444kj c99444kj = this.A01;
            LA4 la42 = new LA4() { // from class: X.4mp
                @Override // p000X.LA4
                public void A00() {
                    this.A06.set(false);
                }

                @Override // p000X.LA4
                public void A02(AutofillSettings autofillSettings) {
                    C99414kg c99414kg = this;
                    c99414kg.A06.set(false);
                    if (autofillSettings.A03) {
                        C99454kk c99454kk = c99414kg.A00;
                        AbstractC99654l4.A01(c99454kk.A00, c99454kk.A05, autofillSettings.A01);
                    }
                    C99454kk c99454kk2 = c99414kg.A00;
                    boolean z = autofillSettings.A04;
                    AnonymousClass473 anonymousClass473 = c99454kk2.A00;
                    AbstractC99654l4.A03(anonymousClass473, c99454kk2.A02, z);
                    AbstractC99654l4.A03(anonymousClass473, c99454kk2.A0C, autofillSettings.A09);
                    AbstractC99654l4.A01(anonymousClass473, c99454kk2.A0B, autofillSettings.A02);
                    AbstractC99654l4.A01(anonymousClass473, c99454kk2.A01, autofillSettings.A00);
                    AbstractC99654l4.A03(anonymousClass473, c99454kk2.A06, autofillSettings.A08);
                    AbstractC99654l4.A03(anonymousClass473, c99454kk2.A07, autofillSettings.A07);
                    AbstractC99654l4.A03(anonymousClass473, c99454kk2.A03, autofillSettings.A05);
                    AbstractC99654l4.A03(anonymousClass473, c99454kk2.A0A, autofillSettings.A06);
                    LA4 la43 = la4;
                    if (la43 != null) {
                        la43.A02(autofillSettings);
                    }
                }
            };
            try {
                Object objA0n = AbstractC93754aD.A0n(C5US.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillFetchSettingsQuery.Builder");
                InterfaceC89604Fx interfaceC89604FxACR = ((C5UT) objA0n).ACR();
                C99444kj.A00(c99444kj).ASb(new C44881L9x(la42, 1), new L9K(la42, 1), interfaceC89604FxACR);
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw AnonymousClass001.A0U(e);
            }
        } catch (Exception unused) {
            this.A06.set(false);
        }
    }
}
