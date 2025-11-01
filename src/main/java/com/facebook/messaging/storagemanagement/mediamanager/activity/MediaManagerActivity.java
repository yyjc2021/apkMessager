package com.facebook.messaging.storagemanagement.mediamanager.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26516Cep;
import p000X.AbstractC93744aC;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23324B3t;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27606CyT;
import p000X.EnumC25947CKt;

/* loaded from: classes6.dex */
public final class MediaManagerActivity extends FbFragmentActivity {
    public C27606CyT A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Long lValueOf;
        Long lValueOf2;
        super.A31(bundle);
        C27606CyT c27606CyT = (C27606CyT) C272118f.A01(82306);
        this.A00 = c27606CyT;
        String string = null;
        if (c27606CyT != null) {
            A2g();
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 1);
            C0M4 c0m4 = c27606CyT.A05.A00;
            long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(589040014);
            Long lValueOf3 = Long.valueOf(jGenerateNewFlowId);
            c27606CyT.A04 = lValueOf3;
            if (lValueOf3 != null) {
                AbstractC22359AkK.A1R(AbstractC22355AkG.A0b(c0m4), AbstractC26516Cep.A00(num), jGenerateNewFlowId);
            }
            setContentView(C01932._name_removed__res_0x7f1e03d5);
            EnumC25947CKt enumC25947CKt = EnumC25947CKt.A02;
            Bundle bundleA0B = AbstractC22356AkH.A0B(this);
            if (bundleA0B != null) {
                Object parcelable = bundleA0B.getParcelable("sort_order_key");
                if (parcelable != null) {
                    enumC25947CKt = (EnumC25947CKt) parcelable;
                }
                lValueOf = Long.valueOf(bundleA0B.getLong("size_threshold_key", 0L));
                lValueOf2 = Long.valueOf(bundleA0B.getLong("thread_pk_key", -1L));
                string = bundleA0B.getString("thread_name_key", null);
            } else {
                lValueOf = null;
                lValueOf2 = null;
            }
            C27606CyT c27606CyT2 = this.A00;
            if (c27606CyT2 != null) {
                A2g();
                c27606CyT2.A00("MEDIA_MANAGER_IMPRESSION");
                String str = (lValueOf2 == null || lValueOf2.longValue() != -1) ? "THREAD_LIST" : "MEDIA_THUMBNAIL";
                C27606CyT c27606CyT3 = this.A00;
                if (c27606CyT3 != null) {
                    A2g();
                    Long l = c27606CyT3.A04;
                    if (l != null) {
                        AbstractC93744aC.A0O(c27606CyT3.A05).flowAnnotate(l.longValue(), "ENTRY_POINT", str);
                    }
                    C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                    C23324B3t c23324B3t = new C23324B3t();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putSerializable("sort_order_key", enumC25947CKt);
                    if (lValueOf != null) {
                        bundleA0G.putLong("size_threshold_key", lValueOf.longValue());
                    }
                    if (lValueOf2 != null) {
                        bundleA0G.putLong("thread_pk_key", lValueOf2.longValue());
                    }
                    if (string != null) {
                        bundleA0G.putString("thread_name_key", string);
                    }
                    c23324B3t.setArguments(bundleA0G);
                    c0a7A0F.A0O(c23324B3t, R.id._name_removed__res_0x7f0b0d80);
                    c0a7A0F.A06();
                    return;
                }
            }
        }
        C24750yX.A0O("mediaManagerLogger");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(1649077419);
        super.onDestroy();
        C27606CyT c27606CyT = this.A00;
        if (c27606CyT == null) {
            C24750yX.A0O("mediaManagerLogger");
            throw C0RU.createAndThrow();
        }
        A2g();
        Long l = c27606CyT.A04;
        if (l != null) {
            AbstractC22360AkL.A1A(c27606CyT.A05, l.longValue());
        }
        c27606CyT.A00 = 0;
        c27606CyT.A01 = 0;
        c27606CyT.A02 = 0L;
        C0DX.A07(-334976038, iA00);
    }
}
