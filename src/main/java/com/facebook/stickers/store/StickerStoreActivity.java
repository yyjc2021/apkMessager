package com.facebook.stickers.store;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.stickers.model.StickerPack;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C02S;
import p000X.C09D;
import p000X.C09E;
import p000X.C0A7;
import p000X.C0A8;
import p000X.C0DE;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1OF;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C30454ENx;
import p000X.C32649FTj;
import p000X.C42691KHj;
import p000X.C49027NfH;
import p000X.C49203Njh;
import p000X.EnumC147146tj;
import p000X.LTZ;
import p000X.O10;
import p000X.OSD;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class StickerStoreActivity extends FbFragmentActivity implements OSD {
    public C30454ENx A00;
    public EnumC147146tj A01;
    public StickerStoreFragment A02;
    public LTZ A03;
    public C42691KHj A04;
    public Integer A05;
    public C02S A06;
    public final C0M4 A07 = AbstractC93744aC.A0G();
    public final C0M4 A08 = C271818c.A00(16587);

    public static void A1A(StickerPack stickerPack, StickerStoreActivity stickerStoreActivity, boolean z, boolean z2, boolean z3) {
        C0X0 c0x0BH4 = stickerStoreActivity.BH4();
        if (C0A8.A01(c0x0BH4)) {
            C0X0 c0x0BH42 = stickerStoreActivity.BH4();
            LTZ ltz = (LTZ) c0x0BH42.A0a("packFragment");
            stickerStoreActivity.A03 = ltz;
            if (ltz == null) {
                if (C0A8.A01(c0x0BH42)) {
                    stickerStoreActivity.A03 = new LTZ();
                    C0A7 c0a7 = new C0A7(c0x0BH42);
                    c0a7.A0S(stickerStoreActivity.A03, "packFragment", R.id._name_removed__res_0x7f0b0581);
                    c0a7.A0K(stickerStoreActivity.A03);
                    c0a7.A06();
                    c0x0BH42.A0s();
                }
            }
            LTZ ltz2 = stickerStoreActivity.A03;
            Preconditions.checkNotNull(ltz2, "ensureStorePackFragment() == true implies mStickerStorePackFragment != null");
            EnumC147146tj enumC147146tj = stickerStoreActivity.A01;
            ltz2.A03 = stickerPack;
            ltz2.A05 = z;
            ltz2.A06 = z2;
            ltz2.A04 = Optional.m407of(enumC147146tj);
            FbUserSession fbUserSession = ltz2.A02;
            AnonymousClass066.A00(fbUserSession);
            LTZ.A02(fbUserSession, ltz2);
            C0A7 c0a72 = new C0A7(c0x0BH4);
            Fragment fragmentA0a = stickerStoreActivity.BH4().A0a("storeFragment");
            if (fragmentA0a != null) {
                c0a72.A0K(fragmentA0a);
            }
            c0a72.A0N(stickerStoreActivity.A03);
            if (z3) {
                c0a72.A0X("packFragment");
            }
            c0a72.A06();
            return;
        }
        C18960nH.A02(StickerStoreActivity.class, "Unable to safely commit fragment transactions--aborting operation.");
    }

    public static void A1B(StickerStoreActivity stickerStoreActivity) {
        C0X0 c0x0BH4 = stickerStoreActivity.BH4();
        if (C0A8.A01(c0x0BH4)) {
            C0X0 c0x0BH42 = stickerStoreActivity.BH4();
            StickerStoreFragment stickerStoreFragment = (StickerStoreFragment) c0x0BH42.A0a("storeFragment");
            stickerStoreActivity.A02 = stickerStoreFragment;
            if (stickerStoreFragment == null) {
                if (C0A8.A01(c0x0BH42)) {
                    stickerStoreActivity.A02 = new StickerStoreFragment();
                    C0A7 c0a7 = new C0A7(c0x0BH42);
                    c0a7.A0S(stickerStoreActivity.A02, "storeFragment", R.id._name_removed__res_0x7f0b0581);
                    c0a7.A0K(stickerStoreActivity.A02);
                    c0a7.A06();
                    c0x0BH42.A0s();
                }
            }
            C0A7 c0a72 = new C0A7(c0x0BH4);
            StickerStoreFragment stickerStoreFragment2 = stickerStoreActivity.A02;
            Preconditions.checkNotNull(stickerStoreFragment2, "ensureStoreFragment == true implies mStickerStoreFragment != null");
            c0a72.A0N(stickerStoreFragment2);
            c0a72.A06();
            return;
        }
        C18960nH.A02(StickerStoreActivity.class, "Unable to safely commit fragment transactions--aborting operation.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof NavigableFragment) {
            ((NavigableFragment) fragment).D1j(new C49027NfH(this));
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C30454ENx c30454ENx = this.A00;
        Preconditions.checkNotNull(c30454ENx);
        c30454ENx.AEA();
        C1OF c1of = (C1OF) this.A08.get();
        A2g();
        C1OF.A02(AnonymousClass001.A08("com.facebook.orca.ACTION_STICKER_STORE_CLOSED"), c1of);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ed  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        StickerPack stickerPack;
        Intent intent = getIntent();
        Preconditions.checkNotNull(intent);
        Preconditions.checkNotNull(this.A06);
        if (intent.hasExtra("stickerContext")) {
            Serializable serializableExtra = intent.getSerializableExtra("stickerContext");
            Preconditions.checkNotNull(serializableExtra, "extra EXTRA_STICKER_CONTEXT cannot be null after extras check");
            this.A01 = (EnumC147146tj) serializableExtra;
        }
        boolean z = true;
        if (this.A01 == null) {
            C0NH c0nhA0I = C18N.A0I(this.A07);
            C09E c09eA01 = C09D.A01("error_no_sticker_context", "StickerStoreActivity was created with an intent that either did not have an EXTRA_STICKER_CONTEXT extra or an had an invalid value in this extra.");
            c09eA01.A00 = 10;
            c09eA01.A06 = false;
            c09eA01.A05 = true;
            c0nhA0I.DBH(new C09D(c09eA01));
            Preconditions.checkNotNull(this.A06);
            this.A01 = EnumC147146tj.A06;
        }
        if (!intent.hasExtra("stickerPack")) {
            stickerPack = null;
            if (!intent.hasExtra("stickerId")) {
            }
            boolean booleanExtra = intent.getBooleanExtra(AbstractC44809L6o.A00(158), false);
            super.A31(bundle);
            setContentView(LayoutInflater.from(C0DE.A06(this, R.attr._name_removed__res_0x7f040cb6, C01942._name_removed__res_0x7f1f050a)).inflate(C01932._name_removed__res_0x7f1e05b7, (ViewGroup) null, false));
            Toolbar toolbar = (Toolbar) findViewById(R.id._name_removed__res_0x7f0b1731);
            Preconditions.checkNotNull(toolbar);
            toolbar.A0K(2132017769);
            C42691KHj c42691KHj = new C42691KHj(toolbar);
            this.A04 = c42691KHj;
            c42691KHj.D5Y(this.A05.intValue());
            this.A04.D1u(new O10(this));
            if (z) {
                if (stickerPack == null) {
                    A1B(this);
                    return;
                } else {
                    A1A(stickerPack, this, false, booleanExtra, false);
                    return;
                }
            }
            String stringExtra = intent.getStringExtra("stickerId");
            Preconditions.checkNotNull(stringExtra, "waitingForStickerPack == true implies extra EXTRA_STICKER_ID != null");
            C24750yX.A0G(stringExtra, 1);
            C32649FTj c32649FTj = new C32649FTj();
            c32649FTj.A00 = stringExtra;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C30454ENx c30454ENx = this.A00;
            Preconditions.checkNotNull(c30454ENx);
            c30454ENx.AEA();
            C30454ENx c30454ENx2 = this.A00;
            c30454ENx2.A01 = new C49203Njh(this, booleanExtra);
            c30454ENx2.A00(c32649FTj);
            return;
        }
        stickerPack = (StickerPack) intent.getParcelableExtra("stickerPack");
        z = false;
        boolean booleanExtra2 = intent.getBooleanExtra(AbstractC44809L6o.A00(158), false);
        super.A31(bundle);
        setContentView(LayoutInflater.from(C0DE.A06(this, R.attr._name_removed__res_0x7f040cb6, C01942._name_removed__res_0x7f1f050a)).inflate(C01932._name_removed__res_0x7f1e05b7, (ViewGroup) null, false));
        Toolbar toolbar2 = (Toolbar) findViewById(R.id._name_removed__res_0x7f0b1731);
        Preconditions.checkNotNull(toolbar2);
        toolbar2.A0K(2132017769);
        C42691KHj c42691KHj2 = new C42691KHj(toolbar2);
        this.A04 = c42691KHj2;
        c42691KHj2.D5Y(this.A05.intValue());
        this.A04.D1u(new O10(this));
        if (z) {
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A06 = (C02S) C272118f.A01(131140);
        this.A00 = (C30454ENx) AbstractC272018e.A07(this, 100965);
        this.A05 = (Integer) AbstractC272018e.A05(68956);
    }
}
