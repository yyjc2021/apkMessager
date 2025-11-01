package p000X;

import android.content.Context;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;

/* loaded from: classes8.dex */
public final class KF0 implements InterfaceC44579Kyz {
    public final /* synthetic */ ViewOnClickListenerC37775HxG A00;

    public KF0(ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG) {
        this.A00 = viewOnClickListenerC37775HxG;
    }

    @Override // p000X.InterfaceC44579Kyz
    public void CNW() {
        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = this.A00;
        A53 a53 = (A53) C273418w.A0D(viewOnClickListenerC37775HxG.A0A);
        if (viewOnClickListenerC37775HxG.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "qr_code_read_failure");
    }

    @Override // p000X.InterfaceC44579Kyz
    public void CNX() {
        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = this.A00;
        A53 a53 = (A53) C273418w.A0D(viewOnClickListenerC37775HxG.A0A);
        if (viewOnClickListenerC37775HxG.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "qr_code_read_success");
    }

    @Override // p000X.InterfaceC44579Kyz
    public void Ccc() {
        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = this.A00;
        A53 a53 = (A53) C273418w.A0D(viewOnClickListenerC37775HxG.A0A);
        if (viewOnClickListenerC37775HxG.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "image_upload_failed");
        DialogC37896Hzm dialogC37896Hzm = viewOnClickListenerC37775HxG.A04;
        if (dialogC37896Hzm != null) {
            dialogC37896Hzm.hide();
        }
        if (viewOnClickListenerC37775HxG.A02 != null) {
            viewOnClickListenerC37775HxG.A07 = false;
            ViewOnClickListenerC37775HxG.A01(viewOnClickListenerC37775HxG);
        }
    }

    @Override // p000X.InterfaceC44579Kyz
    public void Cch() {
        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = this.A00;
        A53 a53 = (A53) C273418w.A0D(viewOnClickListenerC37775HxG.A0A);
        if (viewOnClickListenerC37775HxG.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "image_try_upload");
        Context contextRequireContext = viewOnClickListenerC37775HxG.requireContext();
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(contextRequireContext, AbstractC93754aD.A0Y(contextRequireContext).Ajy());
        viewOnClickListenerC37775HxG.A04 = dialogC37896Hzm;
        dialogC37896Hzm.A04(contextRequireContext.getString(2132035044));
        DialogC37896Hzm dialogC37896Hzm2 = viewOnClickListenerC37775HxG.A04;
        C24750yX.A0F(dialogC37896Hzm2);
        dialogC37896Hzm2.A05(true);
        DialogC37896Hzm dialogC37896Hzm3 = viewOnClickListenerC37775HxG.A04;
        C24750yX.A0F(dialogC37896Hzm3);
        dialogC37896Hzm3.A03 = 0;
        DialogC37896Hzm dialogC37896Hzm4 = viewOnClickListenerC37775HxG.A04;
        C24750yX.A0F(dialogC37896Hzm4);
        dialogC37896Hzm4.setCancelable(false);
        DialogC37896Hzm dialogC37896Hzm5 = viewOnClickListenerC37775HxG.A04;
        C24750yX.A0F(dialogC37896Hzm5);
        dialogC37896Hzm5.show();
        if (viewOnClickListenerC37775HxG.A02 != null) {
            viewOnClickListenerC37775HxG.A07 = false;
            ViewOnClickListenerC37775HxG.A01(viewOnClickListenerC37775HxG);
        }
    }

    @Override // p000X.InterfaceC44579Kyz
    public void Ccj() {
        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = this.A00;
        A53 a53 = (A53) C273418w.A0D(viewOnClickListenerC37775HxG.A0A);
        if (viewOnClickListenerC37775HxG.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "image_upload_success");
        DialogC37896Hzm dialogC37896Hzm = viewOnClickListenerC37775HxG.A04;
        if (dialogC37896Hzm != null) {
            dialogC37896Hzm.hide();
        }
        InterfaceC44114KrK interfaceC44114KrK = viewOnClickListenerC37775HxG.A05;
        if (interfaceC44114KrK != null) {
            AttachReceiptActivity.A1A((AttachReceiptActivity) interfaceC44114KrK);
        }
    }
}
