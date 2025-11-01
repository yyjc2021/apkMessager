package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.GuB */
/* loaded from: classes7.dex */
public final class C35548GuB implements InterfaceC22216Aht {
    public C0M4 A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A0j);
        gsxA01.A03 = 2132025738;
        gsxA01.A01 = AbstractC165617oR.A0D(this.A06).A04(EnumC34131dQ.A2q);
        gsxA01.A04 = parcelable;
        gsxA01.A06 = AbstractC93724aA.A00(454);
        gsxA01.A00 = C01872._name_removed__res_0x7f1802b7;
        return new MenuDialogItem(gsxA01);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Save image";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0j;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        boolean zA0V = C24750yX.A0V(context, view);
        AbstractC22363AkO.A1V(c0x0, interfaceC165037nE, interfaceC141096ir, menuDialogItem, threadSummary);
        C18O.A1Q(message, 7, migColorScheme);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C273418w.A0G(this.A07);
        if (!((C138216dd) C273418w.A0D(this.A05)).A02()) {
            ECH.A1T(ECF.A10(this.A00), 2132029133);
            return zA0V;
        }
        C34360GJv.A00((C34360GJv) C273418w.A0D(this.A02), FN2.A0j);
        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) menuDialogItem.A04;
        InterfaceC165107nL interfaceC165107nLBBW = interfaceC165037nE.BBW();
        interfaceC165107nLBBW.AHe(((C138216dd) C273418w.A0D(this.A05)).A01(context), new FDR(context, fbUserSessionA08, imageAttachmentData, message, this, interfaceC165107nLBBW), AbstractC105624xc.A00);
        return zA0V;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0G(message, 1);
        if (z || !(parcelable instanceof ImageAttachmentData)) {
            return false;
        }
        C273418w.A0G(this.A05);
        return C138216dd.A00(parcelable, message);
    }
}
