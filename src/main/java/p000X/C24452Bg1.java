package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectAsset;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.Bg1 */
/* loaded from: classes6.dex */
public final class C24452Bg1 extends C1H4 {
    public FbUserSession A00;
    public C48303Myv A01;
    public C89744Gn A02;
    public EffectItem A03;
    public MigColorScheme A04;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190156);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C28u c28u = C28u.CENTER;
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(C61672qw.A00(c29xA002, num3, 1.0f, 1), num2, 0.0f, 1);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        Integer num4 = C0RG.A0N;
        C29X c29xA01 = C61692qy.A01(c29xA003, num4, anonymousClass277, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        long jA052 = C18O.A05(enumC45451zD);
        Integer num5 = C0RG.A0A;
        C29X c29xA0N = AbstractC22361AkM.A0N(C61682qx.A00(c29xA01, num5, 0, jA052), c2h4A0V, num2, C01882._name_removed__res_0x7f190091, 0);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        C29X c29xA004 = C61682qx.A00(C61692qy.A01(c29xA0N, num4, anonymousClass2772, 1), C0RG.A0D, 0, AbstractC480029j.A05(c2h4A0V, 2132344911));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1t, c45761zkA0K);
        AbstractC22354AkF.A1C(c2ggA05, this.A04);
        c2ggA05.A1A(C01882._name_removed__res_0x7f190091);
        c2ggA05.A1K(C01882._name_removed__res_0x7f190091);
        c2ggA05.A2O();
        c2ggA05.A17(2132021979);
        AbstractC165617oR.A1L(c2ggA05, new C29972E3n(19, fbUserSession, c41681s63, this));
        c2ggA05.A1z(anonymousClass2772, 2132344911);
        c2ggA05.A0R();
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        AbstractC22355AkG.A1G(c2ggA05, enumC45451zD2, anonymousClass2773);
        c2ggA05.A1v(anonymousClass277, -AbstractC165607oQ.A02(enumC45451zD2));
        c2ggA05.A1a(this.A02);
        C2HE c2heA0e = AbstractC22353AkE.A0e(AbstractC165617oR.A0C(c2ggA05), c41681s63, c2h4A0V2, 0);
        c2heA0e.A2p(this.A04);
        c2heA0e.A2h(2132021981);
        c2heA0e.A2U();
        c2heA0e.A2Y();
        c2heA0e.A2Q();
        c2heA0e.A1o(c28u);
        c2heA0e.A0q(100.0f);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
        c2h4A0V.A00(C2H5.A0i(c41681s62, c2h4A0V2, c29xA004, c28u));
        ImmutableList.Builder builder = ImmutableList.builder();
        EffectItem effectItem = this.A03;
        builder.add((Object) new D4O("Effect Id", ((BaseItem) effectItem).A09));
        builder.add((Object) new D4O("Effect Instance Id", effectItem.A0W));
        builder.add((Object) new D4O("sdk version", String.valueOf(effectItem.A0h)));
        ImmutableList immutableList = effectItem.A0M;
        D4O d4o = new D4O("Models");
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                EffectAsset effectAsset = (EffectAsset) c4ggA0e.next();
                d4o.A00(effectAsset.A08, effectAsset.A04.name());
            }
        } else {
            d4o.A00("no models listed (sometimes its empty?)", "");
        }
        ImmutableList immutableList2 = effectItem.A0K;
        D4O d4o2 = new D4O("Capabilities in Manifest");
        if (immutableList2 == null || immutableList2.isEmpty()) {
            d4o2.A00("no capability listed", "");
        } else {
            d4o2.A00("Capability", "Min Version");
            C4GG c4ggA0e2 = C18N.A0e(immutableList2);
            while (c4ggA0e2.hasNext()) {
                ARCapabilityMinVersionModeling aRCapabilityMinVersionModeling = (ARCapabilityMinVersionModeling) c4ggA0e2.next();
                d4o2.A00(aRCapabilityMinVersionModeling.mCapability.name(), String.valueOf(aRCapabilityMinVersionModeling.mMinVersion));
            }
        }
        EffectItem effectItem2 = this.A03;
        if (effectItem2.A04()) {
            D4O d4o3 = new D4O("Avatar");
            d4o3.A00("TemplateID", effectItem2.A0Q);
            d4o3.A00(AbstractC165597oP.A00(305), String.valueOf(effectItem2.A05));
            d4o3.A00("Is Personalized", Boolean.toString(effectItem2.A07()));
            builder.add((Object) d4o3);
        }
        builder.add((Object) d4o2);
        C48303Myv c48303Myv = this.A01;
        if (c48303Myv != null && !ImmutableMap.copyOf(c48303Myv.A00).isEmpty()) {
            D4O d4o4 = new D4O("Downloaded Capabilities");
            for (ModelPathsHolder modelPathsHolder : ImmutableMap.copyOf(c48303Myv.A00).values()) {
                d4o4.A00(modelPathsHolder.mCapability.name(), String.valueOf(modelPathsHolder.mVersion));
            }
            builder.add((Object) d4o4);
        }
        ImmutableList immutableListA0r = AbstractC22358AkJ.A0r(builder, d4o);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        C29X c29xA0J = AbstractC22363AkO.A0J(null, enumC45451zD3, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0L = AbstractC22363AkO.A0L(AbstractC165637oT.A0N(C61692qy.A01(AbstractC22362AkN.A0c(AbstractC165637oT.A0N(C61672qw.A00(null, num, 100.0f, 0), AbstractC165607oQ.A0q(num2, 1.0f, 1), num4, anonymousClass277, 1), EnumC45451zD.A04, num5, 0), num4, AnonymousClass277.HORIZONTAL, 1), AbstractC22353AkE.A0n(0, C18O.A05(enumC45451zD)), num4, anonymousClass2772, 1), enumC45451zD3, 0);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s64 = c2h4A0V3.A00;
        AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        int size = immutableListA0r.size();
        for (int i = 0; i < size; i++) {
            MigColorScheme migColorScheme = this.A04;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            C29X c29xA005 = C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, 100.0f, 0), num3, 1.0f, 1), num2, 0.0f, 1);
            C41681s6 c41681s65 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            C41681s6 c41681s66 = c2h4A0V5.A00;
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s66, migColorScheme, 0);
            c2heA0n.A2q(((D4O) immutableListA0r.get(i)).A00.A00);
            c2heA0n.A2U();
            c2heA0n.A2b();
            c2heA0n.A0F();
            c2heA0n.A0Y(1.0f);
            EnumC45451zD enumC45451zD4 = EnumC45451zD.A09;
            AbstractC165617oR.A1J(c2heA0n, enumC45451zD4, anonymousClass2772);
            C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s66, c2h4A0V5, migColorScheme, c2heA0n, 0);
            c2heA0Y.A2q(((D4O) immutableListA0r.get(i)).A00.A01);
            c2heA0Y.A2U();
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            c2heA0Y.A2O(alignment);
            c2heA0Y.A2Z();
            c2heA0Y.A0H();
            c2heA0Y.A0Y(1.0f);
            AbstractC165617oR.A1J(c2heA0Y, enumC45451zD4, anonymousClass2772);
            AbstractC165627oS.A1H(c2heA0Y.A2N(), c41681s65, c2h4A0V5, c2h4A0V4, c29xA005);
            for (CS2 cs2 : ((D4O) immutableListA0r.get(i)).A01) {
                C29X c29xA006 = C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, 100.0f, 0), num3, 1.0f, 1), num2, 0.0f, 1);
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
                C41681s6 c41681s67 = c2h4A0V6.A00;
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s67, migColorScheme, 0);
                c2heA0n2.A2q(cs2.A00);
                c2heA0n2.A2U();
                c2heA0n2.A2b();
                c2heA0n2.A0F();
                c2heA0n2.A0Y(1.0f);
                AbstractC165617oR.A1J(c2heA0n2, enumC45451zD4, anonymousClass2772);
                C2HE c2heA0Y2 = AbstractC22361AkM.A0Y(c41681s67, c2h4A0V6, migColorScheme, c2heA0n2, 0);
                c2heA0Y2.A2q(cs2.A01);
                c2heA0Y2.A2U();
                c2heA0Y2.A2O(alignment);
                c2heA0Y2.A2Z();
                c2heA0Y2.A0H();
                c2heA0Y2.A0Y(1.0f);
                AbstractC165617oR.A1J(c2heA0Y2, enumC45451zD4, anonymousClass2772);
                AbstractC165627oS.A1H(c2heA0Y2.A2N(), c41681s65, c2h4A0V6, c2h4A0V4, c29xA006);
            }
            if (i < immutableListA0r.size() - 1) {
                C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s65);
                c22722AqSA05.A2P(migColorScheme);
                AbstractC165617oR.A1F(c22722AqSA05, enumC45451zD3);
                c2h4A0V4.A00(c22722AqSA05.A2N());
            }
            c120905mt.A02(C2H5.A03(c41681s64, c2h4A0V4), Integer.valueOf(i));
        }
        AbstractC165627oS.A1H(new C120995n2(c4fk, null, null, null, null, c29xA0L, null, AnonymousClass657.A06(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V3, jA04), z), c120905mt, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s62, c2h4A0V3, c2h4A0V, c29xA0J);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
