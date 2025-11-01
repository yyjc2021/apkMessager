package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.polling.plugins.core.adminmessagecta.AdminMessageCTAHandler;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.plugins.renameadmincta.SharedAlbumRenameAdminCta;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sK */
/* loaded from: classes5.dex */
public final class C187678sK implements MailboxCallback {

    /* renamed from: $t */
    public final int f520$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C187678sK(C1XD c1xd, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f520$t = i;
        this.A00 = c1xd;
        this.A01 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        int i2;
        C187168rJ c187168rJ;
        String strA00;
        String str;
        AbstractC62992t9 abstractC62992t9;
        Object threadSummary;
        int i3;
        int i4;
        String strA03;
        Object obj2;
        switch (this.f520$t) {
            case 2:
                accountSession = (AccountSession) obj;
                String str2 = (String) C1XD.A00.A00(12);
                notificationScopeA00 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A00(new C187408rj(this, 0), str2);
                ((MailboxFutureImpl) this.A01).setNotification(str2, notificationScopeA00);
                i = 2;
                MailboxAdvancedCryptoTransportJNI.dispatchVOO(i, accountSession, notificationScopeA00);
                break;
            case 3:
                accountSession = (AccountSession) obj;
                String str3 = (String) C1XD.A00.A00(14);
                notificationScopeA00 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A00(new C187408rj(this, 1), str3);
                ((MailboxFutureImpl) this.A01).setNotification(str3, notificationScopeA00);
                i = 3;
                MailboxAdvancedCryptoTransportJNI.dispatchVOO(i, accountSession, notificationScopeA00);
                break;
            case 4:
                MailboxAdvancedCryptoTransportJNI.dispatchVOO(15, obj, null);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                i2 = 0;
                c187168rJ = new C187168rJ(this, 0);
                strA00 = "MCAMailboxAvatarAudioMessagesInfo";
                str = "GetAvatarAudioMessagesInfo";
                i4 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i4, strA00, str, c187168rJ);
                break;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 1);
                strA00 = "MCAMailboxAvatarAudioMessagesV3";
                str = "AvatarAudioMessages";
                i2 = 0;
                i4 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i4, strA00, str, c187168rJ);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 6);
                strA00 = AbstractC22351AkC.A00(MinidumpReader.MODULE_FULL_SIZE);
                str = "GetSupervisionEdge";
                i2 = 0;
                i4 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i4, strA00, str, c187168rJ);
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 7);
                strA00 = AbstractC22351AkC.A00(MinidumpReader.MODULE_FULL_SIZE);
                str = "QueryAllQuietTimes";
                i2 = 0;
                i4 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i4, strA00, str, c187168rJ);
                break;
            case 9:
                C9T8 c9t8 = (C9T8) ((MailboxNullable) obj).value;
                if (c9t8 != null) {
                    C208949wR c208949wR = (C208949wR) this.A01;
                    c208949wR.A01 = C208949wR.A00(c9t8, C0RG.A01);
                    C9c6 c9c6A00 = C208949wR.A00(c9t8, C0RG.A0C);
                    C9c6 c9c6 = c208949wR.A01;
                    if (c9c6 != null) {
                        ((InterfaceC22038Aea) this.A00).C3A(c9c6, c9c6A00);
                        break;
                    }
                }
                break;
            case 10:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs == null || C18N.A04(ecs) == 0) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    threadSummary = this.A01;
                } else {
                    int iA04 = C18N.A04(ecs);
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    if (iA04 > 1) {
                        String str4 = String.format("loadOrcaGroupThreadNameLookup() should only return 1 row. Returned %d rows!", Arrays.copyOf(AnonymousClass001.A1Z(C18N.A04(ecs)), 1));
                        C24750yX.A0C(str4);
                        abstractC62992t9.setException(AnonymousClass001.A0P(str4));
                        break;
                    } else {
                        C2MQ c2mq = new C2MQ((ThreadSummary) this.A01);
                        c2mq.A1s = ecs.mResultSet.getString(0, 0);
                        threadSummary = new ThreadSummary(c2mq);
                    }
                }
                abstractC62992t9.set(threadSummary);
                break;
            case 11:
                ((C52749Psk) this.A01).A00((ThreadKey) this.A00, C0RG.A00);
                break;
            case 12:
                if (((C5RU) obj).A00 == 0) {
                    ((C179708cY) C273418w.A0D(((C208689vq) this.A00).A00)).A06((ThreadKey) this.A01, "attempt_to_decline_invite_ended");
                }
                C179708cY c179708cY = (C179708cY) C273418w.A0D(((C208689vq) this.A00).A00);
                C179708cY.A00(c179708cY).markerAnnotate(947008942, "user_action", "declined_invite");
                C179708cY.A00(c179708cY).markerEnd(947008942, (short) 2);
                break;
            case 13:
                if (AnonymousClass001.A1U(obj)) {
                    MailboxFeature mailboxFeature = (MailboxFeature) this.A00;
                    long j = ((C9WP) this.A01).A02.A04;
                    AFC afc = AFC.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, afc);
                    if (!interfaceExecutorC879147rARm.CtE(new AF0(4, j, mailboxFeature, mailboxFutureImplA06))) {
                        mailboxFutureImplA06.cancel(false);
                        break;
                    }
                }
                break;
            case 14:
                ECS ecs2 = (ECS) obj;
                String strValueOf = String.valueOf(ecs2.mResultSet.getNullableLong(0, 11));
                C209359xQ c209359xQ = (C209359xQ) this.A00;
                AdminMessageCTAHandler adminMessageCTAHandler = (AdminMessageCTAHandler) this.A01;
                ExtensionParams extensionParamsA00 = GPQ.A00(adminMessageCTAHandler.A01, adminMessageCTAHandler.A04, strValueOf, ecs2.mResultSet.getString(0, 12));
                Bundle bundle = c209359xQ.A00;
                bundle.putParcelable("extra_polling_extension_params", extensionParamsA00);
                adminMessageCTAHandler.A06.Cfe((ExtensionParams) bundle.getParcelable("extra_polling_extension_params"));
                ((TTy) AbstractC272018e.A05(163932)).A05(adminMessageCTAHandler.A01, adminMessageCTAHandler.A02, adminMessageCTAHandler.A04, strValueOf);
                break;
            case 15:
                C5RU c5ru = (C5RU) obj;
                if (c5ru.A00 == 0) {
                    ((C209339xO) this.A01).A01 = true;
                }
                MailboxCallback mailboxCallback = (MailboxCallback) this.A00;
                if (mailboxCallback != null) {
                    mailboxCallback.onCompletion(c5ru);
                    break;
                }
                break;
            case 16:
                if (!AnonymousClass001.A1U(obj)) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC165617oR.A0o(this.A00)).ACl("failed_to_acknowledge_user_control", 817898008);
                    interfaceC09250JqACl.A8c("userControlKey", ((C9KO) this.A01).A02.A07);
                    interfaceC09250JqACl.report();
                    break;
                }
                break;
            case 17:
                ECS ecs3 = (ECS) obj;
                Long nullableLong = ecs3.mResultSet.getNullableLong(0, 11);
                if (nullableLong != null) {
                    long jLongValue = nullableLong.longValue();
                    String string = ecs3.mResultSet.getString(0, 12);
                    SharedAlbumRenameAdminCta sharedAlbumRenameAdminCta = (SharedAlbumRenameAdminCta) this.A01;
                    ThreadKey threadKey = sharedAlbumRenameAdminCta.A05;
                    SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, C0RG.A01, string, jLongValue);
                    ((C22470AmA) C273418w.A0D(sharedAlbumRenameAdminCta.A02)).A0A(threadKey, jLongValue);
                    View view = (View) this.A00;
                    C27612Cya c27612Cya = new C27612Cya(view, sharedAlbumArgs);
                    String str5 = sharedAlbumArgs.A03;
                    if (str5 != null) {
                        C273418w.A0E(sharedAlbumRenameAdminCta.A03).execute(new RunnableC21639AUl(view, sharedAlbumRenameAdminCta, c27612Cya, str5));
                        break;
                    }
                }
                break;
            case 18:
                ((Mailbox) obj).removeStoredProcedureChangedListener((InterfaceC76223ei) this.A01);
                break;
            case 19:
                C02M.A05("MessengerMsysMailbox.encryptAndPersistUserData.onCompletion", -213742266);
                MessengerPerUserMsysMailbox.A00((MessengerPerUserMsysMailbox) this.A00, (Runnable) this.A01);
                C18960nH.A0F("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "Finish logout and encrypt");
                i3 = -1810394780;
                C02M.A00(i3);
                break;
            case 20:
                C02M.A05("MessengerMsysMailbox.shutdownMailbox.onCompletion", -320166487);
                MessengerPerUserMsysMailbox.A00((MessengerPerUserMsysMailbox) this.A00, (Runnable) this.A01);
                C18960nH.A0F("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "Finish logout and shutdown mailbox");
                i3 = 336514239;
                C02M.A00(i3);
                break;
            case 21:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 18);
                strA00 = "MCAMailboxTypingIndicator";
                str = "TamTypingIndicatorList";
                i2 = 0;
                i4 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i4, strA00, str, c187168rJ);
                break;
            case 22:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 25);
                strA00 = "MCAMailboxUserVisibleError";
                str = "OrcaUserVisibleErrorNotifications";
                i2 = 0;
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i2, i4, strA00, str, c187168rJ);
                break;
            case 23:
                if (!AnonymousClass001.A1U(obj)) {
                    AbstractC36971HgL.A02("BloksXmaRefreshEventHandler", "Failed to refresh Bloks XMA payload");
                    ((C100884nR) C273418w.A0D(((AKL) this.A01).A02)).A05("bloks_xma_refreshed", ((AbstractC187088rA) this.A00).A08);
                    break;
                }
                break;
            case 24:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (obj2 = mailboxNullable.value) != null) {
                    ((DAO) AbstractC165617oR.A0o(this.A00)).A04(((C21344AIa) this.A01).A01, obj2.toString());
                    break;
                }
                break;
            case 25:
                C5UA.A00(((Function1) this.A01).invoke(obj), (InterfaceC89424Fb) this.A00);
                break;
            case 26:
                MailboxObservable mailboxObservable = (MailboxObservable) obj;
                C24750yX.A0G(mailboxObservable, 0);
                Class<?> cls = mailboxObservable.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                AbstractC069208n.A01(cls);
                mailboxObservable.addResultCallback(new C187678sK(this.A00, this.A01, 25));
                break;
            case 27:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C9sO c9sO = (C9sO) this.A00;
                C200459eT c200459eT = (C200459eT) this.A01;
                C24750yX.A0F(mailboxNullable2);
                ECS ecs4 = (ECS) mailboxNullable2.value;
                if (ecs4 != null && C18N.A04(ecs4) > 0) {
                    String string2 = ecs4.mResultSet.getString(0, 0);
                    if (string2 == null) {
                        strA03 = "";
                    } else {
                        String strA0w = C18N.A0w(C18O.A0w(string2, "//", 0), 1);
                        strA03 = C24750yX.A03(((C123075qq) C273418w.A0D(c200459eT.A02)).A01(C0RG.A0C, (String) C18O.A0w(strA0w, "content_token=", 0).get(1), null, Long.parseLong(C18N.A0w(C18O.A0w(strA0w, "?", 0), 0))));
                    }
                    Sticker sticker = c9sO.A00;
                    if (!C24750yX.areEqual(sticker.A08.toString(), strA03)) {
                        try {
                            Uri uriA04 = C0C4.A04(strA03);
                            if (uriA04 != null) {
                                C143476nB c143476nB = new C143476nB();
                                c143476nB.A02(sticker);
                                c143476nB.A07 = uriA04;
                                c143476nB.A08 = uriA04;
                                c9sO.A01.set(c143476nB.A00());
                                break;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    c9sO.A01.set(sticker);
                    break;
                } else {
                    c9sO.A01.set(null);
                    break;
                }
                break;
            default:
                ((AbstractC62992t9) this.A01).set(Boolean.TRUE);
                C32781af c32781af = (C32781af) this.A00;
                C32781af c32781af2 = C32781af.$redex_init_class;
                c32781af.A0A = false;
                c32781af.A0B = false;
                break;
        }
    }

    @NeverInline
    public C187678sK(Object obj, Object obj2, int i) {
        this.f520$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
