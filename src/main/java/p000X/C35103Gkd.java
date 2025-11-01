package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.saved.server.UpdateSavedStateParams;
import com.google.common.base.Absent;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gkd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35103Gkd implements InterfaceC21950Ad9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ GKU A03;
    public final /* synthetic */ C181488gO A04;
    public final /* synthetic */ C135486Wt A05;
    public final /* synthetic */ EnumC93794aH A06;

    public C35103Gkd(Context context, C0X0 c0x0, FbUserSession fbUserSession, GKU gku, C181488gO c181488gO, C135486Wt c135486Wt, EnumC93794aH enumC93794aH) {
        this.A03 = gku;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A05 = c135486Wt;
        this.A04 = c181488gO;
        this.A06 = enumC93794aH;
    }

    @Override // p000X.InterfaceC21950Ad9
    public boolean CEl(MenuDialogItem menuDialogItem, Object obj) throws NumberFormatException {
        String str;
        String str2;
        Message message;
        String str3;
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            Uri uriFromParts = (Uri) bundle.getParcelable("messageLinkUri");
            CharSequence charSequence = bundle.getCharSequence("messageLinkText", "");
            Preconditions.checkNotNull(charSequence);
            GKU gku = this.A03;
            FbUserSession fbUserSession = this.A02;
            Context context = this.A00;
            C181488gO c181488gO = this.A04;
            EnumC93794aH enumC93794aH = this.A06;
            if (uriFromParts != null) {
                int i = menuDialogItem.A02;
                if (i == 12) {
                    Message message2 = c181488gO.A03;
                    if (message2 == null || (str = message2.A1f) == null) {
                        return true;
                    }
                    C133746Pz c133746Pz = (C133746Pz) C28231Dh.A01(gku.A00, 49494);
                    C34325GIg c34325GIg = (C34325GIg) gku.A09.get();
                    C30640EYz c30640EYz = new C30640EYz(gku, c133746Pz, 3);
                    String strA00 = AbstractC165597oP.A00(178);
                    FLO flo = FLO.SAVE;
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    Absent absent = Absent.INSTANCE;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Present present = new Present(str);
                    UpdateSavedStateParams updateSavedStateParams = new UpdateSavedStateParams();
                    updateSavedStateParams.A04 = absent;
                    updateSavedStateParams.A03 = absent;
                    updateSavedStateParams.A01 = absent;
                    updateSavedStateParams.A06 = absent;
                    updateSavedStateParams.A00 = flo;
                    updateSavedStateParams.A09 = "native_messenger_message";
                    updateSavedStateParams.A08 = strA00;
                    updateSavedStateParams.A07 = immutableListM410of;
                    updateSavedStateParams.A05 = absent;
                    updateSavedStateParams.A02 = present;
                    Bundle bundleA07 = ECG.A07();
                    bundleA07.putParcelable("update_saved_state_params", updateSavedStateParams);
                    C1EZ c1ezA00 = C1ER.A00(C1EO.A01(bundleA07, fbUserSession, C34325GIg.A03, (BlueServiceOperationFactory) c34325GIg.A00.get(), "update_saved_state", 0, -338739647), true);
                    C5LB c5lb = (C5LB) c34325GIg.A02.get();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("task_key_update_item_saved_state");
                    c5lb.A08(c30640EYz, AnonymousClass001.A0b(updateSavedStateParams.A03, sbA0k), new HGB(c1ezA00, 4));
                    AbstractC165617oR.A1T(c133746Pz, 2132025950);
                    return true;
                }
                switch (i) {
                    case 0:
                        Object systemService = context.getSystemService("clipboard");
                        Preconditions.checkNotNull(systemService);
                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Link", charSequence));
                        break;
                    case 1:
                        message = c181488gO.A03;
                        GKU.A01(context, uriFromParts, fbUserSession, message, gku, enumC93794aH, str3);
                        break;
                    case 2:
                        C273418w c273418w = C140926iV.A0Q;
                        message = null;
                        if (EnumC32458FLa.A00.A00(uriFromParts) == EnumC32458FLa.A0C && (uriFromParts = Uri.fromParts("sms", uriFromParts.getSchemeSpecificPart(), null)) != null) {
                            str3 = null;
                            GKU.A01(context, uriFromParts, fbUserSession, message, gku, enumC93794aH, str3);
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                    case 5:
                        message = c181488gO.A03;
                        ThreadSummary threadSummary = c181488gO.A05;
                        str3 = threadSummary != null ? threadSummary.A1s : null;
                        GKU.A01(context, uriFromParts, fbUserSession, message, gku, enumC93794aH, str3);
                        break;
                    case 6:
                        str2 = "phone";
                        String string = charSequence.toString();
                        Intent intentA08 = AnonymousClass001.A08("android.intent.action.INSERT_OR_EDIT");
                        intentA08.putExtra(str2, string);
                        intentA08.setType("vnd.android.cursor.item/contact");
                        C09a.A00().A06().A0B(context, intentA08);
                        break;
                    case 7:
                        str2 = "email";
                        String string2 = charSequence.toString();
                        Intent intentA082 = AnonymousClass001.A08("android.intent.action.INSERT_OR_EDIT");
                        intentA082.putExtra(str2, string2);
                        intentA082.setType("vnd.android.cursor.item/contact");
                        C09a.A00().A06().A0B(context, intentA082);
                        break;
                }
                return true;
            }
        }
        return false;
    }
}
