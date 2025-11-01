package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.BitSet;

/* renamed from: X.9Ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196239Ms extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;

    private final C26T A05(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, int[] iArr) {
        UserKey userKey = ((User) C273418w.A0D(C273318u.A00(66265))).A0n;
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(40.0d);
        Integer num2 = C0RG.A0N;
        C29X c29xA00 = C61682qx.A00(c29xA01, num2, 1, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = iArr[0];
        C195319Je c195319JeA05 = C9PW.A05(c41681s6);
        c195319JeA05.A2S(9);
        c195319JeA05.A00.A02 = c195319JeA05.A02.A05(2132344837);
        c195319JeA05.A1A(C01882._name_removed__res_0x7f190027);
        c195319JeA05.A1K(C01882._name_removed__res_0x7f190097);
        c195319JeA05.A2R(i);
        c195319JeA05.A0D();
        C9PW c9pw = c195319JeA05.A00;
        C24750yX.A0C(c9pw);
        c2h4A0V2.A00(c9pw);
        int i2 = 1;
        while (true) {
            int i3 = iArr[i2];
            C195319Je c195319JeA052 = C9PW.A05(c41681s6);
            c195319JeA052.A1A(C01882._name_removed__res_0x7f190027);
            c195319JeA052.A1K(C01882._name_removed__res_0x7f190097);
            c195319JeA052.A2R(i3);
            c195319JeA052.A0D();
            C9PW c9pw2 = c195319JeA052.A00;
            C24750yX.A0C(c9pw2);
            c2h4A0V2.A00(c9pw2);
            if (i2 == 10) {
                int i4 = iArr[11];
                C195319Je c195319JeA053 = C9PW.A05(c41681s6);
                c195319JeA053.A2S(6);
                c195319JeA053.A00.A02 = c195319JeA053.A02.A05(2132344837);
                c195319JeA053.A1A(C01882._name_removed__res_0x7f190027);
                c195319JeA053.A1K(C01882._name_removed__res_0x7f190097);
                c195319JeA053.A2R(i4);
                c195319JeA053.A0D();
                C9PW c9pw3 = c195319JeA053.A00;
                C24750yX.A0C(c9pw3);
                AbstractC165627oS.A1H(c9pw3, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
                C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(null, num, c28u, 1), num2, -50.0d, 1);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                C9IY c9iyA05 = C9PV.A05(c41681s6);
                c9iyA05.A00.A03 = ((AbstractC88894Cm) c9iyA05).A02.A05(C01882._name_removed__res_0x7f19000f);
                BitSet bitSet = c9iyA05.A02;
                bitSet.set(1);
                c9iyA05.A00.A02 = -1;
                bitSet.set(0);
                c9iyA05.A1o(c28u);
                c9iyA05.A0R();
                c9iyA05.A23(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190098);
                c9iyA05.A1K(C01882._name_removed__res_0x7f19000f);
                c9iyA05.A1A(C01882._name_removed__res_0x7f19000f);
                AbstractC88894Cm.A00(c9iyA05.A02, c9iyA05.A03);
                c9iyA05.A0D();
                c2h4A0V3.A00(c9iyA05.A00);
                C24750yX.A0F(userKey);
                MigColorScheme migColorScheme = this.A01;
                C53292Zf c53292Zf = AbstractC53282Ze.A0A;
                C24750yX.A0D(c53292Zf);
                EnumC53342Zk enumC53342Zk = EnumC53342Zk.A03;
                int iBBA = migColorScheme.BBA();
                AbstractC165627oS.A1H(new C64792wc(fbUserSession, C61692qy.A01(null, num, c28u, 1), c53292Zf, null, enumC53342Zk, EnumC53342Zk.A0G, EnumC53392Zp.A04, migColorScheme, userKey, null, iBBA), c41681s62, c2h4A0V3, c2h4A0V, c29xA0O);
                return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0d);
            }
            i2++;
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int[] iArr = {C01872._name_removed__res_0x7f1803c4, C01872._name_removed__res_0x7f1803c6, C01872._name_removed__res_0x7f1803c7, C01872._name_removed__res_0x7f1803c8, C01872._name_removed__res_0x7f1803c9, C01872._name_removed__res_0x7f1803ca, C01872._name_removed__res_0x7f1803cb, C01872._name_removed__res_0x7f1803cc, C01872._name_removed__res_0x7f1803cd, C01872._name_removed__res_0x7f18007c, C01872._name_removed__res_0x7f1803c5, C01872._name_removed__res_0x7f180075};
        int[] iArr2 = {C01872._name_removed__res_0x7f18005b, C01872._name_removed__res_0x7f18005f, C01872._name_removed__res_0x7f180060, C01872._name_removed__res_0x7f180061, C01872._name_removed__res_0x7f180062, C01872._name_removed__res_0x7f180063, C01872._name_removed__res_0x7f180064, C01872._name_removed__res_0x7f180065, C01872._name_removed__res_0x7f180066, C01872._name_removed__res_0x7f18005c, C01872._name_removed__res_0x7f18005d, C01872._name_removed__res_0x7f18005e};
        int[] iArr3 = {C01872._name_removed__res_0x7f18036b, C01872._name_removed__res_0x7f18036f, C01872._name_removed__res_0x7f180370, C01872._name_removed__res_0x7f180371, C01872._name_removed__res_0x7f180372, C01872._name_removed__res_0x7f180373, C01872._name_removed__res_0x7f180374, C01872._name_removed__res_0x7f180375, C01872._name_removed__res_0x7f180376, C01872._name_removed__res_0x7f18036c, C01872._name_removed__res_0x7f18036d, C01872._name_removed__res_0x7f18036e};
        int[] iArr4 = {C01872._name_removed__res_0x7f18024a, C01872._name_removed__res_0x7f18024e, C01872._name_removed__res_0x7f18024f, C01872._name_removed__res_0x7f180250, C01872._name_removed__res_0x7f180251, C01872._name_removed__res_0x7f180252, C01872._name_removed__res_0x7f180253, C01872._name_removed__res_0x7f180254, C01872._name_removed__res_0x7f180255, C01872._name_removed__res_0x7f18024b, C01872._name_removed__res_0x7f18024c, C01872._name_removed__res_0x7f18024d};
        String str = this.A02;
        if (!C24750yX.areEqual(str, AbstractC33281bc.A00(C0RG.A0N))) {
            if (C24750yX.areEqual(str, AbstractC33281bc.A00(C0RG.A00))) {
                return A05(this.A00, c479229a.A06, c479229a, iArr2);
            }
            if (C24750yX.areEqual(str, AbstractC33281bc.A00(C0RG.A0C))) {
                return A05(this.A00, c479229a.A06, c479229a, iArr3);
            }
            if (C24750yX.areEqual(str, AbstractC33281bc.A00(C0RG.A01))) {
                return A05(this.A00, c479229a.A06, c479229a, iArr4);
            }
        }
        return A05(this.A00, c479229a.A06, c479229a, iArr);
    }
}
