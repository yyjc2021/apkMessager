package p000X;

import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JWn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40884JWn {
    public Sticker A00 = null;
    public Integer A01;
    public boolean A02;
    public final Sticker A03;

    public C40884JWn(Sticker sticker, Integer num) {
        this.A01 = num;
        this.A03 = sticker;
    }

    @NeverInline
    public final Sticker A00() {
        return this.A02 ? this.A00 : this.A03;
    }
}
