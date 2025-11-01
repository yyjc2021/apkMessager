package p000X;

import android.net.Uri;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.7uy */
/* loaded from: classes5.dex */
public final class C168867uy {
    public final C273418w A00 = C273318u.A00(67870);
    public final C273418w A01 = C273318u.A00(69266);

    /* JADX WARN: Removed duplicated region for block: B:35:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C03R A00(Sticker sticker) {
        Uri uriA09;
        boolean zA0g = C18N.A0g();
        if (sticker == null) {
            uriA09 = null;
        } else if (!C18N.A1X(C273418w.A09(this.A00), 36320339400343798L) || sticker.A01 == null) {
            C0M4 c0m4 = this.A01.A00;
            uriA09 = ((C139276fd) c0m4.get()).A09(sticker);
            if (uriA09 == null) {
                uriA09 = ((C139276fd) c0m4.get()).A0A(sticker);
            }
        } else {
            C0M4 c0m42 = this.A01.A00;
            uriA09 = ((C139276fd) c0m42.get()).A03(sticker);
            if (uriA09 != null || (uriA09 = ((C139276fd) c0m42.get()).A04(sticker)) != null) {
                zA0g = true;
            }
        }
        return C18N.A17(uriA09, zA0g);
    }
}
