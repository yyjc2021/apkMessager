package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.GuD */
/* loaded from: classes7.dex */
public final class C35550GuD implements InterfaceC22216Aht {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C0K4 A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    @Override // p000X.InterfaceC22216Aht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        int i;
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (!this.A08) {
            this.A07.getValue();
            i = C18N.A1X(C1CO.A0A(fbUserSessionA08), 36320811847271291L) ? 2132021112 : 2132025715;
        }
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A03);
        gsxA01.A04 = parcelable;
        gsxA01.A03 = i;
        GSX.A03(EnumC34131dQ.A5f, AbstractC165617oR.A0D(this.A02), gsxA01);
        return GSX.A00(gsxA01, AbstractC93724aA.A00(930));
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Add to album";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A03;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        String str;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0j(1, view, c0x0, interfaceC165037nE);
        C24750yX.A0G(interfaceC141096ir, 4);
        AbstractC93764aE.A14(menuDialogItem, threadSummary, message);
        C24750yX.A0G(migColorScheme, 9);
        C34360GJv.A00((C34360GJv) C273418w.A0D(this.A01), FN2.A03);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null || (str = message.A1f) == null) {
            return false;
        }
        C36193HIv c36193HIv = new C36193HIv(c0x0, menuDialogItem, threadKey, this, str, 4);
        if (C2A7.A0t(message)) {
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null && (c118285hPA11 = c118275hOA0y.A11()) != null) {
                String strA0q = c118285hPA11.A0q();
                String strA0t = c118285hPA11.A0t(-815576439);
                if (strA0t != null && strA0q != null) {
                    AbstractC26508Ceh.A00(context, c0x0, new SharedAlbumArgs(threadKey, C0RG.A01, strA0q, Long.parseLong(strA0t)), false, false);
                    return true;
                }
            }
        } else {
            C27647CzI c27647CzI = (C27647CzI) C273418w.A0D(this.A03);
            Parcelable parcelable = menuDialogItem.A04;
            if (parcelable == null) {
                throw AnonymousClass001.A0O();
            }
            c27647CzI.A01(context, parcelable, c0x0, threadKey, "MESSAGE_ACTION", c36193HIv, C36206HJi.A00);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006c  */
    @Override // p000X.InterfaceC22216Aht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C2A9 c2a9A04;
        C24750yX.A0I(context, message);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (z || (c2a9A04 = message.A04()) == C2A9.A0M || c2a9A04 == C2A9.A0A || C2A7.A0E(message)) {
            return false;
        }
        if (!(parcelable instanceof ImageAttachmentData) && (!(parcelable instanceof ImageAttachmentDataList) || ((ImageAttachmentDataList) parcelable).A00())) {
            if (parcelable instanceof VideoAttachmentData) {
                AbstractC22360AkL.A1B(this.A06, fbUserSessionA08);
                if (!C18N.A1X(C1CO.A08(), 36320811846157167L)) {
                    if (!C2A7.A0t(message)) {
                        return false;
                    }
                }
            }
        }
        C32869Fdh c32869Fdh = (C32869Fdh) C273418w.A0D(this.A06);
        ThreadKey threadKey = message.A0V;
        if (!c32869Fdh.A00(fbUserSessionA08, threadKey, threadSummary)) {
            return false;
        }
        if (threadKey != null) {
            C22470AmA.A00(EnumC26024CNy.MESSAGE_CONTEXT_MENU, EnumC26018CNs.MESSAGE_ACTION, threadKey, (C22470AmA) C273418w.A0D(this.A05), "impression", 0, 0L);
        }
        return true;
    }
}
