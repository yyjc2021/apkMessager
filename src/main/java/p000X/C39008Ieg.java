package p000X;

import android.content.Context;
import com.facebook.resources.p103ui.FbImageButton;

/* renamed from: X.Ieg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39008Ieg extends C9Ue {
    public final /* synthetic */ C41999JtV A00;

    public C39008Ieg(C41999JtV c41999JtV) {
        this.A00 = c41999JtV;
    }

    @Override // p000X.C9Ue
    public void A00() {
        C41999JtV c41999JtV = this.A00;
        Context context = c41999JtV.A03.getContext();
        if (((C41709JmE) c41999JtV.A0G.get()).A01()) {
            JXS jxs = c41999JtV.A0S;
            if (jxs != null) {
                jxs.A01(true);
                return;
            }
            return;
        }
        Integer num = c41999JtV.A0O.A03;
        int iIntValue = num != null ? num.intValue() : 2132022999;
        if (context != null) {
            C133746Pz c133746Pz = (C133746Pz) c41999JtV.A0L.get();
            Object[] objArr = {context.getString(2132018603)};
            C152387Av c152387Av = new C152387Av();
            c152387Av.A01 = iIntValue;
            c152387Av.A04 = objArr;
            c133746Pz.A01(c152387Av);
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C41999JtV c41999JtV = this.A00;
        JXS jxs = c41999JtV.A0S;
        if (jxs != null) {
            jxs.A01(false);
        }
        JXR jxr = c41999JtV.A0P;
        if (jxr != null) {
            jxr.A01();
        }
        FbImageButton fbImageButton = c41999JtV.A0X;
        if (fbImageButton != null) {
            fbImageButton.setVisibility(0);
        }
    }
}
