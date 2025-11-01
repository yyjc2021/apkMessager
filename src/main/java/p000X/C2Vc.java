package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.2Vc */
/* loaded from: classes2.dex */
public final class C2Vc {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC76223ei A04;

    public C2Vc(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65613);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65612);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65614);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A04 = new C62622sW(this, 17);
    }

    public Optional A00() {
        Optional optionalFromNullable;
        Optional optionalFromNullable2 = Optional.fromNullable(((C52642Wd) C273418w.A0D(this.A01)).A03.get(AbstractC165597oP.A00(183)));
        if (optionalFromNullable2.isPresent()) {
            if (AnonymousClass001.A07(optionalFromNullable2.get()) != ((int) r3)) {
                throw new ArithmeticException("userpref int value overflow");
            }
            optionalFromNullable = Optional.fromNullable(Integer.valueOf((int) AnonymousClass001.A07(optionalFromNullable2.get())));
        } else {
            optionalFromNullable = Absent.INSTANCE;
        }
        C24750yX.A0F(optionalFromNullable);
        return optionalFromNullable;
    }

    public Optional A01(String str) {
        return Optional.fromNullable(((C52662Wf) this.A00.A00.get()).A02.get(str));
    }

    public Optional A02(String str) {
        return Optional.fromNullable(((C52682Wi) this.A02.A00.get()).A02.get(str));
    }

    public void A03(final String str, final String str2) {
        C24750yX.A0G(str2, 1);
        final C52682Wi c52682Wi = (C52682Wi) this.A02.A00.get();
        Map map = c52682Wi.A02;
        C24750yX.A0B(map);
        map.put(str, str2);
        ((Executor) c52682Wi.A00.A00.get()).execute(new Runnable() { // from class: X.86o
            public static final String __redex_internal_original_name = "MsysUserPrefsStringRepository$writeStringPref$1";

            @Override // java.lang.Runnable
            public final void run() {
                MailboxFeature mailboxFeature = (MailboxFeature) c52682Wi.A01.A00.get();
                String str3 = str;
                String str4 = str2;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (interfaceExecutorC879147rARm.CtE(new C30256EFj(mailboxFeature, mailboxFutureImpl, str4, str3, 3))) {
                    return;
                }
                mailboxFutureImpl.cancel(false);
            }
        });
    }

    public void A04(final String str, final boolean z) {
        final C52662Wf c52662Wf = (C52662Wf) C273418w.A0D(this.A00);
        Map map = c52662Wf.A02;
        C24750yX.A0B(map);
        C18N.A1O(str, z, map);
        C273418w.A0E(c52662Wf.A00).execute(new Runnable() { // from class: X.3ZP
            public static final String __redex_internal_original_name = "MsysUserPrefsBoolRepository$writeBooleanPref$1";

            @Override // java.lang.Runnable
            public final void run() {
                MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c52662Wf.A01);
                String str2 = str;
                boolean z2 = z;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                if (interfaceExecutorC879147rARm.CtE(new AF2(mailboxFutureImplA04, mailboxFeature, str2, 1, z2))) {
                    return;
                }
                mailboxFutureImplA04.cancel(false);
            }
        });
    }
}
