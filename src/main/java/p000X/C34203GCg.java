package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;

/* renamed from: X.GCg */
/* loaded from: classes7.dex */
public final class C34203GCg {
    public C1Ae A00;
    public IgnoreMessagesDialogFragment A01;
    public C93784aG A02;
    public MigColorScheme A03;

    public static final void A00(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, C34203GCg c34203GCg, int i) {
        if (context != null) {
            MigColorScheme migColorScheme = c34203GCg.A03;
            C24750yX.A0I(context, migColorScheme);
            C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
            c23061AwO.A0M(2132026216);
            c23061AwO.A05(i);
            c23061AwO.A04();
            c23061AwO.A0D(onClickListener, 2132026215);
            c23061AwO.A08(onClickListener2);
            c23061AwO.A03();
        }
    }

    public final void A01(Context context, DialogInterface.OnClickListener onClickListener, boolean z, boolean z2) {
        int i;
        int i2 = z ? 2132019900 : 2132026199;
        if (z2) {
            i = 2132026200;
        } else {
            i = 2132026198;
            if (z) {
                i = 2132019899;
            }
        }
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(i2);
        c23061AwO.A05(i);
        c23061AwO.A0D(onClickListener, 2132026197);
        c23061AwO.A08(new GTN());
        c23061AwO.A03();
    }

    public final void A02(C0X0 c0x0, ThreadKey threadKey, EnumC32452FKu enumC32452FKu, HNL hnl, String str) {
        MuteNotificationsDialogFragment muteNotificationsDialogFragmentAM1 = ((C4HN) AbstractC93744aC.A0f(this.A00, 66318)).AM1(null, threadKey, FL9.A04, enumC32452FKu, this.A03, null, null, null);
        muteNotificationsDialogFragmentAM1.A0x(c0x0, str);
        if (hnl != null) {
            muteNotificationsDialogFragmentAM1.A06 = hnl;
        }
    }
}
