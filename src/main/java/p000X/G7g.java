package p000X;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class G7g {
    public final /* synthetic */ C34554GbR A00;

    public G7g(C34554GbR c34554GbR) {
        this.A00 = c34554GbR;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x012a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(String str, List list, boolean z) {
        G5p g5p;
        Object f2r;
        EL0 el0;
        G51 g51;
        C34554GbR c34554GbR = this.A00;
        if (c34554GbR.A0C.length() > 0) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            Map map = c34554GbR.A0D;
            map.clear();
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                ChannelMember channelMember = (ChannelMember) it.next();
                if (channelMember.A04) {
                    int size = builderA0x2.build().size();
                    builderA0x2 = builderA0x2;
                    if (size > 0) {
                        builderA0x.add((Object) new C31751Eru(C1C4.A01(builderA0x2), i));
                        i++;
                        builderA0x2 = AbstractC93734aB.A0x();
                    }
                    Member member = channelMember.A05;
                    if (member != null) {
                        String str2 = member.A0B;
                        C24750yX.A0C(str2);
                        builderA0x2 = builderA0x2;
                        f2r = new F2r(null, null, str2);
                        builderA0x2.add(f2r);
                    }
                } else if (channelMember.A07) {
                    C31739Ere c31739Ere = channelMember.A06;
                    if (c31739Ere != null) {
                        C2MQ c2mq = new C2MQ();
                        c2mq.A02(ThreadKey.A0A(c31739Ere.A00));
                        c2mq.A0c = EnumC28011By.A0M;
                        c2mq.A1s = c31739Ere.A09;
                        c2mq.A1k = c31739Ere.A08;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        try {
                            Uri uriA04 = C0C4.A04(c31739Ere.A05);
                            if (uriA04 != null) {
                                builder.add((Object) uriA04);
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        String str3 = c31739Ere.A06;
                        if (str3 != null) {
                            try {
                                Uri uriA042 = C0C4.A04(str3);
                                if (uriA042 != null) {
                                    builder.add((Object) uriA042);
                                }
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                        }
                        c2mq.A1A = builder.build();
                        builderA0x2 = builderA0x2;
                        f2r = new F2q(null, ECF.A0q(c2mq), ClientDataSourceIdentifier.A10, C51b.A0F, EL0.A0M);
                        builderA0x2.add(f2r);
                    }
                } else {
                    Member member2 = channelMember.A05;
                    if (member2 != null) {
                        Map map2 = c34554GbR.A0E;
                        String str4 = channelMember.A01;
                        boolean z2 = channelMember.A03;
                        boolean z3 = channelMember.A02;
                        Integer num = c34554GbR.A0A;
                        Integer num2 = C0RG.A0Y;
                        if (num != num2) {
                            boolean z4 = num == C0RG.A0j;
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            String str5 = member2.A0B;
                            C24750yX.A0C(str5);
                            c1cpA0g.A0S = new Name(C18N.A0w(AbstractC18130li.A0N(str5, new String[]{" "}, 0), 0), null, str5);
                            c1cpA0g.A1T = member2.A0D;
                            User userA0i = AbstractC22355AkG.A0i(c1cpA0g, String.valueOf(member2.A03));
                            Long l = c34554GbR.A0B;
                            C51b c51b = C51b.A07;
                            if (l == null) {
                                el0 = EL0.A11;
                                g51 = new G51(ClientDataSourceIdentifier.A10, c51b, el0, userA0i);
                                g51.A02 = member2.A0F;
                                g51.A02 = str4;
                                if ((num == C0RG.A00 || num == num2 || num == C0RG.A0N || num == C0RG.A0j || num == C0RG.A0u) && (z2 || !z3)) {
                                    User user = g51.A06;
                                    map2.put(user.A17, user);
                                }
                                F2s f2s = new F2s(g51);
                                map.put(f2s.A05.A17, channelMember);
                                builderA0x2 = builderA0x2;
                                f2r = f2s;
                                builderA0x2.add(f2r);
                            } else if (z4) {
                                if (l.longValue() <= 10) {
                                    el0 = EL0.A0n;
                                } else {
                                    String str6 = member2.A0E;
                                    if (C24750yX.areEqual(str6, "share_with_members")) {
                                        el0 = EL0.A0y;
                                    } else if (C24750yX.areEqual(str6, "invite_to_community")) {
                                        el0 = EL0.A0I;
                                    }
                                }
                                g51 = new G51(ClientDataSourceIdentifier.A10, c51b, el0, userA0i);
                                g51.A02 = member2.A0F;
                                g51.A02 = str4;
                                if (num == C0RG.A00) {
                                }
                            } else {
                                String str7 = member2.A0E;
                                if (C24750yX.areEqual(str7, "community_members")) {
                                    el0 = EL0.A0D;
                                } else if (C24750yX.areEqual(str7, "community_non_members")) {
                                    el0 = EL0.A0T;
                                }
                                g51 = new G51(ClientDataSourceIdentifier.A10, c51b, el0, userA0i);
                                g51.A02 = member2.A0F;
                                g51.A02 = str4;
                                if (num == C0RG.A00) {
                                    User user2 = g51.A06;
                                    map2.put(user2.A17, user2);
                                    F2s f2s2 = new F2s(g51);
                                    map.put(f2s2.A05.A17, channelMember);
                                    builderA0x2 = builderA0x2;
                                    f2r = f2s2;
                                    builderA0x2.add(f2r);
                                } else {
                                    User user22 = g51.A06;
                                    map2.put(user22.A17, user22);
                                    F2s f2s22 = new F2s(g51);
                                    map.put(f2s22.A05.A17, channelMember);
                                    builderA0x2 = builderA0x2;
                                    f2r = f2s22;
                                    builderA0x2.add(f2r);
                                }
                            }
                        }
                    }
                }
            }
            ImmutableList immutableListBuild = builderA0x2.build();
            C24750yX.A0F(immutableListBuild);
            if (!immutableListBuild.isEmpty()) {
                builderA0x.add((Object) new C31751Eru(C1C4.A01(builderA0x2), i));
            }
            ImmutableList immutableListBuild2 = builderA0x.build();
            if (immutableListBuild2.isEmpty() && C24750yX.areEqual(c34554GbR.A0C, str) && z && ((C126125wc) C273418w.A0D(C34554GbR.A00(c34554GbR).A04)).A00.A0T() && ((g5p = c34554GbR.A08) == null || !g5p.A0B)) {
                c34554GbR.A06.A00(immutableListBuild2, false);
            } else {
                c34554GbR.A06.A00(immutableListBuild2, true);
            }
            C30460EOi c30460EOiA00 = C34554GbR.A00(c34554GbR);
            MutableLiveData mutableLiveData = c30460EOiA00.A00;
            if (C24750yX.areEqual(mutableLiveData.getValue(), true)) {
                return;
            }
            AbstractC22360AkL.A13(mutableLiveData, c30460EOiA00.A03, true);
        }
    }
}
