package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.picker.model.SimplePickerScreenFetcherParams;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nwm implements InterfaceC50519OWn {
    public InterfaceC76673fl A00;
    public InterfaceC12750aj A01;

    @Override // p000X.InterfaceC50519OWn
    public void ABg(MZG mzg, AbstractC48678NGv abstractC48678NGv) {
    }

    @Override // p000X.InterfaceC50519OWn
    public /* bridge */ /* synthetic */ void Bo0(Intent intent, FbUserSession fbUserSession, PickerRunTimeData pickerRunTimeData, int i, int i2) {
        SimplePickerRunTimeData simplePickerRunTimeData = (SimplePickerRunTimeData) pickerRunTimeData;
        if (i != 101) {
            if (i != 102 || i2 != -1) {
                return;
            }
        } else if (i2 != -1 || intent == null) {
            return;
        }
        AbstractC46957MYb abstractC46957MYb = (AbstractC46957MYb) this.A01.get();
        if (intent != null) {
            SimplePickerScreenFetcherParams simplePickerScreenFetcherParams = new SimplePickerScreenFetcherParams();
            simplePickerScreenFetcherParams.forceFetchData = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC46957MYb.A01(simplePickerScreenFetcherParams, MLF.SHIPPING_ADDRESSES, simplePickerRunTimeData, ((SimpleMailingAddress) ((MailingAddress) intent.getParcelableExtra("shipping_address"))).mId);
            return;
        }
        SimplePickerScreenFetcherParams simplePickerScreenFetcherParams2 = new SimplePickerScreenFetcherParams();
        simplePickerScreenFetcherParams2.forceFetchData = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C47818Mol c47818Mol = abstractC46957MYb.A00;
        PickerRunTimeData pickerRunTimeDataA00 = abstractC46957MYb.A00(simplePickerRunTimeData.A00, simplePickerRunTimeData.A01, simplePickerScreenFetcherParams2, simplePickerRunTimeData.A03);
        C45149LTd c45149LTd = c47818Mol.A00;
        c45149LTd.A0A = pickerRunTimeDataA00;
        c45149LTd.A04.DC6(c45149LTd.A0J, pickerRunTimeDataA00);
    }
}
