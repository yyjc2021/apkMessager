package p000X;

import android.text.Spannable;

/* renamed from: X.KHe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42686KHe implements InterfaceC44351KvE {
    public final /* synthetic */ C41681s6 A00;

    public C42686KHe(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC44351KvE
    public void CHW(CharSequence charSequence) {
        C89744Gn c89744Gn;
        C41681s6 c41681s6 = this.A00;
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null && (c89744Gn = ((C38693IVi) c1gb).A0P) != null) {
            String string = charSequence.toString();
            C26741Cio c26741Cio = new C26741Cio();
            c26741Cio.A00 = string;
            c89744Gn.A00(c26741Cio);
        }
        if (charSequence instanceof Spannable) {
            charSequence = charSequence.toString();
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(charSequence), "updateState:SearchEditText.updateStoredTextValue");
        }
    }
}
