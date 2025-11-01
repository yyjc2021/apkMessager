package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes6.dex */
public final class DBW implements DialogInterface.OnClickListener {
    public final /* synthetic */ ThreadCustomizationPickerFragment A00;
    public final /* synthetic */ MigColorScheme A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public DBW(ThreadCustomizationPickerFragment threadCustomizationPickerFragment, MigColorScheme migColorScheme, boolean z, boolean z2) {
        this.A00 = threadCustomizationPickerFragment;
        this.A01 = migColorScheme;
        this.A03 = z;
        this.A02 = z2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface == null) {
            throw AnonymousClass001.A0O();
        }
        dialogInterface.dismiss();
        C27596CyH c27596CyH = this.A00.A09;
        if (c27596CyH != null) {
            C56772gW c56772gW = new C56772gW();
            C56762gV c56762gV = InterfaceC56752gU.A00;
            MigColorScheme migColorScheme = this.A01;
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            c33291beA0Z.A01 = C18N.A0g();
            boolean zA1Z = AbstractC22362AkN.A1Z(c33291beA0Z, migColorScheme);
            ThreadThemeInfo threadThemeInfo = C56762gV.A00;
            c56772gW.A0T = zA1Z ? 1311083613590042L : 1445431836365195L;
            c56772gW.A0S = 1445431836365195L;
            c27596CyH.A01(new ThreadThemeInfo(c56772gW), "remove_theme_dialog", this.A03, this.A02);
        }
    }
}
