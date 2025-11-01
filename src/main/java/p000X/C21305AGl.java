package p000X;

import android.content.Context;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.AGl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21305AGl implements InterfaceC22026AeO {
    public C178178Zh A00;
    public C181488gO A01;

    @Override // p000X.InterfaceC22026AeO
    public void CCt(Sticker sticker, C82W c82w) {
        C41681s6 c41681s6;
        String string;
        C178178Zh c178178Zh = this.A00;
        if (c178178Zh == null || this.A01 == null) {
            return;
        }
        String str = c82w.A05 == null ? sticker.A0E : null;
        if (c178178Zh.A02 == null || (c41681s6 = c178178Zh.A00) == null) {
            return;
        }
        if (str == null || str.length() == 0) {
            Context context = c41681s6.A0C;
            if (context == null) {
                return;
            } else {
                string = context.getString(2132023216);
            }
        } else {
            Context context2 = c41681s6.A0C;
            if (context2 == null) {
                return;
            } else {
                string = C18O.A0f(context2, str, 2132033521);
            }
        }
        if (string != null) {
            InterfaceC21982Adf interfaceC21982Adf = c178178Zh.A01;
            if (interfaceC21982Adf != null) {
                interfaceC21982Adf.CcS(sticker, string);
            }
            InterfaceC21982Adf interfaceC21982Adf2 = c178178Zh.A02;
            if (interfaceC21982Adf2 != null) {
                interfaceC21982Adf2.CcS(sticker, string);
            }
        }
    }
}
