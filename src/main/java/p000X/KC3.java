package p000X;

import android.content.Intent;
import com.facebook.messaging.media.folder.Folder;

/* loaded from: classes8.dex */
public final class KC3 implements InterfaceC44522Ky4 {
    public final /* synthetic */ C42553KBz A00;

    public KC3(C42553KBz c42553KBz) {
        this.A00 = c42553KBz;
    }

    @Override // p000X.InterfaceC44522Ky4
    public void Box() {
        C42553KBz c42553KBz = this.A00;
        InterfaceC44574Kyu interfaceC44574Kyu = c42553KBz.A06;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.C6X(null);
        }
        DialogC39082Ift dialogC39082Ift = c42553KBz.A04;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            return;
        }
        c42553KBz.A04.dismiss();
    }

    @Override // p000X.InterfaceC44522Ky4
    public void C49(Intent intent) {
        C42553KBz c42553KBz = this.A00;
        InterfaceC44574Kyu interfaceC44574Kyu = c42553KBz.A06;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.C49(intent);
        }
        DialogC39082Ift dialogC39082Ift = c42553KBz.A04;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            return;
        }
        c42553KBz.A04.dismiss();
    }

    @Override // p000X.InterfaceC44522Ky4
    public void C6X(Folder folder) {
        C42553KBz c42553KBz = this.A00;
        InterfaceC44574Kyu interfaceC44574Kyu = c42553KBz.A06;
        if (interfaceC44574Kyu != null) {
            interfaceC44574Kyu.C6X(folder);
        }
        DialogC39082Ift dialogC39082Ift = c42553KBz.A04;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            return;
        }
        c42553KBz.A04.dismiss();
    }
}
