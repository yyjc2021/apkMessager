package com.facebook.messaging.publicchats.messageaspage.components;

import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.A8B;
import p000X.AnonymousClass001;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C202879jp;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.CAa;

/* loaded from: classes5.dex */
public final class JoinAsPageForUnjoinedChannelBottomsheet extends MigNuxBottomSheet {
    public static final C202879jp A06 = new C202879jp();
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public final C273418w A05 = C273518x.A00(69438);
    public final C273418w A04 = C273518x.A00(68126);

    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    public BW5 A1e() {
        String str;
        String string = getString(2132024525);
        String str2 = this.A02;
        if (str2 == null) {
            str = "pageName";
        } else {
            String str3 = this.A01;
            if (str3 != null) {
                String string2 = getString(2132024524, str2, str3);
                CAa cAa = new CAa(null, null, null, this.A03);
                String string3 = getString(2132024527);
                C24750yX.A0C(string3);
                return new BW5(new BT7(A8B.A00(this, 25), A8B.A00(this, 26), string3, getString(2132024521)), cAa, string2, null, string, null, true, true);
            }
            str = "channelName";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-1182834427);
        super.onCreate(bundle);
        String string = requireArguments().getString("page_name");
        if (string != null) {
            this.A02 = string;
            String string2 = requireArguments().getString("channel_name_key");
            if (string2 != null) {
                this.A01 = string2;
                this.A03 = requireArguments().getString("thread_image_url_key");
                this.A00 = requireArguments().getLong("thread_id");
                C0DX.A08(-700093280, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1900936298;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1073271778;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str2 = this.A02;
        if (str2 == null) {
            str = "pageName";
        } else {
            bundle.putString("page_name", str2);
            String str3 = this.A01;
            if (str3 != null) {
                bundle.putString("channel_name_key", str3);
                bundle.putString("thread_image_url_key", this.A03);
                bundle.putLong("thread_id", this.A00);
                return;
            }
            str = "channelName";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
