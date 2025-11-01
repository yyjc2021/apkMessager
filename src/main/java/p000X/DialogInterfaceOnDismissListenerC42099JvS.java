package p000X;

import android.app.Dialog;
import android.content.DialogInterface;
import com.facebook.rapidreporting.model.DialogStateData;
import java.util.Map;

/* renamed from: X.JvS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42099JvS implements DialogInterface.OnDismissListener {
    public Dialog A00;
    public DialogStateData A01;
    public C41800Jnn A02;

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogStateData dialogStateData = this.A01;
        if (dialogStateData != null) {
            dialogStateData.A05 = "dismiss";
            EnumC39839Ivk enumC39839Ivk = dialogStateData.A04;
            Map map = AbstractC40571JJm.A00;
            if (enumC39839Ivk == EnumC39839Ivk.FRX_NT_PROMPT) {
                this.A02.A06(EnumC39839Ivk.DISMISSED);
                return;
            }
        }
        this.A02.A03();
    }
}
