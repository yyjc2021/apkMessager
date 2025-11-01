package com.facebook.messaging.threadview.iconpicker;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.SingletonImmutableSet;
import java.io.Serializable;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC62992t9;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C125865w9;
import p000X.C18O;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28146DNw;
import p000X.C28231Dh;
import p000X.C2R7;
import p000X.C30487EPs;
import p000X.C32899FeL;
import p000X.C34820Gfu;
import p000X.C35057Gjo;
import p000X.C35291fi;
import p000X.C5VO;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ED8;
import p000X.FKM;
import p000X.GDQ;
import p000X.HQ3;
import p000X.InterfaceC36341HOq;
import p000X.InterfaceC83863v3;

/* loaded from: classes7.dex */
public class ThreadIconPickerActivity extends FbFragmentActivity implements InterfaceC83863v3 {
    public C32899FeL A00;
    public C125865w9 A01;
    public String A02;
    public ThreadKey A03;
    public final C273418w A05 = ECG.A0G();
    public final C273418w A04 = C273318u.A01(this, 82473);
    public final HQ3 A07 = new C28146DNw(this, 6);
    public final InterfaceC36341HOq A06 = new C35057Gjo(this);

    public static final void A1A(ThreadIconPickerActivity threadIconPickerActivity, MediaResource mediaResource) {
        ModifyThreadParams modifyThreadParams = new ModifyThreadParams(threadIconPickerActivity.A03, null, null, mediaResource, null, null, false, false, false, true);
        C34820Gfu c34820GfuA02 = ((GDQ) C273418w.A0D(threadIconPickerActivity.A04)).A02(threadIconPickerActivity, 2132034160, false);
        String strA0e = C18O.A0e();
        threadIconPickerActivity.A02 = strA0e;
        C32899FeL c32899FeL = threadIconPickerActivity.A00;
        if (c32899FeL == null) {
            C24750yX.A0O("modifyThreadCustomizationHelper");
            throw C0RU.createAndThrow();
        }
        c32899FeL.A00(c34820GfuA02, threadIconPickerActivity.A06, modifyThreadParams, strA0e);
        C35291fi c35291fiA08 = ECH.A08(threadIconPickerActivity.A05);
        if (C30487EPs.A00 == null) {
            synchronized (C30487EPs.class) {
                if (C30487EPs.A00 == null) {
                    C30487EPs.A00 = new C30487EPs(c35291fiA08);
                }
            }
        }
        C30487EPs c30487EPs = C30487EPs.A00;
        C2R7 c2r7A0H = ECF.A0H("set");
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "thread_icon");
        c2r7A0H.A0A(threadIconPickerActivity.A03, "thread_key");
        c2r7A0H.A0E("pigeon_reserved_keyword_obj_type", AbstractC50862Ofx.A00(46));
        c30487EPs.A03(c2r7A0H);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof PickMediaDialogFragment) {
            ((PickMediaDialogFragment) fragment).A08 = this.A07;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A01 = (C125865w9) C28231Dh.A01(this, 49309);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("threadKey");
        if (parcelableExtra == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = (ThreadKey) parcelableExtra;
        this.A00 = (C32899FeL) AbstractC29061Hl.A06(fbUserSessionA0B, 100120);
        if (bundle != null) {
            this.A02 = bundle.getString("operation_id");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "thread_icon";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent.getBooleanExtra("remove", false)) {
                A1A(this, null);
                return;
            }
            Serializable serializableExtra = intent.getSerializableExtra("mediaSource");
            C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.media.mediapicker.dialog.params.PickMediaSource");
            FKM fkm = (FKM) serializableExtra;
            CropImageParams cropImageParams = new CropImageParams(false, 1, 1, getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900d9), getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900d9));
            C5VO c5vo = C5VO.A0G;
            new SingletonImmutableSet(c5vo);
            C24750yX.A0G(fkm, 0);
            PickMediaDialogFragment pickMediaDialogFragmentA06 = PickMediaDialogFragment.A06(new PickMediaDialogParams(cropImageParams, fkm, null, new SingletonImmutableSet(c5vo), false));
            pickMediaDialogFragmentA06.A08 = this.A07;
            pickMediaDialogFragmentA06.A0x(BH4(), "pick_media_dialog");
            return;
        }
        String str = this.A02;
        if (str != null) {
            C32899FeL c32899FeL = this.A00;
            if (c32899FeL == null) {
                C24750yX.A0O("modifyThreadCustomizationHelper");
                throw C0RU.createAndThrow();
            }
            InterfaceC36341HOq interfaceC36341HOq = this.A06;
            Pair pair = c32899FeL.A00;
            if (pair == null || !((String) pair.first).equals(str)) {
                return;
            }
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) pair.second;
            C1E6.A0C(c32899FeL.A03, ED8.A00(interfaceC36341HOq, c32899FeL, 16), abstractC62992t9);
            c32899FeL.A00 = null;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("operation_id", this.A02);
    }
}
