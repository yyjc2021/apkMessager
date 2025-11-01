package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ADv */
/* loaded from: classes5.dex */
public final class C21240ADv implements InterfaceC22216Aht {
    public final C273418w A00 = C273518x.A00(49288);
    public final C273418w A03 = AbstractC165607oQ.A0M();
    public final C273418w A01 = C273318u.A00(67617);
    public final C273418w A04 = C273318u.A00(67009);
    public final C273418w A02 = C273318u.A00(115552);

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsx = new GSX();
        gsx.A02 = FN2.A0Q.f1747id;
        gsx.A03 = 2132025723;
        gsx.A01 = AbstractC165617oR.A0D(this.A03).A04(EnumC34131dQ.A1B);
        gsx.A06 = AbstractC93724aA.A00(1160);
        gsx.A00 = C01872._name_removed__res_0x7f1802b7;
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Favorite sticker";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0Q;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(context, 0);
        C18Q.A0J(1, view, c0x0, interfaceC165037nE, interfaceC141096ir);
        AbstractC93764aE.A14(menuDialogItem, threadSummary, message);
        C24750yX.A0G(migColorScheme, 9);
        C273418w c273418wA01 = C273318u.A01(context, 67082);
        String str = message.A1w;
        if (str != null) {
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            ((N1d) C273418w.A0D(this.A04)).A01(fbUserSessionA08, new C21400ALg(0, context, view, c273418wA01, this, migColorScheme), C0RG.A00, str, threadSummary.A0i.A19());
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C18O.A1M(message, 1, capabilities);
        if (C2A7.A0c(message) && C2A7.A0D(message)) {
            ImmutableList immutableList = message.A10;
            if (((Attachment) immutableList.get(0)).A04 == EnumC55002cn.STICKER && !C5x9.A04(message.A1w)) {
                C273418w.A0G(this.A00);
                if (C114085Wt.A00(message.A1B) == null && capabilities.A00(3)) {
                    C273418w.A0G(this.A01);
                    C24750yX.A0G(String.valueOf(((Attachment) immutableList.get(0)).A03), 0);
                    if (!r1.equals("2191329907595522")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
