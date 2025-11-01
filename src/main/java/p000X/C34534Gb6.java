package p000X;

import android.view.MenuItem;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.orca.R;
import java.util.List;

/* renamed from: X.Gb6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34534Gb6 implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f1804$t;
    public final Object A00;
    public final Object A01;

    public C34534Gb6(Object obj, Object obj2, int i) {
        this.f1804$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.f1804$t;
        int itemId = menuItem.getItemId();
        if (i != 0) {
            if (itemId != R.id._name_removed__res_0x7f0b0068) {
                return false;
            }
            C32135EzZ c32135EzZ = (C32135EzZ) this.A01;
            List list = C44C.A0J;
            C30467EOr c30467EOr = c32135EzZ.A06;
            MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) this.A00;
            Fu9 fu9 = c30467EOr.A05;
            if (fu9 == null || messengerAccountInfo == null) {
                return true;
            }
            fu9.A00.A1e(messengerAccountInfo);
            return true;
        }
        if (itemId != R.id._name_removed__res_0x7f0b0069) {
            return false;
        }
        C32136Eza c32136Eza = (C32136Eza) this.A01;
        List list2 = C44C.A0J;
        C30467EOr c30467EOr2 = c32136Eza.A08;
        MessengerAccountInfo messengerAccountInfo2 = (MessengerAccountInfo) this.A00;
        Fu9 fu92 = c30467EOr2.A05;
        if (fu92 == null || messengerAccountInfo2 == null) {
            return true;
        }
        F4O.A0E(fu92.A00, messengerAccountInfo2);
        return true;
    }
}
