package p000X;

import android.content.Context;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A6P {
    public Context A00;
    public InterfaceC17960lN A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public G7n A06;
    public C33796Fvr A07;
    public C2A7 A08;
    public C868442g A09;
    public C51X A0A;
    public C51Y A0B;
    public InterfaceC12750aj A0C;
    public InterfaceC12750aj A0D;

    public static int A00(Message message, A6P a6p) {
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo != null) {
            UserKey userKey = participantInfo.A0G;
            if (userKey.f3830id != null) {
                C30391Nn c30391Nn = (C30391Nn) a6p.A05.get();
                String str = userKey.f3830id;
                C24750yX.A0G(str, 0);
                List listA01 = C30391Nn.A01(c30391Nn);
                boolean z = false;
                if (!(listA01 instanceof Collection) || !listA01.isEmpty()) {
                    Iterator it = listA01.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (C24750yX.areEqual(C18N.A0Z(it).A17, str)) {
                            z = true;
                            break;
                        }
                    }
                }
                Integer num = message.A1J;
                iIntValue = num != null ? num.intValue() : 0;
                if (!z && iIntValue < 127) {
                    return iIntValue + 1;
                }
            }
        }
        return iIntValue;
    }

    public static C5QF A01(FbUserSession fbUserSession, Message message, ThreadKey threadKey, A6P a6p) {
        C5QF c5qfA0C = a6p.A0C(fbUserSession, message, threadKey);
        c5qfA0C.A0T = message.A0V;
        c5qfA0C.A1S = Long.valueOf(message.A05);
        c5qfA0C.A0D(message.A1f);
        c5qfA0C.A0A(message.A0F());
        c5qfA0C.A0L = message.A0L;
        c5qfA0C.A1d = message.A1d;
        c5qfA0C.A1e = message.A1e;
        c5qfA0C.A05(C2A9.A0N);
        return c5qfA0C;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static C5QF A02(FbUserSession fbUserSession, Message message, ThreadKey threadKey, A6P a6p, String str, String str2, List list) {
        C5QF c5qfA0C = a6p.A0C(fbUserSession, message, threadKey);
        String str3 = message.A1w;
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -445981795:
                    if (str3.equals("1414612162018855")) {
                        str3 = "369239383222810";
                        break;
                    }
                    break;
                case 174603616:
                    if (str3.equals("1414612202018851")) {
                        str3 = "369239263222822";
                        break;
                    }
                    break;
                case 1496578780:
                    if (str3.equals("1414612185352186")) {
                        str3 = "369239343222814";
                        break;
                    }
                    break;
            }
            c5qfA0C.A1w = str3;
        }
        c5qfA0C.A0H(ImmutableList.copyOf((Collection) list));
        c5qfA0C.A1q = str;
        c5qfA0C.A2B = message.A2B;
        c5qfA0C.A1b = message.A1f;
        c5qfA0C.A0T = message.A0V;
        c5qfA0C.A1S = Long.valueOf(message.A05);
        if (str2 == null || str2.isEmpty()) {
            str2 = AbstractC93734aB.A13(message);
        }
        C5QF.A00(c5qfA0C, str2);
        if (message.A0L != null) {
            a6p.A03.get();
            if (C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSession), 36312956350765245L)) {
                c5qfA0C.A1J = Integer.valueOf(A00(message, a6p));
            }
        }
        return c5qfA0C;
    }

    public static C5QF A03(FbUserSession fbUserSession, ThreadKey threadKey, A6P a6p) {
        return A05(fbUserSession, threadKey, a6p, Long.toString(a6p.A0A.A02()), 0L);
    }

    public static C5QF A04(FbUserSession fbUserSession, ThreadKey threadKey, A6P a6p) {
        return A03(fbUserSession, threadKey, a6p);
    }

    public static C5QF A05(FbUserSession fbUserSession, ThreadKey threadKey, A6P a6p, String str, long j) {
        C1CR c1cr;
        String strA0Z = AbstractC10760Rg.A0Z("sent.", str);
        long jNow = a6p.A01.now();
        ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
        Preconditions.checkNotNull(viewerContextA02, "Can't create a sent message without a viewer");
        String strA00 = "";
        if (viewerContextA02.mIsPageContext) {
            c1cr = null;
        } else {
            User user = (User) a6p.A0D.get();
            if (user != null) {
                strA00 = user.A0a.A00();
                c1cr = user.A0X;
            } else {
                c1cr = C1CR.A0D;
            }
        }
        C79113lz c79113lz = new C79113lz();
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        String str2 = viewerContextA02.mUserId;
        c79113lz.A0A = new UserKey(enumC27841Bf, str2);
        c79113lz.A0E = strA00;
        c79113lz.A0D = AbstractC10760Rg.A0Z(str2, AbstractC93724aA.A00(561));
        if (c1cr == null) {
            c1cr = C1CR.A0D;
        }
        c79113lz.A08 = c1cr;
        ParticipantInfo participantInfoA00 = c79113lz.A00();
        ThreadSummary threadSummaryA05 = ((C36611i3) C1C7.A04(fbUserSession, 16671)).A05(threadKey);
        Long lValueOf = threadSummaryA05 != null ? Long.valueOf(threadSummaryA05.A0F) : null;
        C5QF c5qf = new C5QF();
        c5qf.A05(C2A9.A0M);
        c5qf.A0D(strA0Z);
        c5qf.A0V = threadKey;
        c5qf.A02 = j;
        c5qf.A1q = str;
        c5qf.A1g = str;
        c5qf.A05 = jNow;
        c5qf.A04 = jNow;
        c5qf.A0L = participantInfoA00;
        c5qf.A2C = true;
        c5qf.A03(C5QH.SEND);
        c5qf.A1v = "mobile";
        c5qf.A06(Publicity.A02);
        c5qf.A1V = lValueOf;
        return c5qf;
    }

    public static Message A06(FbUserSession fbUserSession, Message message, ThreadKey threadKey, A6P a6p) {
        C5QF c5qfA0C = a6p.A0C(fbUserSession, message, threadKey);
        C5QF.A00(c5qfA0C, AbstractC93734aB.A13(message));
        c5qfA0C.A1b = message.A1f;
        c5qfA0C.A0T = message.A0V;
        c5qfA0C.A1S = Long.valueOf(message.A05);
        if (message.A0L != null) {
            a6p.A03.get();
            if (C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSession), 36312956350765245L)) {
                c5qfA0C.A1J = Integer.valueOf(A00(message, a6p));
            }
        }
        return AbstractC93734aB.A0g(c5qfA0C);
    }

    public static Message A07(FbUserSession fbUserSession, ThreadKey threadKey, A6P a6p, C7RM c7rm) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("hot_emoji_size", c7rm.A00);
        C5QF c5qfA05 = A05(fbUserSession, threadKey, a6p, c7rm.A03, 0L);
        C5QF.A00(c5qfA05, c7rm.A01);
        c5qfA05.A0J(mapA0w);
        return AbstractC93734aB.A0g(c5qfA05);
    }

    public static ArrayList A08(ThreadKey threadKey, ImmutableList immutableList, String str) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, i);
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A08(mediaResourceA0r);
            c5vsA00.A0K = threadKey;
            builder.add((Object) AbstractC93734aB.A0p(c5vsA00));
        }
        return A09(str, builder.build());
    }

    public static ArrayList A09(String str, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
            C5VS c5vs = new C5VS();
            c5vs.A08(mediaResourceA0q);
            c5vs.A0z = str;
            if (mediaResourceA0q.A0H == ExifOrientation.A0A) {
                c5vs.A04(ExifOrientation.A04);
            }
            arrayListA0t.add(AbstractC93734aB.A0p(c5vs));
        }
        return arrayListA0t;
    }

    public static void A0A(C5QF c5qf, String str) {
        if (str != null) {
            C8WK c8wk = new C8WK();
            c8wk.A09 = str;
            c8wk.A0B = "";
            c8wk.A03 = C2A9.A0N;
            MessageRepliedTo messageRepliedTo = new MessageRepliedTo(c8wk);
            c5qf.A1Q = 7;
            c5qf.A0G = messageRepliedTo;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0B(C5QF c5qf, List list) {
        boolean z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
            Integer num = mediaResourceA0q.A0g;
            if (!AbstractC57752iI.A00(num, 6)) {
                z = AbstractC57752iI.A00(num, 8);
            }
            arrayListA0t.add(Boolean.valueOf(z));
            String str = mediaResourceA0q.A0w;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            arrayListA0t2.add(str);
            String str3 = mediaResourceA0q.A0v;
            if (str3 == null) {
                str3 = "";
            }
            arrayListA0t3.add(str3);
            String str4 = mediaResourceA0q.A0j;
            if (str4 == null) {
                str4 = "";
            }
            arrayListA0t4.add(str4);
            String str5 = mediaResourceA0q.A0u;
            if (str5 != null) {
                str2 = str5;
            }
            arrayListA0t5.add(str2);
        }
        c5qf.A0n = new AIGeneratedMetadata(arrayListA0t, arrayListA0t2, arrayListA0t3, arrayListA0t4, arrayListA0t5);
    }

    public C5QF A0C(FbUserSession fbUserSession, Message message, ThreadKey threadKey) {
        LinkedHashMap linkedHashMapA10;
        ImmutableMap immutableMapBuild;
        SecretString secretStringA0E = message.A0E();
        String str = secretStringA0E.A00;
        String str2 = message.A1y;
        if (!AbstractC156117Tx.A00(message) || str == null || AbstractC18130li.A0Q(str) || str2 == null || AbstractC18130li.A0Q(str2)) {
            linkedHashMapA10 = C18N.A10();
        } else {
            linkedHashMapA10 = AbstractC165637oT.A0w(AbstractC93724aA.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), str2, C18N.A17(AbstractC93724aA.A00(64), str));
        }
        if (!linkedHashMapA10.isEmpty()) {
            ((C208559vc) this.A02.get()).A00(C0RG.A0j, (String) linkedHashMapA10.get(AbstractC93724aA.A00(64)), null, "", "");
        }
        C2A7 c2a7 = this.A08;
        ImmutableMap immutableMap = message.A1C;
        if (immutableMap == null) {
            immutableMapBuild = ImmutableMap.copyOf(Collections.emptyMap());
        } else {
            C54702cC c54702cCA00 = AbstractC53412Zr.A00(new EEX(c2a7, 9), immutableMap.entrySet());
            ImmutableMap.Builder builderA0O = C18O.A0O();
            builderA0O.putAll(c54702cCA00);
            immutableMapBuild = builderA0O.build();
        }
        linkedHashMapA10.putAll(immutableMapBuild);
        C5QF c5qfA03 = A03(fbUserSession, threadKey, this);
        c5qfA03.A1w = message.A1w;
        c5qfA03.A1y = str2;
        c5qfA03.A09(secretStringA0E);
        c5qfA03.A0F(message.A10);
        c5qfA03.A0I(message.A19);
        c5qfA03.A02(message.A09);
        c5qfA03.A03(message.A02());
        c5qfA03.A0J(message.A1B);
        c5qfA03.A1d = message.A1d;
        c5qfA03.A1e = message.A1e;
        c5qfA03.A0A = message.A0A;
        c5qfA03.A0m = message.A0m;
        c5qfA03.A0K(ImmutableMap.copyOf((Map) linkedHashMapA10));
        return c5qfA03;
    }

    public Message A0D(FbUserSession fbUserSession, ContentAppAttribution contentAppAttribution, ThreadKey threadKey, String str, List list) {
        WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata;
        String string = Long.toString(this.A0A.A02());
        C5QF c5qfA05 = A05(fbUserSession, threadKey, this, string, 0L);
        C5QF.A00(c5qfA05, str);
        c5qfA05.A0H(A09(string, list));
        if (contentAppAttribution != null) {
            c5qfA05.A0A = contentAppAttribution;
        }
        if (list.size() == 1 && AbstractC93734aB.A0r(list, 0).A0q != null && (wearablesAttributionMessageMetadata = AbstractC93734aB.A0r(list, 0).A0c) != null) {
            String str2 = wearablesAttributionMessageMetadata.A01;
            int i = wearablesAttributionMessageMetadata.A00;
            if (!str2.isEmpty() || i > 0) {
                c5qfA05.A0x = new WearablesAttributionMessageMetadata(i, str2, false);
            }
        }
        return AbstractC93734aB.A0g(c5qfA05);
    }

    public Message A0E(FbUserSession fbUserSession, Message message, ThreadKey threadKey, ImmutableList immutableList) {
        C5QF c5qfA01 = A01(fbUserSession, message, threadKey, this);
        String string = Long.toString(this.A0A.A02());
        if (!immutableList.isEmpty()) {
            c5qfA01.A0H(A09(string, immutableList));
        }
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment != null) {
            c5qfA01.A0S = sentShareAttachment;
        }
        return AbstractC93734aB.A0g(c5qfA01);
    }

    public Message A0F(FbUserSession fbUserSession, SentShareAttachment sentShareAttachment, ThreadKey threadKey, ComposerAppAttribution composerAppAttribution, ImmutableList immutableList, String str, String str2, List list, List list2, Map map, long j) {
        Map map2 = map;
        String strA0Z = AbstractC10760Rg.A0Z("sent.", str);
        if (map == null) {
            map2 = RegularImmutableMap.A03;
        }
        C5QF c5qfA05 = A05(fbUserSession, threadKey, this, str, j);
        c5qfA05.A0D(strA0Z);
        c5qfA05.A11 = ImmutableList.copyOf((Collection) list);
        C5QF.A00(c5qfA05, str2);
        c5qfA05.A0S = sentShareAttachment;
        c5qfA05.A0g = composerAppAttribution;
        c5qfA05.A0J(map2);
        c5qfA05.A0H(list2);
        if (C0DB.A00(immutableList)) {
            c5qfA05.A16 = immutableList;
        }
        A0B(c5qfA05, list2);
        return AbstractC93734aB.A0g(c5qfA05);
    }

    public Message A0G(FbUserSession fbUserSession, ThreadKey threadKey, MediaResource mediaResource, EnumC113145Sj enumC113145Sj, String str) {
        C5QF c5qfA03 = A03(fbUserSession, threadKey, this);
        C5QF.A00(c5qfA03, str);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (enumC113145Sj == null) {
            C2N6.A07(enumC113145Sj, "type");
            throw C0RU.createAndThrow();
        }
        c5qfA03.A08(new MessagePowerup(enumC113145Sj, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x)));
        if (mediaResource != null) {
            c5qfA03.A0H(ImmutableList.m411of((Object) mediaResource));
        }
        return AbstractC93734aB.A0g(c5qfA03);
    }

    public Message A0H(FbUserSession fbUserSession, ThreadKey threadKey, MediaResource mediaResource, String str, String str2) {
        C5QF c5qfA05 = A05(fbUserSession, threadKey, this, str2, 0L);
        C5QF.A00(c5qfA05, str);
        c5qfA05.A0A = mediaResource.A0J;
        c5qfA05.A0H(ImmutableList.m411of((Object) mediaResource));
        A0B(c5qfA05, ImmutableList.m411of((Object) mediaResource));
        return AbstractC93734aB.A0g(c5qfA05);
    }

    public Message A0I(FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str, String str2, String str3, int i, boolean z) {
        Preconditions.checkArgument(!immutableList.isEmpty());
        C5QF c5qfA05 = A05(fbUserSession, threadKey, this, str2, 0L);
        C5QF.A00(c5qfA05, str);
        c5qfA05.A0A = ((MediaResource) C18N.A0p(immutableList)).A0J;
        c5qfA05.A0H(immutableList);
        if (!str3.isEmpty()) {
            c5qfA05.A0x = new WearablesAttributionMessageMetadata(i, str3, z);
        }
        return AbstractC93734aB.A0g(c5qfA05);
    }

    public Message A0J(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C5QF c5qfA03 = A03(fbUserSession, threadKey, this);
        C5QF.A00(c5qfA03, str);
        return AbstractC93734aB.A0g(c5qfA03);
    }

    public Message A0K(FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2) {
        C5QF c5qfA05 = A05(fbUserSession, threadKey, this, str, 0L);
        C5QF.A00(c5qfA05, str2);
        return AbstractC93734aB.A0g(c5qfA05);
    }
}
