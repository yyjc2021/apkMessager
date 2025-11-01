package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9OA extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public MigColorScheme A02;
    public Map A03;
    public boolean A04;

    public C9OA(FbUserSession fbUserSession, C45761zk c45761zk, MigColorScheme migColorScheme, Map map) {
        C24750yX.A0G(c45761zk, 3);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = c45761zk;
        this.A03 = map;
        this.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C26T A05(FbUserSession fbUserSession, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, EnumC45481zG enumC45481zG, MigColorScheme migColorScheme, UserKey userKey, String str) {
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        long jA05 = C18O.A05(enumC45451zD);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0E, 0, jA05), C0RG.A0F, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C196769Ov c196769Ov = new C196769Ov();
        C9J8 c9j8 = new C9J8(c196769Ov, c41681s6, 0, 0);
        c9j8.A03 = new String[]{"fbUserSession", "size"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9j8.A02 = bitSetA1D;
        c9j8.A01 = c196769Ov;
        c9j8.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196769Ov.A00 = fbUserSession;
        bitSetA1D.set(0);
        c196769Ov.A01 = enumC45481zG;
        bitSetA1D.set(1);
        c196769Ov.A02 = EnumC53342Zk.A0B;
        C53622aC c53622aC = new C53622aC();
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0J;
        C24750yX.A0G(c45761zk, 1);
        C24750yX.A0G(migColorScheme, 2);
        C21319AHb c21319AHb = new C21319AHb();
        c21319AHb.A00 = c45761zk;
        c21319AHb.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c53622aC.A0B.put(enumC51172Oe, c21319AHb);
        c53622aC.A07 = EnumC53632aD.TOP_RIGHT;
        c9j8.A01.A03 = new C53612aB(c53622aC);
        AbstractC93744aC.A1E(c9j8, enumC45451zD);
        c9j8.A01.A04 = ImmutableList.m411of((Object) userKey);
        AbstractC88894Cm.A05(c9j8.A02, c9j8.A03, 2);
        c9j8.A0D();
        c2h4A0V.A00(c9j8.A01);
        C29T c29t = C29T.A0A;
        C29V c29v = C29V.A0B;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA052 = C18O.A05(enumC45451zD);
        return AbstractC165607oQ.A0Y(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, jA052), C0RG.A0D, 0, C18O.A05(EnumC45451zD.A04)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        Map map = this.A03;
        C45761zk c45761zk = this.A01;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A04;
        if (map.size() == 0) {
            return null;
        }
        if (map.size() == 1) {
            Map.Entry entryA13 = AnonymousClass001.A13(AnonymousClass001.A12(map));
            return A05(fbUserSession, c45761zk, c479229a, EnumC45481zG.A03, migColorScheme, (UserKey) entryA13.getKey(), (String) entryA13.getValue());
        }
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            CharSequence charSequenceA0K = c2h4A0V.A00.A0K(2132018101);
            C29T c29t = C29T.A0A;
            C29V c29v = C29V.A0B;
            C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, num, c28u, 1), C0RG.A0A, 0, C18O.A05(EnumC45451zD.A09));
            c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        C29X c29xA012 = C61692qy.A01(null, num, c28u, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA12);
            c2h4A0V2.A00(A05(fbUserSession, c45761zk, c2h4A0V2, EnumC45481zG.A0A, migColorScheme, (UserKey) entryA132.getKey(), (String) entryA132.getValue()));
        }
        return AbstractC165607oQ.A0Y(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA012), c41681s6, c2h4A0V, c29xA01);
    }
}
