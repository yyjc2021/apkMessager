package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.marketplace.banner.plugins.moreoptionscta.MarketplaceMoreOptionsCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.DTj */
/* loaded from: classes6.dex */
public final class C28289DTj implements MailboxCallback {

    /* renamed from: $t */
    public final int f1352$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C28289DTj(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1352$t = i;
        this.A04 = obj3;
        this.A00 = obj;
        this.A02 = obj4;
        this.A03 = obj5;
        this.A01 = obj2;
    }

    public static final BSl A00(Long l, String str, String str2) {
        if (l == null || str == null || str2 == null) {
            return null;
        }
        return new BSl(l.longValue(), str, str2);
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Object obj2;
        switch (this.f1352$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String str = (String) C99364kY.A00.A00(45);
                NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str, this, 0), str);
                ((MailboxFutureImpl) this.A01).setNotification(str, notificationScopeA00);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOO(6, accountSession, this.A03, this.A04, this.A02, notificationScopeA00);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Context context = (Context) this.A01;
                C24750yX.A0F(bool);
                boolean zBooleanValue = bool.booleanValue();
                AbstractC165627oS.A0N().A06(new RunnableC28797Dgw(context, C27791Ba.A00(context, 49494), zBooleanValue));
                Bundle bundle = (Bundle) this.A02;
                if (bundle != null) {
                    C5JW c5jw = (C5JW) this.A00;
                    C82823sl c82823sl = (C82823sl) this.A03;
                    CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) bundle.getParcelable("notificationCtaLogger");
                    if (communityMessagingNotificationsLoggerModel != null) {
                        C5JW.A00(c5jw, communityMessagingNotificationsLoggerModel);
                        ThreadKey threadKeyA05 = ThreadKey.A05(AbstractC93754aD.A09(communityMessagingNotificationsLoggerModel.A07));
                        String strA00 = communityMessagingNotificationsLoggerModel.A09;
                        if (strA00 == null) {
                            strA00 = AbstractC93724aA.A00(330);
                        }
                        C24750yX.A0G(strA00, 1);
                        c82823sl.A0I(null, threadKeyA05, null, strA00, zBooleanValue);
                        break;
                    }
                }
                break;
            case 2:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null) {
                    MarketplaceMoreOptionsCtaHandler marketplaceMoreOptionsCtaHandler = (MarketplaceMoreOptionsCtaHandler) this.A04;
                    Activity activity = (Activity) this.A00;
                    ThreadKey threadKey = (ThreadKey) this.A02;
                    ThreadSummary threadSummary = (ThreadSummary) this.A03;
                    C0X0 c0x0 = (C0X0) this.A01;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    BSl bSlA00 = A00(ecs.mResultSet.getNullableLong(0, 2), AbstractC22357AkI.A0q(ecs, 0), AbstractC22357AkI.A0p(ecs, 0));
                    if (bSlA00 != null) {
                        builderA0x.add((Object) bSlA00);
                    }
                    BSl bSlA002 = A00(ecs.mResultSet.getNullableLong(0, 5), AbstractC22357AkI.A0t(ecs, 0), AbstractC22357AkI.A0s(ecs, 0));
                    if (bSlA002 != null) {
                        builderA0x.add((Object) bSlA002);
                    }
                    BSl bSlA003 = A00(AbstractC22357AkI.A0h(ecs, 0), ecs.mResultSet.getString(0, 10), AbstractC22357AkI.A0v(ecs, 0));
                    if (bSlA003 != null) {
                        builderA0x.add((Object) bSlA003);
                    }
                    BSl bSlA004 = A00(ecs.mResultSet.getNullableLong(0, 11), ecs.mResultSet.getString(0, 13), AbstractC22357AkI.A0x(ecs, 0));
                    if (bSlA004 != null) {
                        builderA0x.add((Object) bSlA004);
                    }
                    BSl bSlA005 = A00(ecs.mResultSet.getNullableLong(0, 14), AbstractC22357AkI.A10(ecs, 0), AbstractC22357AkI.A0z(ecs, 0));
                    if (bSlA005 != null) {
                        builderA0x.add((Object) bSlA005);
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                    FbUserSession fbUserSession = marketplaceMoreOptionsCtaHandler.A01;
                    C1F6 c1f6 = new C1F6();
                    c1f6.A07(ImmutableList.copyOf(marketplaceMoreOptionsCtaHandler.A0B.A03()));
                    c1f6.A07(((C30301Nb) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A06)).A00(fbUserSession));
                    ImmutableSet immutableSetBuild = c1f6.build();
                    if (immutableSetBuild != null) {
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        C4GG c4ggA0e = C18N.A0e(immutableListA01);
                        while (c4ggA0e.hasNext()) {
                            BSl bSl = (BSl) c4ggA0e.next();
                            if (immutableSetBuild.contains(bSl.A02)) {
                                builderA0x2.add((Object) bSl);
                            }
                        }
                        immutableListA01 = C1C4.A01(builderA0x2);
                    }
                    C273418w.A0E(marketplaceMoreOptionsCtaHandler.A07).execute(new RunnableC28901Dic(activity, c0x0, marketplaceMoreOptionsCtaHandler, threadKey, threadSummary, immutableListA01));
                    break;
                }
                break;
            case 3:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C56332fO c56332fO = (C56332fO) this.A01;
                C24750yX.A0F(c56332fO);
                EnumC198449Za enumC198449Za = (EnumC198449Za) this.A00;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null || (string = obj2.toString()) == null) {
                    string = "-1";
                }
                TTy.A01(c56332fO, (EnumC77263iL) this.A03, enumC198449Za, (EnumC56823SXl) this.A02, string);
                break;
        }
    }
}
