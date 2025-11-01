package p000X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.threadsummary.model.CommunityMutedMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Date;

/* renamed from: X.1pS */
/* loaded from: classes2.dex */
public final class C40321pS {
    public InterfaceC76673fl A00;
    public final C0M4 A03 = new C271818c(65663);
    public final C0M4 A02 = new C271818c(67424);
    public final Context A01 = (Context) AbstractC272018e.A08(null, null, 66026);
    public final C0M4 A05 = new C271918d((InterfaceC76673fl) null, 67053);
    public final C0M4 A04 = new C271818c(68117);
    public final C0M4 A06 = new C271818c(68123);
    public final C0M4 A09 = new C271818c(66069);
    public final C0M4 A08 = new C271918d((InterfaceC76673fl) null, 68949);
    public final C0M4 A07 = new C271818c(68618);

    public C40321pS(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public NotificationSetting A00() {
        InterfaceC76673fl interfaceC76673fl = this.A00;
        if (((Boolean) AbstractC272018e.A08(null, interfaceC76673fl, 65985)).booleanValue()) {
            return C2MM.A00(((FbSharedPreferences) this.A03.get()).AxM(((Boolean) AbstractC272018e.A08(null, interfaceC76673fl, 98344)).booleanValue() ? C1DM.A3O : C1DM.A3I, 0L));
        }
        return NotificationSetting.A05;
    }

    public NotificationSetting A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        if (threadKey != null && A0A(fbUserSession, threadKey.A06)) {
            C28051Cd c28051Cd = C1DM.A4D;
            C28051Cd c28051CdA05 = C5S3.A05(threadKey);
            C0M4 c0m4 = this.A03;
            if (((FbSharedPreferences) c0m4.get()).BRj(c28051CdA05)) {
                return C2MM.A00(C18O.A06(C18N.A0Q(c0m4), c28051CdA05));
            }
        }
        return NotificationSetting.A06;
    }

    public NotificationSetting A02(ThreadKey threadKey) {
        if (threadKey != null) {
            C28051Cd c28051Cd = C1DM.A4D;
            C28051Cd c28051CdA07 = C5S3.A07(threadKey);
            C0M4 c0m4 = this.A03;
            if (((FbSharedPreferences) c0m4.get()).BRj(c28051CdA07)) {
                return C2MM.A00(((FbSharedPreferences) c0m4.get()).AxM(c28051CdA07, 0L));
            }
        }
        return NotificationSetting.A06;
    }

    public String A03(long j) {
        Date date = new Date(j * 1000);
        Context context = this.A01;
        String str = DateFormat.getTimeFormat(context).format(date);
        return DateUtils.isToday(date.getTime() - 86400000) ? C18O.A0f(context, str, 2132034577) : str;
    }

