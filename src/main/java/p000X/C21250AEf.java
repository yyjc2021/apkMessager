package p000X;

import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;

/* renamed from: X.AEf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21250AEf implements E8Q {
    public final /* synthetic */ MenuDialogFragment A00;
    public final /* synthetic */ MenuDialogParams A01;

    public C21250AEf(MenuDialogFragment menuDialogFragment, MenuDialogParams menuDialogParams) {
        this.A00 = menuDialogFragment;
        this.A01 = menuDialogParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.E8Q
    public void CAI(int i, boolean z) {
        MenuDialogFragment menuDialogFragment = this.A00;
        InterfaceC21950Ad9 interfaceC21950Ad9 = menuDialogFragment.A02;
        if (interfaceC21950Ad9 != null) {
            MenuDialogParams menuDialogParams = this.A01;
            if (interfaceC21950Ad9.CEl((MenuDialogItem) menuDialogParams.A01.get(i), menuDialogParams.A02)) {
                menuDialogFragment.A10();
            }
        }
    }
}
