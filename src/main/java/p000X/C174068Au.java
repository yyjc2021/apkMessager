package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.8Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174068Au implements InterfaceC22026AeO {
    public String A00;
    public String A01;
    public C08Q A02;

    @Override // p000X.InterfaceC22026AeO
    public void CCt(Sticker sticker, C82W c82w) {
        C08Q c08q;
        String str = this.A01;
        if (str == null || (c08q = this.A02) == null) {
            return;
        }
        String str2 = this.A00;
        if (str2 == null) {
            str2 = "";
        }
        c08q.invoke(str2, str, C18N.A0g(), null);
    }
}