    public String A04(long j, int i, int i2) {
        return j <= 0 ? this.A01.getString(i) : C18O.A0f(this.A01, A03(j), i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A05(FbUserSession fbUserSession, ThreadKey threadKey) {
        boolean z;
        Context context;
        int i;
        NotificationSetting notificationSettingA02 = A02(threadKey);
        NotificationSetting notificationSettingA01 = A01(fbUserSession, threadKey);
        boolean zA02 = notificationSettingA02.A02();
        boolean zA022 = notificationSettingA01.A02();
        if (zA02) {
            z = zA022 ? false : true;
        }
        Preconditions.checkState(z, "Cannot generate banner string if nothing is muted");
        if (zA02) {
            if (!zA022) {
                context = this.A01;
                i = 2132028958;
            }
        } else if (!zA022) {
            context = this.A01;
            i = 2132028961;
        } else if (notificationSettingA02 == NotificationSetting.A04) {
            context = this.A01;
            i = 2132020043;
        } else {
            if (!A0A(fbUserSession, threadKey.A06)) {
                NotificationSetting notificationSetting = NotificationSetting.A05;
                Context context2 = this.A01;
                return notificationSettingA02 == notificationSetting ? context2.getString(2132028976) : C18O.A0f(context2, A03(notificationSettingA02.A00), 2132028977);
            }
            context = this.A01;
            i = 2132028967;
            if (C2TH.A04(C36611i3.A00((C36611i3) C1C7.A01(null, this.A00, fbUserSession, 16671), threadKey).BJ9(threadKey))) {
                i = 2132028964;
            }
        }
        return context.getString(i);
    }

    public String A06(NotificationSetting notificationSetting) {
        Context context;
        int i;
        Integer numA01 = notificationSetting.A01();
        long j = notificationSetting.A00;
        int iIntValue = numA01.intValue();
        if (iIntValue == 0) {
            context = this.A01;
            i = 2132030805;
        } else {
            if (iIntValue != 1) {
                return C18O.A0f(this.A01, A03(j), 2132030821);
            }
            context = this.A01;
            i = 2132030851;
        }
        return context.getString(i);
    }

    public String A07(Integer num, long j) {
        Context context;
        int i;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            context = this.A01;
            i = 2132030805;
        } else {
            if (iIntValue != 1) {
                Context context2 = this.A01;
                return C18O.A0f(context2, DateFormat.getMediumDateFormat(context2).format(new Date(j * 1000)), 2132030821);
            }
            context = this.A01;
            i = 2132030851;
        }
        return context.getString(i);
    }

    public boolean A08(int i) {
        if (!((C40351pV) this.A04.get()).A03()) {
            return true;
        }
        String strA05 = ((C78753lI) this.A06.get()).A05(i);
        C0M4 c0m4 = this.A09;
        NotificationChannel notificationChannelA0E = ((C40341pU) c0m4.get()).A0E(strA05);
        if (notificationChannelA0E == null) {
            return true;
        }
        NotificationChannelGroup notificationChannelGroupA0G = ((C40341pU) c0m4.get()).A0G(notificationChannelA0E.getGroup());
        return (notificationChannelGroupA0G == null || notificationChannelGroupA0G.isBlocked()) ? false : true;
    }

    public boolean A09(int i) {
        C40341pU c40341pU;
        NotificationChannel notificationChannelA0E;
        NotificationChannel notificationChannel;
        return !((C40351pV) this.A04.get()).A03() || (notificationChannelA0E = (c40341pU = (C40341pU) this.A09.get()).A0E(((C78753lI) this.A06.get()).A05(i))) == null || (notificationChannel = C40341pU.A03(c40341pU).getNotificationChannel(notificationChannelA0E.getId())) == null || notificationChannel.getImportance() != 0;
    }

    public boolean A0A(FbUserSession fbUserSession, C2M9 c2m9) {
        int iOrdinal = c2m9.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 7) {
            return true;
        }
        if (iOrdinal != 12 && iOrdinal != 13) {
            return false;
        }
        this.A08.get();
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313458861612238L);
    }

    @NeverInline
    public boolean A0B(FbUserSession fbUserSession, ThreadKey threadKey) {
        return A02(threadKey).A02() && A01(fbUserSession, threadKey).A02();
    }

    public boolean A0C(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0a(threadKey) || C2TH.A04(threadSummary)) {
            return false;
        }
        return A0A(fbUserSession, threadKey.A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0D(ThreadSummary threadSummary) {
        NotificationSetting notificationSettingA02;
        Capabilities capabilities;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A1J() && (capabilities = threadSummary.A13) != null && capabilities.A00(223)) {
            if (!C18N.A1V(C1DO.A09, C53222Yx.A00((C53222Yx) this.A07.get()), 36318990785657663L)) {
            }
        } else {
            if (!C2P5.A0C(threadSummary)) {
                EnumC28011By enumC28011By = threadSummary.A0c;
                if ((enumC28011By != null && enumC28011By == EnumC28011By.A0F) || threadKey.A15() || threadKey.A1D() || threadKey.A17() || threadKey.A16()) {
                    notificationSettingA02 = threadSummary.B2U();
                } else if (threadKey.A1T()) {
                    this.A02.get();
                    notificationSettingA02 = threadSummary.B2U();
                } else {
                    notificationSettingA02 = A02(C2PZ.A00(threadKey));
                }
                return !notificationSettingA02.A02();
            }
            CommunityMutedMetadata communityMutedMetadata = (CommunityMutedMetadata) threadSummary.B06().A00(CommunityMutedMetadata.A01);
            if (communityMutedMetadata != null && communityMutedMetadata.A00 != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean A0E(ThreadSummary threadSummary) {
        NotificationSetting notificationSettingB2U;
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey == null) {
            return true;
        }
        if (threadKey.A15()) {
            notificationSettingB2U = threadSummary.B2U();
        } else if (threadKey.A1T()) {
            this.A02.get();
            notificationSettingB2U = threadSummary.B2U();
        } else {
            notificationSettingB2U = A02(threadKey);
        }
        return notificationSettingB2U.A02();
    }
}
