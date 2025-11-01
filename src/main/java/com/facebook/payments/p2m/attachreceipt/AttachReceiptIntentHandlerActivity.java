package com.facebook.payments.p2m.attachreceipt;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity;
import java.util.Map;
import p000X.A53;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41695Jlw;
import p000X.C42630KEz;
import p000X.C93784aG;
import p000X.DialogC37896Hzm;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.EnumC39891Iwa;

/* loaded from: classes8.dex */
public final class AttachReceiptIntentHandlerActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public DialogC37896Hzm A01;
    public C93784aG A02;
    public MigColorScheme A03;
    public C41695Jlw A04;
    public String A05;
    public String A06;
    public final C273418w A07 = C273518x.A00(132004);

    public static final void A1A(AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity) {
        if (attachReceiptIntentHandlerActivity.isFinishing()) {
            return;
        }
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL;
        Map map = a53.A02;
        A53.A01(a53, (Long) map.get(enumC39891Iwa), null, null);
        map.remove(enumC39891Iwa);
        attachReceiptIntentHandlerActivity.finish();
    }

    public static final void A1B(AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity) {
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 != null) {
            EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL;
            a53.A04(enumC39891Iwa, "XMA_CTA_CLICK");
            String str = attachReceiptIntentHandlerActivity.A05;
            if (str != null) {
                ((A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07)).A05(enumC39891Iwa, "invoice_id", str);
            }
            String str2 = attachReceiptIntentHandlerActivity.A06;
            if (str2 != null) {
                ((A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07)).A05(enumC39891Iwa, "seller_id", str2);
            }
            A53 a532 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
            if (attachReceiptIntentHandlerActivity.A00 != null) {
                a532.A03(enumC39891Iwa, "photo_picker_opened");
                C18O.A0M().A0A(attachReceiptIntentHandlerActivity, C18N.A0E(attachReceiptIntentHandlerActivity, AttachReceiptPhotoPickerActivity.class), 1);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        this.A02 = AbstractC22358AkJ.A0l();
        this.A05 = getIntent().getStringExtra("invoice_id");
        this.A06 = getIntent().getStringExtra("page_id");
        String str = this.A05;
        if (str == null || str.length() == 0) {
            return;
        }
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (!C18N.A1X(C1CO.A08(), 36313059432929813L)) {
            A1B(this);
            return;
        }
        if (this.A02 == null) {
            throw AnonymousClass001.A0O();
        }
        MigColorScheme migColorSchemeA0Y = this.A03;
        if (migColorSchemeA0Y == null) {
            migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
        }
        this.A03 = migColorSchemeA0Y;
        C24750yX.A0I(this, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(this, migColorSchemeA0Y);
        c23061AwO.A0M(2132035039);
        c23061AwO.A05(2132035038);
        c23061AwO.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(this, 24), 2132035040);
        c23061AwO.A0B(DialogInterfaceOnClickListenerC42096JvP.A00(this, 25), 2132035041);
        c23061AwO.A0K(false);
        c23061AwO.A03();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            A53 a53 = (A53) C273418w.A0D(this.A07);
            if (this.A00 != null) {
                EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL;
                a53.A03(enumC39891Iwa, "photo_picker_closed");
                if (i2 == -1) {
                    if (intent == null) {
                        return;
                    }
                    String stringExtra = intent.getStringExtra("selected_photo_uri");
                    if (stringExtra != null && stringExtra.length() != 0) {
                        A53 a532 = (A53) C273418w.A0D(this.A07);
                        if (this.A00 != null) {
                            a532.A03(enumC39891Iwa, "image_selected");
                            String str = this.A05;
                            if (str != null && str.length() != 0) {
                                try {
                                    Uri uriA0F = AbstractC93734aB.A0F(stringExtra);
                                    C41695Jlw c41695Jlw = this.A04;
                                    if (c41695Jlw == null) {
                                        c41695Jlw = (C41695Jlw) AbstractC272018e.A07(this, 115144);
                                    }
                                    this.A04 = c41695Jlw;
                                    FbUserSession fbUserSession = this.A00;
                                    if (fbUserSession == null) {
                                        C24750yX.A0O("fbUserSession");
                                        throw C0RU.createAndThrow();
                                    }
                                    c41695Jlw.A02(this, uriA0F, fbUserSession, new C42630KEz(this), str);
                                    return;
                                } catch (SecurityException e) {
                                    C18960nH.A0H("AttachReceiptIntentHandlerActivity", "Cannot parse image uri", e);
                                    A1A(this);
                                    return;
                                }
                            }
                        }
                    }
                }
                A1A(this);
                return;
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }
}
