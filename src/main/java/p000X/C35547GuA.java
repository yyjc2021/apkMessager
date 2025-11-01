package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GuA */
/* loaded from: classes7.dex */
public final class C35547GuA implements InterfaceC22216Aht {
    public C0M4 A00;
    public C0M4 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        C24750yX.A0G(context, 0);
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A0p);
        gsxA01.A05 = AbstractC93744aC.A0l(context.getResources(), ECG.A0w(context.getResources()), 2132025743);
        gsxA01.A01 = C01892.msgr_menu_share_fb;
        gsxA01.A00 = 0;
        gsxA01.A04 = parcelable;
        return GSX.A00(gsxA01, "share_image");
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Share image";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0p;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        AbstractC93754aD.A1L(context, interfaceC165037nE);
        C18O.A1P(menuDialogItem, 5, message);
        if (!((C138216dd) this.A00.get()).A02()) {
            ECH.A1T(ECF.A10(this.A01), 2132029133);
            return true;
        }
        C34360GJv.A00((C34360GJv) C273418w.A0D(this.A04), FN2.A0p);
        Parcelable parcelable = menuDialogItem.A04;
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) parcelable;
        InterfaceC165107nL interfaceC165107nLBBW = interfaceC165037nE.BBW();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C137366cA c137366cA = (C137366cA) C273418w.A0D(this.A05);
        CallerContext callerContextA0C = CallerContext.A0C("ShareImageMenuItem", "photo_save_temp_thread_view");
        C273418w.A0G(this.A05);
        RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
        C24750yX.A0G(imageAttachmentData, 0);
        String str = imageAttachmentData.A0C;
        PhotoToDownload photoToDownload = str != null ? new PhotoToDownload(null, null, str, null) : null;
        C24750yX.A0G(fbUserSessionA08, 0);
        C24750yX.A0G(interfaceC165107nLBBW, 4);
        DownloadPhotosParams downloadPhotosParams = new DownloadPhotosParams(photoToDownload != null ? ImmutableList.m411of((Object) photoToDownload) : null, C0RG.A01, false, true);
        SettableFuture settableFutureA0f = C18N.A0f();
        interfaceC165107nLBBW.AHe(C137366cA.A05, new C197729Uk(context, fbUserSessionA08, null, callerContextA0C, c137366cA, downloadPhotosParams, settableFutureA0f), AbstractC105624xc.A00);
        C273418w.A0J(this.A06, ED8.A00(this, context, 66), settableFutureA0f);
        return true;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        return false;
    }
}
