package p000X;

import android.content.DialogInterface;
import android.widget.Button;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.quickpromotion.plugins.quickpromotionbottomsheet.threadviewbottomsheet.ThreadviewBottomSheetImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DDM implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f1164$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public DDM(int i, Object obj, Object obj2, Object obj3) {
        this.f1164$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    public static void A00(DDM ddm) {
        ((DialogInterfaceC37358Hog) ddm.A01).A00.A0K.setTextColor(((MigColorScheme) ddm.A00).B98());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        C22724AqU c22724AqUA0S;
        CO8 co8;
        String str;
        String str2;
        String str3;
        String str4;
        switch (this.f1164$t) {
            case 0:
                A00(this);
                B65 b65 = (B65) this.A02;
                c22724AqUA0S = b65.A02;
                if (c22724AqUA0S != null) {
                    if (b65.A00 != null) {
                        co8 = null;
                        str = "reset_invite_link_confirmation";
                        str2 = "chat_reset_invite_link_confirmation_rendered";
                        str4 = "invite_link_settings";
                        c22724AqUA0S.A02(new CommunityMessagingLoggerModel(co8, co8, co8, co8, co8, co8, co8, str, str2, str4, co8, co8));
                        return;
                    }
                    str3 = "fbUserSession";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                str3 = "cmLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 1:
                A00(this);
                B4O b4o = (B4O) this.A02;
                c22724AqUA0S = b4o.A03;
                if (c22724AqUA0S != null) {
                    if (b4o.A00 != null) {
                        co8 = null;
                        str = "reset_invite_link_confirmation";
                        str2 = "community_reset_invite_link_confirmation_rendered";
                        str4 = "invite_link_settings";
                        c22724AqUA0S.A02(new CommunityMessagingLoggerModel(co8, co8, co8, co8, co8, co8, co8, str, str2, str4, co8, co8));
                        return;
                    }
                    str3 = "fbUserSession";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                str3 = "cmLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 2:
                C22724AqU c22724AqU = (C22724AqU) this.A00;
                C24669BjW c24669BjW = (C24669BjW) this.A02;
                c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_unpin_for_everyone_confirmation_rendered", null, null, null));
                ((DialogInterfaceC37358Hog) this.A01).A00.A0K.setTextColor(c24669BjW.A04.B98());
                return;
            case 3:
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) this.A00;
                Button button = dialogInterfaceC37358Hog.A00.A0K;
                if (button != null) {
                    button.setOnClickListener(new ViewOnClickListenerC34508Gag(this.A01, this.A02, 19));
                }
                Button button2 = dialogInterfaceC37358Hog.A00.A0I;
                if (button2 != null) {
                    button2.setOnClickListener(new ViewOnClickListenerC34510Gai(this.A02, 41));
                }
                Button button3 = dialogInterfaceC37358Hog.A00.A0J;
                if (button3 != null) {
                    button3.setOnClickListener(new ViewOnClickListenerC34508Gag(this.A01, this.A02, 20));
                    return;
                }
                return;
            case 4:
                A00(this);
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) this.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                c22724AqUA0S = AbstractC22357AkI.A0S(qrCodeBottomSheetFragment.A0A);
                ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
                str4 = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "chat_qr_code" : "community_qr_code";
                str2 = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "chat_reset_qr_code_confirmation_rendered" : "community_reset_qr_code_confirmation_rendered";
                co8 = null;
                str = "reset_qr_link_confirmation";
                c22724AqUA0S.A02(new CommunityMessagingLoggerModel(co8, co8, co8, co8, co8, co8, co8, str, str2, str4, co8, co8));
                return;
            case 5:
                ((C30185ECc) this.A00).A0E(((ThreadviewBottomSheetImplementation) this.A02).A00, AbstractC165607oQ.A12(((ThreadSummary) this.A01).A0i));
                return;
            default:
                return;
        }
    }
}
