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
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ADx */
/* loaded from: classes5.dex */
public final class C21242ADx implements InterfaceC22216Aht {
    public final C273418w A02 = AbstractC165607oQ.A0M();
    public final C273418w A01 = C273318u.A00(100646);
    public final C273418w A03 = C273318u.A00(68007);
    public final C273418w A00 = C273518x.A00(32879);
    public final C273418w A04 = C273518x.A00(3);

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsx = new GSX();
        gsx.A02 = FN2.A05.f1747id;
        gsx.A04 = parcelable;
        gsx.A03 = 2132020849;
        gsx.A01 = AbstractC165617oR.A0D(this.A02).A04(EnumC34131dQ.A7I);
        gsx.A00 = C01872._name_removed__res_0x7f1802b7;
        gsx.A06 = AbstractC22351AkC.A00(49);
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Add to Story";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A05;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        MediaResource mediaResourceA01;
        C18O.A1P(context, 0, message);
        ((C34360GJv) C273418w.A0D(this.A01)).A01(FN2.A05.name());
        AbstractC93754aD.A13(context);
        C0M4 c0m4 = this.A00.A00;
        ImmutableList immutableListA0E = ((C83343tv) c0m4.get()).A0E(message);
        C24750yX.A0C(immutableListA0E);
        VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) c0m4.get()).A0C(message);
        if (!immutableListA0E.isEmpty()) {
            mediaResourceA01 = AbstractC157557aE.A00((ImageAttachmentData) AbstractC93744aC.A0g(immutableListA0E, 0), message);
        } else {
            if (videoAttachmentDataA0C == null) {
                return false;
            }
            mediaResourceA01 = AbstractC157557aE.A01(videoAttachmentDataA0C, message);
        }
        if (mediaResourceA01 == null) {
            return false;
        }
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = C6HV.A0x;
        builder.A0D = C6HY.A02;
        builder.A0G = mediaResourceA01;
        builder.A0A = C6HZ.A05;
        AbstractC93754aD.A0c(this.A04).A0B(context, MontageComposerActivity.A1A(context, builder.A00(), NavigationTrigger.A03("messenger_montage_in_thread_broadcast_flow")));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003a  */
    @Override // p000X.InterfaceC22216Aht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C2A9 c2a9A04;
        boolean zA0U = C24750yX.A0U(context, message);
        if (z || (c2a9A04 = message.A04()) == C2A9.A0M || c2a9A04 == C2A9.A0A) {
            return zA0U;
        }
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (C2A7.A0E(message) || parcelable == null) {
            return zA0U;
        }
        if (!(parcelable instanceof ImageAttachmentData)) {
            if (parcelable instanceof VideoAttachmentData) {
                AbstractC165617oR.A19(this.A03, fbUserSessionA08, zA0U ? 1 : 0);
                if (!C18N.A1X(C1CO.A03(), 72340937325615282L)) {
                    if (!(parcelable instanceof ImageAttachmentDataList) || ((ImageAttachmentDataList) parcelable).A00()) {
                        return zA0U;
                    }
                }
            }
        }
        C273418w.A0G(this.A03);
        return C18N.A1X(C1CO.A05(fbUserSessionA08), 72340937325418671L);
    }
}
