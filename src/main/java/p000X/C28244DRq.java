package p000X;

import android.os.Bundle;
import android.text.Layout;
import android.widget.ImageView;
import com.facebook.messaging.integrity.frx.upsellafterblock.UpsellAfterBlockBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28244DRq implements E8O {
    public final /* synthetic */ UpsellAfterBlockBottomSheetFragment A00;

    public C28244DRq(UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment) {
        this.A00 = upsellAfterBlockBottomSheetFragment;
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        String strA0q;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
        UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment = this.A00;
        Bundle bundle = upsellAfterBlockBottomSheetFragment.mArguments;
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_third_party_upsell", false)) : null;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2P(migColorScheme.AqZ());
        c2ggA05.A0G();
        c2ggA05.A0a(64.0f);
        c2ggA05.A0p(64.0f);
        c2ggA05.A2U(ImageView.ScaleType.FIT_XY);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1J(c2ggA05, enumC45451zD, anonymousClass277);
        c2ggA05.A2T(c45761zkA0O.A0A(EnumC34131dQ.A1q, migColorScheme.AqZ()));
        c26uA01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        Boolean boolValueOf2 = Boolean.valueOf(zA0Q);
        if (C24750yX.areEqual(boolValueOf, boolValueOf2)) {
            strA0q = upsellAfterBlockBottomSheetFragment.getString(2132035060, bundle.getString("user_name", ""), bundle.getString("third_party_app_name", ""));
        } else {
            strA0q = AbstractC22356AkH.A0q(upsellAfterBlockBottomSheetFragment, bundle != null ? bundle.getString("user_name", "") : null, 2132035059);
        }
        AbstractC22358AkJ.A1U(c2heA05, strA0q);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AbstractC165617oR.A1J(c2heA05, EnumC45451zD.A04, anonymousClass277);
        c2heA05.A2D(zA0Q);
        c2heA05.A2L(AbstractC22356AkH.A0q(upsellAfterBlockBottomSheetFragment, bundle != null ? bundle.getString("user_name", "") : null, 2132035059));
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2q(upsellAfterBlockBottomSheetFragment.getString(C24750yX.areEqual(boolValueOf, boolValueOf2) ? 2132035058 : 2132035057));
        c2heA052.A2o(C29T.A0A);
        c2heA052.A2V();
        EnumC45451zD enumC45451zDA0P = AbstractC22356AkH.A0P(migColorScheme, c2heA052);
        AbstractC165617oR.A1J(c2heA052, enumC45451zDA0P, anonymousClass277);
        AbstractC165617oR.A1G(c2heA052, enumC45451zDA0P);
        c2heA052.A2L(upsellAfterBlockBottomSheetFragment.getString(2132035057));
        AbstractC165607oQ.A1L(c26uA01, c2heA052);
        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
        c2heA053.A2q(upsellAfterBlockBottomSheetFragment.getString(2132035056));
        c2heA053.A2b();
        c2heA053.A2V();
        c2heA053.A2p(migColorScheme);
        c2heA053.A2O(Layout.Alignment.ALIGN_NORMAL);
        C18O.A13(c2heA053, enumC45451zD, AnonymousClass277.LEFT);
        C18O.A13(c2heA053, enumC45451zD, AnonymousClass277.RIGHT);
        C18O.A13(c2heA053, enumC45451zD, anonymousClass277);
        c2heA053.A2D(zA0Q);
        c2heA053.A2L(upsellAfterBlockBottomSheetFragment.getString(2132035056));
        AbstractC165607oQ.A1L(c26uA01, c2heA053);
        return c26uA01.A00;
    }
}
