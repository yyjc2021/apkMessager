package p000X;

import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.shipping.optionpicker.ShippingOptionPickerScreenConfig;
import com.google.common.collect.ImmutableList;

@Deprecated
/* renamed from: X.Nwz */
/* loaded from: classes9.dex */
public final class C49752Nwz implements OUS {
    public final C1D3 A00 = AbstractC36440HSv.A0J();

    @Override // p000X.OUS
    public /* bridge */ /* synthetic */ ImmutableList BBM(PickerRunTimeData pickerRunTimeData, ImmutableList immutableList) {
        SimplePickerRunTimeData simplePickerRunTimeData = (SimplePickerRunTimeData) pickerRunTimeData;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            MLE mle = (MLE) it.next();
            if (mle.ordinal() != 0) {
                throw AnonymousClass002.A05(mle, "Unhandled section type ", AnonymousClass001.A0k());
            }
            this.A00.A04();
            C4GG it2 = ((ShippingOptionPickerScreenConfig) simplePickerRunTimeData.A01).A01.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("getCurrencyAmount");
            }
            builderA0x.add((Object) new NxO());
        }
        return builderA0x.build();
    }
}
