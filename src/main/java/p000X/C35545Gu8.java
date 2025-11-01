package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Gu8 */
/* loaded from: classes7.dex */
public final class C35545Gu8 implements InterfaceC22216Aht {
    public int A00;
    public FTM A01;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        C24750yX.A0G(context, 0);
        FTM ftm = this.A01;
        MenuDialogItem menuDialogItemAK5 = ftm.A00.A00.AK5(parcelable, this.A00);
        if (menuDialogItemAK5 != null) {
            return menuDialogItemAK5;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        FTM ftm = this.A01;
        String strAci = ftm.A00.A00.Aci(this.A00);
        if (strAci != null) {
            return strAci;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        FN2 fn2 = (FN2) AbstractC93744aC.A0h(FN2.A00, this.A00);
        if (fn2 != null) {
            return fn2;
        }
        throw new IllegalArgumentException();
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0I(context, view);
        AbstractC22363AkO.A1V(c0x0, interfaceC165037nE, interfaceC141096ir, menuDialogItem, threadSummary);
        C18O.A1Q(message, 7, migColorScheme);
        FTM ftm = this.A01;
        return ftm.A00.A00.Buy(context, view, c0x0, menuDialogItem, threadSummary, interfaceC141096ir, interfaceC165037nE, this.A00);
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        return true;
    }
}
