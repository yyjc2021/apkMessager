package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.80g */
/* loaded from: classes5.dex */
public final class C1718480g {
    public final C273418w A00 = C273318u.A00(69266);

    public final long A00(Sticker sticker) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        Long lA00 = C139276fd.A00(sticker.A01);
        long jLongValue = lA00 != null ? lA00.longValue() : Long.MAX_VALUE;
        c0m4A0I.get();
        Long lA002 = C139276fd.A00(sticker.A08);
        return Math.min(lA002 != null ? lA002.longValue() : Long.MAX_VALUE, jLongValue);
    }
}
