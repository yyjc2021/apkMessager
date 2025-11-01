package p000X;

import android.view.View;
import com.facebook.messaging.media.folder.Folder;
import java.util.List;

/* renamed from: X.JzH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42198JzH implements View.OnClickListener {
    public final /* synthetic */ AbstractC37605Hte A00;

    public ViewOnClickListenerC42198JzH(AbstractC37605Hte abstractC37605Hte) {
        this.A00 = abstractC37605Hte;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1163711741);
        AbstractC37605Hte abstractC37605Hte = this.A00;
        List list = C44C.A0J;
        JM5 jm5 = abstractC37605Hte.A01;
        if (jm5 != null) {
            Folder folder = abstractC37605Hte.A00;
            InterfaceC44522Ky4 interfaceC44522Ky4 = jm5.A00.A07;
            if (folder != null) {
                if (interfaceC44522Ky4 != null) {
                    interfaceC44522Ky4.C6X(folder);
                }
            } else if (interfaceC44522Ky4 != null) {
                interfaceC44522Ky4.Box();
            }
        }
        C0DX.A0B(-2032414089, iA05);
    }
}
