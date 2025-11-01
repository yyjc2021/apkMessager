package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.environment.contextmenu.menuitem.forward.ForwardMenuItemExtraData;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.ADu */
/* loaded from: classes5.dex */
public final class C21239ADu implements InterfaceC22216Aht {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:29:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, Message message, C21239ADu c21239ADu, ForwardMenuItemExtraData forwardMenuItemExtraData) {
        GDE gde;
        NavigationTrigger navigationTriggerA00;
        String str = forwardMenuItemExtraData.A01;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        ImageAttachmentData imageAttachmentData = forwardMenuItemExtraData.A00;
        if (imageAttachmentData != null) {
            ImmutableList immutableList = message.A10;
            if (immutableList.isEmpty() || immutableList.size() != 1) {
                gde = (GDE) C273418w.A0D(c21239ADu.A02);
                navigationTriggerA00 = NavigationTrigger.A00(C51R.A5t, str);
            } else {
                gde = (GDE) C273418w.A0D(c21239ADu.A02);
                navigationTriggerA00 = NavigationTrigger.A00(C51R.A5t, str);
                imageAttachmentData = null;
            }
        }
        gde.A01(context, imageAttachmentData, message, navigationTriggerA00, false);
    }

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        ForwardMenuItemExtraData forwardMenuItemExtraData;
        if (parcelable instanceof ImageAttachmentData) {
            forwardMenuItemExtraData = new ForwardMenuItemExtraData();
            forwardMenuItemExtraData.A01 = str;
            forwardMenuItemExtraData.A00 = (ImageAttachmentData) parcelable;
        } else {
            forwardMenuItemExtraData = new ForwardMenuItemExtraData();
            forwardMenuItemExtraData.A01 = str;
        }
        GSX gsx = new GSX();
        gsx.A02 = FN2.A0R.f1747id;
        gsx.A03 = 2132025724;
        gsx.A01 = AbstractC165617oR.A0D(this.A03).A04(EnumC34131dQ.A3Y);
        gsx.A00 = C01872._name_removed__res_0x7f1802b7;
        gsx.A04 = forwardMenuItemExtraData;
        gsx.A06 = "forward";
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Forward";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0R;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(context, 0);
        C18Q.A0J(1, view, c0x0, interfaceC165037nE, interfaceC141096ir);
        AbstractC93764aE.A14(menuDialogItem, threadSummary, message);
        C24750yX.A0G(migColorScheme, 9);
        ((C34360GJv) C273418w.A0D(this.A01)).A01(FN2.A0R.name());
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        Message messageA00 = AbstractC157347Zq.A00(fbUserSessionA08, message, threadSummary);
        String str = message.A1f;
        if (C2A7.A0Y(message) && str != null) {
            AbstractC22555Ana.A02(((C120065lK) AbstractC272018e.A05(69108)).A00, null, str, 3L, 23L);
        }
        Parcelable parcelable = menuDialogItem.A04;
        C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.threadview.environment.contextmenu.menuitem.forward.ForwardMenuItemExtraData");
        ForwardMenuItemExtraData forwardMenuItemExtraData = (ForwardMenuItemExtraData) parcelable;
        C138716ed c138716ed = (C138716ed) AbstractC272018e.A05(68354);
        InterfaceC22304AjR interfaceC22304AjR = messageA00.A09;
        C118265hN c118265hNBG0 = interfaceC22304AjR != null ? interfaceC22304AjR.BG0() : null;
        if (!c138716ed.A02(fbUserSessionA08, c118265hNBG0)) {
            A00(context, messageA00, this, forwardMenuItemExtraData);
            return true;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        AbstractC203359ke.A00(c0x0, c118265hNBG0, threadSummary.A0i, new AEN(context, fbUserSessionA08, messageA00, this, forwardMenuItemExtraData));
        return true;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0I(context, message);
        C24750yX.A0G(capabilities, 4);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (z) {
            return false;
        }
        C178858aw c178858aw = (C178858aw) C273418w.A0D(this.A00);
        C24750yX.A0G(fbUserSessionA08, 0);
        if (!C178858aw.A00(c178858aw, message) || !capabilities.A00(103)) {
            return false;
        }
        ImmutableList immutableList = message.A10;
        C24750yX.A0C(immutableList);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        AbstractC272018e.A05(68344);
        C8V5 c8v5 = new C8V5(fbUserSessionA0K, context);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            EnumC55002cn enumC55002cn = ((Attachment) it.next()).A04;
            if (enumC55002cn == EnumC55002cn.IMAGE || enumC55002cn == EnumC55002cn.VIDEO) {
                return !c8v5.A00();
            }
        }
        return true;
    }
}
