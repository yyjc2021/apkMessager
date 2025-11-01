package p000X;

import com.facebook.payments.picker.model.PickerRunTimeData;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class Nx4 implements OUT {
    public final C0M4 A00 = AbstractC44814L6t.A0I();

    @Override // p000X.OUT
    public /* bridge */ /* synthetic */ ImmutableList B3Z(PickerRunTimeData pickerRunTimeData) {
        boolean zA04 = NOr.A04(this.A00);
        MLF mlf = MLF.SHIPPING_ADDRESSES;
        return zA04 ? ImmutableList.m411of((Object) mlf) : ImmutableList.m412of((Object) mlf, (Object) MLF.SHIPPING_SECURITY_MESSAGE);
    }
}
