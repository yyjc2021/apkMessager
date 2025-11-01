package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4n4 */
/* loaded from: classes4.dex */
public final class C100664n4 {
    public final C4n5 A00 = (C4n5) C272118f.A01(98422);
    public final C83263ta A01 = (C83263ta) AbstractC272018e.A05(99882);

    @NeverInline
    public C100664n4() {
    }

    public static ParticipantInfo A00(C100664n4 c100664n4, AbstractC38141kx abstractC38141kx) {
        UserKey userKeyA02 = UserKey.A02(C0FA.A0J(abstractC38141kx.A0H("user_key"), null));
        String strA0J = C0FA.A0J(abstractC38141kx.A0H("messagingActorType"), null);
        C1CR c1crValueOf = strA0J == null ? C1CR.A0D : C1CR.valueOf(strA0J);
        AbstractC38141kx abstractC38141kxA0H = abstractC38141kx.A0H("restrictionType");
        C1CS c1csA00 = abstractC38141kxA0H.A0a() ? C1CS.A05 : C2LF.A00(Integer.valueOf(C0FA.A02(abstractC38141kxA0H, 0)));
        C2MA c2ma = C2MA.NOT_BLOCKED;
        String strA0J2 = C0FA.A0J(abstractC38141kx.A0H("name"), null);
        String strA0J3 = C0FA.A0J(abstractC38141kx.A0H("email"), null);
        String strA0J4 = C0FA.A0J(abstractC38141kx.A0H("phone"), null);
        String strA0J5 = C0FA.A0J(abstractC38141kx.A0H("smsParticipantFbid"), null);
        boolean zA0L = C0FA.A0L(abstractC38141kx.A0H("is_commerce"), false);
        WorkUserForeignEntityInfo workUserForeignEntityInfoA00 = C101004nd.A00(C0FA.A0J(abstractC38141kx.A0H("graphQLWorkForeignEntityDetail"), null));
        int iA02 = C0FA.A02(abstractC38141kx.A0H("birthday_month"), 0);
        int iA022 = C0FA.A02(abstractC38141kx.A0H("birthday_day"), 0);
        Preconditions.checkNotNull(userKeyA02, AbstractC76793hO.A00(99));
        ParticipantInfo participantInfo = new ParticipantInfo(c1crValueOf, c2ma, userKeyA02, workUserForeignEntityInfoA00, c1csA00, strA0J2, strA0J3, strA0J4, strA0J5, null, null, null, null, null, iA02, iA022, 0, -1L, 0L, 0L, 0L, 0L, zA0L, false, false, false);
        if (participantInfo.A0A.A00 == null) {
            c100664n4.A01.A00("DbParticipantsSerialization.deserializeParticipantInfoInternal", userKeyA02 != null ? userKeyA02.f3830id : "null_key");
        }
        return participantInfo;
    }

    public static C2L6 A01(ParticipantInfo participantInfo) {
        String strA0T;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        UserKey userKey = participantInfo.A0G;
        if (userKey != null) {
            c2l6A0v.A0r("user_key", userKey.A04());
        }
        c2l6A0v.A0r("name", participantInfo.A0A.A00);
        c2l6A0v.A0r("email", participantInfo.A09.A00);
        c2l6A0v.A0r("phone", participantInfo.A0B.A00);
        c2l6A0v.A0r("smsParticipantFbid", participantInfo.A0K);
        c2l6A0v.A0s("is_commerce", participantInfo.A0N);
        c2l6A0v.A0r("messagingActorType", participantInfo.A08.name());
        WorkUserForeignEntityInfo workUserForeignEntityInfo = participantInfo.A0H;
        if (workUserForeignEntityInfo == null) {
            strA0T = null;
        } else {
            try {
                strA0T = C37991kY.A00().A0T(workUserForeignEntityInfo);
            } catch (IOException e) {
                throw C18N.A0r("Unexpected serialization exception", e);
            }
        }
        c2l6A0v.A0r("graphQLWorkForeignEntityDetail", strA0T);
        c2l6A0v.A0j(participantInfo.A0J.dbValue, "restrictionType");
        c2l6A0v.A0n("birthday_month", participantInfo.A01);
        c2l6A0v.A0n("birthday_day", participantInfo.A00);
        return c2l6A0v;
    }

    public ImmutableList A02(String str) {
        if (str == null || str.equals("[]")) {
            return ImmutableList.m410of();
        }
        AbstractC38141kx abstractC38141kxA01 = this.A00.A01(str);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = abstractC38141kxA01.iterator();
        while (it.hasNext()) {
            builder.add((Object) A00(this, (AbstractC38141kx) it.next()));
        }
        return builder.build();
    }

    public String A03(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c77173i9.A0h(A01((ParticipantInfo) it.next()));
        }
        return c77173i9.toString();
    }
}
