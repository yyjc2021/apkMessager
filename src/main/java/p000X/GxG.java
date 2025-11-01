package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchEnd;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GxG implements MailboxCallback {

    /* renamed from: $t */
    public final int f1977$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public GxG(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f1977$t = i;
        this.A00 = obj3;
        this.A01 = obj4;
        this.A02 = obj;
        this.A04 = str;
        this.A03 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException, IOException {
        Throwable e;
        NullPointerException nullPointerExceptionA0R;
        String strA0e;
        ECS ecs;
        ECS ecs2;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        ECV ecvA02;
        String strA00;
        String str;
        int i2;
        switch (this.f1977$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                ecvA02 = ECV.A02(this, 38);
                strA00 = "MCAMailboxCommunity";
                str = "QueryChatTemplatesFromCommunityCategory";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                break;
            case 1:
                C5RU c5ru = (C5RU) obj;
                int i3 = c5ru.A00;
                if (i3 == 0) {
                    ((F87) AbstractC165617oR.A0o(this.A02)).A01(EDK.A01(this.A00, this.A01, 19), this.A04);
                    return;
                }
                if (i3 == 1) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c5ru.A01);
                    sbA0k.append(':');
                    strA0e = AnonymousClass001.A0e(c5ru.A02, sbA0k);
                } else {
                    strA0e = "Fetch info failed";
                }
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                C24750yX.A0G(strA0e, 1);
                C32157F0a c32157F0a = new C32157F0a();
                c32157F0a.A00 = strA0e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC62992t9.set(c32157F0a);
                return;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) <= 0 || !ecsA0e.mResultSet.getBoolean(0, 0)) {
                    return;
                }
                C144996pk.A00(new OpenMessageServerFetchEnd(this.A04.hashCode()));
                ((C70063Ja) this.A00).A00(true);
                ((C4GJ) ((C0M4) this.A01).get()).A09(ECr.A00(this.A03, 65));
                return;
            case 3:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null || C18N.A04(ecsA0e2) <= 0) {
                    return;
                }
                C144996pk.A00(new OpenMessageServerFetchEnd(this.A04.hashCode()));
                ((C70063Ja) this.A00).A00(ecsA0e2.mResultSet.getBoolean(0, 0));
                ((C4GJ) ((C0M4) this.A01).get()).A09(ECr.A00(this.A03, 66));
                return;
            case 4:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                ImmutableList.Builder builder = ImmutableList.builder();
                if (ecsA0n != null) {
                    int iA04 = C18N.A04(ecsA0n);
                    for (int i4 = 0; i4 < iA04; i4++) {
                        String strA0s = AbstractC22357AkI.A0s(ecsA0n, i4);
                        if (strA0s == null) {
                            strA0s = "";
                        }
                        String strA0v = AbstractC22357AkI.A0v(ecsA0n, i4);
                        String str2 = strA0v != null ? strA0v : "";
                        C2N6.A07(strA0s, "messageId");
                        C41331rM c41331rM = (C41331rM) this.A03;
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        ImmutableList immutableListA02 = C41331rM.A02(c41331rM, AbstractC22357AkI.A0x(ecsA0n, i4), ecsA0n.mResultSet.getString(i4, 13), str2);
                        C51b c51b = C41331rM.A01(c41331rM).A0F(fbUserSession) ? C51b.A0K : ((ThreadSummary) this.A02).A0i.A1L() ? C51b.A0F : C51b.A07;
                        String strValueOf = String.valueOf(AbstractC22357AkI.A0o(ecsA0n, i4));
                        String str3 = this.A04;
                        C2N6.A07(str3, "threadKey");
                        ThreadSummary threadSummary = (ThreadSummary) this.A02;
                        Long nullableLong = ecsA0n.mResultSet.getNullableLong(i4, 7);
                        builder.add((Object) new MessageSearchMessageModel(threadSummary, c51b, immutableListA02, AnonymousClass001.A0K(), null, ecsA0n.mResultSet.getNullableLong(i4, 7), null, str2, strA0s, ecsA0n.mResultSet.getString(i4, 10), AbstractC22357AkI.A0w(ecsA0n, i4), strValueOf, ecsA0n.mResultSet.getString(i4, 8), AbstractC93734aB.A16(ecsA0n, i4, 8), str3, nullableLong == null ? 0L : AbstractC93734aB.A07(nullableLong.longValue()), false));
                    }
                }
                Object obj2 = this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ((C4GJ) AbstractC29061Hl.A06(fbUserSession2, 16585)).A09(ECr.A00(obj2, 67));
                C41331rM.A05(fbUserSession2, 2);
                ((HNG) this.A00).Bwj(C1C4.A01(builder));
                return;
            case 5:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null || Integer.valueOf(C18N.A04(ecs)).intValue() <= 0 || (ecs2 = (ECS) mailboxNullable.value) == null || Integer.valueOf(ecs2.mResultSet.getInteger(0, 0)).intValue() <= 0) {
                    return;
                }
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A02;
                abstractC89134Dp.DGk();
                ((Set) this.A03).remove(abstractC89134Dp);
                C141616ju c141616ju = (C141616ju) this.A00;
                String str4 = this.A04;
                C24750yX.A0G(str4, 1);
                C9Xo c9XoA01 = C141616ju.A01(c141616ju);
                int iA00 = C141616ju.A00(c141616ju, str4, null, null);
                C1BN.A0A();
                C9Xo.A00(c9XoA01).markerPoint(814299525, iA00, AbstractC93724aA.A00(1170), (String) null);
                if (c9XoA01.A01 != null) {
                    AbstractC85643yp.A01(C9Xo.A00(c9XoA01), C0RG.A0N, AbstractC165597oP.A00(52), TimeUnit.NANOSECONDS, 814299525, iA00);
                    return;
                }
                return;
            case 6:
                C32189F4o c32189F4o = (C32189F4o) this.A00;
                SettableFuture settableFuture = (SettableFuture) this.A01;
                Context context = (Context) this.A02;
                String str5 = this.A04;
                try {
                    String str6 = ((C26163CVa) obj).A04;
                    if (str6 == null) {
                        nullPointerExceptionA0R = AnonymousClass001.A0R("mCATamAttachmentManagerFilePathString in MCATamAttachmentManagerResolveContentTokenResult was null");
                    } else {
                        FileInputStream fileInputStream = new FileInputStream(AnonymousClass001.A0G(str6));
                        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(C0C4.A04(str5));
                        if (outputStreamOpenOutputStream != null) {
                            C32189F4o.A00(c32189F4o, settableFuture, fileInputStream, outputStreamOpenOutputStream, str5);
                            return;
                        } else {
                            fileInputStream.close();
                            nullPointerExceptionA0R = AnonymousClass001.A0R("Failed to open URI shared by MWA");
                        }
                    }
                    settableFuture.setException(nullPointerExceptionA0R);
                    return;
                } catch (IOException e2) {
                    e = e2;
                    C18960nH.A08(C32189F4o.class, "Failed to open stream from returned input uri or provided output uri", e, new Object[0]);
                    settableFuture.setException(e);
                    return;
                } catch (NullPointerException e3) {
                    C18960nH.A08(C32189F4o.class, "Failed to parse destination audio uri", e3, e3);
                    e = AnonymousClass001.A0R("Failed to parse destination audio uri");
                    settableFuture.setException(e);
                    return;
                } catch (SecurityException e4) {
                    C18960nH.A08(C32189F4o.class, "Failed to parse destination audio uri", e4, e4);
                    settableFuture.setException(new SecurityException("Failed to parse destination audio uri", e4));
                    return;
                }
            case 7:
                C32190F4p c32190F4p = (C32190F4p) this.A00;
                SettableFuture settableFuture2 = (SettableFuture) this.A01;
                String str7 = this.A04;
                Context context2 = (Context) this.A03;
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                Object obj3 = mailboxNullable2.value;
                if (obj3 == null) {
                    C18960nH.A03(C32190F4p.class, "Failed to fetch e2ee image from mailbox api");
                    settableFuture2.setException(AnonymousClass001.A0R(AbstractC22351AkC.A00(588)));
                    return;
                }
                if (C18N.A04((ECS) obj3) == 0) {
                    String strA002 = AbstractC22351AkC.A00(350);
                    C18960nH.A03(C32190F4p.class, strA002);
                    settableFuture2.setException(AnonymousClass001.A0L(strA002));
                    return;
                }
                String strA0n = AbstractC22357AkI.A0n((ECS) mailboxNullable2.value, 0);
                if (!TextUtils.isEmpty(strA0n)) {
                    C32190F4p.A00(context2, C2F8.A01(C0C4.A04(strA0n)).A04(), c32190F4p, settableFuture2, str7);
                    return;
                }
                String strA003 = AbstractC22351AkC.A00(379);
                C18960nH.A03(C32190F4p.class, strA003);
                settableFuture2.setException(AnonymousClass001.A0L(strA003));
                return;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                ecvA02 = ECV.A02(this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                strA00 = "MCAMailboxMessengerSafetyInterventionPlatform";
                str = "MarkSafetyInterventionAsDismissedForThread";
                i2 = 1;
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                ecvA02 = ECV.A02(this, 155);
                strA00 = AbstractC44809L6o.A00(91);
                str = "GetReactionsV2Details";
                i = 0;
                L7B l7b2 = C46268LvK.A00;
                i2 = 0;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, ecvA02);
    }
}
