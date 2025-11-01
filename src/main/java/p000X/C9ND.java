package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.9ND, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ND extends C1H4 {
    public CallerContext A00;
    public EffectItem A01;
    public MigColorScheme A02;
    public C6J9 A03;
    public boolean A04;

    public static final void A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, EffectItem effectItem, Integer num) {
        FragmentActivity activity;
        C0X0 c0x0BH4;
        C205329og c205329og;
        C199789cO c199789cO = (C199789cO) AbstractC29061Hl.A06(fbUserSession, 69534);
        if (num.intValue() == 0) {
            C205329og c205329og2 = c199789cO.A00;
            if (c205329og2 == null || (activity = c205329og2.A00.getActivity()) == null || (c0x0BH4 = activity.BH4()) == null) {
                return;
            }
            c0x0BH4.A0v();
            return;
        }
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        if (effectItem == null || (c205329og = c199789cO.A00) == null) {
            return;
        }
        C201129gS c201129gS = c205329og.A00.A00;
        if (c201129gS == null) {
            C24750yX.A0O("effectLinkShareManager");
            throw C0RU.createAndThrow();
        }
        c201129gS.A00(contextA00, effectItem);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        float dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19009a);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, new C64X(dimensionPixelSize, migColorScheme.Abf()), 2)), C0RG.A04, new C43769Kkr(this, 38), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C6J9 c6j9 = this.A03;
        EffectItem effectItem = this.A01;
        boolean z = this.A04;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C88Z c88zA05 = C88Y.A05(c41681s63);
        FbUserSession fbUserSession = c6j9.A01;
        c88zA05.A2Q(fbUserSession);
        c88zA05.A2T(new C9V3());
        c88zA05.A2S(new PlayerOrigin(EnumC131616Hn.A0O, (String) null));
        c88zA05.A01.A0O = true;
        c88zA05.A2W(true);
        c88zA05.A2R(C6I3.A02);
        c88zA05.A2U(c6j9);
        c88zA05.A2P((float) c6j9.A00);
        c88zA05.A0d(90.0f);
        c88zA05.A1o(z ? C28u.CENTER : C28u.AUTO);
        c2h4A0V2.A00(c88zA05.A2N());
        C24750yX.A0B(fbUserSession);
        C29X c29xA012 = C61692qy.A01(C61682qx.A00(C61682qx.A00(C61672qw.A00(C61672qw.A00(null, C0RG.A0C, 85.0f, 0), C0RG.A0N, 100.0f, 0), C0RG.A09, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190058)), C0RG.A0A, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190058)), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        int dimensionPixelSize2 = AbstractC165607oQ.A09(c41681s65).getDimensionPixelSize(C01882._name_removed__res_0x7f190067);
        C53E c53eA06 = C53C.A06(c41681s65);
        c53eA06.A2P(((BaseItem) effectItem).A02);
        c53eA06.A2T(this.A00);
        c53eA06.A19(dimensionPixelSize2);
        c53eA06.A1J(dimensionPixelSize2);
        c53eA06.A0W(0.0f);
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A0O = true;
        ((HTF) c53gA0Q).A07 = new C78303kQ(dimensionPixelSize2, dimensionPixelSize2, 2048.0f, 0.6666667f);
        AbstractC165607oQ.A1J(c53gA0Q, r13.getDimensionPixelSize(C01882._name_removed__res_0x7f190014));
        AbstractC165617oR.A18(c53eA06, c53gA0Q);
        c53eA06.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f19000c);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V4);
        InteractiveEffectMetadata interactiveEffectMetadata = effectItem.A0F;
        String str = interactiveEffectMetadata != null ? interactiveEffectMetadata.A00 : effectItem.A0V;
        C26T c26tA0F = null;
        if (str != null) {
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC480029j.A01(c2h4A0V4));
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            C41681s6 c41681s66 = c2h4A0V5.A00;
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s66, false);
            c2heA0o.A2q(str);
            c2heA0o.A2U();
            c2heA0o.A2X();
            c2heA0o.A2p(migColorScheme);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            c2heA0o.A2O(alignment);
            c2heA0o.A2g(2);
            c2heA0o.A2R();
            AbstractC93744aC.A1H(c2h4A0V5, c2heA0o);
            String strA08 = effectItem.A0P;
            if (strA08 == null) {
                strA08 = AbstractC480029j.A08(c2h4A0V5, 2132021970);
            }
            String strA09 = AbstractC480029j.A09(c2h4A0V5, strA08, effectItem.A06() ? 2132023299 : 2132021969);
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s66, false);
            c2heA0o2.A2q(strA09);
            c2heA0o2.A2V();
            c2heA0o2.A2Z();
            c2heA0o2.A2p(migColorScheme);
            c2heA0o2.A2O(alignment);
            c2heA0o2.A2g(1);
            c2heA0o2.A2i(TextUtils.TruncateAt.MIDDLE);
            c2heA0o2.A0q(100.0f);
            c2heA0o2.A0J();
            AbstractC93744aC.A1H(c2h4A0V5, c2heA0o2);
            c26tA0F = C2H5.A0F(c41681s65, c2h4A0V5, c29xA00);
        }
        c2h4A0V4.A00(c26tA0F);
        c2h4A0V3.A00(C2H5.A0T(c41681s64, c2h4A0V4));
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        C195349Jh c195349JhA05 = C196989Pr.A05(c2h4A0V6.A00);
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A2L(AbstractC480029j.A08(c2h4A0V6, 2132020102));
        c195349JhA05.A1Q(null);
        c195349JhA05.A01.A00 = C9YR.A03;
        AbstractC165617oR.A1L(c195349JhA05, new C29972E3n(16, c2h4A0V6, fbUserSession, this));
        c195349JhA05.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f19000c);
        c2h4A0V6.A00(c195349JhA05.A2N());
        c2h4A0V3.A00(C2H5.A0T(c41681s64, c2h4A0V6));
        c2h4A0V2.A00(C2H5.A0b(c41681s63, c2h4A0V3, c29xA012));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.FLEX_END;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A0B, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190079)), C0RG.A0D, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190079));
        C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s63);
        int iA04 = c45761zkA0O.A04(EnumC34131dQ.A6j);
        int iB7P = migColorScheme.B7P();
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29979E3u(0, effectItem, fbUserSession, this, c2h4A0V7));
        C41681s6 c41681s67 = c2h4A0V7.A00;
        int dimensionPixelSize3 = AbstractC165607oQ.A09(c41681s67).getDimensionPixelSize(C01882._name_removed__res_0x7f190091);
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s67);
        C41681s6 c41681s68 = c2h4A0V8.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s68);
        c2ggA05.A2S(iA04);
        c2ggA05.A2P(iB7P);
        c2ggA05.A1Q(null);
        c2ggA05.A19(dimensionPixelSize3);
        c2ggA05.A1J(dimensionPixelSize3);
        c2ggA05.A2O();
        c2ggA05.A17(2132021989);
        c2ggA05.A1a(c49332FjA0b);
        c2ggA05.A1M(2132344911);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A00.A03 = AbstractC480029j.A08(c2h4A0V8, 2132021988);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V8);
        C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s68, false);
        c2heA0o3.A2h(2132021988);
        c2heA0o3.A2U();
        c2heA0o3.A2o(C29T.A0A);
        c2heA0o3.A2p(migColorScheme);
        c2heA0o3.A2Q();
        AbstractC93744aC.A1H(c2h4A0V8, c2heA0o3);
        c2h4A0V7.A00(C2H5.A03(c41681s67, c2h4A0V8));
        AbstractC165627oS.A1G(C2H5.A0k(c41681s63, c2h4A0V7, c29xA002, c28u, c28u, enumC49622Gn), c41681s62, c2h4A0V2, c2h4A0V);
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA01);
    }
}
