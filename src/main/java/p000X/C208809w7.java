package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.9w7 */
/* loaded from: classes5.dex */
public final class C208809w7 {
    public final C139276fd A00 = (C139276fd) AbstractC272018e.A05(69266);

    public final String A00(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        C1BN.A0A();
        C139276fd c139276fd = this.A00;
        if (c139276fd.A06(sticker) != null) {
            return "lottie";
        }
        if (c139276fd.A03(sticker) != null || c139276fd.A04(sticker) != null) {
            return "webp";
        }
        if (c139276fd.A09(sticker) == null && c139276fd.A0A(sticker) == null) {
            return null;
        }
        return "png";
    }
}
