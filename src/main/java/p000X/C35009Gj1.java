package p000X;

import android.content.Context;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.productsrow.MessengerThreadSettingsProductsRow;
import com.facebook.messaging.sharedimage.SharedMedia;

/* renamed from: X.Gj1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35009Gj1 implements E7J {
    public final /* synthetic */ MessengerThreadSettingsProductsRow A00;

    public C35009Gj1(MessengerThreadSettingsProductsRow messengerThreadSettingsProductsRow) {
        this.A00 = messengerThreadSettingsProductsRow;
    }

    @Override // p000X.E7J
    public void BvH(SharedMedia sharedMedia) {
        MessengerThreadSettingsProductsRow messengerThreadSettingsProductsRow = this.A00;
        HTL htl = (HTL) C273418w.A0D(messengerThreadSettingsProductsRow.A04);
        Context context = messengerThreadSettingsProductsRow.A00;
        htl.A12(messengerThreadSettingsProductsRow.A05).A01(messengerThreadSettingsProductsRow.A01, FND.A23, "thread_settings_row");
        C183598kV.A01((C183598kV) C273418w.A0D(messengerThreadSettingsProductsRow.A02), HJH.A00);
        String str = sharedMedia.A06;
        if (str == null) {
            str = "";
        }
        C273418w.A0G(messengerThreadSettingsProductsRow.A03);
        C34276GFz.A00(context, C0RG.A0C, str);
    }
}
