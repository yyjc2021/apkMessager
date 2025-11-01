package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6sM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146306sM implements EAP {
    public C6Hx A00;
    public InterfaceC44541KyN A01;

    public final C6Hx A00() {
        C6Hx c6Hx = this.A00;
        if (c6Hx != null) {
            return c6Hx;
        }
        C24750yX.A0O("mediaPreviewDialogManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAP
    public void AOl() {
        if (this.A00 == null || this.A01 == null) {
            return;
        }
        A00().A03();
        InterfaceC44541KyN interfaceC44541KyN = this.A01;
        if (interfaceC44541KyN != null) {
            interfaceC44541KyN.BSV();
        } else {
            C24750yX.A0O("composerCallback");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.EAP
    public boolean BaG() {
        Dialog dialog;
        return (this.A00 == null || (dialog = A00().A04) == null || !dialog.isShowing()) ? false : true;
    }

    @Override // p000X.EAP
    public void BdH(Context context, C0X0 c0x0, InterfaceC22548AnS interfaceC22548AnS, InterfaceC44541KyN interfaceC44541KyN, MessengerExternalMediaResource messengerExternalMediaResource, Function0 function0) {
        C18P.A1I(messengerExternalMediaResource, interfaceC22548AnS);
        C24750yX.A0G(interfaceC44541KyN, 4);
        this.A00 = ((HTL) AbstractC272018e.A05(145)).A1R(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900b7));
        this.A01 = interfaceC44541KyN;
        A00().A02 = 48;
        A00().A00 = 0.0f;
        A00().A03 = 100;
        A00().A01 = interfaceC22548AnS.CsH(C0RG.A0u);
        MediaResource mediaResource = messengerExternalMediaResource.A02;
        if (mediaResource != null) {
            C2F8 c2f8A01 = C2F8.A01(C0C4.A04(C24750yX.A03(mediaResource.A0G)));
            C2CA c2ca = new C2CA();
            c2ca.A08 = true;
            c2f8A01.A04 = new C2C8(c2ca);
            C6Hx.A00(context, null, c2f8A01.A04(), A00());
            ColorDrawable colorDrawable = new ColorDrawable(interfaceC22548AnS.CsH(C0RG.A0A));
            InterfaceC44541KyN interfaceC44541KyN2 = this.A01;
            if (interfaceC44541KyN2 == null) {
                C24750yX.A0O("composerCallback");
                throw C0RU.createAndThrow();
            }
            interfaceC44541KyN2.DAO(colorDrawable);
        }
        AbstractC93754aD.A13(context);
        GSX gsx = new GSX();
        gsx.A05 = context.getString(2132023244);
        gsx.A02 = 1;
        MenuDialogItem menuDialogItem = new MenuDialogItem(gsx);
        C1518378o c1518378o = new C1518378o();
        c1518378o.A04 = true;
        c1518378o.A02 = context.getString(2132023245);
        c1518378o.A03.add(menuDialogItem);
        MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
        menuDialogFragmentA06.A00 = 0.0f;
        menuDialogFragmentA06.A01 = new DialogInterfaceOnDismissListenerC42102JvV(this, 0);
        menuDialogFragmentA06.A02 = new KBY(this, function0);
        menuDialogFragmentA06.A0x(c0x0, "gif_menu_dialog");
    }
}
