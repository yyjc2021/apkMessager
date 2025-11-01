package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.GuC */
/* loaded from: classes7.dex */
public final class C35549GuC implements InterfaceC22216Aht {
    public C0M4 A00;
    public C0M4 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A0m);
        gsxA01.A03 = 2132025739;
        gsxA01.A01 = C01892.msgr_menu_download;
        gsxA01.A04 = parcelable;
        return GSX.A00(gsxA01, AbstractC93724aA.A00(455));
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Save video";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0m;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        boolean zA0V = C24750yX.A0V(context, view);
        AbstractC22363AkO.A1V(c0x0, interfaceC165037nE, interfaceC141096ir, menuDialogItem, threadSummary);
        C18O.A1Q(message, 7, migColorScheme);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C273418w.A0G(this.A07);
        if (!((C138216dd) C273418w.A0D(this.A06)).A02()) {
            ECH.A1T(ECF.A10(this.A01), 2132029133);
            return zA0V;
        }
        InterfaceC165107nL interfaceC165107nLBBW = interfaceC165037nE.BBW();
        C137946dB c137946dB = (C137946dB) AbstractC165617oR.A0m(this.A02, fbUserSessionA08, 49369);
        interfaceC165107nLBBW.AHe(((C138216dd) C273418w.A0D(this.A06)).A01(context), new FDS(context, c0x0, fbUserSessionA08, menuDialogItem, message, this, interfaceC165107nLBBW, c137946dB), AbstractC105624xc.A00);
        return zA0V;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0G(message, 1);
        if (z || !(parcelable instanceof VideoAttachmentData)) {
            return false;
        }
        C273418w.A0G(this.A06);
        return C138216dd.A00(parcelable, message);
    }
}
