package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.251 */
/* loaded from: classes2.dex */
public final class AnonymousClass251 {
    public Boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC76223ei A04;
    public final List A05;
    public final C0K4 A06;
    public final FbUserSession A07;

    public AnonymousClass251(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A01 = C273518x.A00(67028);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A03 = C273518x.A00(16421);
        this.A06 = AnonymousClass016.A01(new C61812rB(this, 24));
        this.A04 = new C62622sW(this, 12);
        this.A05 = new ArrayList();
    }

    public static final void A00(final AnonymousClass251 anonymousClass251, final Function1 function1) {
        Runnable runnable = new Runnable() { // from class: X.41I
            public static final String __redex_internal_original_name = "ProModeMessagingToolsStateManager$fetchMessagingSettingsValueFromDbAndUpdateListeners$fetchRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass251 anonymousClass2512 = this.A00;
                MailboxFeature mailboxFeature = (MailboxFeature) anonymousClass2512.A06.getValue();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new EDD(mailboxFeature, mailboxFutureImpl, 5))) {
                    mailboxFutureImpl.cancel(false);
                }
                mailboxFutureImpl.addResultCallback(new EDD(function1, anonymousClass2512, 2));
            }
        };
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        C1IT c1it = (C1IT) anonymousClass251.A01.A00.get();
        c1i7.A01 = runnable;
        c1i7.A03("ProModeBusinessToolsState");
        c1i7.A02("DefaultIdle");
        c1it.A03(c1i7.A01(), "KeepExisting");
    }

    public final void A01(Context context, boolean z) {
        this.A00 = Boolean.valueOf(z);
        MailboxFeature mailboxFeature = (MailboxFeature) this.A06.getValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C56242Ryr(2, mailboxFeature, mailboxFutureImplA04, z), false);
        if (z) {
            ((C48707NLu) AbstractC29061Hl.A06(this.A07, 132479)).A05(context, CLQ.A0D);
        }
        ((C3LW) AbstractC272018e.A05(67245)).A02(EnumC25969CLp.A07);
    }

    public final void A02(final Function1 function1) {
        final Boolean bool = this.A00;
        if (bool != null) {
            ((Executor) this.A03.A00.get()).execute(new Runnable() { // from class: X.3YA
                public static final String __redex_internal_original_name = "ProModeMessagingToolsStateManager$fetchMessagingSettingsValueAndUpdateListeners$1";

                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(bool);
                }
            });
        } else {
            A00(this, function1);
        }
    }
}
