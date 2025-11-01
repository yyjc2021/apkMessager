package p000X;

import android.content.Intent;
import android.content.res.Resources;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;

/* renamed from: X.KBw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42550KBw implements InterfaceC44574Kyu {
    public final /* synthetic */ J6S A00;

    public C42550KBw(J6S j6s) {
        this.A00 = j6s;
    }

    @Override // p000X.InterfaceC44574Kyu
    public void C49(Intent intent) {
    }

    @Override // p000X.InterfaceC44574Kyu
    public void C6X(Folder folder) throws Resources.NotFoundException {
        JMC jmc = this.A00.A06;
        if (jmc != null) {
            SwipeableMediaTrayContainerView.A02(folder, jmc.A00, true);
        }
    }

    @Override // p000X.InterfaceC44574Kyu
    public void CUH() {
        J6S j6s = this.A00;
        j6s.A09.setVisibility(4);
        AbstractC36436HSr.A1F(j6s.A08, EnumC34131dQ.A1w, AbstractC165617oR.A0D(j6s.A03));
    }

    @Override // p000X.InterfaceC44574Kyu
    public void onCancel() {
        J6S j6s = this.A00;
        j6s.A09.setVisibility(0);
        AbstractC36436HSr.A1F(j6s.A08, EnumC34131dQ.A1r, AbstractC165617oR.A0D(j6s.A03));
    }

    @Override // p000X.InterfaceC44574Kyu
    public void onDismiss() {
        J6S j6s = this.A00;
        j6s.A09.setVisibility(0);
        AbstractC36436HSr.A1F(j6s.A08, EnumC34131dQ.A1r, AbstractC165617oR.A0D(j6s.A03));
    }
}
