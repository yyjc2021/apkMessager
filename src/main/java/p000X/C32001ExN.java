package p000X;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Layout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.user.model.UserKey;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32001ExN extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C31275Ejv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public UserKey A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C32001ExN() {
        super("LobbyCallStatus");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 586702223) {
            FbUserSession fbUserSession = ((C32001ExN) c89744Gn.A00.A01).A01;
            C24750yX.A0G(fbUserSession, 1);
            C56332fO c56332fOA00 = C8JM.A00((C8JM) C1C7.A02(null, fbUserSession, 68187), "hidden");
            if (c56332fOA00 != null) {
                c56332fOA00.A0C("links_surface", "messenger_lobby");
                c56332fOA00.A0C("links_component", "r2l_lobby_live_badge");
                c56332fOA00.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. surface: %s. component: %s", "hidden", "messenger_lobby", "r2l_lobby_live_badge");
            return null;
        }
        if (i != 1524080340) {
            return null;
        }
        FbUserSession fbUserSession2 = ((C32001ExN) c89744Gn.A00.A01).A01;
        C24750yX.A0G(fbUserSession2, 1);
        C56332fO c56332fOA002 = C8JM.A00((C8JM) C1C7.A02(null, fbUserSession2, 68187), "impression");
        if (c56332fOA002 != null) {
            c56332fOA002.A0C("links_surface", "messenger_lobby");
            c56332fOA002.A0C("links_component", "r2l_lobby_live_badge");
            c56332fOA002.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. surface: %s. component: %s", "impression", "messenger_lobby", "r2l_lobby_live_badge");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0144  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C2HE c2heA0h;
        AnonymousClass271 anonymousClass271;
        FbUserSession fbUserSession = this.A01;
        String str = this.A05;
        UserKey userKey = this.A04;
        MigColorScheme migColorScheme = this.A03;
        String string = this.A07;
        String str2 = this.A06;
        boolean z = this.A0D;
        boolean z2 = this.A0C;
        boolean z3 = this.A08;
        boolean z4 = this.A0B;
        String strA0O = c41681s6.A0O();
        C32959Fg3 c32959Fg3 = new C32959Fg3();
        c32959Fg3.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c41681s6.A0N(c32959Fg3, strA0O, 0) == null) {
            int iA03 = c41681s6.A0E.A03(C01872._name_removed__res_0x7f180289);
            float[] fArr = new float[8];
            Arrays.fill(fArr, C0CS.A00(C41681s6.A00(c41681s6), 6.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), null));
            shapeDrawable.setPadding(new Rect(0, 0, 0, 0));
            shapeDrawable.mutate();
            shapeDrawable.setColorFilter(iA03, PorterDuff.Mode.SRC_IN);
            c41681s6.A0U(c32959Fg3, shapeDrawable, strA0O, 0);
        }
        AbstractC22360AkL.A1N(fbUserSession, migColorScheme);
        C271918d c271918dA00 = C271918d.A00(82061);
        C271918d c271918dA002 = C271918d.A00(131336);
        C53532a3 c53532a3 = (C53532a3) C272118f.A01(65555);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0W(1.0f);
        C28u c28u = C28u.CENTER;
        c26uA00.A2R(c28u);
        C53382Zo c53382ZoA2N = null;
        if (z && !z4 && userKey != null && !z2) {
            C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
            c53402ZqA05.A2P(fbUserSession);
            c53402ZqA05.A2S(userKey);
            c53402ZqA05.A2Q(AbstractC53282Ze.A00);
            c53402ZqA05.A2R(migColorScheme);
            c53402ZqA05.A0s(26.0f);
            c53382ZoA2N = c53402ZqA05.A2N();
        }
        c26uA00.A2P(c53382ZoA2N);
        C26T c26t = null;
        if (z && userKey != null && (z2 || z4)) {
            C26u c26uA002 = C26D.A00(c41681s6);
            c26uA002.A0s(26.0f);
            c26uA002.A0p(152.0f);
            c26uA002.A0a(152.0f);
            C31855EuU c31855EuUA05 = C32010ExW.A05(c41681s6);
            c31855EuUA05.A0p(152.0f);
            c31855EuUA05.A0a(152.0f);
            c31855EuUA05.A01.A00 = migColorScheme.BOc();
            c31855EuUA05.A02.set(0);
            c31855EuUA05.A0v(-25.0f);
            AbstractC88894Cm.A01(c31855EuUA05.A02, c31855EuUA05.A03);
            c31855EuUA05.A0D();
            c26uA002.A2P(c31855EuUA05.A01);
            C53402Zq c53402ZqA052 = C53382Zo.A05(c41681s6);
            c53402ZqA052.A2P(fbUserSession);
            c53402ZqA052.A0Y(1.0f);
            c53402ZqA052.A2S(userKey);
            c53402ZqA052.A2Q(AbstractC53282Ze.A00);
            c53402ZqA052.A0R();
            c53402ZqA052.A2R(migColorScheme);
            c26uA002.A2O(c53402ZqA052);
            c26uA002.A2R(c28u);
            c26uA002.A2V();
            c26t = c26uA002.A00;
        }
        c26uA00.A2P(c26t);
        if (str != null) {
            if (string != null) {
                string = (c53532a3.A01() ? ECK.A1E(string, str, ' ') : ECK.A1E(str, string, ' ')).toString();
                if (string == null) {
                }
            }
            c2heA0h = null;
        } else if (string == null) {
            c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, string, 0);
            c2heA0h.A2a();
            c2heA0h.A2U();
            c2heA0h.A2g(2);
            c2heA0h.A2Q();
            c2heA0h.A0y(12.0f);
            c2heA0h.A1L(EnumC45451zD.A06.sizeRes);
            c2heA0h.A1B(1);
            c2heA0h.A2p(migColorScheme);
        } else {
            c2heA0h = null;
        }
        c26uA00.A2O(c2heA0h);
        C2HW c2hwA05 = C2HO.A05(c41681s6);
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0K = fbUserSession;
        c2ho.A0W = false;
        c2hwA05.A2Q(str2);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        c2ho.A0H = alignment;
        c2ho.A0G = Typeface.DEFAULT;
        c2ho.A03 = 18.0f;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c2hwA05.A1L(enumC45451zD.sizeRes);
        c2hwA05.A1B(1);
        c2hwA05.A2P(migColorScheme.B7S());
        C2HO c2hoA2N = c2hwA05.A2N();
        C24750yX.A0F(c2hoA2N);
        c26uA00.A2P(c2hoA2N);
        if (z3) {
            c271918dA002.get();
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            c271918dA00.get();
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A2R(c28u);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A4n, c45761zk);
            c2ggA05.A2P(migColorScheme.BOc());
            c2ggA05.A0s(1.0f);
            c2ggA05.A0a(18.0f);
            c2ggA05.A0p(18.0f);
            c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
            anonymousClass273A00.A2O(c2ggA05);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            c2heA0n.A2h(2132032196);
            c2heA0n.A2O(alignment);
            c2heA0n.A2b();
            c2heA0n.A01.A0W = true;
            ECF.A1R(c2heA0n, enumC45451zD, AnonymousClass277.VERTICAL);
            c2heA0n.A2U();
            anonymousClass273A00.A2O(c2heA0n);
            anonymousClass271 = anonymousClass273A00.A00;
        } else {
            anonymousClass271 = null;
        }
        return AbstractC165607oQ.A0X(c26uA00, anonymousClass271);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, this.A05, this.A01, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), C18N.A0g(), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A02, Boolean.valueOf(this.A0D), this.A06, this.A07, Integer.valueOf(this.A00)};
    }
}
