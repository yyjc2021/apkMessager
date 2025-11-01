package p000X;

import android.net.Uri;
import android.util.Pair;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msplit.mca.MailboxMsplitJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import com.facebook.user.model.UserKey;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.2t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62942t2 implements MailboxCallback {

    /* renamed from: $t */
    public final int f214$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C62942t2(int i, Object obj, Object obj2, Object obj3) {
        this.f214$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x056c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b4  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C4GB c4gb;
        C36171hI c36171hI;
        EnumC54922cc enumC54922cc;
        EnumC54942ce enumC54942ce;
        Integer nullableInteger;
        StoryBackgroundInfo storyBackgroundInfo;
        String strA00;
        ImageUrl imageUrl;
        Attachment attachment;
        MontageCard montageCard;
        Integer nullableInteger2;
        Integer num;
        Integer nullableInteger3;
        Uri uriA04;
        Uri uriA042;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullable;
        MailboxFeature.DbConnectionResolutionCallback ecv;
        String str;
        String str2;
        int i;
        switch (this.f214$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullable2 = new MailboxNullable(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A02;
                ECV ecv2 = new ECV(this, 21);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, mailboxNullable2, 0, 0, null, privacyContext, "MCAMailboxCommunity", "GetAllCommunityFolders", ecv2);
                return;
            case 1:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                ECV ecv3 = new ECV(this, 56);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, false, 0, 1, "MCAMailboxCommunity", "UpdateUserSettingsForCommunities", ecv3);
                return;
            case 2:
                AccountSession accountSession = (AccountSession) obj;
                String str3 = (String) C2S9.A00.A00(52);
                NotificationScope notificationScopeA00 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A00(new ECO(str3, this, 2), str3);
                ((MailboxFutureImpl) this.A01).setNotification(str3, notificationScopeA00);
                MailboxCoreJNI.dispatchVOOO(31, accountSession, this.A02, notificationScopeA00);
                return;
            case 3:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null) {
                    C36271hU c36271hU = (C36271hU) this.A02;
                    c4gb = (C4GB) this.A00;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int count = ecs.mResultSet.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(i2, 46);
                        if (nullableInteger4 == null || nullableInteger4.intValue() != 1) {
                            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(ecs.mResultSet.getLong(i2, 0)));
                            String string = ecs.mResultSet.getString(i2, 1);
                            if (string != null) {
                                MontageUser montageUser = new MontageUser(userKey, string, 0L);
                                Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(i2, 19);
                                Long nullableLong = ecs.mResultSet.getNullableLong(i2, 16);
                                String string2 = ecs.mResultSet.getString(i2, 14);
                                if (nullableLong != null) {
                                    enumC54922cc = EnumC54922cc.A04;
                                } else if (nullableInteger5 == null) {
                                    enumC54922cc = string2 != null ? EnumC54922cc.A05 : EnumC54922cc.A03;
                                } else {
                                    int iIntValue = nullableInteger5.intValue();
                                    if (iIntValue != 0 && iIntValue != 1 && iIntValue != 3 && iIntValue == 2) {
                                        enumC54922cc = EnumC54922cc.A06;
                                    }
                                }
                                boolean z = !ecs.mResultSet.getBoolean(i2, 37);
                                C0M4 c0m4 = c36271hU.A07.A00;
                                c0m4.get();
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                    z = ecs.mResultSet.getBoolean(i2, 50);
                                }
                                long j = ecs.mResultSet.getLong(i2, 42);
                                String strValueOf = String.valueOf(ecs.mResultSet.getLong(i2, 7));
                                Long nullableLong2 = ecs.mResultSet.getNullableLong(i2, 10);
                                long jLongValue = nullableLong2 != null ? nullableLong2.longValue() : 0L;
                                HashMultimap hashMultimap = new HashMultimap();
                                int integer = ecs.mResultSet.getInteger(i2, 12);
                                if (integer != 1) {
                                    if (integer == 2) {
                                        enumC54942ce = EnumC54942ce.A02;
                                    } else if (integer == 3) {
                                        enumC54942ce = EnumC54942ce.A0B;
                                    } else if (integer == 4) {
                                        enumC54942ce = EnumC54942ce.A03;
                                    } else if (integer == 5) {
                                        enumC54942ce = EnumC54942ce.A08;
                                    }
                                    String string3 = enumC54942ce.toString();
                                    ImmutableList immutableListM410of = ImmutableList.m410of();
                                    ImmutableList immutableListM410of2 = ImmutableList.m410of();
                                    ImmutableList immutableListM410of3 = ImmutableList.m410of();
                                    boolean z2 = ecs.mResultSet.getBoolean(i2, 44);
                                    Float fValueOf = Float.valueOf((float) ecs.mResultSet.getDouble(i2, 43));
                                    boolean z3 = ecs.mResultSet.getBoolean(i2, 37);
                                    boolean z4 = !ecs.mResultSet.getBoolean(i2, 37);
                                    boolean z5 = !ecs.mResultSet.getBoolean(i2, 37);
                                    nullableInteger = ecs.mResultSet.getNullableInteger(i2, 33);
                                    Integer nullableInteger6 = ecs.mResultSet.getNullableInteger(i2, 34);
                                    Integer nullableInteger7 = ecs.mResultSet.getNullableInteger(i2, 35);
                                    if (nullableInteger != null && nullableInteger6 != null) {
                                        C272118f.A01(98439);
                                        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842838235105L)) {
                                            C56592g5 c56592g5 = new C56592g5();
                                            c56592g5.A00(ImmutableList.m412of((Object) AbstractC56602g6.A01(nullableInteger.intValue()), (Object) AbstractC56602g6.A01(nullableInteger6.intValue())));
                                            c56592g5.A01("TOP_BOTTOM");
                                            if (nullableInteger7 != null) {
                                                c56592g5.A02 = AbstractC56602g6.A01(nullableInteger7.intValue());
                                            }
                                            storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
                                        }
                                        MontageMetadata montageMetadata = new MontageMetadata(null, null, null, storyBackgroundInfo, null, null, null, immutableListM410of2, immutableListM410of3, null, null, null, fValueOf, null, null, null, null, null, null, null, null, null, null, null, z4, z, z5, false, false, false, false, z3, !ecs.mResultSet.getBoolean(i2, 17), z2);
                                        MontageAttributionData montageAttributionData = new MontageAttributionData(null, null, ecs.mResultSet.getString(i2, 13));
                                        if (enumC54922cc == EnumC54922cc.A06) {
                                            String strValueOf2 = String.valueOf(ecs.mResultSet.getNullableLong(i2, 8));
                                            String strValueOf3 = String.valueOf(ecs.mResultSet.getLong(i2, 7));
                                            String strA002 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 27), ecs.mResultSet.getString(i2, 25), ecs.mResultSet.getString(i2, 26));
                                            String strA003 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 22), ecs.mResultSet.getString(i2, 20), ecs.mResultSet.getString(i2, 21));
                                            String strA004 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 30), ecs.mResultSet.getString(i2, 28), ecs.mResultSet.getString(i2, 29));
                                            if (strValueOf2 != null && strValueOf3 != null && strA002 != null && strA003 != null) {
                                                C272118f.A01(98439);
                                                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842840594429L);
                                                C54982cl c54982cl = new C54982cl(strValueOf2, strValueOf3);
                                                c54982cl.A0G = strValueOf2;
                                                c54982cl.A04 = EnumC55002cn.VIDEO;
                                                Integer nullableInteger8 = ecs.mResultSet.getNullableInteger(i2, 23);
                                                int iIntValue2 = nullableInteger8 != null ? nullableInteger8.intValue() : 0;
                                                Integer nullableInteger9 = ecs.mResultSet.getNullableInteger(i2, 24);
                                                int iIntValue3 = nullableInteger9 != null ? nullableInteger9.intValue() : 0;
                                                EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                                try {
                                                    uriA04 = C0C4.A04(strA002);
                                                } catch (SecurityException | UnsupportedOperationException unused) {
                                                }
                                                if (uriA04 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                String string4 = ecs.mResultSet.getString(i2, 21);
                                                if (zAc4 && strA004 != null) {
                                                    strA003 = strA004;
                                                }
                                                try {
                                                    uriA042 = C0C4.A04(strA003);
                                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                                    uriA042 = null;
                                                }
                                                VideoData videoData = new VideoData(uriA04, uriA042, enumC55022cq, null, iIntValue2, iIntValue3, 0, 6, 0);
                                                videoData.A02 = 6000;
                                                videoData.A0G = string4;
                                                c54982cl.A08 = videoData;
                                                c54982cl.A0K = "video/mp4";
                                                attachment = new Attachment(c54982cl);
                                            }
                                            ImmutableList immutableListM411of = ImmutableList.m411of((Object) attachment);
                                            ImmutableList immutableListM410of4 = ImmutableList.m410of();
                                            String string5 = ecs.mResultSet.getString(i2, 14);
                                            Integer nullableInteger10 = ecs.mResultSet.getNullableInteger(i2, 15);
                                            MontageCard montageCard2 = new MontageCard(null, null, enumC54922cc, montageUser, montageAttributionData, montageMetadata, immutableListM410of, immutableListM411of, immutableListM410of4, ImmutableList.m411of((Object) montageUser), new ImmutableMap.Builder(4).build(), hashMultimap, ecs.mResultSet.getNullableLong(i2, 11), strValueOf, string3, null, null, null, string5, String.valueOf(ecs.mResultSet.getNullableLong(i2, 16)), nullableInteger10 != null ? nullableInteger10.intValue() : 0, 0, j, jLongValue, 6000L, !ecs.mResultSet.getBoolean(i2, 17), ecs.mResultSet.getBoolean(i2, 37), true, false, Boolean.valueOf(ecs.mResultSet.getInteger(i2, 48) != 1 && C18N.A1X(C273418w.A09(c36271hU.A05), 36324836229797821L)).booleanValue());
                                            ImmutableList.m410of();
                                            String string6 = ecs.mResultSet.getString(i2, 40);
                                            Double nullableDouble = ecs.mResultSet.getNullableDouble(i2, 39);
                                            Pair pairCreate = Pair.create(montageCard2, new RankingLoggingItem(ImmutableList.m410of(), string6, (float) (nullableDouble != null ? nullableDouble.doubleValue() : 0.0d)));
                                            C24750yX.A0C(pairCreate);
                                            montageCard = (MontageCard) pairCreate.first;
                                            Object obj2 = pairCreate.second;
                                            nullableInteger2 = ecs.mResultSet.getNullableInteger(i2, 47);
                                            if (nullableInteger2 != null) {
                                                int iIntValue4 = nullableInteger2.intValue();
                                                if (iIntValue4 == 1) {
                                                    num = C0RG.A0N;
                                                } else if (iIntValue4 == 2) {
                                                    num = C0RG.A01;
                                                } else if (iIntValue4 == 4) {
                                                    num = C0RG.A0C;
                                                }
                                                boolean z6 = !ecs.mResultSet.getBoolean(i2, 37);
                                                c0m4.get();
                                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                                    z6 = ecs.mResultSet.getBoolean(i2, 50);
                                                }
                                                if (montageCard != null) {
                                                    C24750yX.A08();
                                                } else {
                                                    String string7 = montageCard.A0Q ? c36271hU.A01.getString(2132027610) : ecs.mResultSet.getString(i2, 1);
                                                    if (ecs.mResultSet.getBoolean(i2, 18)) {
                                                        boolean z7 = ecs.mResultSet.getBoolean(i2, 37) ? false : true;
                                                        boolean z8 = ecs.mResultSet.getBoolean(i2, 37);
                                                        int iIntValue5 = (ecs.mResultSet.getBoolean(i2, 37) || (nullableInteger3 = ecs.mResultSet.getNullableInteger(i2, 38)) == null) ? 0 : nullableInteger3.intValue();
                                                        boolean z9 = ecs.mResultSet.getBoolean(i2, 51);
                                                        String string8 = ecs.mResultSet.getString(i2, 2);
                                                        String string9 = ecs.mResultSet.getString(i2, 3);
                                                        MontageUser montageUser2 = montageCard.A08;
                                                        if (montageUser2 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        UserKey userKey2 = montageUser2.A01;
                                                        C24750yX.A0C(userKey2);
                                                        Pair pairCreate2 = Pair.create(new MontageBucketPreview(new MontageBucketKey(montageCard.A03), null, montageCard, userKey2, null, num, string7, string8, string9, 0, iIntValue5, z7, z8, montageCard.A0P, z9, z6), obj2);
                                                        C24750yX.A0C(pairCreate2);
                                                        MontageMetadata montageMetadata2 = ((MontageBucketPreview) pairCreate2.first).A04.A0A;
                                                        if (montageMetadata2 == null || montageMetadata2.A0X) {
                                                            builder.add((Object) pairCreate2);
                                                        }
                                                    }
                                                }
                                            }
                                            num = C0RG.A00;
                                            boolean z62 = !ecs.mResultSet.getBoolean(i2, 37);
                                            c0m4.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                            }
                                            if (montageCard != null) {
                                            }
                                        }
                                        strA00 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 30), ecs.mResultSet.getString(i2, 28), ecs.mResultSet.getString(i2, 29));
                                        if (strA00 == null) {
                                            Integer nullableInteger11 = ecs.mResultSet.getNullableInteger(i2, 32);
                                            int iIntValue6 = nullableInteger11 != null ? nullableInteger11.intValue() : 0;
                                            Integer nullableInteger12 = ecs.mResultSet.getNullableInteger(i2, 31);
                                            imageUrl = new ImageUrl(iIntValue6, strA00, nullableInteger12 != null ? nullableInteger12.intValue() : 0);
                                        } else {
                                            imageUrl = null;
                                        }
                                        HashMap map = new HashMap();
                                        if (imageUrl != null) {
                                            map.put(C2d6.A02, imageUrl);
                                            map.put(C2d6.A03, imageUrl);
                                            map.put(C2d6.A04, imageUrl);
                                            map.put(C2d6.A05, imageUrl);
                                        }
                                        C54982cl c54982cl2 = new C54982cl(String.valueOf(ecs.mResultSet.getNullableLong(i2, 8)), String.valueOf(ecs.mResultSet.getLong(i2, 7)));
                                        c54982cl2.A04 = EnumC55002cn.IMAGE;
                                        Integer nullableInteger13 = ecs.mResultSet.getNullableInteger(i2, 31);
                                        int iIntValue7 = nullableInteger13 == null ? nullableInteger13.intValue() : 0;
                                        Integer nullableInteger14 = ecs.mResultSet.getNullableInteger(i2, 32);
                                        c54982cl2.A07 = new ImageData(new AttachmentImageMap(null, map), null, C2d9.NONQUICKCAM, "", "", iIntValue7, nullableInteger14 == null ? nullableInteger14.intValue() : 0, false);
                                        c54982cl2.A0K = "image/jpg";
                                        attachment = new Attachment(c54982cl2);
                                        ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) attachment);
                                        ImmutableList immutableListM410of42 = ImmutableList.m410of();
                                        String string52 = ecs.mResultSet.getString(i2, 14);
                                        Integer nullableInteger102 = ecs.mResultSet.getNullableInteger(i2, 15);
                                        if (nullableInteger102 != null) {
                                        }
                                        MontageCard montageCard22 = new MontageCard(null, null, enumC54922cc, montageUser, montageAttributionData, montageMetadata, immutableListM410of, immutableListM411of2, immutableListM410of42, ImmutableList.m411of((Object) montageUser), new ImmutableMap.Builder(4).build(), hashMultimap, ecs.mResultSet.getNullableLong(i2, 11), strValueOf, string3, null, null, null, string52, String.valueOf(ecs.mResultSet.getNullableLong(i2, 16)), nullableInteger102 != null ? nullableInteger102.intValue() : 0, 0, j, jLongValue, 6000L, !ecs.mResultSet.getBoolean(i2, 17), ecs.mResultSet.getBoolean(i2, 37), true, false, Boolean.valueOf(ecs.mResultSet.getInteger(i2, 48) != 1 && C18N.A1X(C273418w.A09(c36271hU.A05), 36324836229797821L)).booleanValue());
                                        ImmutableList.m410of();
                                        String string62 = ecs.mResultSet.getString(i2, 40);
                                        Double nullableDouble2 = ecs.mResultSet.getNullableDouble(i2, 39);
                                        Pair pairCreate3 = Pair.create(montageCard22, new RankingLoggingItem(ImmutableList.m410of(), string62, (float) (nullableDouble2 != null ? nullableDouble2.doubleValue() : 0.0d)));
                                        C24750yX.A0C(pairCreate3);
                                        montageCard = (MontageCard) pairCreate3.first;
                                        Object obj22 = pairCreate3.second;
                                        nullableInteger2 = ecs.mResultSet.getNullableInteger(i2, 47);
                                        if (nullableInteger2 != null) {
                                        }
                                        num = C0RG.A00;
                                        boolean z622 = !ecs.mResultSet.getBoolean(i2, 37);
                                        c0m4.get();
                                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                        }
                                        if (montageCard != null) {
                                        }
                                    }
                                    storyBackgroundInfo = null;
                                    MontageMetadata montageMetadata3 = new MontageMetadata(null, null, null, storyBackgroundInfo, null, null, null, immutableListM410of2, immutableListM410of3, null, null, null, fValueOf, null, null, null, null, null, null, null, null, null, null, null, z4, z, z5, false, false, false, false, z3, !ecs.mResultSet.getBoolean(i2, 17), z2);
                                    MontageAttributionData montageAttributionData2 = new MontageAttributionData(null, null, ecs.mResultSet.getString(i2, 13));
                                    if (enumC54922cc == EnumC54922cc.A06) {
                                    }
                                    strA00 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 30), ecs.mResultSet.getString(i2, 28), ecs.mResultSet.getString(i2, 29));
                                    if (strA00 == null) {
                                    }
                                    HashMap map2 = new HashMap();
                                    if (imageUrl != null) {
                                    }
                                    C54982cl c54982cl22 = new C54982cl(String.valueOf(ecs.mResultSet.getNullableLong(i2, 8)), String.valueOf(ecs.mResultSet.getLong(i2, 7)));
                                    c54982cl22.A04 = EnumC55002cn.IMAGE;
                                    Integer nullableInteger132 = ecs.mResultSet.getNullableInteger(i2, 31);
                                    if (nullableInteger132 == null) {
                                    }
                                    Integer nullableInteger142 = ecs.mResultSet.getNullableInteger(i2, 32);
                                    c54982cl22.A07 = new ImageData(new AttachmentImageMap(null, map2), null, C2d9.NONQUICKCAM, "", "", iIntValue7, nullableInteger142 == null ? nullableInteger142.intValue() : 0, false);
                                    c54982cl22.A0K = "image/jpg";
                                    attachment = new Attachment(c54982cl22);
                                    ImmutableList immutableListM411of22 = ImmutableList.m411of((Object) attachment);
                                    ImmutableList immutableListM410of422 = ImmutableList.m410of();
                                    String string522 = ecs.mResultSet.getString(i2, 14);
                                    Integer nullableInteger1022 = ecs.mResultSet.getNullableInteger(i2, 15);
                                    if (nullableInteger1022 != null) {
                                    }
                                    MontageCard montageCard222 = new MontageCard(null, null, enumC54922cc, montageUser, montageAttributionData2, montageMetadata3, immutableListM410of, immutableListM411of22, immutableListM410of422, ImmutableList.m411of((Object) montageUser), new ImmutableMap.Builder(4).build(), hashMultimap, ecs.mResultSet.getNullableLong(i2, 11), strValueOf, string3, null, null, null, string522, String.valueOf(ecs.mResultSet.getNullableLong(i2, 16)), nullableInteger1022 != null ? nullableInteger1022.intValue() : 0, 0, j, jLongValue, 6000L, !ecs.mResultSet.getBoolean(i2, 17), ecs.mResultSet.getBoolean(i2, 37), true, false, Boolean.valueOf(ecs.mResultSet.getInteger(i2, 48) != 1 && C18N.A1X(C273418w.A09(c36271hU.A05), 36324836229797821L)).booleanValue());
                                    ImmutableList.m410of();
                                    String string622 = ecs.mResultSet.getString(i2, 40);
                                    Double nullableDouble22 = ecs.mResultSet.getNullableDouble(i2, 39);
                                    Pair pairCreate32 = Pair.create(montageCard222, new RankingLoggingItem(ImmutableList.m410of(), string622, (float) (nullableDouble22 != null ? nullableDouble22.doubleValue() : 0.0d)));
                                    C24750yX.A0C(pairCreate32);
                                    montageCard = (MontageCard) pairCreate32.first;
                                    Object obj222 = pairCreate32.second;
                                    nullableInteger2 = ecs.mResultSet.getNullableInteger(i2, 47);
                                    if (nullableInteger2 != null) {
                                    }
                                    num = C0RG.A00;
                                    boolean z6222 = !ecs.mResultSet.getBoolean(i2, 37);
                                    c0m4.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                    }
                                    if (montageCard != null) {
                                    }
                                }
                                enumC54942ce = EnumC54942ce.A0C;
                                String string32 = enumC54942ce.toString();
                                ImmutableList immutableListM410of5 = ImmutableList.m410of();
                                ImmutableList immutableListM410of22 = ImmutableList.m410of();
                                ImmutableList immutableListM410of32 = ImmutableList.m410of();
                                boolean z22 = ecs.mResultSet.getBoolean(i2, 44);
                                Float fValueOf2 = Float.valueOf((float) ecs.mResultSet.getDouble(i2, 43));
                                boolean z32 = ecs.mResultSet.getBoolean(i2, 37);
                                boolean z42 = !ecs.mResultSet.getBoolean(i2, 37);
                                boolean z52 = !ecs.mResultSet.getBoolean(i2, 37);
                                nullableInteger = ecs.mResultSet.getNullableInteger(i2, 33);
                                Integer nullableInteger62 = ecs.mResultSet.getNullableInteger(i2, 34);
                                Integer nullableInteger72 = ecs.mResultSet.getNullableInteger(i2, 35);
                                if (nullableInteger != null) {
                                    C272118f.A01(98439);
                                    if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842838235105L)) {
                                    }
                                    MontageMetadata montageMetadata32 = new MontageMetadata(null, null, null, storyBackgroundInfo, null, null, null, immutableListM410of22, immutableListM410of32, null, null, null, fValueOf2, null, null, null, null, null, null, null, null, null, null, null, z42, z, z52, false, false, false, false, z32, !ecs.mResultSet.getBoolean(i2, 17), z22);
                                    MontageAttributionData montageAttributionData22 = new MontageAttributionData(null, null, ecs.mResultSet.getString(i2, 13));
                                    if (enumC54922cc == EnumC54922cc.A06) {
                                    }
                                    strA00 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 30), ecs.mResultSet.getString(i2, 28), ecs.mResultSet.getString(i2, 29));
                                    if (strA00 == null) {
                                    }
                                    HashMap map22 = new HashMap();
                                    if (imageUrl != null) {
                                    }
                                    C54982cl c54982cl222 = new C54982cl(String.valueOf(ecs.mResultSet.getNullableLong(i2, 8)), String.valueOf(ecs.mResultSet.getLong(i2, 7)));
                                    c54982cl222.A04 = EnumC55002cn.IMAGE;
                                    Integer nullableInteger1322 = ecs.mResultSet.getNullableInteger(i2, 31);
                                    if (nullableInteger1322 == null) {
                                    }
                                    Integer nullableInteger1422 = ecs.mResultSet.getNullableInteger(i2, 32);
                                    c54982cl222.A07 = new ImageData(new AttachmentImageMap(null, map22), null, C2d9.NONQUICKCAM, "", "", iIntValue7, nullableInteger1422 == null ? nullableInteger1422.intValue() : 0, false);
                                    c54982cl222.A0K = "image/jpg";
                                    attachment = new Attachment(c54982cl222);
                                    ImmutableList immutableListM411of222 = ImmutableList.m411of((Object) attachment);
                                    ImmutableList immutableListM410of4222 = ImmutableList.m410of();
                                    String string5222 = ecs.mResultSet.getString(i2, 14);
                                    Integer nullableInteger10222 = ecs.mResultSet.getNullableInteger(i2, 15);
                                    if (nullableInteger10222 != null) {
                                    }
                                    MontageCard montageCard2222 = new MontageCard(null, null, enumC54922cc, montageUser, montageAttributionData22, montageMetadata32, immutableListM410of5, immutableListM411of222, immutableListM410of4222, ImmutableList.m411of((Object) montageUser), new ImmutableMap.Builder(4).build(), hashMultimap, ecs.mResultSet.getNullableLong(i2, 11), strValueOf, string32, null, null, null, string5222, String.valueOf(ecs.mResultSet.getNullableLong(i2, 16)), nullableInteger10222 != null ? nullableInteger10222.intValue() : 0, 0, j, jLongValue, 6000L, !ecs.mResultSet.getBoolean(i2, 17), ecs.mResultSet.getBoolean(i2, 37), true, false, Boolean.valueOf(ecs.mResultSet.getInteger(i2, 48) != 1 && C18N.A1X(C273418w.A09(c36271hU.A05), 36324836229797821L)).booleanValue());
                                    ImmutableList.m410of();
                                    String string6222 = ecs.mResultSet.getString(i2, 40);
                                    Double nullableDouble222 = ecs.mResultSet.getNullableDouble(i2, 39);
                                    Pair pairCreate322 = Pair.create(montageCard2222, new RankingLoggingItem(ImmutableList.m410of(), string6222, (float) (nullableDouble222 != null ? nullableDouble222.doubleValue() : 0.0d)));
                                    C24750yX.A0C(pairCreate322);
                                    montageCard = (MontageCard) pairCreate322.first;
                                    Object obj2222 = pairCreate322.second;
                                    nullableInteger2 = ecs.mResultSet.getNullableInteger(i2, 47);
                                    if (nullableInteger2 != null) {
                                    }
                                    num = C0RG.A00;
                                    boolean z62222 = !ecs.mResultSet.getBoolean(i2, 37);
                                    c0m4.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                    }
                                    if (montageCard != null) {
                                    }
                                }
                                storyBackgroundInfo = null;
                                MontageMetadata montageMetadata322 = new MontageMetadata(null, null, null, storyBackgroundInfo, null, null, null, immutableListM410of22, immutableListM410of32, null, null, null, fValueOf2, null, null, null, null, null, null, null, null, null, null, null, z42, z, z52, false, false, false, false, z32, !ecs.mResultSet.getBoolean(i2, 17), z22);
                                MontageAttributionData montageAttributionData222 = new MontageAttributionData(null, null, ecs.mResultSet.getString(i2, 13));
                                if (enumC54922cc == EnumC54922cc.A06) {
                                }
                                strA00 = C36271hU.A00(c36271hU, ecs.mResultSet.getNullableLong(i2, 30), ecs.mResultSet.getString(i2, 28), ecs.mResultSet.getString(i2, 29));
                                if (strA00 == null) {
                                }
                                HashMap map222 = new HashMap();
                                if (imageUrl != null) {
                                }
                                C54982cl c54982cl2222 = new C54982cl(String.valueOf(ecs.mResultSet.getNullableLong(i2, 8)), String.valueOf(ecs.mResultSet.getLong(i2, 7)));
                                c54982cl2222.A04 = EnumC55002cn.IMAGE;
                                Integer nullableInteger13222 = ecs.mResultSet.getNullableInteger(i2, 31);
                                if (nullableInteger13222 == null) {
                                }
                                Integer nullableInteger14222 = ecs.mResultSet.getNullableInteger(i2, 32);
                                c54982cl2222.A07 = new ImageData(new AttachmentImageMap(null, map222), null, C2d9.NONQUICKCAM, "", "", iIntValue7, nullableInteger14222 == null ? nullableInteger14222.intValue() : 0, false);
                                c54982cl2222.A0K = "image/jpg";
                                attachment = new Attachment(c54982cl2222);
                                ImmutableList immutableListM411of2222 = ImmutableList.m411of((Object) attachment);
                                ImmutableList immutableListM410of42222 = ImmutableList.m410of();
                                String string52222 = ecs.mResultSet.getString(i2, 14);
                                Integer nullableInteger102222 = ecs.mResultSet.getNullableInteger(i2, 15);
                                if (nullableInteger102222 != null) {
                                }
                                MontageCard montageCard22222 = new MontageCard(null, null, enumC54922cc, montageUser, montageAttributionData222, montageMetadata322, immutableListM410of5, immutableListM411of2222, immutableListM410of42222, ImmutableList.m411of((Object) montageUser), new ImmutableMap.Builder(4).build(), hashMultimap, ecs.mResultSet.getNullableLong(i2, 11), strValueOf, string32, null, null, null, string52222, String.valueOf(ecs.mResultSet.getNullableLong(i2, 16)), nullableInteger102222 != null ? nullableInteger102222.intValue() : 0, 0, j, jLongValue, 6000L, !ecs.mResultSet.getBoolean(i2, 17), ecs.mResultSet.getBoolean(i2, 37), true, false, Boolean.valueOf(ecs.mResultSet.getInteger(i2, 48) != 1 && C18N.A1X(C273418w.A09(c36271hU.A05), 36324836229797821L)).booleanValue());
                                ImmutableList.m410of();
                                String string62222 = ecs.mResultSet.getString(i2, 40);
                                Double nullableDouble2222 = ecs.mResultSet.getNullableDouble(i2, 39);
                                Pair pairCreate3222 = Pair.create(montageCard22222, new RankingLoggingItem(ImmutableList.m410of(), string62222, (float) (nullableDouble2222 != null ? nullableDouble2222.doubleValue() : 0.0d)));
                                C24750yX.A0C(pairCreate3222);
                                montageCard = (MontageCard) pairCreate3222.first;
                                Object obj22222 = pairCreate3222.second;
                                nullableInteger2 = ecs.mResultSet.getNullableInteger(i2, 47);
                                if (nullableInteger2 != null) {
                                }
                                num = C0RG.A00;
                                boolean z622222 = !ecs.mResultSet.getBoolean(i2, 37);
                                c0m4.get();
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342754096653384L)) {
                                }
                                if (montageCard != null) {
                                }
                            } else {
                                C2N6.A07(string, "userName");
                            }
                            throw C0RU.createAndThrow();
                        }
                    }
                    ImmutableList immutableListBuild = builder.build();
                    C24750yX.A0C(immutableListBuild);
                    if (ecs.mResultSet.getCount() != 0) {
                        C36171hI c36171hI2 = C36171hI.A03;
                        String string10 = ecs.mResultSet.getString(0, 40);
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        Iterator<E> it = immutableListBuild.iterator();
                        while (it.hasNext()) {
                            builder2.add(((Pair) it.next()).first);
                        }
                        ImmutableList immutableListBuild2 = builder2.build();
                        C24750yX.A0C(immutableListBuild2);
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        Iterator<E> it2 = immutableListBuild.iterator();
                        while (it2.hasNext()) {
                            builder3.add(((Pair) it2.next()).second);
                        }
                        ImmutableList immutableListBuild3 = builder3.build();
                        C24750yX.A0C(immutableListBuild3);
                        c36171hI = new C36171hI(immutableListBuild2, immutableListBuild3, string10);
                    }
                    c4gb.CBu(c36171hI);
                    return;
                }
                C18960nH.A0E(C36271hU.__redex_internal_original_name, "There are no Stories to show");
                c4gb = (C4GB) this.A00;
                c36171hI = C36171hI.A03;
                C24750yX.A0C(c36171hI);
                c4gb.CBu(c36171hI);
                return;
            case 4:
                NativeHolder nativeHolder = (NativeHolder) MailboxMsplitJNI.dispatchOOO(0, obj, new ECr(this, 110));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A02;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullable = new MailboxNullable(null);
                ecv = new ECV(this, 131);
                str = "MCAMailboxOrcaContactList";
                str2 = "UpdatedContacts";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i, i, str, str2, ecv);
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                ecv = new C30184ECb(this, 51);
                str = "MCAMailboxStories";
                str2 = "OrcaFetchStoryAttributionDataByStoryIds";
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                ecv = new C30184ECb(this, 52);
                str = "MCAMailboxStories";
                str2 = "OrcaFetchStoryOverlaysByStoryIds";
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                ecv = new C30184ECb(this, 53);
                str = "MCAMailboxStories";
                str2 = "OrcaFetchStoryReactionsByStoryIds";
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                ecv = new C30184ECb(this, 54);
                str = "MCAMailboxStories";
                str2 = "OrcaFetchStoryViewersByStoryIds";
                break;
        }
        i = 0;
        L7B l7b3 = C2TU.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i, i, str, str2, ecv);
    }
}
