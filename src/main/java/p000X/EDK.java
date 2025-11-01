package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.marketplace.plugins.threadsettings.secondarydata.ThreadSettingsMarketplaceSecondaryDataLoader;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.plugins.threadsettingslifecycle.threadsession.TamThreadSessionManager;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.google.gson.Gson;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EDK implements MailboxCallback {

    /* renamed from: $t */
    public final int f1622$t;
    public final Object A00;
    public final Object A01;

    public EDK(Message message, GTG gtg, int i) {
        this.f1622$t = i;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                this.A00 = gtg;
                this.A01 = message;
                break;
            default:
                this.A00 = gtg;
                this.A01 = message;
                break;
        }
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                return 4;
        }
    }

    public static EDK A01(Object obj, Object obj2, int i) {
        return new EDK(obj, obj2, i);
    }

    public static void A02(Message message, GTG gtg) {
        ((MessagingPerformanceLogger) gtg.A0P.get()).A0p(message.A1g, "send_api_end");
    }

    public static void A03(MailboxObservable mailboxObservable, Object obj, Object obj2, int i) {
        mailboxObservable.addResultCallback(new EDK(obj, obj2, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:1037:0x0952 A[PHI: r6
      0x0952: PHI (r6v18 X.0Kg) = (r6v43 X.0Kg), (r6v44 X.0Kg), (r6v45 X.0Kg) binds: [B:1036:0x094e, B:1027:0x08f7, B:1029:0x08fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:808:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:963:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:977:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x075d  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        GL4 gl4;
        Object obj2;
        ImmutableList.Builder builder;
        Object obj3;
        String string;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        ECV ecvA02;
        String str;
        String str2;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        Object c127375zL;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str3;
        String str4;
        Long lA0Y;
        ThreadKey threadKeyA0A;
        Boolean nullableBoolean;
        Object obj4;
        AbstractC62992t9 abstractC62992t9;
        ECS ecs;
        Object obj5;
        GTG gtg;
        String str5;
        String str6;
        GTG gtg2;
        String str7;
        String str8;
        Function1 function1;
        ImmutableList immutableListA0c;
        long jLongValue;
        C51b c51b;
        Object messageSearchThreadModel;
        C51b c51b2;
        int iIntValue;
        Object objA17;
        AbstractC62992t9 abstractC62992t92;
        ECS ecs2;
        InterfaceC09350Kg interfaceC09350Kg;
        Object objValueOf;
        InterfaceC09350Kg interfaceC09350Kg2;
        G33 g33;
        Number number;
        Context contextA0B;
        boolean zA1Y;
        C273418w c273418w;
        Number number2;
        ECS ecs3;
        ECS ecs4;
        ECS ecs5;
        GTG gtg3;
        Message message;
        String str9;
        String str10;
        Object c0ak;
        HPM hpm;
        boolean z2;
        ECS ecs6;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        int iIntValue2;
        boolean z3;
        boolean z4;
        switch (this.f1622$t) {
            case 0:
                Object obj6 = ((MailboxNullable) obj).value;
                gl4 = null;
                if (obj6 != null) {
                    builder = ImmutableList.builder();
                    Iterator itA10 = AbstractC22353AkE.A10(obj6);
                    while (itA10.hasNext()) {
                        AbstractMap abstractMap = (AbstractMap) itA10.next();
                        Object obj7 = abstractMap.get("DeviceId");
                        Preconditions.checkNotNull(obj7);
                        String string2 = obj7.toString();
                        Object obj8 = abstractMap.get("PublicIdentityKey");
                        Preconditions.checkNotNull(obj8);
                        String string3 = obj8.toString();
                        Object obj9 = abstractMap.get("FirstSeenTimestampMs");
                        Preconditions.checkNotNull(obj9);
                        Long l = (Long) obj9;
                        if (abstractMap.containsKey("DeviceName")) {
                            Object obj10 = abstractMap.get("DeviceName");
                            Preconditions.checkNotNull(obj10);
                            string = obj10.toString();
                        } else {
                            string = null;
                        }
                        Object obj11 = abstractMap.get("IsCurrentDevice");
                        Preconditions.checkNotNull(obj11);
                        Boolean bool = (Boolean) obj11;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Integer num = C0RG.A00;
                        HashSet hashSetA0m = ECJ.A0m(num, "deviceEndpointType", hashSetA0x, hashSetA0x);
                        C2N6.A07(string3, "publicIdentityKey");
                        C2N6.A07(string2, "deviceId");
                        C2N6.A07(l, "firstSeenTimestampMs");
                        C2N6.A07(bool, "isCurrentDevice");
                        builder.add((Object) new GL4(bool, num, l, string2, string, string3, hashSetA0m));
                    }
                    obj3 = this.A01;
                    abstractC62992t92 = (AbstractC62992t9) obj3;
                    objA17 = builder.build();
                    abstractC62992t92.set(objA17);
                    return;
                }
                ECF.A1Z(this.A01, gl4);
                return;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                gl4 = null;
                if (mailboxNullable != null && (obj2 = mailboxNullable.value) != null) {
                    ECS ecs7 = (ECS) obj2;
                    if (C18N.A04(ecs7) == 1) {
                        byte[] blob = ecs7.mResultSet.getBlob(0, 2);
                        Long nullableLong = ecs7.mResultSet.getNullableLong(0, 1);
                        if (blob != null && nullableLong != null) {
                            String strA03 = AbstractC29151Hw.A01.A03(blob);
                            long jLongValue2 = nullableLong.longValue();
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            Boolean bool2 = Boolean.FALSE;
                            Integer num2 = C0RG.A01;
                            HashSet hashSetA0m2 = ECJ.A0m(num2, "deviceEndpointType", hashSetA0x2, hashSetA0x2);
                            C2N6.A07(strA03, "publicIdentityKey");
                            Long lValueOf = Long.valueOf(jLongValue2 * 1000);
                            C2N6.A07(lValueOf, "firstSeenTimestampMs");
                            gl4 = new GL4(bool2, num2, lValueOf, "", null, strA03, hashSetA0m2);
                        }
                    }
                }
                ECF.A1Z(this.A01, gl4);
                return;
            case 2:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                ECV ecvA022 = ECV.A02(this, 50);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0R, 0, 0, "MCAMailboxCommunity", "BroadcastChannelsInviteCount", ecvA022);
                return;
            case 3:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A01;
                ECV ecv = new ECV(this, 67);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, false, 0, 1, "MCAMailboxCommunity", "RemoveCommunityUserBadges", ecv);
                return;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 86);
                str = "MCAMailboxFTS";
                str2 = "MessengerFTSInsertTasksToFetchOccamAndIndexEB";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
                return;
            case 5:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = new C127375zL();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 88);
                str3 = "MCAMailboxFTS";
                str4 = "IndexEBMessagesProgressGetStatus";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 101);
                str = "MCAMailboxInboxFolders";
                str2 = "DeleteMPFolderFromInbox";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
                return;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 110);
                str = "MCAMailboxMemories";
                str2 = "FetchConsentForInboxTray";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
                return;
            case 8:
                g33 = (G33) obj;
                if (g33 == null || (number = g33.A01) == null) {
                    return;
                }
                C32772FbK c32772FbK = (C32772FbK) this.A01;
                C273418w.A0G(c32772FbK.A05);
                contextA0B = AbstractC93734aB.A0B((View) this.A00);
                zA1Y = AbstractC22359AkK.A1Y(g33.A00);
                c273418w = c32772FbK.A04;
                C51S c51sA0N = ECH.A0N(c273418w);
                long jLongValue3 = number.longValue();
                ThreadKey threadKeyA0A2 = !zA1Y ? ThreadKey.A0A(jLongValue3) : c51sA0N.A02(jLongValue3);
                String str11 = g33.A03;
                EnumC28021Bz enumC28021Bz = EnumC28021Bz.A2W;
                Preconditions.checkNotNull(contextA0B);
                Preconditions.checkNotNull(threadKeyA0A2);
                Preconditions.checkNotNull(str11);
                Intent intentA0A = ECI.A0A(contextA0B, threadKeyA0A2, ThreadViewActivity.class);
                intentA0A.putExtra("extra_thread_view_message_to_show", new MessageDeepLinkInfo(null, null, str11, "", AnonymousClass001.A0x(), 1L, -1L, false));
                intentA0A.putExtra("extra_thread_view_source", enumC28021Bz);
                intentA0A.setExtrasClassLoader(ThreadViewActivity.class.getClassLoader());
                AbstractC10200Or.A09(contextA0B, intentA0A);
                return;
            case 9:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                Long lA0Y2 = (mailboxNullable2 == null || (number2 = (Number) mailboxNullable2.value) == null) ? null : AbstractC93744aC.A0Y(number2);
                ECF.A1Z(this.A00, lA0Y2);
                if (lA0Y2 != null) {
                    GRJ.A01.put(this.A01, lA0Y2);
                    return;
                }
                return;
            case 10:
            case 11:
            default:
                ((GCU) this.A01).A00.A00((MutableLiveData) this.A00, obj);
                return;
            case 12:
                C32682FVy c32682FVy = (C32682FVy) obj;
                ImmutableList immutableListA05 = AbstractC88604Ay.A01(c32682FVy.A01).A03(ECW.A00(this, 11)).A05();
                AbstractC62992t9 abstractC62992t93 = (AbstractC62992t9) this.A01;
                String str12 = c32682FVy.A00;
                FUQ fuq = new FUQ();
                fuq.A01 = str12;
                fuq.A00 = immutableListA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC62992t92 = abstractC62992t93;
                objA17 = fuq;
                abstractC62992t92.set(objA17);
                return;
            case 13:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (ecs3 = (ECS) mailboxNullable3.value) == null) {
                    return;
                }
                C34177GAy c34177GAy = (C34177GAy) this.A01;
                Function1 function12 = (Function1) this.A00;
                ecs3.mResultSet.getCount();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int iA04 = C18N.A04(ecs3);
                for (int i2 = 0; i2 < iA04; i2++) {
                    String string4 = ecs3.mResultSet.getString(i2, 0);
                    if (string4 != null && AbstractC18180ln.A0g(string4) != null) {
                        arrayListA0t.add(String.valueOf(AbstractC93734aB.A16(ecs3, i2, 0)));
                        Integer nullableInteger = ecs3.mResultSet.getNullableInteger(i2, 1);
                        int iA00 = A00(C0RG.A00);
                        if (nullableInteger == null || nullableInteger.intValue() != iA00) {
                            int iA002 = A00(C0RG.A0Y);
                            if (nullableInteger == null || nullableInteger.intValue() != iA002) {
                                int iA003 = A00(C0RG.A01);
                                if (nullableInteger == null || nullableInteger.intValue() != iA003) {
                                    int iA004 = A00(C0RG.A0C);
                                    if (nullableInteger == null || nullableInteger.intValue() != iA004) {
                                        int iA005 = A00(C0RG.A0N);
                                        if (nullableInteger != null && nullableInteger.intValue() == iA005) {
                                            c34177GAy.A01++;
                                        }
                                    }
                                }
                            } else {
                                c34177GAy.A00++;
                            }
                        }
                    }
                }
                arrayListA0t.size();
                function12.invoke(arrayListA0t);
                return;
            case 14:
                G33 g332 = (G33) obj;
                if (g332 != null) {
                    AbstractC272018e.A05(147742);
                    FbUserSession fbUserSession = ((C35879H5r) this.A01).A00;
                    Context context = (Context) this.A00;
                    C24750yX.A0G(fbUserSession, 0);
                    FZ2 fz2 = (FZ2) AbstractC272018e.A07(context, 98800);
                    Number number3 = g332.A01;
                    if (number3 != null) {
                        C273418w.A0G(fz2.A03);
                        boolean zA1Y2 = C18O.A1Y(g332.A00, true);
                        C51S c51sA0N2 = ECH.A0N(fz2.A02);
                        long jLongValue4 = number3.longValue();
                        ThreadKey threadKeyA0A3 = zA1Y2 ? ThreadKey.A0A(jLongValue4) : c51sA0N2.A02(jLongValue4);
                        String str13 = g332.A03;
                        EnumC28021Bz enumC28021Bz2 = EnumC28021Bz.A2W;
                        Preconditions.checkNotNull(threadKeyA0A3);
                        Intent intentA0A2 = ECI.A0A(context, threadKeyA0A3, ThreadViewActivity.class);
                        if (str13 != null) {
                            intentA0A2.putExtra("extra_thread_view_message_to_show", ECJ.A0P(str13));
                        }
                        intentA0A2.putExtra("extra_thread_view_source", enumC28021Bz2);
                        intentA0A2.setExtrasClassLoader(ThreadViewActivity.class.getClassLoader());
                        AbstractC10200Or.A09(context, intentA0A2);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                g33 = (G33) obj;
                if (g33 == null || (number = g33.A01) == null) {
                    return;
                }
                contextA0B = (Context) this.A00;
                zA1Y = AbstractC22359AkK.A1Y(g33.A00);
                c273418w = (C273418w) this.A01;
                C51S c51sA0N3 = ECH.A0N(c273418w);
                long jLongValue32 = number.longValue();
                if (!zA1Y) {
                }
                String str112 = g33.A03;
                EnumC28021Bz enumC28021Bz3 = EnumC28021Bz.A2W;
                Preconditions.checkNotNull(contextA0B);
                Preconditions.checkNotNull(threadKeyA0A2);
                Preconditions.checkNotNull(str112);
                Intent intentA0A3 = ECI.A0A(contextA0B, threadKeyA0A2, ThreadViewActivity.class);
                intentA0A3.putExtra("extra_thread_view_message_to_show", new MessageDeepLinkInfo(null, null, str112, "", AnonymousClass001.A0x(), 1L, -1L, false));
                intentA0A3.putExtra("extra_thread_view_source", enumC28021Bz3);
                intentA0A3.setExtrasClassLoader(ThreadViewActivity.class.getClassLoader());
                AbstractC10200Or.A09(contextA0B, intentA0A3);
                return;
            case 16:
                Boolean bool3 = (Boolean) obj;
                C22G c22gA0G = AbstractC22357AkI.A0G(((C34635Gcl) this.A01).A02);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                C24750yX.A0F(bool3);
                boolean zBooleanValue = bool3.booleanValue();
                c27341Ct0.A06 = zBooleanValue;
                c27341Ct0.A05 = !zBooleanValue;
                c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                return;
            case 17:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                if (mailboxNullable4 == null || (ecs4 = (ECS) mailboxNullable4.value) == null) {
                    return;
                }
                G5p g5p = (G5p) this.A01;
                G7g g7g = (G7g) this.A00;
                String str14 = g5p.A0A;
                if (str14 == null || !str14.equals(ecs4.mResultSet.getString(0, 0))) {
                    return;
                }
                if (ecs4.mResultSet.getInteger(0, 1) == 2 && ECS.A00(ecs4, 0, 2) == 2) {
                    G7g g7g2 = g5p.A05;
                    if (g7g2 != null) {
                        g5p.A0B = false;
                        G5p.A00(g5p.A02, g7g2, g5p, str14, false);
                        return;
                    }
                    return;
                }
                if (ecs4.mResultSet.getInteger(0, 1) == 3 || AbstractC22357AkI.A01(ecs4, 0) == 3) {
                    g5p.A0B = true;
                    g7g.A00(str14, AnonymousClass001.A0t(), false);
                    return;
                }
                return;
            case 18:
                Number number4 = (Number) AbstractC22359AkK.A0z(obj);
                if (number4 == null || (lA0Y = AbstractC93744aC.A0Y(number4)) == null) {
                    ((GRi) this.A01).A0Z.add(this.A00);
                    return;
                }
                C1CP c1cpA0g = AbstractC22352AkD.A0g();
                c1cpA0g.A02((User) this.A00);
                c1cpA0g.A0M = lA0Y.longValue();
                ((GRi) this.A01).A0Z.add(ECF.A11(c1cpA0g));
                return;
            case 19:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                GroupInviteLinkData groupInviteLinkData = null;
                uriA04 = null;
                uriA04 = null;
                Uri uriA04 = null;
                groupInviteLinkData = null;
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(0, 12);
                    FLX flx = FLX.values()[C18P.A03(ecsA0e.mResultSet.getNullableInteger(0, 20))];
                    HashSet hashSetA0x3 = AnonymousClass001.A0x();
                    long j = ecsA0e.mResultSet.getLong(0, 3);
                    String string5 = ecsA0e.mResultSet.getString(0, 0);
                    if (string5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String strA00 = AbstractC34251GEu.A00(string5);
                    C2N6.A07(strA00, "link");
                    C2N6.A07(flx, "linkJoinType");
                    int integer = ecsA0e.mResultSet.getInteger(0, 9);
                    String strA0n = AbstractC22357AkI.A0n(ecsA0e, 0);
                    ECF.A1Y(strA0n);
                    String strA0q = AbstractC22357AkI.A0q(ecsA0e, 0);
                    String strA0u = AbstractC22357AkI.A0u(ecsA0e, 0);
                    String string6 = ecsA0e.mResultSet.getString(0, 14);
                    long jA0A = AbstractC93754aD.A0A(ecsA0e.mResultSet.getNullableLong(0, 26));
                    String string7 = ecsA0e.mResultSet.getString(0, 27);
                    C2MT c2mt = C2MT.values()[C18P.A03(ecsA0e.mResultSet.getNullableInteger(0, 29))];
                    HashSet hashSetA0m3 = ECJ.A0m(c2mt, "threadStatus", hashSetA0x3, hashSetA0x3);
                    if (nullableLong2 != null) {
                        long jLongValue5 = nullableLong2.longValue();
                        int iOrdinal = flx.ordinal();
                        threadKeyA0A = iOrdinal != 5 ? iOrdinal != 6 ? ThreadKey.A0A(jLongValue5) : ThreadKey.A07(jLongValue5) : ThreadKey.A08(jLongValue5);
                    } else {
                        threadKeyA0A = null;
                    }
                    boolean z5 = ecsA0e.mResultSet.getBoolean(0, 10);
                    boolean z6 = ecsA0e.mResultSet.getBoolean(0, 11);
                    String string8 = ecsA0e.mResultSet.getString(0, 5);
                    if (string8 != null && string8.length() != 0) {
                        try {
                            uriA04 = C0C4.A04(AbstractC93734aB.A16(ecsA0e, 0, 5));
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    boolean z7 = ecsA0e.mResultSet.getBoolean(0, 13);
                    boolean zA1Y3 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, 0, 2);
                    boolean zBooleanValue2 = (nullableLong2 == null || (nullableBoolean = ecsA0e.mResultSet.getNullableBoolean(0, 28)) == null) ? false : nullableBoolean.booleanValue();
                    boolean zA1Y4 = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, 0, 31);
                    String string9 = ecsA0e.mResultSet.getString(0, 32);
                    if (string9 == null) {
                        string9 = "";
                    }
                    groupInviteLinkData = new GroupInviteLinkData(uriA04, flx, threadKeyA0A, c2mt, strA0q, string9, string6, string7, strA0u, strA00, strA0n, hashSetA0m3, integer, jA0A, j, z7, zBooleanValue2, zA1Y4, z6, z5, zA1Y3);
                }
                AbstractC62992t9 abstractC62992t94 = (AbstractC62992t9) this.A01;
                if (groupInviteLinkData == null) {
                    C32157F0a c32157F0a = new C32157F0a();
                    c32157F0a.A00 = "Fetch info failed";
                    abstractC62992t9 = abstractC62992t94;
                    obj4 = c32157F0a;
                } else {
                    C32158F0b c32158F0b = new C32158F0b();
                    c32158F0b.A00 = groupInviteLinkData;
                    abstractC62992t9 = abstractC62992t94;
                    obj4 = c32158F0b;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC62992t92 = abstractC62992t9;
                objA17 = obj4;
                abstractC62992t92.set(objA17);
                return;
            case 20:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C34820Gfu.A01(this.A01);
                C33773FvU c33773FvU = (C33773FvU) this.A00;
                if (zA1U) {
                    return;
                }
                EWI.A07(c33773FvU.A00);
                return;
            case 21:
                TD4 td4 = (TD4) obj;
                C24750yX.A0G(td4, 0);
                C27765D3a c27765D3a = (C27765D3a) this.A01;
                AbstractC62992t9 abstractC62992t95 = (AbstractC62992t9) this.A00;
                String strValueOf = String.valueOf(td4.A00);
                C2N6.A07(strValueOf, "messageId");
                C2N6.A07(strValueOf, "optimisticThreadingId");
                long jNow = c27765D3a.A03.now();
                long jNow2 = c27765D3a.A02.now() - 1000;
                C32977FgV c32977FgV = new C32977FgV();
                C2N6.A07(strValueOf, "messageId");
                c32977FgV.A02 = strValueOf;
                C2N6.A07(strValueOf, "optimisticThreadingId");
                c32977FgV.A03 = strValueOf;
                c32977FgV.A00 = jNow;
                c32977FgV.A01 = jNow2;
                if (strValueOf == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str15 = c32977FgV.A02;
                abstractC62992t9 = abstractC62992t95;
                obj4 = c32977FgV;
                if (str15 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC62992t92 = abstractC62992t9;
                objA17 = obj4;
                abstractC62992t92.set(objA17);
                return;
            case 22:
                C273418w.A0E(((C34652Gd4) this.A01).A04).execute(new RunnableC36031HBz((GCW) this.A00, (Boolean) obj));
                return;
            case 23:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null && C18N.A04(ecsA0e2) > 0) {
                    AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A01;
                    long jA0A2 = AbstractC22358AkJ.A0A(ecsA0e2, 0);
                    if (jA0A2 > 0) {
                        abstractC63092tJ.A0a(false, "on_thread_list_rendered_end");
                    }
                    abstractC63092tJ.A0S("selective_sync_remediation_updated_thread_count", jA0A2);
                    abstractC63092tJ.A0S("selective_sync_remediation_new_thread_count", ECS.A02(ecsA0e2, 0));
                }
                ((AbstractC63092tJ) this.A01).A0N(AbstractC93724aA.A00(101));
                return;
            case 24:
                Number number5 = (Number) ((MailboxNullable) obj).value;
                if (number5 == null || number5.longValue() <= 0) {
                    C34445GSt.A04((C34445GSt) this.A01, (FLF) this.A00, null);
                    return;
                }
                return;
            case 25:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                if (mailboxNullable5 != null && (ecs = (ECS) mailboxNullable5.value) != null) {
                    int iA042 = C18N.A04(ecs);
                    for (int i3 = 0; i3 < iA042; i3++) {
                        String strA0n2 = AbstractC22357AkI.A0n(ecs, i3);
                        if (strA0n2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ((C32129EzT) this.A01).A08.put(strA0n2, AbstractC22357AkI.A0p(ecs, i3));
                    }
                }
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 26:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                if (mailboxNullable6 == null || (obj5 = mailboxNullable6.value) == null) {
                    ((AbstractC62992t9) this.A01).setException(new Error("Failed to encrypt location"));
                    return;
                }
                AbstractC62992t9 abstractC62992t96 = (AbstractC62992t9) this.A01;
                Object obj12 = ((MailboxNullable) this.A00).value;
                if (obj12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                abstractC62992t92 = abstractC62992t96;
                objA17 = C18N.A17(obj12, obj5);
                abstractC62992t92.set(objA17);
                return;
            case 27:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                ThreadSettingsMarketplaceSecondaryDataLoader threadSettingsMarketplaceSecondaryDataLoader = (ThreadSettingsMarketplaceSecondaryDataLoader) this.A01;
                if (!threadSettingsMarketplaceSecondaryDataLoader.A04.get() || (ecs5 = (ECS) mailboxNullable7.value) == null || C18N.A04(ecs5) <= 0) {
                    return;
                }
                long j2 = ecs5.mResultSet.getLong(0, 1);
                if (j2 != threadSettingsMarketplaceSecondaryDataLoader.A05.getAndSet(j2)) {
                    threadSettingsMarketplaceSecondaryDataLoader.A03.A00(String.valueOf(j2), "marketplace_listing_id");
                }
                threadSettingsMarketplaceSecondaryDataLoader.A00 = (F8E) this.A00;
                return;
            case 28:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C57772iK c57772iK = (C57772iK) this.A01;
                UserKey userKey = (UserKey) this.A00;
                C57792iM c57792iM = c57772iK.A05;
                String str16 = userKey.f3830id;
                C24750yX.A0C(str16);
                c57792iM.A03(str16);
                C18960nH.A0N(C57772iK.__redex_internal_original_name, C18M.A00(713), userKey);
                return;
            case 29:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C57772iK c57772iK2 = (C57772iK) this.A01;
                UserKey userKey2 = (UserKey) this.A00;
                C57792iM c57792iM2 = c57772iK2.A05;
                String str17 = userKey2.f3830id;
                C24750yX.A0C(str17);
                c57792iM2.A02(str17);
                C18960nH.A0N(C57772iK.__redex_internal_original_name, "Error marking %s as unhidden on server", userKey2);
                return;
            case 30:
                if (((FW6) obj).A01) {
                    ((HNB) this.A00).Bpp();
                    return;
                } else {
                    C273418w.A06(((GJH) this.A01).A03).DBJ("MsysSendMessage", "Failed to send doc in armadillo thread.", 1);
                    return;
                }
            case 31:
                MailboxNullable mailboxNullable8 = (MailboxNullable) obj;
                Object obj13 = mailboxNullable8.value;
                if (obj13 != null) {
                    int iA043 = C18N.A04((ECS) obj13);
                    C30422EMl c30422EMl = (C30422EMl) this.A00;
                    if (iA043 == c30422EMl.A03.size()) {
                        SettableFuture settableFuture = c30422EMl.A04;
                        C475527g c475527g = c30422EMl.A01;
                        settableFuture.set(C475527g.A01(c475527g, c30422EMl.A02, mailboxNullable8));
                        ((C23K) c475527g.A03.get()).A01((InterfaceC76223ei) this.A01);
                        return;
                    }
                    return;
                }
                return;
            case 32:
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e3 != null) {
                    C37761kA c37761kA = (C37761kA) this.A00;
                    Map map = (Map) this.A01;
                    for (int i4 = 0; i4 < C18N.A04(ecsA0e3); i4++) {
                        Object obj14 = map.get(Long.valueOf(AbstractC22358AkJ.A0A(ecsA0e3, i4)));
                        AnonymousClass066.A00(obj14);
                        Pair pair = (Pair) obj14;
                        C1OF c1ofA0e = ECF.A0e(c37761kA.A01);
                        C5QF c5qf = new C5QF();
                        c5qf.A05(C2A9.A0A);
                        c5qf.A0D(AbstractC22357AkI.A0o(ecsA0e3, i4));
                        c5qf.A0V = C2M7.A00(null, Integer.valueOf(ecsA0e3.mResultSet.getInteger(i4, 0)), AbstractC22357AkI.A0q(ecsA0e3, i4));
                        c5qf.A1q = AbstractC22357AkI.A0p(ecsA0e3, i4);
                        GB0 gb0 = new GB0();
                        gb0.A00((Integer) pair.first);
                        gb0.A04 = (String) pair.second;
                        gb0.A02 = C5QL.PERMANENT_FAILURE;
                        c5qf.A07(new SendError(gb0));
                        c1ofA0e.A0G(AbstractC93734aB.A0g(c5qf), "MsysErrorNotificationHandler");
                    }
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                gtg = (GTG) this.A00;
                A02((Message) this.A01, gtg);
                List list6 = ((C32642FTc) obj).A00;
                str5 = list6 != null ? (String) C18N.A0p(list6) : null;
                str6 = "Something's wrong with sending audio message";
                GTG.A0J(gtg, str6, str5);
                return;
            case 34:
                gtg = (GTG) this.A00;
                A02((Message) this.A01, gtg);
                List list7 = ((C32646FTg) obj).A00;
                str5 = list7 != null ? (String) C18N.A0p(list7) : null;
                str6 = "Something's wrong with sending sticker message";
                GTG.A0J(gtg, str6, str5);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                gtg3 = (GTG) this.A00;
                message = (Message) this.A01;
                Boolean bool4 = (Boolean) obj;
                GTG.A0C(message, gtg3, "send_api_end");
                if (bool4 != null && bool4.booleanValue()) {
                    return;
                }
                str9 = "MsysFacebookMutationService";
                str10 = "Something's wrong with forwarding message";
                C18960nH.A0E(str9, str10);
                GTG.A0F(message.A0V, gtg3, str10);
                return;
            case 36:
                gtg = (GTG) this.A00;
                A02((Message) this.A01, gtg);
                List list8 = ((C32648FTi) obj).A00;
                str5 = list8 != null ? (String) C18N.A0p(list8) : null;
                str6 = "Something's wrong with sending video message";
                GTG.A0J(gtg, str6, str5);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                gtg = (GTG) this.A00;
                A02((Message) this.A01, gtg);
                List list9 = ((FW6) obj).A00;
                str5 = list9 != null ? (String) C18N.A0p(list9) : null;
                str6 = "Something's wrong with sending file message";
                GTG.A0J(gtg, str6, str5);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                FW7 fw7 = (FW7) obj;
                gtg2 = (GTG) this.A00;
                GTG.A0C((Message) this.A01, gtg2, "send_api_end");
                str7 = fw7.A01;
                str8 = fw7.A00;
                GTG.A0J(gtg2, str7, str8);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                gtg3 = (GTG) this.A00;
                message = (Message) this.A01;
                GTG.A0C(message, gtg3, "send_api_end");
                if (((FSH) obj).A00 != null) {
                    return;
                }
                str9 = "MsysFacebookMutationService";
                str10 = "Something's wrong with forwarding message";
                C18960nH.A0E(str9, str10);
                GTG.A0F(message.A0V, gtg3, str10);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                gtg3 = (GTG) this.A00;
                message = (Message) this.A01;
                GTG.A0C(message, gtg3, "send_api_end");
                if (((FSG) obj).A00 == null) {
                    str9 = "MsysFacebookMutationService";
                    str10 = "Something's wrong with sharing message";
                    C18960nH.A0E(str9, str10);
                    GTG.A0F(message.A0V, gtg3, str10);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                gtg3 = (GTG) this.A00;
                message = (Message) this.A01;
                GTG.A0C(message, gtg3, "send_api_end");
                if (((FSG) obj).A00 == null) {
                    str9 = "MsysFacebookMutationService";
                    str10 = "Something's wrong with forwarding message with attachment";
                    C18960nH.A0E(str9, str10);
                    GTG.A0F(message.A0V, gtg3, str10);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C32658FTx c32658FTx = (C32658FTx) obj;
                gtg2 = (GTG) this.A00;
                GTG.A0C((Message) this.A01, gtg2, "send_api_end");
                str7 = c32658FTx.A00;
                str8 = c32658FTx.A01;
                GTG.A0J(gtg2, str7, str8);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                FW4 fw4 = (FW4) obj;
                gtg2 = (GTG) this.A00;
                GTG.A0C((Message) this.A01, gtg2, "send_api_end");
                str7 = fw4.A01;
                str8 = fw4.A00;
                GTG.A0J(gtg2, str7, str8);
                return;
            case 44:
                FW9 fw9 = (FW9) obj;
                gtg2 = (GTG) this.A00;
                GTG.A0C((Message) this.A01, gtg2, "send_api_end");
                str7 = fw9.A01;
                str8 = fw9.A00;
                GTG.A0J(gtg2, str7, str8);
                return;
            case 45:
                C41331rM.A06((FbUserSession) this.A00, 0);
                return;
            case 46:
                C127375zL c127375zL2 = (C127375zL) obj;
                C24750yX.A0G(c127375zL2, 0);
                Boolean bool5 = false;
                if (bool5.equals(c127375zL2.A00)) {
                    Object obj15 = this.A01;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(anonymousClass473, 98328);
                    EDK edkA01 = A01(anonymousClass473, obj15, 45);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edkA01);
                    if (interfaceExecutorC879147rA0P.CtE(A01(mailboxFeature, mailboxFutureImplA06, 4))) {
                        return;
                    }
                    mailboxFutureImplA06.cancel(false);
                    return;
                }
                return;
            case 47:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n != null) {
                    C41331rM c41331rM = (C41331rM) this.A01;
                    function1 = (Function1) this.A00;
                    if (C18N.A04(ecsA0n) > 0) {
                        FbUserSession fbUserSessionA0K = C18P.A0K();
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        int iA044 = C18N.A04(ecsA0n);
                        for (int i5 = 0; i5 < iA044; i5++) {
                            String strA16 = AbstractC93734aB.A16(ecsA0n, i5, 0);
                            Integer nullableInteger2 = ecsA0n.mResultSet.getNullableInteger(i5, 12);
                            Long nullableLong3 = ecsA0n.mResultSet.getNullableLong(i5, 11);
                            String strA0t = AbstractC22357AkI.A0t(ecsA0n, i5);
                            String strA0u2 = AbstractC22357AkI.A0u(ecsA0n, i5);
                            Long nullableLong4 = ecsA0n.mResultSet.getNullableLong(i5, 13);
                            if (nullableInteger2 != null && strA0t != null) {
                                if (nullableLong3 == null || !((iIntValue = nullableInteger2.intValue()) == 16 || iIntValue == 15)) {
                                    C24750yX.A0F(strA16);
                                    jLongValue = Long.parseLong(strA16);
                                } else {
                                    jLongValue = nullableLong3.longValue();
                                }
                                ThreadSummary threadSummaryA00 = C41331rM.A00(nullableLong4, strA0t, strA0u2, nullableInteger2.intValue(), jLongValue, AbstractC76803hP.A01(fbUserSessionA0K));
                                if (((int) ecsA0n.mResultSet.getLong(i5, 1)) == 1) {
                                    String strA0r = AbstractC22357AkI.A0r(ecsA0n, i5);
                                    C2N6.A07(strA0r, "message");
                                    String strA0q2 = AbstractC22357AkI.A0q(ecsA0n, i5);
                                    C2N6.A07(strA0q2, "messageId");
                                    String strA0s = AbstractC22357AkI.A0s(ecsA0n, i5);
                                    C24750yX.A0C(AbstractC22357AkI.A0r(ecsA0n, i5));
                                    ImmutableList immutableListA03 = C41331rM.A03(strA0s);
                                    if (C41331rM.A01(c41331rM).A0F(fbUserSessionA0K)) {
                                        c51b2 = C51b.A0K;
                                    } else {
                                        ThreadKey threadKey = threadSummaryA00.A0i;
                                        c51b2 = (threadKey.A1L() || threadKey.A11()) ? C51b.A0F : C51b.A07;
                                    }
                                    String strValueOf2 = String.valueOf(jLongValue);
                                    C2N6.A07(strValueOf2, "threadKey");
                                    messageSearchThreadModel = new MessageSearchMessageModel(threadSummaryA00, c51b2, immutableListA03, false, null, null, null, strA0r, strA0q2, AbstractC22357AkI.A0u(ecsA0n, i5), null, strA16, ecsA0n.mResultSet.getString(i5, 7), AbstractC93734aB.A16(ecsA0n, i5, 7), strValueOf2, AbstractC93734aB.A07(ECS.A02(ecsA0n, i5)), false);
                                } else {
                                    G60 g60 = new G60();
                                    g60.A00 = (int) AbstractC22353AkE.A07(ecsA0n, i5, 1);
                                    if (C41331rM.A01(c41331rM).A0F(fbUserSessionA0K)) {
                                        c51b = C51b.A0K;
                                    } else {
                                        ThreadKey threadKey2 = threadSummaryA00.A0i;
                                        c51b = (threadKey2.A1L() || threadKey2.A11()) ? C51b.A0F : C51b.A07;
                                    }
                                    g60.A03 = c51b;
                                    g60.A02 = threadSummaryA00;
                                    C2N6.A07(threadSummaryA00, "threadSummary");
                                    g60.A09 = ecsA0n.mResultSet.getString(i5, 5);
                                    g60.A08 = AbstractC93734aB.A16(ecsA0n, i5, 5);
                                    String strA0s2 = AbstractC22357AkI.A0s(ecsA0n, i5);
                                    C24750yX.A0C(AbstractC22357AkI.A0r(ecsA0n, i5));
                                    g60.A04 = C41331rM.A03(strA0s2);
                                    g60.A01 = AbstractC93734aB.A07(ECS.A02(ecsA0n, i5));
                                    g60.A0B = strA16;
                                    g60.A0C = ecsA0n.mResultSet.getString(i5, 7);
                                    g60.A0D = AbstractC93734aB.A16(ecsA0n, i5, 7);
                                    g60.A0A = AbstractC22357AkI.A0q(ecsA0n, i5);
                                    g60.A06 = ecsA0n.mResultSet.getNullableLong(i5, 14);
                                    g60.A07 = ECG.A0o(ecsA0n.mResultSet, i5, 3);
                                    g60.A0E = true;
                                    messageSearchThreadModel = new MessageSearchThreadModel(g60);
                                }
                                builder2.add(messageSearchThreadModel);
                            }
                        }
                        immutableListA0c = C1C4.A01(builder2);
                    }
                    function1.invoke(immutableListA0c);
                    return;
                }
                function1 = (Function1) this.A00;
                immutableListA0c = C18N.A0c();
                function1.invoke(immutableListA0c);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18960nH.A0N("MsysTamMutationService", "Delete Interop thread has failed for threadPk: %s", AbstractC93744aC.A0n((ThreadKey) this.A01));
                return;
            case 49:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C32145Ezl c32145Ezl = (C32145Ezl) ((C30276EGe) this.A00).A03.get();
                if (zA1U2) {
                    c32145Ezl.A01(AbstractC93744aC.A0O(c32145Ezl.A00));
                    ((HPT) this.A01).CXb();
                    return;
                } else {
                    c32145Ezl.A04(AbstractC93744aC.A0O(c32145Ezl.A00), "Failed to update participant admin status in ACT thread");
                    ((HPT) this.A01).C4K();
                    throw AnonymousClass001.A0T("Failed to update participant admin status in ACT thread");
                }
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18960nH.A0N("MsysTamMutationService", "Leaving thread failed for threadPk: %s", AbstractC93744aC.A0n((ThreadKey) this.A01));
                return;
            case 51:
                MailboxFeature mailboxFeature2 = (MailboxFeature) this.A00;
                TamThreadSessionManager tamThreadSessionManager = (TamThreadSessionManager) this.A01;
                long j3 = tamThreadSessionManager.A03.A01;
                PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(tamThreadSessionManager.A02).A00("3514598055237358");
                GyQ gyQ = GyQ.A00;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                int iA006 = AbstractC62092re.A00(gyQ, c1070751eA07, "runTamClientThreadSessionNavigateThreadDetails");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new NsG(iA006, 1, j3, c1070751eA07, privacyContextA00, mailboxFeature2), false), iA006);
                return;
            case 52:
                MailboxNullable mailboxNullable9 = (MailboxNullable) obj;
                G2Z g2z = (G2Z) this.A00;
                try {
                    F94 f94 = (F94) mailboxNullable9.value;
                    c0ak = f94 != null ? Long.valueOf(f94.mResultSet.getLong(0, 0)) : null;
                } catch (Throwable th) {
                    c0ak = new C0AK(th);
                }
                Number number6 = (Number) (C0AW.A00(c0ak) == null ? c0ak : null);
                if (number6 != null) {
                    C30229EEa c30229EEa = g2z.A01;
                    C31755Es2 c31755Es2 = g2z.A00;
                    C30229EEa.A0E(c31755Es2.A08, c31755Es2, c30229EEa, g2z.A02, number6.longValue());
                    return;
                }
                return;
            case 53:
                MailboxNullable mailboxNullable10 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable10, 0);
                AbstractC22352AkD.A1R(this.A00);
                Object obj16 = mailboxNullable10.value;
                if (obj16 != null) {
                    ECS ecs8 = (ECS) obj16;
                    if (ecs8 == null || ecs8.mResultSet.getString(0, 0) == null) {
                        return;
                    }
                    ECS ecs9 = (ECS) mailboxNullable10.value;
                    String string10 = ecs9 != null ? ecs9.mResultSet.getString(0, 0) : null;
                    C30237EEj c30237EEj = (C30237EEj) this.A01;
                    if (C24750yX.areEqual(string10, c30237EEj.A0P)) {
                        ECS ecs10 = (ECS) mailboxNullable10.value;
                        if (C24750yX.areEqual(ecs10 != null ? AbstractC22357AkI.A0o(ecs10, 0) : null, c30237EEj.A0Q)) {
                            ECS ecs11 = (ECS) mailboxNullable10.value;
                            if (ecs11 == null || ecs11.mResultSet.getInteger(0, 3) != 2) {
                                ECS ecs12 = (ECS) mailboxNullable10.value;
                                if (ecs12 == null || ecs12.mResultSet.getInteger(0, 3) != 3 || (hpm = c30237EEj.A0L) == null) {
                                    return;
                                }
                                hpm.C4G();
                                return;
                            }
                            ECH.A0R(c30237EEj.A0B);
                            C32831Fcy c32831Fcy = c30237EEj.A0M;
                            if (c32831Fcy != null) {
                                C31768EsK c31768EsK = c30237EEj.A0G;
                                ECS ecs13 = (ECS) mailboxNullable10.value;
                                if (ecs13 != null) {
                                    z2 = ECS.A00(ecs13, 0, 3) == 2;
                                }
                                C30237EEj.A05(c31768EsK, c30237EEj, c32831Fcy, false, z2, true, false);
                                return;
                            }
                            C24750yX.A0O("param");
                            throw C0RU.createAndThrow();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 54:
                MailboxNullable mailboxNullable11 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable11, 0);
                AbstractC22352AkD.A1R(this.A00);
                ECS ecs14 = (ECS) mailboxNullable11.value;
                int iA045 = ecs14 != null ? C18N.A04(ecs14) : 0;
                Object obj17 = mailboxNullable11.value;
                if (obj17 == null || iA045 <= 0) {
                    return;
                }
                ECS ecs15 = (ECS) obj17;
                if (ecs15 == null || ecs15.mResultSet.getString(0, 0) == null) {
                    return;
                }
                C30237EEj c30237EEj2 = (C30237EEj) this.A01;
                String str18 = c30237EEj2.A0P;
                ECS ecs16 = (ECS) mailboxNullable11.value;
                if (C24750yX.areEqual(str18, ecs16 != null ? ecs16.mResultSet.getString(0, 0) : null) && (ecs6 = (ECS) mailboxNullable11.value) != null && ecs6.mResultSet.getInteger(0, 2) == 2) {
                    C32831Fcy c32831Fcy2 = c30237EEj2.A0M;
                    if (c32831Fcy2 != null) {
                        C30237EEj.A05(c30237EEj2.A0G, c30237EEj2, c32831Fcy2, true, false, false, false);
                        return;
                    }
                    C24750yX.A0O("param");
                    throw C0RU.createAndThrow();
                }
                return;
            case 55:
                MailboxNullable mailboxNullable12 = (MailboxNullable) obj;
                if (mailboxNullable12 != null && (ecs2 = (ECS) mailboxNullable12.value) != null) {
                    if (C18N.A04(ecs2) > 0) {
                        builder = AbstractC93734aB.A0x();
                        F9W f9w = (F9W) mailboxNullable12.value;
                        if (f9w != null) {
                            int iA046 = C18N.A04(f9w);
                            for (int i6 = 0; i6 < iA046; i6++) {
                                EFS efs = (EFS) this.A01;
                                User userA06 = ((C478028m) C273418w.A0D(efs.A04)).A06(efs.A01, f9w, i6);
                                builder.add((Object) C30246EEu.A03(new RankingLoggingItem(ImmutableList.m410of(), null, userA06.A0A), ClientDataSourceIdentifier.A0M, userA06.A10 == C0RG.A01 ? C51b.A06 : C51b.A0b, userA06));
                            }
                        }
                        obj3 = this.A00;
                        abstractC62992t92 = (AbstractC62992t9) obj3;
                        objA17 = builder.build();
                        abstractC62992t92.set(objA17);
                        return;
                    }
                }
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                objA17 = ImmutableList.m410of();
                abstractC62992t92.set(objA17);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ECS ecsA0e4 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e4 == null) {
                    interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                    objValueOf = null;
                    interfaceC09350Kg2 = interfaceC09350Kg;
                    interfaceC09350Kg2.resumeWith(objValueOf);
                    return;
                }
                FY2 fy2 = (FY2) this.A01;
                InterfaceC09350Kg interfaceC09350Kg3 = (InterfaceC09350Kg) this.A00;
                C273418w.A0G(fy2.A02);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int iA047 = C18N.A04(ecsA0e4);
                for (int i7 = 0; i7 < iA047; i7++) {
                    arrayListA0t2.add(new C31767EsJ(ecsA0e4.mResultSet.getDouble(i7, 1), ecsA0e4.mResultSet.getDouble(i7, 2), ecsA0e4.mResultSet.getInteger(i7, 3), 1, ECS.A01(ecsA0e4, i7)));
                }
                arrayListA0t2.size();
                objValueOf = arrayListA0t2;
                interfaceC09350Kg2 = interfaceC09350Kg3;
                interfaceC09350Kg2.resumeWith(objValueOf);
                return;
            case 57:
                ECS ecsA0e5 = AbstractC22352AkD.A0e(obj);
                InterfaceC09350Kg interfaceC09350Kg4 = (InterfaceC09350Kg) this.A00;
                interfaceC09350Kg = interfaceC09350Kg4;
                if (ecsA0e5 != null) {
                    interfaceC09350Kg = interfaceC09350Kg4;
                    if (C18N.A04(ecsA0e5) > 0) {
                        objValueOf = Long.valueOf(ecsA0e5.mResultSet.getLong(0, 0));
                        interfaceC09350Kg2 = interfaceC09350Kg4;
                    } else {
                        objValueOf = null;
                        interfaceC09350Kg2 = interfaceC09350Kg;
                    }
                }
                interfaceC09350Kg2.resumeWith(objValueOf);
                return;
            case 58:
                C34095G4r c34095G4r = (C34095G4r) obj;
                List list10 = c34095G4r.A05;
                if (list10 == null || (list = c34095G4r.A00) == null || (list2 = c34095G4r.A01) == null || (list3 = c34095G4r.A02) == null || (list4 = c34095G4r.A03) == null || (list5 = c34095G4r.A04) == null) {
                    return;
                }
                int size = list10.size();
                for (int i8 = 0; i8 < size; i8++) {
                    Object obj18 = list10.get(i8);
                    ThreadSummary threadSummary = (ThreadSummary) ((Map) this.A00).get(obj18);
                    if (threadSummary == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Previous thread summary not found for thread pk ");
                        sbA0k.append(obj18);
                        C18960nH.A0F("ThreadCapabilitiesMsysInboxImplementation", AnonymousClass001.A0e("; not merging in read-time capabilities", sbA0k));
                    } else {
                        Capabilities capabilitiesA03 = Capabilities.A01.A03(new long[]{ECI.A08(list, i8), ECI.A08(list2, i8), ECI.A08(list3, i8), ECI.A08(list4, i8), ECI.A08(list5, i8)});
                        if (!C24750yX.areEqual(threadSummary.A13, capabilitiesA03)) {
                            ((AbstractMap) this.A01).put(threadSummary.A0i, capabilitiesA03);
                        }
                    }
                }
                return;
            case 59:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 115);
                str3 = "MCAMailboxMessengerFolderMetadata";
                str4 = "MarketplaceShouldShowFolderItem";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 60:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 117);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "ResetAllUrlsProcessingDecision";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
                return;
            case 61:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "ResetAllRulesetData";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
                return;
            case 62:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, StringTreeSet.OFFSET_BASE_ENCODING);
                str3 = "MCAMailboxMsplit";
                str4 = "MSplitConversationStarterContacts";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ECS ecsA0e6 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e6 == null || C18N.A04(ecsA0e6) == 0) {
                    return;
                }
                long j4 = ecsA0e6.mResultSet.getLong(0, 0);
                long jA0w = ((ThreadKey) this.A00).A0w();
                if (j4 == jA0w) {
                    String strA0u3 = AbstractC22357AkI.A0u(ecsA0e6, 0);
                    Integer nullableInteger3 = ecsA0e6.mResultSet.getNullableInteger(0, 5);
                    if (strA0u3 == null || nullableInteger3 == null) {
                        return;
                    }
                    boolean z8 = true;
                    if (nullableInteger3.intValue() == 1) {
                        String strA162 = AbstractC93734aB.A16(ecsA0e6, 0, 1);
                        Long nullableLong5 = ecsA0e6.mResultSet.getNullableLong(0, 7);
                        Integer numValueOf = nullableLong5 != null ? Integer.valueOf((int) nullableLong5.longValue()) : null;
                        String strA0s3 = AbstractC22357AkI.A0s(ecsA0e6, 0);
                        Integer nullableInteger4 = ecsA0e6.mResultSet.getNullableInteger(0, 4);
                        C24750yX.A0K(nullableInteger4, AnonymousClass000.A00(15));
                        String strA0v = AbstractC22357AkI.A0v(ecsA0e6, 0);
                        HashMap mapA03 = C05A.A03(C18N.A17("thread_id", String.valueOf(jA0w)), C18N.A17("invoice_id", strA0s3), C18N.A17(AbstractC50862Ofx.A00(7), nullableInteger4));
                        if (strA0v != null) {
                            Object objA07 = new Gson().A07(strA0v, new C32427FJu().type);
                            C24750yX.A0C(objA07);
                            mapA03.putAll((Map) objA07);
                        }
                        ThreadViewPaymentNotificationBottomSheet threadViewPaymentNotificationBottomSheet = (ThreadViewPaymentNotificationBottomSheet) this.A01;
                        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.payments.p2m.p2m_informational_message_bottom_sheet");
                        n3iA0D.A02(TraceFieldType.ContentType, strA0u3);
                        n3iA0D.A02("target_id", strA162);
                        C24750yX.A0G(mapA03, 1);
                        n3iA0D.A06.put("extra_data", mapA03);
                        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                        if (numValueOf == null || (iIntValue2 = numValueOf.intValue()) <= 0 || iIntValue2 > 100) {
                            AbstractC165607oQ.A1F(threadViewPaymentNotificationBottomSheet.A02, c44827L7jA06, n3iA0D);
                            return;
                        }
                        Context context2 = threadViewPaymentNotificationBottomSheet.A02;
                        C0X0 c0x0BH4 = threadViewPaymentNotificationBottomSheet.A04.BH4();
                        C46106LqV c46106LqVA00 = n3iA0D.A00();
                        if (mapA03.containsKey("disable-swipe-to-dismiss")) {
                            Object obj19 = mapA03.get("disable-swipe-to-dismiss");
                            C24750yX.A0K(obj19, "null cannot be cast to non-null type kotlin.String");
                            z3 = !AbstractC18130li.A0W((String) obj19);
                        } else {
                            z3 = true;
                        }
                        if (mapA03.containsKey("disable-tap-outside-to-dismiss")) {
                            Object obj20 = mapA03.get("disable-tap-outside-to-dismiss");
                            C24750yX.A0K(obj20, "null cannot be cast to non-null type kotlin.String");
                            z4 = !AbstractC18130li.A0W((String) obj20);
                        } else {
                            z4 = true;
                        }
                        if (mapA03.containsKey("disable-draggability")) {
                            Object obj21 = mapA03.get("disable-draggability");
                            C24750yX.A0K(obj21, "null cannot be cast to non-null type kotlin.String");
                            z8 = !AbstractC18130li.A0W((String) obj21);
                        }
                        c44827L7jA06.A09(context2, c0x0BH4, new MSGBloksBottomSheetBehavior(z4, z8, z3), null, c46106LqVA00, iIntValue2);
                        return;
                    }
                    return;
                }
                return;
            case 64:
                ECS ecsA0e7 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e7 == null || C18N.A04(ecsA0e7) == 0) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T(C18M.A00(38)));
                    return;
                }
                ecsA0e7.mResultSet.getCount();
                int iA048 = C18N.A04(ecsA0e7);
                for (int i9 = 0; i9 < iA048; i9++) {
                    ((FTY) C273418w.A0D(((C32766FbC) this.A01).A01)).A00.put(Long.valueOf(ECS.A01(ecsA0e7, i9)), Long.valueOf(AbstractC93754aD.A0A(ecsA0e7.mResultSet.getNullableLong(i9, 1))));
                }
                ECH.A1W(this.A00);
                return;
            case 65:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxPushNotifications", "NotPresentedPageAdminNotifications", ECV.A02(this, 149));
                return;
            case 66:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 152);
                str = "MCAMailboxRanking";
                str2 = "ClearRetrievalCandidates";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
                return;
            case 67:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 37);
                L7B l7b3 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, mailboxNullableA0R2, 0, 0, "MCAMailboxShim", "SHIMThreadsGetIsFolderEmpty", c30184ECbA00);
                return;
            case 68:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 40);
                str3 = "MCAMailboxSpectra";
                str4 = "HasSpectraContact";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 69:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 43);
                str3 = "MCAMailboxStellaCutover";
                str4 = "SHIMThreadsGetAllThreadId";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 70:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 44);
                str3 = "MCAMailboxStellaCutover";
                str4 = "CutoverFetchAllCutoverThreads";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 71:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 45);
                str3 = "MCAMailboxStellaGroupThreads";
                str4 = "FetchAllRawGroupNames";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 72:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxUrlBlackhole", "BlackholeUrlsSet", C30184ECb.A00(this, 67));
                return;
            case 73:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                c127375zL = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 70);
                str3 = "MCAMailboxUserSafetySettings";
                str4 = "UserSafetySettings";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, c127375zL, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 74:
                String str19 = ((AbstractC187088rA) this.A00).A0A;
                if (str19 != null) {
                    AbstractC113835Vp.A00((InterfaceC36410HRk) this.A01, "SEND_MESSAGE_API_END", str19.hashCode());
                    return;
                }
                return;
        }
    }

    @NeverInline
    public EDK(Object obj, Object obj2, int i) {
        this.f1622$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
