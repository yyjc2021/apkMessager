package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class A4S {
    public final C273418w A01 = C273318u.A00(68145);
    public final C273418w A02 = C273318u.A00(67456);
    public final C273418w A00 = C273318u.A00(66123);
    public final C273418w A03 = C273518x.A00(66506);

    /* JADX WARN: Removed duplicated region for block: B:120:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AD2 A00(FbUserSession fbUserSession, A4S a4s, VideoChatLinkRingableParticipant videoChatLinkRingableParticipant, C80113nm c80113nm, CallParticipant callParticipant, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        boolean z9;
        boolean z10;
        List listA00;
        ImmutableList.Builder builder;
        ImmutableList immutableListM410of;
        int i2;
        WorkUserInfo workUserInfo;
        Set set;
        String str = null;
        boolean zAreEqual = C24750yX.areEqual(callParticipant.userId, ((C8M8) C1C7.A02(null, fbUserSession, 68192)).A00());
        Integer num = zAreEqual ? C0RG.A00 : (z && callParticipant.state == 17) ? C0RG.A0C : C0RG.A01;
        C8MN c8mn = (C8MN) C1C7.A02(null, fbUserSession, 66074);
        if (!c8mn.A06() || (set = c8mn.A01.A06) == null) {
            z8 = false;
        } else {
            z8 = true;
            if (!set.contains(EnumC198569Zn.SOFT_MUTE)) {
            }
        }
        if (z8) {
            z9 = z4;
        }
        String str2 = c8mn.A01.A03;
        if (str2 != null) {
            z10 = str2.equals(callParticipant.userId);
        }
        C273418w.A0G(a4s.A00);
        C24750yX.A0B(callParticipant.userId);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(a4s.A03);
        C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
        if (!z7) {
            listA00 = null;
        } else if (zAreEqual) {
            listA00 = ImmutableList.m410of();
        } else {
            AbstractC272018e.A05(147918);
            listA00 = new C209079wl(fbUserSession, FbInjector.A00()).A00(c80113nm, callParticipant);
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        String str3 = callParticipant.userId;
        C2N6.A07(str3, "participantId");
        String str4 = callParticipant.userProfile.name;
        if (str4 == null) {
            str4 = "";
        }
        Integer numValueOf = Integer.valueOf(callParticipant.state);
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        C51332Ox c51332OxA0K = c36571hz.A0K(new UserKey(enumC27841Bf, str3));
        if (zAreEqual) {
            builder = ImmutableList.builder();
            if (z6 && ((C8MN) C1C7.A02(null, fbUserSession, 66074)).A06() && callParticipant.state == 7) {
                builder.add((Object) Integer.valueOf(((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A0R ? 6 : 5));
            }
        } else {
            int i3 = callParticipant.state;
            builder = ImmutableList.builder();
            if (i3 != 17) {
                if (((C8MN) C1C7.A02(null, fbUserSession, 66074)).A06() && callParticipant.state == 7 && !z7) {
                    if (z10) {
                        ParticipantMediaState participantMediaState = callParticipant.mediaState;
                        C24750yX.A0B(participantMediaState);
                        builder.add((Object) (!AbstractC185628o9.A00(participantMediaState) ? 6 : 5));
                    } else if (z9) {
                        C200919g4 c200919g4 = (C200919g4) C1C7.A02(null, fbUserSession, 65781);
                        String str5 = callParticipant.userId;
                        C24750yX.A0B(str5);
                        if (c200919g4.A00(str5)) {
                        }
                    }
                }
                int i4 = callParticipant.state;
                if (i4 == 7) {
                    immutableListM410of = z2 ? ImmutableList.m411of((Object) 2) : ImmutableList.m410of();
                    C24750yX.A0F(immutableListM410of);
                } else if (i4 != 0) {
                    boolean z11 = false;
                    if (i4 != 2 && i4 != 3 && i4 != 6) {
                        switch (i4) {
                            case 9:
                            case 10:
                            case 11:
                            case 13:
                            case 15:
                                z11 = true;
                                break;
                        }
                    }
                    if (videoChatLinkRingableParticipant != null) {
                        if (z11) {
                            z11 = true;
                            if (!videoChatLinkRingableParticipant.A03) {
                                z11 = false;
                            }
                        }
                    }
                    if (z3) {
                        i2 = 7;
                    } else if (z11) {
                        i2 = 1;
                    } else {
                        immutableListM410of = ImmutableList.m410of();
                        C24750yX.A0C(immutableListM410of);
                    }
                    immutableListM410of = ImmutableList.m411of((Object) Integer.valueOf(i2));
                    C24750yX.A0C(immutableListM410of);
                }
            } else if (z) {
                immutableListM410of = ImmutableList.m412of((Object) AbstractC165607oQ.A11(), (Object) 4);
            }
            builder.addAll(immutableListM410of);
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C2N6.A07(num, "clickBehavior");
        HashSet hashSetA0e = AbstractC93764aE.A0e("clickBehavior", hashSetA0x, hashSetA0x);
        boolean z12 = videoChatLinkRingableParticipant != null;
        User userA00 = ((C8BU) c0m4A0I.get()).A00(fbUserSession, new UserKey(enumC27841Bf, callParticipant.userId));
        if (userA00 != null && (workUserInfo = userA00.A0q) != null) {
            str = workUserInfo.A01;
        }
        return new AD2(c51332OxA0K, immutableListA01, num, numValueOf, null, str4, str3, str, listA00, hashSetA0e, i, z5, false, false, z12, z10, z9, z3, zAreEqual, false);
    }

    public static final boolean A01(ImmutableSet immutableSet, String str) {
        Long lA01 = C2L7.A01(str);
        return lA01 != null && immutableSet.contains(lA01);
    }
}
