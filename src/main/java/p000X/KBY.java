package p000X;

import com.facebook.messaging.dialog.MenuDialogItem;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KBY implements InterfaceC21950Ad9 {
    public final /* synthetic */ C146306sM A00;
    public final /* synthetic */ Function0 A01;

    public KBY(C146306sM c146306sM, Function0 function0) {
        this.A00 = c146306sM;
        this.A01 = function0;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        C24750yX.A0G(menuDialogItem, 0);
        C146306sM c146306sM = this.A00;
        InterfaceC44541KyN interfaceC44541KyN = c146306sM.A01;
        if (interfaceC44541KyN != null) {
            interfaceC44541KyN.AOm();
            if (menuDialogItem.A02 != 1) {
                return false;
            }
            this.A01.invoke();
            c146306sM.A00().A03();
            InterfaceC44541KyN interfaceC44541KyN2 = c146306sM.A01;
            if (interfaceC44541KyN2 != null) {
                interfaceC44541KyN2.BSV();
                return true;
            }
        }
        C24750yX.A0O("composerCallback");
        throw C0RU.createAndThrow();
    }
}
