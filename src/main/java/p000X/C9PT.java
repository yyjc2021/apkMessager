package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.9PT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PT extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MediaResource A02;
    public static final int A05 = EnumC45451zD.A07.A00();
    public static final int A04 = EnumC45451zD.A04.A00();
    public static final int A03 = EnumC45451zD.A03.A00();

    public C9PT() {
        super("DocSharePreviewComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        MediaResource mediaResource = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, mediaResource);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        c22594AoDA05.A2R(18.0f);
        c22594AoDA05.A2P();
        c22594AoDA05.A2S(migColorScheme.BHB());
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        anonymousClass273A012.A2S(enumC49622Gn);
        anonymousClass273A012.A2U();
        anonymousClass273A012.A0p(62.0f);
        anonymousClass273A012.A0a(62.0f);
        anonymousClass273A012.A15(migColorScheme.Ak5());
        float f = A03;
        anonymousClass273A012.A11(f);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A5R, c45761zkA0O);
        c2ggA05.A2P(migColorScheme.B7P());
        anonymousClass273A012.A2O(c2ggA05);
        anonymousClass273A01.A2O(anonymousClass273A012);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0W(1.0f);
        c26uA012.A0Z(1.0f);
        c26uA012.A2S(enumC49622Gn);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c26uA012.A1t(anonymousClass277, f);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        String str = mediaResource.A0s;
        if (str == null) {
            str = "";
        }
        c2heA0n.A2q(str);
        c2heA0n.A2c();
        c2heA0n.A2U();
        c2heA0n.A2g(1);
        c2heA0n.A0r(A05);
        c26uA012.A2O(c2heA0n);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        long j = mediaResource.A07;
        c2heA0n2.A2q(j != 0 ? ((C138526eC) C272118f.A01(49496)).A01((int) j) : "");
        c2heA0n2.A2V();
        c2heA0n2.A2Z();
        c2heA0n2.A2g(1);
        c26uA012.A2O(c2heA0n2);
        anonymousClass273A01.A2O(c26uA012);
        c22594AoDA05.A2X(anonymousClass273A01);
        c26uA01.A2O(c22594AoDA05);
        c26uA01.A0W(1.0f);
        c26uA01.A0a(62.0f);
        c26uA01.A1s(anonymousClass277, A04);
        c26uA01.A1Q(AbstractC203189kL.A00(C41681s6.A00(c41681s6), migColorScheme));
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
