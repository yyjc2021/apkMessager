package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31996ExI extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C31996ExI() {
        super("EventsStickerOverlayRowComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C58462jc c58462jcA0K;
        FbUserSession fbUserSession = this.A02;
        String str = this.A04;
        EJK ejk = this.A03;
        int i = this.A01;
        int i2 = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(str, 2);
        if (ejk == null || (c58462jcA0K = C18N.A0K(ejk, 96891546, -1189293645)) == null) {
            return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        anonymousClass273A01.A1r(anonymousClass277);
        anonymousClass273A01.A1J(i);
        anonymousClass273A01.A19(i2);
        C1287564u c1287564u = new C1287564u(c41681s6);
        c1287564u.A09(anonymousClass277, C01872._name_removed__res_0x7f1800c3);
        c1287564u.A07(anonymousClass277, 1.0f);
        c1287564u.A05(C01882._name_removed__res_0x7f190004);
        anonymousClass273A01.A1U(c1287564u.A01());
        anonymousClass273A01.A16(C01903.feedback_events_sticker_background);
        C32047Ey7 c32047Ey7 = new C32047Ey7();
        C31827Eu2 c31827Eu2 = new C31827Eu2(c32047Ey7, c41681s6, 0, 0);
        c31827Eu2.A03 = new String[]{"event", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c31827Eu2.A02 = bitSetA1D;
        c31827Eu2.A01 = c32047Ey7;
        c31827Eu2.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32047Ey7.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        c32047Ey7.A01 = c58462jcA0K;
        bitSetA1D.set(0);
        c31827Eu2.A0Y(1.0f);
        c31827Eu2.A1s(AnonymousClass277.RIGHT, 12.0f);
        AbstractC88894Cm.A05(c31827Eu2.A02, c31827Eu2.A03, 2);
        c31827Eu2.A0D();
        anonymousClass273A01.A2P(c31827Eu2.A01);
        String strA0m = c58462jcA0K.A0m();
        if (strA0m == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        anonymousClass273A01.A1l(c41681s6.A0G(C31996ExI.class, "EventsStickerOverlayRowComponent", new Object[]{str, strA0m, ejk.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayEventInfoBarStyle", -1315146631)}, 682228333));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A04};
    }
}
