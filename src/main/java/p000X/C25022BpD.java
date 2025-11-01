package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BpD */
/* loaded from: classes6.dex */
public final class C25022BpD extends C1H4 {
    public final String A00;
    public final String A01;
    public final String A02;
    public final FbUserSession A03;
    public final Member A04;
    public final MigColorScheme A05;

    public C25022BpD(FbUserSession fbUserSession, Member member, MigColorScheme migColorScheme, String str, String str2, String str3) {
        C24750yX.A0G(member, 2);
        this.A03 = fbUserSession;
        this.A04 = member;
        this.A05 = migColorScheme;
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0040, code lost:
    
        if (r1.A0P != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0053, code lost:
    
        if (r1.A0P != false) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0046  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        String strA08;
        EnumC34131dQ enumC34131dQ;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Member member = this.A04;
        C5SY c5sy = member.A05;
        C5SY c5sy2 = C5SY.ADMIN;
        if (c5sy == c5sy2) {
            i = 2132020893;
            Integer numValueOf = Integer.valueOf(i);
            strA08 = numValueOf == null ? AbstractC480029j.A08(c479229a, numValueOf.intValue()) : "";
        } else if (c5sy == C5SY.MODERATOR) {
            i = 2132020906;
            Integer numValueOf2 = Integer.valueOf(i);
            if (numValueOf2 == null) {
            }
        } else if (c5sy == C5SY.CHAT_CAPTAIN) {
            i = 2132020905;
            Integer numValueOf22 = Integer.valueOf(i);
            if (numValueOf22 == null) {
            }
        } else {
            if (!member.A0K) {
            }
            i = 2132020893;
            Integer numValueOf222 = Integer.valueOf(i);
            if (numValueOf222 == null) {
            }
        }
        C5SY c5sy3 = member.A05;
        Integer numA0i = null;
        if (c5sy3 == c5sy2) {
            enumC34131dQ = EnumC34131dQ.A6q;
            numA0i = AbstractC22356AkH.A0i(enumC34131dQ, AbstractC22355AkG.A0F());
        } else if (c5sy3 == C5SY.MODERATOR) {
            enumC34131dQ = EnumC34131dQ.A6o;
            numA0i = AbstractC22356AkH.A0i(enumC34131dQ, AbstractC22355AkG.A0F());
        } else if (c5sy3 == C5SY.CHAT_CAPTAIN) {
            enumC34131dQ = EnumC34131dQ.A1k;
            numA0i = AbstractC22356AkH.A0i(enumC34131dQ, AbstractC22355AkG.A0F());
        } else {
            if (!member.A0K) {
            }
            enumC34131dQ = EnumC34131dQ.A6q;
            numA0i = AbstractC22356AkH.A0i(enumC34131dQ, AbstractC22355AkG.A0F());
        }
        if (AbstractC18130li.A0Q(strA08) || numA0i == null) {
            return null;
        }
        AbstractC165607oQ.A1O(c41681s6A0N);
        if (member.A05 == C5SY.CHAT_CAPTAIN) {
            AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, this.A01, this.A00, this.A02, null, "chat_host_badging", "profile_bottom_sheet", "render_chat_host_badge", "thread_view", null, null));
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, AbstractC22358AkJ.A08()), 0, AbstractC22357AkI.A05());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V);
        c2ggA0K.A2S(numA0i.intValue());
        AbstractC22356AkH.A1C(c2ggA0K);
        MigColorScheme migColorScheme = this.A05;
        AbstractC22354AkF.A1D(c2ggA0K, migColorScheme);
        AbstractC165617oR.A17(c2ggA0K, c2h4A0V);
        C29T c29t = C29T.A02;
        return AbstractC165617oR.A0J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0J(null, 2.0d, 0), null, EnumC49722Gy.A04, C29V.A0B, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 2, false, false, true, false, false, false, false), c41681s6A0N, c2h4A0V, c29xA0K);
    }
}
