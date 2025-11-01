package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.server.ZeroPromoResult;
import com.facebook.iorg.common.upsell.server.ZeroRecommendedPromoResult;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.P0n */
/* loaded from: classes10.dex */
public final class C51755P0n extends AbstractC51756P0o {
    public static final String __redex_internal_original_name = "UpsellDialogFragment";
    public LinearLayout A00;
    public ZeroPromoResult A01;
    public ZeroRecommendedPromoResult A02;
    public QGS A04;
    public ImmutableMap A05;
    public boolean A03 = false;
    public final Map A06 = AnonymousClass001.A0w();

    private EnumC52191Pew A05() {
        if (requireArguments().getParcelable("promo_data_model") == null) {
            return EnumC52191Pew.BUY_FAILURE;
        }
        int i = requireArguments().getInt("current_screen", 1);
        EnumC52191Pew[] enumC52191PewArrValues = EnumC52191Pew.values();
        if (i < 0 || i >= enumC52191PewArrValues.length) {
            throw AnonymousClass001.A0L("Unrecognized int value for Screen");
        }
        return enumC52191PewArrValues[i];
    }

    private C53552QNr A06(EnumC52191Pew enumC52191Pew) {
        Map map = this.A06;
        C53552QNr c53552QNr = (C53552QNr) map.get(enumC52191Pew);
        if (c53552QNr != null) {
            return c53552QNr;
        }
        C53552QNr c53552QNr2 = new C53552QNr((C0M4) this.A05.get(enumC52191Pew), this);
        map.put(enumC52191Pew, c53552QNr2);
        return c53552QNr2;
    }

    public static C51755P0n A07(EnumC52191Pew enumC52191Pew, PfB pfB, Object obj, Object obj2, String str) {
        C51755P0n c51755P0n = new C51755P0n();
        Bundle bundleA08 = AbstractC51756P0o.A08(pfB, obj2, str, null, null);
        bundleA08.putInt("current_screen", enumC52191Pew.ordinal());
        bundleA08.putInt("title_extra_image_resource_id", 0);
        bundleA08.putParcelable("promo_data_model", (Parcelable) obj);
        c51755P0n.setArguments(bundleA08);
        return c51755P0n;
    }

    @Override // p000X.AbstractC51756P0o, p000X.AbstractC37432HqX, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(true);
        if (bundle != null) {
            requireArguments().putInt("current_screen", EnumC52191Pew.valueOf(bundle.getString("current_screen")).ordinal());
            Parcelable parcelable = bundle.getParcelable("promo_data_model");
            ZeroRecommendedPromoResult zeroRecommendedPromoResult = (ZeroRecommendedPromoResult) bundle.getParcelable("promo_result");
            requireArguments().putParcelable("promo_data_model", parcelable);
            this.A02 = zeroRecommendedPromoResult;
        }
        return dialogA0y;
    }

    public void A1M(EnumC52191Pew enumC52191Pew) {
        EnumC52191Pew enumC52191PewA05;
        C0M4 c0m4;
        if (this.A04 == null) {
            throw AnonymousClass001.A0P("Called go to screen before Fragment.onCreate was called");
        }
        Context context = getContext();
        if (!isAdded() || context == null) {
            return;
        }
        ((C1CI) this.A04.A00.get()).A01();
        if (!this.A03 || (enumC52191PewA05 = A05()) == enumC52191Pew) {
            return;
        }
        requireArguments().putInt("current_screen", enumC52191Pew.ordinal());
        View viewA00 = A06(enumC52191PewA05).A00(context);
        View viewA002 = A06(enumC52191Pew).A00(context);
        ImmutableMap immutableMap = this.A05;
        if (immutableMap != null && (c0m4 = (C0M4) immutableMap.get(enumC52191Pew)) != null) {
            QZQ qzq = (QZQ) c0m4.get();
            PromoDataModel promoDataModel = (PromoDataModel) requireArguments().getParcelable("promo_data_model");
            qzq.A01 = this;
            qzq.A00 = promoDataModel;
            qzq.A03((C37329Hno) viewA002);
        }
        this.A00.removeView(viewA00);
        this.A00.addView(viewA002);
    }

    @Override // p000X.AbstractC51756P0o, p000X.AbstractC37432HqX, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(921507345);
        super.onCreate(bundle);
        QGS qgs = (QGS) C272118f.A01(148531);
        C271918d c271918dA00 = C271918d.A00(148524);
        C271918d c271918dA002 = C271918d.A00(148541);
        C271918d c271918dA003 = C271918d.A00(148540);
        C271918d c271918dA004 = C271918d.A00(148547);
        C271918d c271918dA005 = C271918d.A00(148542);
        C271918d c271918dA006 = C271918d.A00(148546);
        C271918d c271918dA007 = C271918d.A00(148549);
        C271918d c271918dA008 = C271918d.A00(148544);
        C271918d c271918dA009 = C271918d.A00(148545);
        C271918d c271918dA0010 = C271918d.A00(148548);
        C271918d c271918dA0011 = C271918d.A00(148550);
        this.A04 = qgs;
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put(EnumC52191Pew.STANDARD_DATA_CHARGES_APPLY, c271918dA002);
        builderA15.put(EnumC52191Pew.FETCH_UPSELL, c271918dA00);
        builderA15.put(EnumC52191Pew.USE_DATA_OR_STAY_IN_FREE, c271918dA005);
        builderA15.put(EnumC52191Pew.PROMOS_LIST, c271918dA006);
        builderA15.put(EnumC52191Pew.BUY_CONFIRM, c271918dA003);
        builderA15.put(EnumC52191Pew.BUY_SUCCESS, c271918dA004);
        builderA15.put(EnumC52191Pew.BUY_MAYBE, c271918dA007);
        builderA15.put(EnumC52191Pew.BUY_FAILURE, c271918dA008);
        builderA15.put(EnumC52191Pew.SHOW_LOAN, c271918dA009);
        builderA15.put(EnumC52191Pew.BORROW_LOAN_CONFIRM, c271918dA0010);
        this.A05 = ECF.A16(builderA15, EnumC52191Pew.SMART_UPSELL, c271918dA0011);
        A0q(1, C01942._name_removed__res_0x7f1f06e8);
        C0DX.A08(-1227778503, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(131211777);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.A00 = linearLayout;
        ViewOnClickListenerC54169QxZ.A00(linearLayout, this, 1);
        View viewA00 = A06(A05()).A00(context);
        if (viewA00 != null) {
            this.A00.addView(viewA00);
        }
        LinearLayout linearLayout2 = this.A00;
        C0DX.A08(240245120, iA02);
        return linearLayout2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2036511625);
        Iterator itA0u = C18O.A0u(this.A06);
        while (itA0u.hasNext()) {
            C53552QNr c53552QNr = (C53552QNr) itA0u.next();
            QZQ qzq = c53552QNr.A01;
            if (qzq != null) {
                qzq.A01 = null;
            }
            c53552QNr.A01 = null;
        }
        super.onDestroy();
        C0DX.A08(838789286, iA02);
    }

    @Override // p000X.AbstractC37432HqX, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1451938995);
        this.A03 = false;
        A06(A05()).A00 = null;
        super.onDestroyView();
        C0DX.A08(421911158, iA02);
    }

    @Override // p000X.AbstractC51756P0o, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("current_screen", A05().toString());
        bundle.putParcelable("promo_data_model", requireArguments().getParcelable("promo_data_model"));
        bundle.putParcelable("promo_result", this.A02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.A03 = true;
    }
}
