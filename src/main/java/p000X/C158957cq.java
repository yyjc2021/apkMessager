package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7cq */
/* loaded from: classes4.dex */
public final class C158957cq implements InterfaceC22216Aht {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public InterfaceC164577mQ A03;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        C24750yX.A0I(context, message);
        GSX gsx = new GSX();
        gsx.A02 = FN2.A0V.f1747id;
        gsx.A06 = "view_photo";
        gsx.A05 = context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120073, ((C83343tv) C273418w.A0D(this.A01)).A08(message));
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Image view fullscreen";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0V;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(message, 7);
        this.A03.Cfh(message);
        return true;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0G(message, 1);
        return z && C82883ss.A00((C82883ss) C273418w.A0D(this.A02), message) == C4DA.PHOTOS && !((C83343tv) C273418w.A0D(this.A01)).A0G(message);
    }
}
