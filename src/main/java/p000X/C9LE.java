package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.9LE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LE extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public List A03;
    public Function2 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        int i = 0;
        for (Object obj : this.A02) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            InterfaceC22216Aht interfaceC22216Aht = (InterfaceC22216Aht) obj;
            MenuDialogItem menuDialogItem = (MenuDialogItem) this.A03.get(i);
            MigColorScheme migColorScheme = this.A01;
            Function2 function2 = this.A04;
            C18Q.A0J(1, interfaceC22216Aht, menuDialogItem, migColorScheme, function2);
            C195649Kl c195649Kl = new C195649Kl();
            c195649Kl.A01 = interfaceC22216Aht;
            c195649Kl.A00 = menuDialogItem;
            c195649Kl.A02 = migColorScheme;
            c195649Kl.A03 = function2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c195649Kl);
            i = i2;
        }
        return C2H5.A0V(c41681s6A0I, c2h4A0V);
    }
}
