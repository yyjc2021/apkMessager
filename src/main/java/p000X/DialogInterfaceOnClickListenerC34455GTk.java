package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.Button;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.GTk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34455GTk implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C32823Fcq A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public DialogInterfaceOnClickListenerC34455GTk(C32823Fcq c32823Fcq, String str, String str2, String str3, String str4, List list, int i) {
        this.A01 = c32823Fcq;
        this.A06 = list;
        this.A00 = i;
        this.A02 = str;
        this.A03 = str2;
        this.A05 = str3;
        this.A04 = str4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2;
        C32823Fcq c32823Fcq = this.A01;
        int i3 = c32823Fcq.A00;
        if (i3 >= 0) {
            List list = this.A06;
            if (i3 < list.size()) {
                G4I g4i = c32823Fcq.A0B;
                C35511Gta c35511Gta = (C35511Gta) list.get(c32823Fcq.A00);
                ThreadKey threadKey = c32823Fcq.A08;
                EnumC28011By enumC28011By = c32823Fcq.A07;
                C24750yX.A0G(c35511Gta, 1);
                GRc.A01(g4i.A00, enumC28011By, threadKey, c35511Gta, g4i.A01, g4i.A02, g4i.A03, g4i.A04);
                C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) dialogInterface;
                Button button = dialogInterfaceC37358Hog.A00.A0K;
                Context context = c32823Fcq.A01;
                int i4 = this.A00;
                if (i4 == 2132034247) {
                    i2 = 2132028972;
                } else {
                    i2 = 2132028968;
                    if (i4 == 2132034248) {
                        i2 = 2132028959;
                    }
                }
                button.announceForAccessibility(context.getString(i2));
                String str = this.A02;
                if (str != null) {
                    C33727Fuc c33727Fuc = (C33727Fuc) C273418w.A0D(c32823Fcq.A06);
                    String str2 = this.A03;
                    int i5 = c32823Fcq.A00;
                    String str3 = this.A05;
                    String str4 = this.A04;
                    if (str4 == null) {
                        str4 = "";
                    }
                    AbstractC22357AkI.A0S(c33727Fuc.A00).A03(new CommunityMessagingLoggerModel(null, null, str, str2, threadKey != null ? C18O.A0g(threadKey) : null, null, str4, str3, "channel_level_mute_all_notif", "messenger", null, AbstractC33030Fii.A00(i5)));
                }
                dialogInterfaceC37358Hog.dismiss();
                return;
            }
        }
        dialogInterface.cancel();
    }
}
