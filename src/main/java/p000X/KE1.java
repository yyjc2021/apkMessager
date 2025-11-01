package p000X;

import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.google.common.base.Objects;

/* loaded from: classes8.dex */
public final class KE1 implements InterfaceC89264Eg {
    public final /* synthetic */ C42026Ju5 A00;

    public KE1(C42026Ju5 c42026Ju5) {
        this.A00 = c42026Ju5;
    }

    @Override // p000X.InterfaceC89264Eg
    public void CaE(String str) {
        if (Objects.equal("main_icon_text_timeout_tag", str)) {
            C42026Ju5 c42026Ju5 = this.A00;
            C4GG it = c42026Ju5.A0e.iterator();
            while (it.hasNext()) {
                ((EditorToolsIcon) it.next()).A03.A00();
            }
            c42026Ju5.A0h = C0RG.A0C;
        }
    }
}
