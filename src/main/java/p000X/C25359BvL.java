package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.BvL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25359BvL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25359BvL() {
        super("BlurImages");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -2098163384) {
            if (i != -1048037474) {
                return null;
            }
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C25359BvL c25359BvL = (C25359BvL) c4aq;
        C25547ByN c25547ByN = (C25547ByN) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = c25359BvL.A00;
        Message message = c25359BvL.A02;
        G37 g37 = c25547ByN.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(true), "updateState:BlurImages.updateIsSeePhotoClicked");
        }
        String str = message.A1f;
        ThreadKey threadKey = message.A0V;
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "mid");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BAG.class, "BlurImagesClickMutations", null, "input", "fbandroid", -1451520513, 384, 1481169889L, 1481169889L, false, true));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lLA02, 649492015952570L);
        ((C5LB) g37.A02.get()).A04(new EWn(0, threadKey, fbUserSession, g37), c1obA02.A05(c99824lLA02, C1081055s.A01), "blur_images_mutation_key");
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25547ByN c25547ByN = (C25547ByN) AbstractC165617oR.A0K(c41681s6);
        C1GB c1gb = this.A01;
        MigColorScheme migColorScheme = this.A03;
        boolean z = c25547ByN.A01;
        C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
        if (z) {
            return c1gb;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0p(264.0f);
        anonymousClass273A01.A0a(130.0f);
        C51762Ra c51762RaA05 = C2RZ.A05(c41681s6);
        c51762RaA05.A2Q(C01872._name_removed__res_0x7f18000c);
        c51762RaA05.A0p(264.0f);
        c51762RaA05.A0a(130.0f);
        c51762RaA05.A0R();
        anonymousClass273A01.A2P(c51762RaA05.A2N());
        C51762Ra c51762RaA052 = C2RZ.A05(c41681s6);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01872._name_removed__res_0x7f1800c4);
        c51762RaA052.A2Q(AbstractC22362AkN.A03(c33291beA0Z, migColorScheme, C01872._name_removed__res_0x7f180072));
        c51762RaA052.A0p(264.0f);
        c51762RaA052.A0a(130.0f);
        c51762RaA052.A0R();
        anonymousClass273A01.A2P(c51762RaA052.A2N());
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        c26uA01.A2Q(c28u);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A31, c45761zk);
        c2ggA05.A2R(C01872._name_removed__res_0x7f180003);
        AbstractC93744aC.A1E(c2ggA05, EnumC45451zD.A03);
        c26uA01.A2O(c2ggA05);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A27("see_blurred_image_text");
        Context context = c41681s6.A0C;
        c2heA0n.A2q(context.getString(2132019345));
        c2heA0n.A2b();
        c2heA0n.A2T();
        c2heA0n.A1a(c41681s6.A0E(C25359BvL.class, "BlurImages", -2098163384));
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n2.A2q(context.getString(2132019344));
        c2heA0n2.A2W();
        int i = EnumC22631Aot.WHITE_50.colorInt;
        c2heA0n2.A2n(new C2O6(i, i));
        c2heA0n2.A1o(c28u);
        c2heA0n2.A2Q();
        c2heA0n2.A1s(AnonymousClass277.LEFT, 28.0f);
        c2heA0n2.A1s(AnonymousClass277.RIGHT, 28.0f);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n2);
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25547ByN();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25547ByN c25547ByN = (C25547ByN) abstractC64162vT;
        Object objA07 = AbstractC272018e.A07(c41681s6.A0C, 82553);
        c25547ByN.A01 = false;
        if (objA07 != null) {
            c25547ByN.A00 = (G37) objA07;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A00, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25359BvL c25359BvL = (C25359BvL) super.makeShallowCopy();
        c25359BvL.A01 = AbstractC93754aD.A0R(c25359BvL.A01);
        return c25359BvL;
    }
}
