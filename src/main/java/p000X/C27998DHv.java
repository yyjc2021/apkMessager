package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.memberlist.extradata.CommunityTabInfo;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chathostinviteentrypoint.ChatHostInviteEntryPointImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHv */
/* loaded from: classes6.dex */
public final class C27998DHv implements E9F {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public ChatHostInviteEntryPointImplementation A04;
    public InterfaceC30071E7i A05;
    public ThreadSummary A06;
    public C28565Dct A07;
    public C1YE A08;
    public MigColorScheme A09;
    public ParcelableSecondaryData A0A;
    public Object A0B;

    @Override // p000X.E9F
    public ImmutableList AX3() {
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.groups.memberlistitem.MemberListItemInterfaceSpec", "getAccessories");
        c1ye.A00();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00a7 A[Catch: Exception -> 0x00f1, all -> 0x00f7, TryCatch #4 {Exception -> 0x00f1, blocks: (B:90:0x0021, B:92:0x0025, B:94:0x002b, B:102:0x0045, B:104:0x0053, B:107:0x005e, B:109:0x0064, B:111:0x0073, B:112:0x0075, B:114:0x007e, B:116:0x0084, B:118:0x008c, B:126:0x00aa, B:128:0x00c5, B:129:0x00ee, B:124:0x00a6, B:123:0x00a2, B:125:0x00a7, B:95:0x0030, B:97:0x0036, B:99:0x003a, B:100:0x003f), top: B:162:0x0021, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x010d A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:87:0x0010, B:89:0x0015, B:137:0x0104, B:134:0x00f8, B:151:0x0167, B:152:0x016a, B:138:0x0107, B:140:0x010d, B:142:0x0152, B:148:0x015c, B:90:0x0021, B:92:0x0025, B:94:0x002b, B:102:0x0045, B:104:0x0053, B:107:0x005e, B:109:0x0064, B:111:0x0073, B:112:0x0075, B:114:0x007e, B:116:0x0084, B:118:0x008c, B:126:0x00aa, B:128:0x00c5, B:129:0x00ee, B:124:0x00a6, B:123:0x00a2, B:125:0x00a7, B:95:0x0030, B:97:0x0036, B:99:0x003a, B:100:0x003f, B:131:0x00f2, B:132:0x00f6, B:141:0x0115, B:146:0x015a), top: B:164:0x0010, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x016b A[DONT_GENERATE] */
    @Override // p000X.E9F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163557ke AwJ(Context context, UBW ubw) {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.groups.memberlistitem.MemberListItemInterfaceSpec", "getListItem");
        try {
            if (this.A0B == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = this.A08;
                c1ye2.A02("messaging.communitymessaging.chatcaptain.chathostinviteentrypoint.ChatHostInviteEntryPointImplementation");
                try {
                    try {
                        C4H2 c4h2 = this.A03;
                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            zA00 = (AbstractC180978fL.A00 != i2 || (bool = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye2, atomicIntegerA15, i2) : bool.booleanValue();
                        } else {
                            zA00 = boolBZU.booleanValue();
                        }
                        if (zA00) {
                            Context context2 = this.A00;
                            FbUserSession fbUserSession = this.A02;
                            ParcelableSecondaryData parcelableSecondaryData = this.A0A;
                            C0X0 c0x0 = this.A01;
                            C24750yX.A0G(fbUserSession, 1);
                            if (parcelableSecondaryData == null || ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null) == null || c0x0 == null) {
                                obj = C1Y5.A03;
                                this.A0B = obj;
                                C18P.A17(c1ye2);
                                if (this.A0B == C1Y5.A03) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.chatcaptain.chathostinviteentrypoint.ChatHostInviteEntryPointImplementation", "getListItem");
                                try {
                                    try {
                                        ChatHostInviteEntryPointImplementation chatHostInviteEntryPointImplementation = this.A04;
                                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                                        c1083656wA0c.A00 = 1L;
                                        int iA04 = c45761zkA0O.A04(EnumC34131dQ.A5n);
                                        MigColorScheme migColorScheme = chatHostInviteEntryPointImplementation.A05;
                                        c1083656wA0c.A03 = AbstractC27714D0z.A01("", iA04, migColorScheme.Aoq(), migColorScheme.B7P());
                                        c1083656wA0c.A08(context.getString(2132020005));
                                        c1083656wA0c.A04 = chatHostInviteEntryPointImplementation.A04;
                                        c1083656wA0c.A05(migColorScheme);
                                        InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
                                        C18P.A18(c1ye);
                                        return interfaceC163557keA0W;
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } else {
                                Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                                if (parcelableA01 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                CommunityExtraData communityExtraData = (CommunityExtraData) parcelableA01;
                                CommunityTabInfo communityTabInfo = (CommunityTabInfo) ParcelableSecondaryData.A01(parcelableSecondaryData, null, "community_tab_info_extra");
                                List list = communityTabInfo != null ? communityTabInfo.A01 : null;
                                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                                if (list != null && list.size() == 1 && list.get(0) == CL8.A04 && ((C52712Wn) c29931LmA0L.get()).A00(2, communityExtraData.A00)) {
                                    try {
                                        if (AbstractC22360AkL.A0g(((C26790Cjb) C272118f.A01(82693)).A00.A00, Long.parseLong(communityExtraData.A07)).Ac4(108367870328569861L)) {
                                            MigColorScheme migColorScheme2 = this.A09;
                                            C18O.A1M(context2, 2, migColorScheme2);
                                            ChatHostInviteEntryPointImplementation chatHostInviteEntryPointImplementation2 = new ChatHostInviteEntryPointImplementation();
                                            chatHostInviteEntryPointImplementation2.A02 = fbUserSession;
                                            chatHostInviteEntryPointImplementation2.A00 = context2;
                                            chatHostInviteEntryPointImplementation2.A01 = c0x0;
                                            chatHostInviteEntryPointImplementation2.A05 = migColorScheme2;
                                            chatHostInviteEntryPointImplementation2.A06 = parcelableSecondaryData;
                                            chatHostInviteEntryPointImplementation2.A03 = AbstractC22354AkF.A0S();
                                            chatHostInviteEntryPointImplementation2.A04 = DRS.A00(chatHostInviteEntryPointImplementation2, 47);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A04 = chatHostInviteEntryPointImplementation2;
                                            obj = C1Y5.A02;
                                        }
                                        this.A0B = obj;
                                        C18P.A17(c1ye2);
                                        if (this.A0B == C1Y5.A03) {
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        this.A0B = C1Y5.A03;
                        throw e2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (this.A0B == C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
