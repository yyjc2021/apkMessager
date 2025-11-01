package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2m.attachreceipt.p089ui.PhotoPermissionRequestView;
import com.facebook.payments.p2m.attachreceipt.p089ui.PhotoPickerEmptyView;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37772HxC extends C62082rd {
    public static final String __redex_internal_original_name = "PhotoPickerBodyFragment";
    public FbUserSession A00;
    public InterfaceC44115KrL A01;
    public PhotoPickerEmptyView A02;
    public RecyclerView A03;
    public final C273418w A04 = C273318u.A02(this, 100940);
    public final C273418w A06 = C273318u.A00(49243);
    public final C273418w A05 = C273518x.A00(132004);

    public static final void A01(C37772HxC c37772HxC) {
        if (c37772HxC.A03 != null) {
            FbUserSession fbUserSession = c37772HxC.A00;
            if (fbUserSession != null) {
                JOH joh = new JOH(c37772HxC);
                C37504Hrz c37504Hrz = new C37504Hrz();
                c37504Hrz.A01 = fbUserSession;
                c37504Hrz.A02 = joh;
                c37504Hrz.A04 = AnonymousClass001.A0t();
                c37504Hrz.A00 = -1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                RecyclerView recyclerView = c37772HxC.A03;
                if (recyclerView != null) {
                    recyclerView.A1G(new GridLayoutManager(recyclerView.getContext(), 3));
                }
                RecyclerView recyclerView2 = c37772HxC.A03;
                if (recyclerView2 != null) {
                    recyclerView2.A19(c37504Hrz);
                }
                PhotoPickerEmptyView photoPickerEmptyView = c37772HxC.A02;
                if (photoPickerEmptyView != null) {
                    photoPickerEmptyView.setVisibility(0);
                    PhotoPickerEmptyView photoPickerEmptyView2 = c37772HxC.A02;
                    if (photoPickerEmptyView2 != null) {
                        if (c37772HxC.A00 != null) {
                            LithoView lithoView = photoPickerEmptyView2.A00;
                            if (lithoView != null) {
                                lithoView.A11(new IRE(SY2.AF2, EnumC40079Izt.SIZE_24, EnumC40081Izv.FILLED, EnumC41571rt.A1A, null));
                            }
                            BetterTextView betterTextView = photoPickerEmptyView2.A01;
                            if (betterTextView != null) {
                                betterTextView.setText(2132022098);
                            }
                        }
                    }
                }
                C0M4 c0m4 = c37772HxC.A04.A00;
                ((C34698Gdq) c0m4.get()).A00 = new EXm(c37504Hrz, c37772HxC, 3);
                ((C34698Gdq) c0m4.get()).DCN(new LocalMediaLoaderParams(LocalMediaLoaderParams.A08, null, Integer.MAX_VALUE, false, true, false));
                return;
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        Context context = getContext();
        if (view == null || context == null) {
            return;
        }
        this.A03 = (RecyclerView) view.findViewById(R.id._name_removed__res_0x7f0b1130);
        this.A02 = (PhotoPickerEmptyView) view.findViewById(R.id._name_removed__res_0x7f0b112f);
        PhotoPermissionRequestView photoPermissionRequestView = (PhotoPermissionRequestView) view.findViewById(R.id._name_removed__res_0x7f0b1133);
        C51q c51qA00 = ((C51p) C273418w.A0D(this.A06)).A00(context);
        if (photoPermissionRequestView != null) {
            if (c51qA00.BRi(AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}))) {
                photoPermissionRequestView.setVisibility(8);
                A01(this);
                return;
            }
            photoPermissionRequestView.setVisibility(0);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            ViewOnClickListenerC42241Jzy viewOnClickListenerC42241Jzy = new ViewOnClickListenerC42241Jzy(9, photoPermissionRequestView, this, c51qA00, context);
            LithoView lithoView = photoPermissionRequestView.A01;
            if (lithoView != null) {
                lithoView.A11(new IRE(SY2.AF2, EnumC40079Izt.SIZE_24, EnumC40081Izv.FILLED, EnumC41571rt.A1H, null));
            }
            BetterTextView betterTextView = photoPermissionRequestView.A02;
            if (betterTextView != null) {
                betterTextView.setText(2132025441);
            }
            LithoView lithoView2 = photoPermissionRequestView.A00;
            if (lithoView2 != null) {
                C24067BZo c24067BZoA05 = C25457Bwv.A05(lithoView2.A0A);
                c24067BZoA05.A2R(LightColorScheme.A00());
                c24067BZoA05.A2P(2132023221);
                c24067BZoA05.A2Q(viewOnClickListenerC42241Jzy);
                C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
                C24750yX.A0C(c25457BwvA2N);
                lithoView2.A11(c25457BwvA2N);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = (InterfaceC44115KrL) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1518781538);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e063d, viewGroup, false);
        C0DX.A08(-823229156, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(527213963);
        super.onDestroyView();
        RecyclerView recyclerView = this.A03;
        if (recyclerView != null) {
            recyclerView.A1G(null);
        }
        RecyclerView recyclerView2 = this.A03;
        if (recyclerView2 != null) {
            recyclerView2.A19(null);
        }
        this.A03 = null;
        this.A02 = null;
        C0DX.A08(674744215, iA02);
    }
}
