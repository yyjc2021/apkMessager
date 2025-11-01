package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Map;

/* renamed from: X.Bpn */
/* loaded from: classes6.dex */
public final class C25058Bpn extends C1H4 {
    public static final Map A07 = C18O.A0x("chat-remove", EnumC34131dQ.A1m);
    public FbUserSession A00;
    public Member A01;
    public ThreadSummary A02;
    public ProfileSheet A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        EnumC34131dQ enumC34131dQ;
        C24750yX.A0G(c479229a, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        ProfileSheet profileSheet = this.A03;
        if (profileSheet != null) {
            str = profileSheet.A0B;
            str2 = profileSheet.A0C;
        } else {
            str = null;
            str2 = null;
        }
        C271818c c271818cA00 = C271818c.A00(16710);
        if ((profileSheet != null ? profileSheet.A03 : null) != null || this.A05 != null) {
            Resources resourcesA09 = AbstractC165607oQ.A09(c479229a.A06);
            if (profileSheet == null) {
                throw AnonymousClass001.A0O();
            }
            builder.add((Object) new C27310CsQ(C0WA.A00(resourcesA09, new String[]{profileSheet.A05}, 2132020510), null, profileSheet.A06, 0, true));
        }
        if (str != null && AbstractC22353AkE.A1Z(str)) {
            builder.add((Object) new C27310CsQ(str, null, null, ((C45761zk) c271818cA00.get()).A04(EnumC34131dQ.A3k), false));
        }
        Member member = this.A01;
        if ((member != null ? member.A05 : null) == C5SY.CHAT_CAPTAIN) {
            int iA04 = ((C45761zk) c271818cA00.get()).A04(EnumC34131dQ.A1k);
            String strA08 = AbstractC480029j.A08(c479229a, 2132019951);
            ThreadSummary threadSummary = this.A02;
            builder.add((Object) new C27310CsQ(strA08, threadSummary != null ? threadSummary.A1s : null, null, iA04, false));
        }
        if (str2 != null && AbstractC22353AkE.A1Z(str2)) {
            builder.add((Object) new C27310CsQ(str2, null, null, ((C45761zk) c271818cA00.get()).A04(EnumC34131dQ.A47), false));
        }
        int iA042 = 0;
        String str3 = null;
        String str4 = null;
        if (profileSheet != null) {
            String str5 = profileSheet.A0D;
            if (str5 != null && AbstractC22353AkE.A1Z(str5)) {
                str4 = str5;
            }
            String str6 = profileSheet.A0A;
            if (str6 != null && AbstractC22353AkE.A1Z(str6)) {
                str3 = str6;
            }
            String str7 = profileSheet.A09;
            if (str7 != null && AbstractC22353AkE.A1Z(str7) && (enumC34131dQ = (EnumC34131dQ) A07.get(str7)) != null) {
                iA042 = ((C45761zk) c271818cA00.get()).A04(enumC34131dQ);
            }
            if (str5 != null && AbstractC22353AkE.A1Z(str5)) {
                builder.add((Object) new C27310CsQ(str4, str3, null, iA042, false));
            }
        }
        if (builder.build().isEmpty()) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C24065BZm c24065BZmA05 = C25415BwF.A05(c41681s6);
        FbUserSession fbUserSession = this.A00;
        c24065BZmA05.A2O(fbUserSession);
        c24065BZmA05.A01.A04 = this.A06;
        c24065BZmA05.A02.set(3);
        C24012BXl c24012BXlA05 = C25447Bwl.A05(c41681s6);
        c24012BXlA05.A01.A00 = fbUserSession;
        c24012BXlA05.A02.set(1);
        ImmutableList immutableListBuild = builder.build();
        C25447Bwl c25447Bwl = c24012BXlA05.A01;
        c25447Bwl.A03 = immutableListBuild;
        BitSet bitSet = c24012BXlA05.A02;
        bitSet.set(2);
        MigColorScheme migColorScheme = this.A04;
        c25447Bwl.A02 = migColorScheme;
        bitSet.set(0);
        AbstractC88894Cm.A03(bitSet, c24012BXlA05.A03);
        c24012BXlA05.A0D();
        c24065BZmA05.A2P(c24012BXlA05.A01);
        c24065BZmA05.A2Q(migColorScheme);
        c24065BZmA05.A01.A05 = true;
        return C24065BZm.A06(c24065BZmA05);
    }
}
