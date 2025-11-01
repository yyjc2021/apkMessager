package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import java.util.List;

/* renamed from: X.Bj6 */
/* loaded from: classes6.dex */
public final class C24643Bj6 extends C1H4 {
    public FbUserSession A00;
    public E8J A01;
    public MigColorScheme A02;
    public String A03;
    public List A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:107:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bc  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Object objA0a;
        Object obj;
        Object obj2;
        Object obj3;
        UserKey userKey;
        UserKey userKey2;
        UserKey userKey3;
        UserKey userKey4;
        UserKey userKey5;
        C24750yX.A0G(c479229a, 0);
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        boolean zA02 = ((C31991Xn) C272118f.A01(68262)).A02();
        List list = this.A04;
        if (list.isEmpty()) {
            return C2H5.A00(c479229a.A06);
        }
        if (list.size() != 1) {
            if (list.size() == 2) {
                objA0a = list.get(0);
                obj3 = list.get(1);
                obj = null;
                obj2 = null;
            } else if (list.size() == 3) {
                objA0a = list.get(0);
                obj3 = list.get(1);
                obj = list.get(2);
                obj2 = null;
            } else if (list.size() >= 4) {
                objA0a = list.get(0);
                obj2 = list.get(1);
                obj3 = list.get(2);
                obj = list.get(3);
            } else {
                objA0a = null;
                obj = null;
            }
            if (objA0a == null) {
                objA0a = C18N.A0a(((FbUserSessionImpl) this.A00).A00);
            }
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A0C;
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22360AkL.A0U(null, num, 1), new C22439Ald(this, 41), 2);
            C28u c28u = !zA02 ? C28u.FLEX_START : C28u.FLEX_END;
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            long jA03 = AbstractC22363AkO.A03();
            Integer num2 = C0RG.A0A;
            C29X c29xA00 = C61682qx.A00(null, num2, 0, jA03);
            FbUserSession fbUserSession = this.A00;
            C41681s6 c41681s62 = c2h4A0V.A00;
            long jA04 = AbstractC22352AkD.A04(AbstractC480629q.A00(C41681s6.A00(c41681s62), fbUserSession, c35791gc));
            Integer num3 = C0RG.A00;
            C29X c29xA0U = AbstractC22360AkL.A0U(C61672qw.A00(C61682qx.A00(c29xA00, num3, 0, jA04), C0RG.A01, 1.0f, 1), num, 1);
            C28u c28u2 = C28u.CENTER;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C29X c29xA002 = C61682qx.A00(null, num2, 0, AbstractC22352AkD.A04(8.0f + AbstractC480629q.A01(C41681s6.A00(c41681s63), fbUserSession, c35791gc)));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            C41681s6 c41681s65 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            MigColorScheme migColorScheme = this.A02;
            userKey = (UserKey) obj;
            UserKey userKey6 = (UserKey) objA0a;
            if (userKey == null) {
                userKey2 = userKey;
            } else {
                if (userKey6 == null) {
                    throw C18N.A0j();
                }
                userKey2 = userKey6;
            }
            FbUserSession fbUserSession2 = this.A00;
            C53292Zf c53292Zf = AbstractC26702CiA.A00;
            C28u c28u3 = C28u.FLEX_START;
            C29X c29xA003 = C61682qx.A00(C61692qy.A01(null, num3, c28u3, 1), C0RG.A0E, 0, AbstractC165617oR.A05());
            int i = userKey == null ? 4 : 0;
            Integer num4 = C0RG.A0u;
            C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA003, num4, new C70173Jq(i));
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            EnumC53392Zp enumC53392Zp = EnumC53392Zp.A04;
            c2h4A0V5.A00(new C64792wc(fbUserSession2, c29xA0Y, c53292Zf, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, migColorScheme, userKey2, null, 0));
            userKey3 = (UserKey) obj3;
            C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(null, num3, c28u3, 1), num2, 1.0d, 0);
            if (userKey3 == null) {
                userKey4 = userKey3;
            } else {
                if (userKey6 == null) {
                    throw C18N.A0j();
                }
                userKey4 = userKey6;
            }
            AbstractC165627oS.A1G(new C64792wc(this.A00, AbstractC165627oS.A0Y(c29xA0O, num4, new C70173Jq(userKey3 == null ? 4 : 0)), AbstractC26702CiA.A02, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, this.A02, userKey4, null, 0), c41681s65, c2h4A0V5, c2h4A0V4);
            AbstractC165627oS.A1G(new C64792wc(this.A00, AbstractC165637oT.A0O(C61692qy.A01(null, num3, c28u3, 1), num2, 2.0d, 0), AbstractC26702CiA.A03, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, this.A02, userKey6, null, 0), c41681s65, AbstractC165627oS.A0V(c41681s65), c2h4A0V4);
            c2h4A0V3.A00(C2H5.A0T(c41681s64, c2h4A0V4));
            userKey5 = (UserKey) obj2;
            C29X c29xA0L = AbstractC22361AkM.A0L(null, 1);
            long jA06 = AbstractC22356AkH.A06();
            long jA0F = AbstractC165627oS.A0F();
            C29X c29xA004 = C61682qx.A00(AbstractC22362AkN.A0V(c29xA0L, AbstractC165607oQ.A0s(C0RG.A0N, 1, jA06), 1, jA0F), C0RG.A15, 1, jA0F);
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
            if (userKey5 == null) {
                userKey6 = userKey5;
            } else if (userKey6 == null) {
                throw C18N.A0j();
            }
            MigColorScheme migColorScheme2 = this.A02;
            c2h4A0V6.A00(new C64792wc(this.A00, AbstractC165627oS.A0Y(AbstractC22362AkN.A0O(null, 8.0d, 0), num4, new C70173Jq(userKey5 == null ? 4 : 0)), AbstractC26702CiA.A01, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, migColorScheme2, userKey6, null, 0));
            long jA0G = AbstractC165627oS.A0G();
            C29X c29xA0Y2 = AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(null, num3, 0, jA0G), num, 0, jA0G), num4, new C70173Jq(this.A05 ? 0 : 4));
            C41681s6 c41681s66 = c2h4A0V6.A00;
            C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s66);
            C78993ln c78993lnA05 = C78983lm.A05(c41681s64);
            c78993lnA05.A2R(migColorScheme2.AqZ());
            c78993lnA05.A2Q(12.0f);
            AbstractC165627oS.A1I(c78993lnA05.A2O(), c41681s66, c2h4A0V7, c2h4A0V6, c29xA0Y2);
            AbstractC165627oS.A1I(C2H5.A0W(c41681s64, c2h4A0V6, c29xA004), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
            c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0O(AbstractC165637oT.A0O(C61692qy.A01(null, num3, c28u2, 1), num3, AbstractC81563qU.A00(num3), 0), num2, 22.0d, 0), C29W.A02, EnumC49722Gy.A04, C29V.A09, null, C29T.A0A, migColorScheme, null, this.A03, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
            return AbstractC22354AkF.A0c(C2H5.A0J(c41681s62, c2h4A0V2, c29xA0U, c28u2, c28u2), c41681s6, c2h4A0V, c29xA0W, c28u);
        }
        objA0a = list.get(0);
        obj = null;
        obj3 = null;
        obj2 = null;
        if (objA0a == null) {
        }
        C29Y c29y2 = C29X.A02;
        Integer num5 = C0RG.A0C;
        C29X c29xA0W2 = AbstractC22360AkL.A0W(AbstractC22360AkL.A0U(null, num5, 1), new C22439Ald(this, 41), 2);
        if (!zA02) {
        }
        C41681s6 c41681s67 = c479229a.A06;
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s67);
        long jA032 = AbstractC22363AkO.A03();
        Integer num22 = C0RG.A0A;
        C29X c29xA005 = C61682qx.A00(null, num22, 0, jA032);
        FbUserSession fbUserSession3 = this.A00;
        C41681s6 c41681s622 = c2h4A0V8.A00;
        long jA042 = AbstractC22352AkD.A04(AbstractC480629q.A00(C41681s6.A00(c41681s622), fbUserSession3, c35791gc));
        Integer num32 = C0RG.A00;
        C29X c29xA0U2 = AbstractC22360AkL.A0U(C61672qw.A00(C61682qx.A00(c29xA005, num32, 0, jA042), C0RG.A01, 1.0f, 1), num5, 1);
        C28u c28u22 = C28u.CENTER;
        C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s622);
        C41681s6 c41681s632 = c2h4A0V22.A00;
        C29X c29xA0022 = C61682qx.A00(null, num22, 0, AbstractC22352AkD.A04(8.0f + AbstractC480629q.A01(C41681s6.A00(c41681s632), fbUserSession3, c35791gc)));
        C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s632);
        C41681s6 c41681s642 = c2h4A0V32.A00;
        C2H4 c2h4A0V42 = AbstractC165627oS.A0V(c41681s642);
        C41681s6 c41681s652 = c2h4A0V42.A00;
        C2H4 c2h4A0V52 = AbstractC165627oS.A0V(c41681s652);
        MigColorScheme migColorScheme3 = this.A02;
        userKey = (UserKey) obj;
        UserKey userKey62 = (UserKey) objA0a;
        if (userKey == null) {
        }
        FbUserSession fbUserSession22 = this.A00;
        C53292Zf c53292Zf2 = AbstractC26702CiA.A00;
        C28u c28u32 = C28u.FLEX_START;
        C29X c29xA0032 = C61682qx.A00(C61692qy.A01(null, num32, c28u32, 1), C0RG.A0E, 0, AbstractC165617oR.A05());
        if (userKey == null) {
        }
        Integer num42 = C0RG.A0u;
        C29X c29xA0Y3 = AbstractC165627oS.A0Y(c29xA0032, num42, new C70173Jq(i));
        EnumC53342Zk enumC53342Zk2 = EnumC53342Zk.A0G;
        EnumC53392Zp enumC53392Zp2 = EnumC53392Zp.A04;
        c2h4A0V52.A00(new C64792wc(fbUserSession22, c29xA0Y3, c53292Zf2, null, enumC53342Zk2, enumC53342Zk2, enumC53392Zp2, migColorScheme3, userKey2, null, 0));
        userKey3 = (UserKey) obj3;
        C29X c29xA0O2 = AbstractC165637oT.A0O(C61692qy.A01(null, num32, c28u32, 1), num22, 1.0d, 0);
        if (userKey3 == null) {
        }
        AbstractC165627oS.A1G(new C64792wc(this.A00, AbstractC165627oS.A0Y(c29xA0O2, num42, new C70173Jq(userKey3 == null ? 4 : 0)), AbstractC26702CiA.A02, null, enumC53342Zk2, enumC53342Zk2, enumC53392Zp2, this.A02, userKey4, null, 0), c41681s652, c2h4A0V52, c2h4A0V42);
        AbstractC165627oS.A1G(new C64792wc(this.A00, AbstractC165637oT.A0O(C61692qy.A01(null, num32, c28u32, 1), num22, 2.0d, 0), AbstractC26702CiA.A03, null, enumC53342Zk2, enumC53342Zk2, enumC53392Zp2, this.A02, userKey62, null, 0), c41681s652, AbstractC165627oS.A0V(c41681s652), c2h4A0V42);
        c2h4A0V32.A00(C2H5.A0T(c41681s642, c2h4A0V42));
        userKey5 = (UserKey) obj2;
        C29X c29xA0L2 = AbstractC22361AkM.A0L(null, 1);
        long jA062 = AbstractC22356AkH.A06();
        long jA0F2 = AbstractC165627oS.A0F();
        C29X c29xA0042 = C61682qx.A00(AbstractC22362AkN.A0V(c29xA0L2, AbstractC165607oQ.A0s(C0RG.A0N, 1, jA062), 1, jA0F2), C0RG.A15, 1, jA0F2);
        C2H4 c2h4A0V62 = AbstractC165627oS.A0V(c41681s642);
        if (userKey5 == null) {
        }
        MigColorScheme migColorScheme22 = this.A02;
        c2h4A0V62.A00(new C64792wc(this.A00, AbstractC165627oS.A0Y(AbstractC22362AkN.A0O(null, 8.0d, 0), num42, new C70173Jq(userKey5 == null ? 4 : 0)), AbstractC26702CiA.A01, null, enumC53342Zk2, enumC53342Zk2, enumC53392Zp2, migColorScheme22, userKey62, null, 0));
        long jA0G2 = AbstractC165627oS.A0G();
        C29X c29xA0Y22 = AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(null, num32, 0, jA0G2), num5, 0, jA0G2), num42, new C70173Jq(this.A05 ? 0 : 4));
        C41681s6 c41681s662 = c2h4A0V62.A00;
        C2H4 c2h4A0V72 = AbstractC165627oS.A0V(c41681s662);
        C78993ln c78993lnA052 = C78983lm.A05(c41681s642);
        c78993lnA052.A2R(migColorScheme22.AqZ());
        c78993lnA052.A2Q(12.0f);
        AbstractC165627oS.A1I(c78993lnA052.A2O(), c41681s662, c2h4A0V72, c2h4A0V62, c29xA0Y22);
        AbstractC165627oS.A1I(C2H5.A0W(c41681s642, c2h4A0V62, c29xA0042), c41681s632, c2h4A0V32, c2h4A0V22, c29xA0022);
        c2h4A0V22.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0O(AbstractC165637oT.A0O(C61692qy.A01(null, num32, c28u22, 1), num32, AbstractC81563qU.A00(num32), 0), num22, 22.0d, 0), C29W.A02, EnumC49722Gy.A04, C29V.A09, null, C29T.A0A, migColorScheme3, null, this.A03, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        return AbstractC22354AkF.A0c(C2H5.A0J(c41681s622, c2h4A0V22, c29xA0U2, c28u22, c28u22), c41681s67, c2h4A0V8, c29xA0W2, c28u);
    }
}
