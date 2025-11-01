package p000X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25095BqO extends C1H4 {
    public FbUserSession A00;
    public EffectAttribution A01;
    public CallerContext A02;
    public C26732Cif A03;
    public EffectItem A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static final C26T A05(C89744Gn c89744Gn, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, int i, int i2, int i3, int i4, int i5) throws Resources.NotFoundException {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6AgU).getDimensionPixelSize(C01882._name_removed__res_0x7f190091);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, AbstractC480029j.A04(interfaceC881248q)), 0, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f1900a0));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(i);
        c2ggA05.A2P(i2);
        c2ggA05.A1Q(AbstractC50172Iv.A05(dimensionPixelSize / 2.0f, i3));
        c2ggA05.A19(dimensionPixelSize);
        c2ggA05.A1J(dimensionPixelSize);
        c2ggA05.A2O();
        c2ggA05.A17(i4);
        c2ggA05.A1a(c89744Gn);
        c2ggA05.A1M(2132344911);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A00.A03 = AbstractC480029j.A08(c2h4A0V, i5);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2h(i5);
        c2heA0o.A2U();
        c2heA0o.A2o(C29T.A0A);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2Q();
        c2heA0o.A1B(2);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Y);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        int i;
        AnonymousClass271 anonymousClass271A0Y;
        EffectAttribution effectAttribution;
        C1GB c1gbA03;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29136Dnj.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29137Dnk.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29135Dni.A00);
        C26732Cif c26732Cif = this.A03;
        if (c26732Cif != null) {
            c26732Cif.A00 = new C26733Cig(c2jgA003);
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
        C43993Koo c43993Koo = new C43993Koo(26, this, c479229a);
        Integer num2 = C0RG.A04;
        C29X c29xA01 = C61692qy.A01(c29xA0S, num2, c43993Koo, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        float dimensionPixelSize = AbstractC165607oQ.A09(c41681s62).getDimensionPixelSize(C01882._name_removed__res_0x7f19009a);
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA012 = C61692qy.A01(null, num, new C64X(dimensionPixelSize, migColorScheme.AlR()), 2);
        long jA03 = AbstractC480029j.A03(c2h4A0V);
        long jA032 = AbstractC480029j.A03(c2h4A0V);
        Integer num3 = C0RG.A0G;
        C29X c29xA00 = C61682qx.A00(c29xA012, num3, 0, jA03);
        Integer num4 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA00, num4, 0, jA032), C0RG.A0j, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190157)), C0RG.A15, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190156));
        C28u c28u = C28u.CENTER;
        C29X c29xA013 = C61692qy.A01(C61692qy.A01(c29xA002, num, c28u, 1), num2, new C43769Kkr(this, 46), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            EffectItem effectItem = this.A04;
            C48303Myv c48303Myv = (C48303Myv) c2jgA003.A00();
            FbUserSession fbUserSession = this.A00;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43993Koo(23, this, c2jgA00));
            C18O.A1L(fbUserSession, 1, effectItem);
            C24452Bg1 c24452Bg1 = new C24452Bg1();
            c24452Bg1.A00 = fbUserSession;
            c24452Bg1.A04 = migColorScheme;
            c24452Bg1.A03 = effectItem;
            c24452Bg1.A01 = c48303Myv;
            c24452Bg1.A02 = c49332FjA0b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA03 = c24452Bg1;
        } else if (!AbstractC165627oS.A1Y(c2jgA002) || (effectAttribution = this.A01) == null) {
            FbUserSession fbUserSession2 = this.A00;
            EffectItem effectItem2 = this.A04;
            boolean z = this.A09;
            boolean z2 = this.A06;
            boolean z3 = this.A07;
            boolean z4 = this.A08;
            EffectAttribution effectAttribution2 = this.A01;
            boolean zA1X = C18N.A1X(C1CO.A08(), 36325093927835743L);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            int i2 = C01882._name_removed__res_0x7f190014;
            if (z) {
                i2 = C01882._name_removed__res_0x7f190079;
            }
            long jA05 = AbstractC480029j.A05(c2h4A0V3, i2);
            long jA04 = AbstractC480029j.A04(c2h4A0V3);
            int i3 = C01882._name_removed__res_0x7f190019;
            if (z) {
                i3 = C01882._name_removed__res_0x7f190098;
            }
            C29X c29xA014 = C61692qy.A01(C61682qx.A00(AbstractC165637oT.A0M(null, AbstractC22353AkE.A0m(0, jA05), 0, jA04), num4, 0, AbstractC480029j.A05(c2h4A0V3, i3)), num, C28u.FLEX_END, 1);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            C195349Jh c195349JhA05 = C196989Pr.A05(c2h4A0V4.A00);
            c195349JhA05.A2P(migColorScheme);
            c195349JhA05.A2L("");
            c195349JhA05.A01.A00 = C9YR.A03;
            AbstractC165617oR.A1L(c195349JhA05, new C29972E3n(18, c2h4A0V4, fbUserSession2, this));
            AbstractC165627oS.A1H(c195349JhA05.A2N(), c41681s64, c2h4A0V4, c2h4A0V3, c29xA014);
            int dimensionPixelSize2 = AbstractC165607oQ.A09(c41681s64).getDimensionPixelSize(2132344937);
            if (z) {
                dimensionPixelSize2 /= 2;
            }
            C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num4, 0, AbstractC480029j.A05(c2h4A0V3, C01882._name_removed__res_0x7f19002c)), num, c28u, 1);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            C53E c53eA06 = C53C.A06(c2h4A0V5.A00);
            c53eA06.A2P(((BaseItem) effectItem2).A02);
            c53eA06.A2T(this.A02);
            c53eA06.A19(dimensionPixelSize2);
            c53eA06.A1J(dimensionPixelSize2);
            AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0Q(), C53U.A00(AbstractC165607oQ.A09(r2).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b)));
            AbstractC165627oS.A1H(AbstractC22352AkD.A0F(c53eA06), c41681s64, c2h4A0V5, c2h4A0V3, c29xA0N);
            InteractiveEffectMetadata interactiveEffectMetadata = effectItem2.A0F;
            String str = interactiveEffectMetadata != null ? interactiveEffectMetadata.A00 : effectItem2.A0V;
            AnonymousClass271 anonymousClass271A0Y2 = null;
            if (str != null) {
                int i4 = C01882._name_removed__res_0x7f19000e;
                long jA01 = AbstractC480029j.A01(c2h4A0V3);
                if (!zA1X) {
                    i4 = C01882._name_removed__res_0x7f190008;
                }
                C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA01), num4, 0, AbstractC480029j.A05(c2h4A0V3, i4));
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
                C2HE c2heA0i = AbstractC22359AkK.A0i(c2h4A0V6.A00, str, false);
                c2heA0i.A2U();
                c2heA0i.A2a();
                c2heA0i.A2p(migColorScheme);
                c2heA0i.A2Q();
                c2heA0i.A2g(2);
                c2heA0i.A2R();
                c2heA0i.A0q(100.0f);
                c2heA0i.A2D(true);
                c2heA0i.A0J();
                AbstractC93744aC.A1H(c2h4A0V6, c2heA0i);
                anonymousClass271A0Y2 = C2H5.A0Y(c41681s64, c2h4A0V6, c29xA003);
            }
            c2h4A0V3.A00(anonymousClass271A0Y2);
            if (zA1X) {
                anonymousClass271A0Y = null;
            } else {
                String strA08 = effectItem2.A0P;
                if (strA08 == null) {
                    strA08 = AbstractC480029j.A08(c2h4A0V3, 2132021970);
                }
                if (z2) {
                    i = 2132021969;
                    if (effectItem2.A06()) {
                        i = 2132023299;
                    }
                } else {
                    i = 2132021968;
                }
                String strA09 = AbstractC480029j.A09(c2h4A0V3, strA08, i);
                C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num3, 0, AbstractC480029j.A01(c2h4A0V3)), num4, 0, AbstractC480029j.A05(c2h4A0V3, C01882._name_removed__res_0x7f19000a));
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s64);
                C2HE c2heA0i2 = AbstractC22359AkK.A0i(c2h4A0V7.A00, strA09, false);
                c2heA0i2.A2V();
                c2heA0i2.A2Z();
                c2heA0i2.A2p(migColorScheme);
                c2heA0i2.A2Q();
                c2heA0i2.A2g(1);
                c2heA0i2.A2i(TextUtils.TruncateAt.MIDDLE);
                c2heA0i2.A0q(100.0f);
                c2heA0i2.A0J();
                AbstractC93744aC.A1H(c2h4A0V7, c2heA0i2);
                anonymousClass271A0Y = C2H5.A0Y(c41681s64, c2h4A0V7, c29xA004);
            }
            c2h4A0V3.A00(anonymousClass271A0Y);
            boolean zA1S = AnonymousClass001.A1S(effectAttribution2);
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
            C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s64);
            c2h4A0V8.A00(z3 ? A05(AbstractC165607oQ.A0b(new C43993Koo(22, this, c2jgA00)), c2h4A0V8, migColorScheme, c45761zkA0K.A04(EnumC34131dQ.A1L), migColorScheme.B7P(), migColorScheme.BCJ(), 2132021980, 2132021980) : null);
            c2h4A0V8.A00(!z2 ? A05(AbstractC165607oQ.A0b(new C43993Koo(25, this, c2h4A0V8)), c2h4A0V8, migColorScheme, c45761zkA0K.A04(EnumC34131dQ.A6l), migColorScheme.B7P(), migColorScheme.BCJ(), 2132021989, 2132021988) : null);
            AbstractC165627oS.A1H(z2 ? null : A05(AbstractC165607oQ.A0b(new HKE(fbUserSession2, this, c2h4A0V8, c2jgA002, zA1S, z4)), c2h4A0V8, migColorScheme, c45761zkA0K.A04(EnumC34131dQ.A2l), migColorScheme.B7P(), migColorScheme.BCJ(), 2132021985, 2132021984), c41681s64, c2h4A0V8, c2h4A0V3, c29xA0d);
            c1gbA03 = C2H5.A03(c41681s63, c2h4A0V3);
        } else {
            C41681s6 c41681s65 = c2h4A0V2.A00;
            C25313Bub c25313Bub = new C25313Bub();
            C23987BWj c23987BWj = new C23987BWj(c25313Bub, c41681s65, 0, 0);
            c23987BWj.A03 = new String[]{"backButtonClickHandler", "colorScheme", "effectAttribution", "fbUserSession"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            c23987BWj.A02 = bitSetA1D;
            c23987BWj.A00 = c25313Bub;
            c23987BWj.A01 = c41681s65;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25313Bub.A00 = this.A00;
            bitSetA1D.set(3);
            c25313Bub.A01 = effectAttribution;
            bitSetA1D.set(2);
            c25313Bub.A03 = migColorScheme;
            bitSetA1D.set(1);
            c23987BWj.A00.A02 = AbstractC165607oQ.A0b(new C43993Koo(24, this, c2jgA002));
            BitSet bitSet = c23987BWj.A02;
            bitSet.set(0);
            AbstractC88894Cm.A05(bitSet, c23987BWj.A03, 4);
            c23987BWj.A0D();
            C1GB c1gb = c23987BWj.A00;
            C24750yX.A0C(c1gb);
            c1gbA03 = c1gb;
        }
        AbstractC165627oS.A1I(c1gbA03, c41681s62, c2h4A0V2, c2h4A0V, c29xA013);
        return C2H5.A0H(c41681s6, c2h4A0V, c29xA01, null, null, null, null, null, true);
    }
}
