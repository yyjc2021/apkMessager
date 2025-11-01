package com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.Serializable;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC33222Fly;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C180958fI;
import p000X.C182508iO;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C30601EVp;
import p000X.C31909Evb;
import p000X.C32801FcE;
import p000X.C33437Fpc;
import p000X.C35238Gnx;
import p000X.C35292GpZ;
import p000X.C93774aF;
import p000X.EVb;
import p000X.FKW;
import p000X.FL0;
import p000X.GwU;
import p000X.HMA;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC44298KuJ;
import p000X.InterfaceC82763se;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockPeoplePickerActivityV2 extends FbFragmentActivity implements HMA {
    public InputMethodManager A00;
    public LithoView A01;
    public C30601EVp A02;
    public MigColorScheme A03;
    public C180958fI A04;
    public C32801FcE A05;
    public C33437Fpc A06;
    public C93774aF A07;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        Serializable serializableExtra;
        super.A31(bundle);
        if (getWindow() == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        setContentView(C01932._name_removed__res_0x7f1e0144);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b17cc);
        C24750yX.A0C(viewFindViewById);
        C180958fI c180958fI = this.A04;
        if (c180958fI == null) {
            str = "srxMobileConfigs";
        } else {
            if (C18N.A1X(C180958fI.A00(c180958fI), 36313467451481298L)) {
                viewFindViewById.setVisibility(0);
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                Intent intent = getIntent();
                if (intent == null || !intent.hasExtra("block_people_type") || intent.getSerializableExtra("block_people_type") == null) {
                    serializableExtra = FKW.A02;
                } else {
                    serializableExtra = intent.getSerializableExtra("block_people_type");
                    C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.wellbeing.selfremediation.globalblock.commons.BlockPeopleType");
                }
                C24750yX.A0G(serializableExtra, 0);
                EVb eVb = new EVb();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("block_people_type", serializableExtra.toString());
                eVb.setArguments(bundleA0G);
                c0a7A0F.A0P(eVb, R.id._name_removed__res_0x7f0b17cc);
                c0a7A0F.A07();
                return;
            }
            C93774aF c93774aF = this.A07;
            if (c93774aF == null) {
                str = "migSystemBarUiHelper";
            } else {
                Window window = getWindow();
                if (window == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MigColorScheme migColorScheme = this.A03;
                if (migColorScheme != null) {
                    c93774aF.A02(window, migColorScheme);
                    C32801FcE c32801FcE = this.A05;
                    if (c32801FcE == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    HMA hma = c32801FcE.A05;
                    InterfaceC36401HRb interfaceC36401HRb = c32801FcE.A06;
                    InterfaceC82763se interfaceC82763se = c32801FcE.A03;
                    FL0 fl0 = FL0.TOP_FRIENDS_FOR_BLOCK_LIST;
                    boolean zA1W = C18O.A1W(c32801FcE.A04, FKW.A02);
                    FbUserSession fbUserSessionA02 = C1BN.A02();
                    C273418w.A0G(c32801FcE.A01);
                    ContactPickerParams contactPickerParamsA00 = AbstractC33222Fly.A00(fl0, null, false, C182508iO.A00(fbUserSessionA02), false, false, zA1W);
                    InterfaceC44298KuJ interfaceC44298KuJ = c32801FcE.A02;
                    BlockPeoplePickerActivityV2 blockPeoplePickerActivityV2 = (BlockPeoplePickerActivityV2) hma;
                    AbstractC22360AkL.A0x(0, 1, interfaceC36401HRb, interfaceC82763se, interfaceC44298KuJ);
                    LithoView lithoView = (LithoView) blockPeoplePickerActivityV2.findViewById(R.id._name_removed__res_0x7f0b0570);
                    blockPeoplePickerActivityV2.A01 = lithoView;
                    if (lithoView != null) {
                        FbUserSession fbUserSessionA2g = blockPeoplePickerActivityV2.A2g();
                        MigColorScheme migColorScheme2 = blockPeoplePickerActivityV2.A03;
                        if (migColorScheme2 == null) {
                            C24750yX.A0O("migColorScheme");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0G(fbUserSessionA2g, 1);
                        C31909Evb c31909Evb = new C31909Evb();
                        c31909Evb.A00 = fbUserSessionA2g;
                        c31909Evb.A02 = migColorScheme2;
                        c31909Evb.A03 = interfaceC36401HRb;
                        c31909Evb.A01 = interfaceC82763se;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A10(c31909Evb);
                    }
                    C30601EVp c30601EVpA02 = C30601EVp.A02(contactPickerParamsA00);
                    blockPeoplePickerActivityV2.A02 = c30601EVpA02;
                    c30601EVpA02.A0G = interfaceC44298KuJ;
                    C0A7 c0a7A0F2 = AbstractC22357AkI.A0F(blockPeoplePickerActivityV2);
                    C30601EVp c30601EVp = blockPeoplePickerActivityV2.A02;
                    if (c30601EVp == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c0a7A0F2.A0O(c30601EVp, R.id._name_removed__res_0x7f0b056f);
                    c0a7A0F2.A06();
                    return;
                }
                str = "migColorScheme";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        FKW fkw;
        super.A32(bundle);
        this.A00 = (InputMethodManager) C28231Dh.A01(this, 131209);
        this.A03 = AbstractC93754aD.A0Y(this);
        this.A04 = (C180958fI) AbstractC272018e.A05(101073);
        this.A06 = (C33437Fpc) AbstractC272018e.A05(99568);
        this.A07 = (C93774aF) AbstractC272018e.A05(49152);
        if (this.A06 == null) {
            C24750yX.A0O("blockPeoplePickerV2PresenterImplProvider");
            throw C0RU.createAndThrow();
        }
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("block_people_type") || intent.getSerializableExtra("block_people_type") == null) {
            fkw = FKW.A02;
        } else {
            Serializable serializableExtra = intent.getSerializableExtra("block_people_type");
            C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.wellbeing.selfremediation.globalblock.commons.BlockPeopleType");
            fkw = (FKW) serializableExtra;
        }
        C24750yX.A0G(fkw, 2);
        C32801FcE c32801FcE = new C32801FcE();
        c32801FcE.A05 = this;
        c32801FcE.A00 = AbstractC165607oQ.A0N();
        c32801FcE.A01 = C273518x.A00(99183);
        c32801FcE.A04 = fkw;
        c32801FcE.A06 = GwU.A00(c32801FcE, 34);
        c32801FcE.A03 = new C35292GpZ(c32801FcE, 6);
        c32801FcE.A02 = new C35238Gnx(c32801FcE, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c32801FcE;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1347340955);
        super.onResume();
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            InputMethodManager inputMethodManager = this.A00;
            if (inputMethodManager == null) {
                C24750yX.A0O("inputMethodManager");
                throw C0RU.createAndThrow();
            }
            AbstractC22359AkK.A1A(lithoView, inputMethodManager);
        }
        C0DX.A07(-1187834047, iA00);
    }
}
