package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptIntentHandlerActivity;

/* renamed from: X.KEz */
/* loaded from: classes8.dex */
public final class C42630KEz implements InterfaceC44579Kyz {
    public final /* synthetic */ AttachReceiptIntentHandlerActivity A00;

    public C42630KEz(AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity) {
        this.A00 = attachReceiptIntentHandlerActivity;
    }

    @Override // p000X.InterfaceC44579Kyz
    public void CNW() {
        AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity = this.A00;
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL, "qr_code_read_failure");
    }

    @Override // p000X.InterfaceC44579Kyz
    public void CNX() {
        AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity = this.A00;
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL, "qr_code_read_success");
    }

    @Override // p000X.InterfaceC44579Kyz
    public void Ccc() {
        AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity = this.A00;
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL, "image_upload_failed");
        DialogC37896Hzm dialogC37896Hzm = attachReceiptIntentHandlerActivity.A01;
        if (dialogC37896Hzm != null) {
            dialogC37896Hzm.hide();
        }
        if (attachReceiptIntentHandlerActivity.A02 == null) {
            throw AnonymousClass001.A0O();
        }
        MigColorScheme migColorSchemeA0Y = attachReceiptIntentHandlerActivity.A03;
        if (migColorSchemeA0Y == null) {
            migColorSchemeA0Y = AbstractC93754aD.A0Y(attachReceiptIntentHandlerActivity);
        }
        attachReceiptIntentHandlerActivity.A03 = migColorSchemeA0Y;
        C24750yX.A0I(attachReceiptIntentHandlerActivity, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(attachReceiptIntentHandlerActivity, migColorSchemeA0Y);
        c23061AwO.A0M(2132035020);
        c23061AwO.A05(2132023214);
        c23061AwO.A0D(null, 2132029486);
        c23061AwO.A0H(new DialogInterfaceOnDismissListenerC42103JvW(attachReceiptIntentHandlerActivity, 7));
        c23061AwO.A03();
    }

    @Override // p000X.InterfaceC44579Kyz
    public void Cch() {
        AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity = this.A00;
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL, "image_try_upload");
        MigColorScheme migColorSchemeA0Y = attachReceiptIntentHandlerActivity.A03;
        if (migColorSchemeA0Y == null) {
            migColorSchemeA0Y = AbstractC93754aD.A0Y(attachReceiptIntentHandlerActivity);
        }
        attachReceiptIntentHandlerActivity.A03 = migColorSchemeA0Y;
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(attachReceiptIntentHandlerActivity, migColorSchemeA0Y.Ajy());
        attachReceiptIntentHandlerActivity.A01 = dialogC37896Hzm;
        dialogC37896Hzm.A04(attachReceiptIntentHandlerActivity.getString(2132035044));
        DialogC37896Hzm dialogC37896Hzm2 = attachReceiptIntentHandlerActivity.A01;
        if (dialogC37896Hzm2 != null) {
            dialogC37896Hzm2.A05(true);
        }
        DialogC37896Hzm dialogC37896Hzm3 = attachReceiptIntentHandlerActivity.A01;
        if (dialogC37896Hzm3 != null) {
            dialogC37896Hzm3.A03 = 0;
            dialogC37896Hzm3.setCancelable(false);
        }
        DialogC37896Hzm dialogC37896Hzm4 = attachReceiptIntentHandlerActivity.A01;
        if (dialogC37896Hzm4 != null) {
            dialogC37896Hzm4.setOnCancelListener(new Jv5(attachReceiptIntentHandlerActivity, 1));
        }
        DialogC37896Hzm dialogC37896Hzm5 = attachReceiptIntentHandlerActivity.A01;
        if (dialogC37896Hzm5 != null) {
            dialogC37896Hzm5.show();
        }
    }

    @Override // p000X.InterfaceC44579Kyz
    public void Ccj() {
        AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity = this.A00;
        A53 a53 = (A53) C273418w.A0D(attachReceiptIntentHandlerActivity.A07);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL, "image_upload_success");
        DialogC37896Hzm dialogC37896Hzm = attachReceiptIntentHandlerActivity.A01;
        if (dialogC37896Hzm != null) {
            dialogC37896Hzm.hide();
        }
        AttachReceiptIntentHandlerActivity.A1A(attachReceiptIntentHandlerActivity);
    }
}
