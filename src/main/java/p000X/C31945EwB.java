package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.EwB */
/* loaded from: classes7.dex */
public final class C31945EwB extends C1H4 {
    public FbUserSession A00;
    public CommunityMessagingFbGroupType A01;
    public ThreadSummary A02;
    public InterfaceC30118E9e A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        int i2;
        boolean z;
        String strLocaleSafe;
        ThreadSummary threadSummary;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        Uri uri;
        String str;
        C24750yX.A0G(c479229a, 0);
        String str2 = this.A07;
        if (C24750yX.areEqual(str2, "include_non_members")) {
            i = 2132018558;
        } else {
            i = 2132029136;
            if (C24750yX.areEqual(str2, "search_null_state")) {
                i = 2132029145;
            }
        }
        if (C24750yX.areEqual(str2, "include_non_members")) {
            i2 = 2132018557;
        } else {
            i2 = 2132029135;
            if (C24750yX.areEqual(str2, "search_null_state")) {
                i2 = 2132029144;
            }
        }
        boolean zAreEqual = C24750yX.areEqual(str2, "search_null_state");
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C61692qy c61692qy = new C61692qy(num, new C480229l(iBHB), 2);
        C29X c29xA00 = zAreEqual ? C61682qx.A00(AbstractC165607oQ.A0d(null, c61692qy), C0RG.A1O, 0, Double.doubleToRawLongBits(220.0d)) : AbstractC165607oQ.A0d(null, c61692qy);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        if (!C24750yX.areEqual(str2, "search_null_state") && (str = this.A06) != null && this.A03 != null) {
            FbUserSession fbUserSession = this.A00;
            C24044BYr c24044BYrA05 = C25465Bx3.A05(c2h4A00.A00);
            C25465Bx3 c25465Bx3 = c24044BYrA05.A01;
            c25465Bx3.A00 = fbUserSession;
            BitSet bitSet = c24044BYrA05.A02;
            bitSet.set(2);
            c25465Bx3.A02 = migColorScheme;
            bitSet.set(1);
            c25465Bx3.A05 = str;
            bitSet.set(5);
            String strA08 = AbstractC480029j.A08(c2h4A00, 2132024473);
            C25465Bx3 c25465Bx32 = c24044BYrA05.A01;
            c25465Bx32.A04 = strA08;
            BitSet bitSet2 = c24044BYrA05.A02;
            bitSet2.set(0);
            c25465Bx32.A07 = false;
            bitSet2.set(3);
            c25465Bx32.A01 = this.A03;
            bitSet2.set(4);
            C25465Bx3 c25465Bx3A2N = c24044BYrA05.A2N();
            C24750yX.A0C(c25465Bx3A2N);
            c2h4A00.A00(c25465Bx3A2N);
        }
        boolean z2 = true;
        if (!C24750yX.areEqual(str2, "exclude_non_members") && this.A09 != null && this.A05 != null) {
            z = true;
            if (this.A0A) {
            }
            C29X c29xA002 = C61672qw.A00(C61672qw.A00(C61692qy.A01(null, num, C28u.CENTER, 1), num, 75.0f, 0), C0RG.A01, 1.0f, 1);
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            FbUserSession fbUserSession2 = this.A00;
            C41681s6 c41681s63 = c2h4A002.A00;
            String strA082 = AbstractC480029j.A08(c2h4A002, i);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
            AbstractC22358AkJ.A1T(c2heA0n, strA082);
            c2heA0n.A2Q();
            c2heA0n.A2D(true);
            AbstractC93744aC.A1H(c2h4A002, c2heA0n);
            if (!z2) {
                String strA083 = AbstractC480029j.A08(c2h4A002, i2);
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
                AbstractC22358AkJ.A1P(c2heA0n2, strA083);
                c2heA0n2.A2Q();
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC93744aC.A1E(c2heA0n2, enumC45451zD);
                AbstractC93744aC.A1H(c2h4A002, c2heA0n2);
                if (z) {
                    if (this.A01 == CommunityMessagingFbGroupType.A04 || (threadSummary = this.A02) == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || (uri = joinableInfo.A00) == null || (strLocaleSafe = uri.toString()) == null) {
                        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/groups/%s/chats/%s/", this.A05, this.A09);
                    }
                    C24750yX.A0F(strLocaleSafe);
                    EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
                    C2H4 c2h4A003 = C1GB.A00(c41681s63);
                    C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s63);
                    c24067BZoA05.A2P(2132018556);
                    c24067BZoA05.A2Q(new ViewOnClickListenerC34485GaI(migColorScheme, c41681s63, fbUserSession2, this, strLocaleSafe, 0));
                    c24067BZoA05.A2R(migColorScheme);
                    c24067BZoA05.A0Z(1.0f);
                    AbstractC93744aC.A1E(c24067BZoA05, enumC45451zD);
                    c2h4A003.A00(c24067BZoA05.A2N());
                    c2h4A002.A00(C2H5.A0g(c41681s63, c2h4A003, null, null, null, null, null, enumC25949CKv, false));
                }
            }
            return AbstractC165607oQ.A0Y(C2H5.A0B(c41681s62, c2h4A002, c29xA002), c41681s6, c2h4A00, c29xA00);
        }
        z = false;
        z2 = false;
        C29X c29xA0022 = C61672qw.A00(C61672qw.A00(C61692qy.A01(null, num, C28u.CENTER, 1), num, 75.0f, 0), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s622 = c2h4A00.A00;
        C2H4 c2h4A0022 = C1GB.A00(c41681s622);
        FbUserSession fbUserSession22 = this.A00;
        C41681s6 c41681s632 = c2h4A0022.A00;
        String strA0822 = AbstractC480029j.A08(c2h4A0022, i);
        C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s632, migColorScheme, 0);
        AbstractC22358AkJ.A1T(c2heA0n3, strA0822);
        c2heA0n3.A2Q();
        c2heA0n3.A2D(true);
        AbstractC93744aC.A1H(c2h4A0022, c2heA0n3);
        if (!z2) {
        }
        return AbstractC165607oQ.A0Y(C2H5.A0B(c41681s622, c2h4A0022, c29xA0022), c41681s6, c2h4A00, c29xA00);
    }
}
