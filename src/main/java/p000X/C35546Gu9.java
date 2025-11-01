package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Gu9 */
/* loaded from: classes7.dex */
public final class C35546Gu9 implements InterfaceC22216Aht {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC163727kv A04;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A0y);
        gsxA01.A03 = 2132025753;
        gsxA01.A01 = AbstractC165617oR.A0D(this.A03).A04(EnumC34131dQ.A35);
        gsxA01.A06 = "view_pack";
        gsxA01.A00 = C01872._name_removed__res_0x7f1802b7;
        return new MenuDialogItem(gsxA01);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: View sticker pack";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0y;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(message, 7);
        C34360GJv.A00((C34360GJv) C273418w.A0D(this.A02), FN2.A0y);
        this.A04.DKQ(message.A1w);
        return true;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        AbstractC22360AkL.A1N(message, capabilities);
        if (!C2A7.A0c(message) || C2A7.A0S(message) || C5x9.A04(message.A1w)) {
            return false;
        }
        C273418w.A0G(this.A01);
        return C114085Wt.A00(message.A1B) == null && capabilities.A00(3);
    }
}
