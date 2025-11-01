package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.jewelnotification.mca.MailboxJewelNotificationJNI;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.markinboxfolderseen.mca.MailboxMarkInboxFolderSeenJNI;
import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.models.ModelLoader;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;
import com.facebook.simplejni.NativeHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.L9g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44867L9g implements MailboxCallback {

    /* renamed from: $t */
    public final int f2666$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C44867L9g(int i, Object obj, Object obj2, Object obj3) {
        this.f2666$t = i;
        this.A00 = obj2;
        this.A02 = obj;
        this.A01 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws IOException {
        MailboxObservableImpl mailboxObservableImpl;
        AbstractC89134Dp abstractC89134Dp;
        switch (this.f2666$t) {
            case 0:
                MailboxJewelNotificationJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = null;
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 1:
                C24750yX.A0G(obj, 0);
                C123945sU c123945sU = (C123945sU) this.A02;
                C123955sV c123955sV = (C123955sV) C273418w.A0D(c123945sU.A02);
                FbUserSession fbUserSession = c123945sU.A00;
                C24750yX.A0G(fbUserSession, 0);
                C273418w.A0G(c123955sV.A01);
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36315563400308609L)) {
                    C0M4 c0m4 = c123955sV.A02.A00;
                    c0m4.get();
                    File file = new File(c123955sV.A00(fbUserSession), "an.json");
                    if (file.exists()) {
                        if (C273418w.A0B(c123955sV.A03).Atr(C123955sV.A04, 0) != 1) {
                            file.delete();
                            InputStream inputStreamOpen = ((Resources) c0m4.get()).getAssets().open("mantle_config_asset.json");
                            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
                            AbstractC38271lA.A00(inputStreamOpen, fileOutputStreamA0b);
                            fileOutputStreamA0b.flush();
                            inputStreamOpen.close();
                            fileOutputStreamA0b.close();
                            C48c c48cA0A = C273418w.A0A(c123955sV.A03);
                            c48cA0A.Ck8(C123955sV.A04, 1);
                            c48cA0A.commit();
                        }
                        C24750yX.A0C(file.getCanonicalPath());
                    } else {
                        try {
                            InputStream inputStreamOpen2 = ((Resources) c0m4.get()).getAssets().open("mantle_config_asset.json");
                            FileOutputStream fileOutputStreamA0b2 = AbstractC44810L6p.A0b(file);
                            AbstractC38271lA.A00(inputStreamOpen2, fileOutputStreamA0b2);
                            fileOutputStreamA0b2.flush();
                            inputStreamOpen2.close();
                            fileOutputStreamA0b2.close();
                            C48c c48cA0A2 = C273418w.A0A(c123955sV.A03);
                            c48cA0A2.Ck8(C123955sV.A04, 1);
                            c48cA0A2.commit();
                        } catch (IOException e) {
                            C18960nH.A0J("MantleStorageManager", "Failed to set up mantle config file", e);
                        }
                        C24750yX.A0C(file.getCanonicalPath());
                    }
                }
                String strA00 = ((C123955sV) C273418w.A0D(c123945sU.A02)).A00(fbUserSession);
                MessengerMantle messengerMantle = MessengerMantle.$redex_init_class;
                ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(c123945sU.A01);
                ScheduledExecutorService scheduledExecutorServiceA0z2 = AbstractC93754aD.A0z(c123945sU.A05);
                ModelLoader modelLoader = (ModelLoader) C273418w.A0D(c123945sU.A03);
                MessengerMantle messengerMantle2 = new MessengerMantle();
                messengerMantle2.mHybridData = MessengerMantle.initHybrid(obj, scheduledExecutorServiceA0z, scheduledExecutorServiceA0z2, strA00, modelLoader);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (C18N.A1X((InterfaceC90164Io) this.A01, 2342163460281942396L)) {
                    XAnalyticsHolder xAnalyticsHolderBP9 = ((InterfaceC873644t) C273418w.A0D(c123945sU.A06)).BP9();
                    C24750yX.A0C(xAnalyticsHolderBP9);
                    MantleLogger.setLogger(xAnalyticsHolderBP9);
                }
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                abstractC62992t9.set(messengerMantle2);
                c123945sU.A07 = abstractC62992t9;
                break;
            case 2:
                NativeHolder nativeHolder = (NativeHolder) MailboxMarkInboxFolderSeenJNI.dispatchOIOO(0, 33, obj, new L8H(this, 1));
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = (AbstractC89134Dp) this.A02;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 3:
                MailboxMarkInboxFolderSeenJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = null;
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 4:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                L7S l7sA00 = L7S.A00(this, 26);
                L7B l7b = C140206hE.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxMemberRequests", "GroupMembershipRequests", l7sA00);
                break;
            case 5:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C101754p6.A00, 20);
                NotificationScope notificationScopeA00 = C49662Nsw.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 3);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxMessengerPSIJNI.dispatchVOOO(12, accountSession, this.A02, notificationScopeA00);
                break;
            default:
                boolean zA1Y = AbstractC22359AkK.A1Y(((MSY) obj).A00);
                C18N.A1I(C273418w.A0A(((M4APSIAppJob) this.A02).A03), (C28051Cd) this.A01, zA1Y);
                ((C5GU) this.A00).A04(zA1Y, null);
                break;
        }
    }

    public C44867L9g(C65V c65v, C65U c65u, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f2666$t = i;
        this.A00 = c65u;
        this.A02 = c65v;
        this.A01 = mailboxFutureImpl;
    }
}
