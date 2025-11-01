package p000X;

import com.facebook.stickers.model.Sticker;
import java.util.Set;

/* loaded from: classes8.dex */
public final class J7X {
    public InterfaceC44608KzS A00;
    public C37489Hrk A01;
    public C5VY A02;
    public String A03;
    public Set A04;

    public final void A00(int i) {
        C40884JWn c40884JWn;
        Sticker stickerA00;
        String str;
        InterfaceC44608KzS interfaceC44608KzS = this.A00;
        if (interfaceC44608KzS != null) {
            C37489Hrk c37489Hrk = this.A01;
            if (i < 0 || i >= c37489Hrk.getItemCount() || (c40884JWn = (C40884JWn) AbstractC36437HSs.A10(c37489Hrk, i)) == null || (stickerA00 = c40884JWn.A00()) == null || (str = stickerA00.A0D) == null || str.length() == 0) {
                return;
            }
            Set set = this.A04;
            if (set.contains(str)) {
                return;
            }
            C5VY c5vy = this.A02;
            if (c5vy == null) {
                c5vy = C5VY.A0E;
            }
            interfaceC44608KzS.CWd(stickerA00, c5vy, this.A03, i, false);
            set.add(str);
        }
    }
}
