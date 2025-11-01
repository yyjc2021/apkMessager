package com.facebook.stickers.store;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.SearchView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksParams;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import p000X.AbstractC07540Bh;
import p000X.AbstractC17590kg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0D8;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0NL;
import p000X.C0RG;
import p000X.C125865w9;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1D3;
import p000X.C1Dq;
import p000X.C1E6;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C1EZ;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28301Dr;
import p000X.C34144G8w;
import p000X.C34911ev;
import p000X.C47849MpK;
import p000X.C47850MpL;
import p000X.C48843Nbu;
import p000X.C48848Nc1;
import p000X.C49022NfC;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4EB;
import p000X.C62082rd;
import p000X.C7V2;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC142416lP;
import p000X.EnumC147146tj;
import p000X.EnumC28211Dd;
import p000X.EnumC46563MFq;
import p000X.InterfaceC09450Kv;
import p000X.InterfaceC50504OVv;
import p000X.InterfaceC50571OZg;
import p000X.JUQ;
import p000X.L9u;
import p000X.LAc;
import p000X.LFk;
import p000X.LJK;
import p000X.OSD;
import p000X.ViewOnClickListenerC48815NbS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class StickerStoreFragment extends C62082rd implements NavigableFragment, InterfaceC09450Kv {
    public static final CallerContext A0V = CallerContext.A0B("StickerStoreFragment");
    public SearchView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public FbUserSession A04;
    public InterfaceC50504OVv A05;
    public BlueServiceOperationFactory A06;
    public EnumC46563MFq A07;
    public EnumC46563MFq A08;
    public LJK A09;
    public C125865w9 A0A;
    public EmptyListViewItem A0B;
    public InterfaceC50571OZg A0C;
    public TitleBarButtonSpec A0D;
    public TitleBarButtonSpec A0E;
    public LinkedHashMap A0G;
    public LinkedHashMap A0H;
    public boolean A0I;
    public boolean A0J;
    public Context A0K;
    public C4EB A0L;
    public C49Y A0M;
    public boolean A0N;
    public Optional A0F = Absent.INSTANCE;
    public final C34911ev A0T = (C34911ev) C272118f.A01(67673);
    public final C0M4 A0O = AbstractC93744aC.A0H();
    public final C0M4 A0P = AbstractC93744aC.A0G();
    public final C0M4 A0Q = AbstractC93744aC.A0F();
    public final C49022NfC A0S = (C49022NfC) C272118f.A01(100964);
    public final C34144G8w A0R = (C34144G8w) C272118f.A01(101081);
    public final C0M4 A0U = C271818c.A00(16469);

    private C1EZ A01(EnumC28211Dd enumC28211Dd, EnumC142416lP enumC142416lP) {
        FetchStickerPacksParams fetchStickerPacksParams = new FetchStickerPacksParams(enumC28211Dd, enumC142416lP, C0RG.A0C, C7V2.A00((EnumC147146tj) this.A0F.get()));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC93724aA.A00(346), fetchStickerPacksParams);
        BlueServiceOperationFactory blueServiceOperationFactory = this.A06;
        AnonymousClass066.A00(blueServiceOperationFactory);
        CallerContext callerContext = A0V;
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        return C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, blueServiceOperationFactory, AbstractC93724aA.A00(40), -1499451366), true);
    }

    public static ImmutableList A02(StickerStoreFragment stickerStoreFragment) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Object[] array = stickerStoreFragment.A0G.keySet().toArray();
        for (int i = 0; i < array.length; i++) {
            Object obj = stickerStoreFragment.A0G.get(array[i]);
            AnonymousClass066.A02(obj, "Cannot add a null element to an ImmutableList, key: %s", array[i]);
            builder.add(obj);
        }
        return builder.build();
    }

    public static ImmutableList A03(StickerStoreFragment stickerStoreFragment) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Object[] array = stickerStoreFragment.A0H.keySet().toArray();
        for (int i = 0; i < array.length; i++) {
            Object obj = stickerStoreFragment.A0H.get(array[i]);
            AnonymousClass066.A02(obj, "Cannot add a null element to an ImmutableList, key: %s", array[i]);
            builder.add(obj);
        }
        return builder.build();
    }

    private void A04() throws Resources.NotFoundException {
        ViewOnClickListenerC48815NbS.A01(this.A02, this, 61);
        ViewOnClickListenerC48815NbS.A01(this.A01, this, 62);
        ViewOnClickListenerC48815NbS.A01(this.A03, this, 63);
        TypedValue typedValue = new TypedValue();
        this.A0K.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040cb4, typedValue, false);
        if (typedValue.type == 18 && Boolean.valueOf(typedValue.coerceToString().toString()).booleanValue()) {
            A05(this.A02);
            A05(this.A01);
            A05(this.A03);
        }
        ViewGroup viewGroup = (ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b157a);
        int childCount = viewGroup.getChildCount();
        int iIndexOfChild = viewGroup.indexOfChild(this.A02) + 1;
        int iIndexOfChild2 = viewGroup.indexOfChild(this.A01) + 1;
        int iIndexOfChild3 = viewGroup.indexOfChild(this.A03) + 1;
        TextView textView = this.A02;
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        String string = AbstractC93744aC.A05(this).getString(2132022731);
        Integer numValueOf = Integer.valueOf(iIndexOfChild);
        Integer numValueOf2 = Integer.valueOf(childCount);
        textView.setContentDescription(resourcesA05.getString(2132033508, string, numValueOf, numValueOf2));
        this.A01.setContentDescription(AbstractC93744aC.A05(this).getString(2132033508, AbstractC93744aC.A05(this).getString(2132018560), Integer.valueOf(iIndexOfChild2), numValueOf2));
        this.A03.setContentDescription(AbstractC93744aC.A05(this).getString(2132033508, AbstractC93744aC.A05(this).getString(2132035666), Integer.valueOf(iIndexOfChild3), numValueOf2));
    }

    public static void A05(TextView textView) {
        textView.setText(textView.getText().toString().toUpperCase(Locale.getDefault()));
    }

    private void A06(EnumC142416lP enumC142416lP, EnumC46563MFq enumC46563MFq) {
        EnumC28211Dd enumC28211Dd;
        if (this.A0N || enumC142416lP != EnumC142416lP.A05) {
            enumC28211Dd = EnumC28211Dd.A04;
        } else {
            enumC28211Dd = EnumC28211Dd.A02;
            this.A0N = true;
        }
        C1EZ c1ezA01 = A01(enumC28211Dd, enumC142416lP);
        if (this.A07 != enumC46563MFq) {
            A07(this, ImmutableList.m410of(), false);
            this.A0B.A0F(null);
            this.A0B.A0G(true);
        }
        if (this.A0I) {
            C1E6.A0D(L9u.A00(enumC46563MFq, this, 36), c1ezA01);
        }
    }

    public static void A07(StickerStoreFragment stickerStoreFragment, List list, boolean z) {
        LJK ljk;
        EnumC46563MFq enumC46563MFq = stickerStoreFragment.A08;
        if (enumC46563MFq == EnumC46563MFq.OWNED) {
            ljk = stickerStoreFragment.A09;
            LinkedList linkedListA11 = C18N.A11();
            LinkedList linkedListA112 = C18N.A11();
            linkedListA11.addAll(A02(stickerStoreFragment));
            linkedListA112.addAll(A03(stickerStoreFragment));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                StickerPack stickerPack = (StickerPack) it.next();
                LinkedHashMap linkedHashMap = stickerStoreFragment.A0G;
                String str = stickerPack.A0B;
                if (!linkedHashMap.containsKey(str) && AbstractC44813L6s.A1N(stickerPack, stickerStoreFragment)) {
                    linkedListA11.add(stickerPack);
                } else if (!stickerStoreFragment.A0H.containsKey(str) && !AbstractC44813L6s.A1N(stickerPack, stickerStoreFragment)) {
                    linkedListA112.add(stickerPack);
                }
            }
            linkedListA11.addAll(linkedListA112);
            list = linkedListA11;
        } else {
            if (enumC46563MFq == EnumC46563MFq.AVAILABLE) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                Collections.sort(arrayListA0v, new LAc(stickerStoreFragment, 6));
                LJK ljk2 = stickerStoreFragment.A09;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.putAll(stickerStoreFragment.A0G);
                linkedHashMapA10.putAll(stickerStoreFragment.A0H);
                ljk2.A01(linkedHashMapA10, arrayListA0v, z);
                stickerStoreFragment.A09.A00(stickerStoreFragment.A00.getQuery().toString());
                return;
            }
            ljk = stickerStoreFragment.A09;
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        linkedHashMapA102.putAll(stickerStoreFragment.A0G);
        linkedHashMapA102.putAll(stickerStoreFragment.A0H);
        ljk.A01(linkedHashMapA102, list, z);
    }

    public static void A08(StickerStoreFragment stickerStoreFragment, boolean z) {
        stickerStoreFragment.A0J = false;
        EnumC46563MFq enumC46563MFq = stickerStoreFragment.A08;
        EnumC46563MFq enumC46563MFq2 = EnumC46563MFq.AVAILABLE;
        if (enumC46563MFq != enumC46563MFq2 || z) {
            InterfaceC50571OZg.A00(stickerStoreFragment, new TitleBarButtonSpec[0]);
            stickerStoreFragment.A06(EnumC142416lP.A05, enumC46563MFq2);
            stickerStoreFragment.A08 = enumC46563MFq2;
            stickerStoreFragment.A00.setVisibility(0);
            stickerStoreFragment.A09.A00(stickerStoreFragment.A00.getQuery().toString());
            stickerStoreFragment.A02.setSelected(false);
            stickerStoreFragment.A01.setSelected(true);
            stickerStoreFragment.A03.setSelected(false);
        }
    }

    public static void A09(StickerStoreFragment stickerStoreFragment, boolean z) {
        stickerStoreFragment.A0J = false;
        EnumC46563MFq enumC46563MFq = stickerStoreFragment.A08;
        EnumC46563MFq enumC46563MFq2 = EnumC46563MFq.FEATURED;
        if (enumC46563MFq != enumC46563MFq2 || z) {
            InterfaceC50571OZg.A00(stickerStoreFragment, new TitleBarButtonSpec[0]);
            stickerStoreFragment.A06(EnumC142416lP.A05, enumC46563MFq2);
            stickerStoreFragment.A08 = enumC46563MFq2;
            stickerStoreFragment.A00.setVisibility(8);
            stickerStoreFragment.A02.setSelected(true);
            stickerStoreFragment.A01.setSelected(false);
            stickerStoreFragment.A03.setSelected(false);
        }
    }

    public static void A0A(StickerStoreFragment stickerStoreFragment, boolean z) {
        InterfaceC50571OZg.A00(stickerStoreFragment, new TitleBarButtonSpec[]{stickerStoreFragment.A0J ? stickerStoreFragment.A0D : stickerStoreFragment.A0E});
        EnumC46563MFq enumC46563MFq = stickerStoreFragment.A08;
        EnumC46563MFq enumC46563MFq2 = EnumC46563MFq.OWNED;
        if (enumC46563MFq != enumC46563MFq2 || z) {
            stickerStoreFragment.A06(EnumC142416lP.A04, enumC46563MFq2);
            stickerStoreFragment.A08 = enumC46563MFq2;
            stickerStoreFragment.A00.setVisibility(8);
            stickerStoreFragment.A02.setSelected(false);
            stickerStoreFragment.A01.setSelected(false);
            stickerStoreFragment.A03.setSelected(true);
        }
    }

    public static void A0B(StickerStoreFragment stickerStoreFragment, boolean z) {
        EnumC46563MFq enumC46563MFq = stickerStoreFragment.A08;
        int iOrdinal = enumC46563MFq.ordinal();
        if (iOrdinal == 0) {
            A09(stickerStoreFragment, z);
            return;
        }
        if (iOrdinal == 1) {
            A08(stickerStoreFragment, z);
        } else if (iOrdinal != 2) {
            C18960nH.A0B(StickerStoreFragment.class, "Unknown tab specified for reload: %s", enumC46563MFq);
        } else {
            A0A(stickerStoreFragment, z);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = ECJ.A09(this);
        this.A0M = (C49Y) AbstractC22356AkH.A0l(this, 65619);
        this.A06 = AbstractC44811L6q.A09();
        this.A0A = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        this.A08 = EnumC46563MFq.FEATURED;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(319939999);
        StickerPack stickerPack = (StickerPack) intent.getParcelableExtra("stickerPack");
        if (stickerPack == null) {
            i = -570002966;
        } else {
            if (AnonymousClass001.A1W("com.facebook.orca.stickers.DOWNLOAD_SUCCESS", intent)) {
                ((this.A0F.isPresent() && AbstractC44813L6s.A1N(stickerPack, this)) ? this.A0G : this.A0H).put(stickerPack.A0B, stickerPack);
                LJK ljk = this.A09;
                LinkedHashMap linkedHashMap = ljk.A05;
                if (linkedHashMap != null) {
                    linkedHashMap.put(stickerPack.A0B, stickerPack);
                    AbstractC17590kg.A00(ljk, 1802283755);
                }
            }
            i = -2060797285;
        }
        C0D8.A01(i, iA00);
    }

    @Override // com.facebook.base.fragment.NavigableFragment
    public void D1j(InterfaceC50504OVv interfaceC50504OVv) {
        this.A05 = interfaceC50504OVv;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        int iA02 = C0DX.A02(1066896158);
        super.onActivityCreated(bundle);
        if (getActivity() instanceof StickerStoreActivity) {
            this.A0F = Optional.m407of(((StickerStoreActivity) A1Q()).A01);
        }
        this.A0J = false;
        this.A02 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b084c);
        this.A01 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b01bb);
        this.A03 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b1059);
        this.A00 = (SearchView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1577);
        if (getContext() != null) {
            this.A00.setQueryHint(getContext().getResources().getString(2132033486));
        }
        this.A00.setOnQueryTextListener(new C48848Nc1(this));
        View viewInflate = LayoutInflater.from(this.A0K).inflate(C01932._name_removed__res_0x7f1e05bc, (ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b158d), true);
        StickerStoreListView stickerStoreListView = (StickerStoreListView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1062);
        stickerStoreListView.A04(new C48843Nbu(this, 3));
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1061);
        this.A0B = emptyListViewItem;
        emptyListViewItem.setBackgroundColor(requireContext().getColor(android.R.color.transparent));
        stickerStoreListView.setEmptyView(this.A0B);
        Context context = this.A0K;
        EnumC147146tj enumC147146tj = (EnumC147146tj) this.A0F.get();
        C1D3 c1d3 = (C1D3) this.A0U.get();
        LJK ljk = new LJK(context, 0);
        ljk.A00 = C0DE.A06(ljk.getContext(), R.attr._name_removed__res_0x7f040cb6, C01942._name_removed__res_0x7f1f050a);
        ljk.A02 = enumC147146tj;
        ljk.A04 = AnonymousClass001.A0x();
        ljk.A01 = c1d3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = ljk;
        ljk.A03 = new C47849MpK(this);
        stickerStoreListView.setAdapter((ListAdapter) ljk);
        stickerStoreListView.A0R = new C47850MpL(this);
        this.A0C = ((StickerStoreActivity) ((OSD) requireContext())).A04;
        TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
        JUQ juq = new JUQ();
        juq.A00 = 1;
        juq.A07 = AbstractC93744aC.A05(this).getString(2132033494);
        juq.A05 = "sticker_store_edit";
        juq.A01 = -2;
        juq.A06 = AbstractC93744aC.A05(this).getString(2132033495);
        this.A0E = new TitleBarButtonSpec(juq);
        JUQ juq2 = new JUQ();
        juq2.A00 = 2;
        juq2.A07 = AbstractC93744aC.A05(this).getString(2132033492);
        juq2.A05 = "sticker_store_done";
        juq2.A01 = -2;
        juq2.A06 = AbstractC93744aC.A05(this).getString(2132033493);
        this.A0D = new TitleBarButtonSpec(juq2);
        InterfaceC50571OZg.A00(this, new TitleBarButtonSpec[0]);
        A04();
        C1Dq c1Dq = new C1Dq((C4DX) this.A0M);
        c1Dq.A05(this, "com.facebook.orca.stickers.DOWNLOAD_PROGRESS");
        c1Dq.A05(this, "com.facebook.orca.stickers.DOWNLOAD_SUCCESS");
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(c1Dq, this, "com.facebook.orca.stickers.DOWNLOAD_FAILURE");
        this.A0L = c28301DrA0N;
        c28301DrA0N.Cm1();
        this.A0G = C18N.A10();
        this.A0H = C18N.A10();
        C1E6.A0D(LFk.A00(this, 50), A01(EnumC28211Dd.A04, EnumC142416lP.A03));
        C0DX.A08(-1477673034, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1784353841);
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(requireContext(), R.attr._name_removed__res_0x7f040cb6, C01942._name_removed__res_0x7f1f050a);
        this.A0K = contextThemeWrapperA06;
        View viewA0C = ECF.A0C(LayoutInflater.from(contextThemeWrapperA06), viewGroup, C01932._name_removed__res_0x7f1e05b8);
        this.A0T.A01(viewA0C, this, "sticker_store");
        C0DX.A08(1263073623, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1067813506);
        C4EB c4eb = this.A0L;
        if (c4eb != null) {
            c4eb.DGl();
            this.A0L = null;
        }
        super.onDestroy();
        C0DX.A08(1617030337, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) throws Resources.NotFoundException {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        A0B(this, false);
        A04();
    }
}
