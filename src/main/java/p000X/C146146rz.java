package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.6rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146146rz extends C0JW {
    public static final C146146rz A0L;
    public final Drawable A00;
    public final C29V A01;
    public final Sticker A02;
    public final Emoji A03;
    public final Emoji A04;
    public final C5W0 A05;
    public final C201579hQ A06;
    public final C6s0 A07;
    public final Integer A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    static {
        C29V c29v = C29V.A09;
        Integer num = C0RG.A00;
        A0L = new C146146rz(null, c29v, null, null, null, null, null, new C6s0(num, 36.0f, EnumC45451zD.A06.A00(), EnumC45451zD.A03.A00()), num, null, null, null, false, false, false, false, false);
    }

    public C146146rz(Drawable drawable, C29V c29v, Sticker sticker, Emoji emoji, Emoji emoji2, C5W0 c5w0, C201579hQ c201579hQ, C6s0 c6s0, Integer num, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(num, 8);
        this.A0J = z;
        this.A0H = z2;
        this.A0D = str;
        this.A01 = c29v;
        this.A05 = c5w0;
        this.A08 = num;
        this.A0K = z3;
        this.A07 = c6s0;
        this.A0I = z4;
        this.A02 = sticker;
        this.A0E = str2;
        this.A04 = emoji;
        this.A00 = drawable;
        this.A0C = str3;
        this.A03 = emoji2;
        this.A0F = z5;
        this.A06 = c201579hQ;
        this.A09 = c5w0 != null ? c5w0.A06 : null;
        this.A0A = c5w0 != null ? c5w0.A07 : null;
        this.A0B = c5w0 != null ? c5w0.A09 : null;
        boolean z6 = true;
        if (!z && !z2 && !z4 && str == null && (c201579hQ == null || !c201579hQ.A04)) {
            z6 = false;
        }
        this.A0G = z6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C146146rz) {
                C146146rz c146146rz = (C146146rz) obj;
                if (this.A0J != c146146rz.A0J || this.A0H != c146146rz.A0H || !C24750yX.areEqual(this.A0D, c146146rz.A0D) || this.A01 != c146146rz.A01 || !C24750yX.areEqual(this.A05, c146146rz.A05) || this.A08 != c146146rz.A08 || this.A0K != c146146rz.A0K || !C24750yX.areEqual(this.A07, c146146rz.A07) || this.A0I != c146146rz.A0I || !C24750yX.areEqual(this.A02, c146146rz.A02) || !C24750yX.areEqual(this.A0E, c146146rz.A0E) || !C24750yX.areEqual(this.A04, c146146rz.A04) || !C24750yX.areEqual(this.A00, c146146rz.A00) || !C24750yX.areEqual(this.A0C, c146146rz.A0C) || !C24750yX.areEqual(this.A03, c146146rz.A03) || this.A0F != c146146rz.A0F || !C24750yX.areEqual(this.A06, c146146rz.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA03 = (AnonymousClass002.A03(this.A01, (AbstractC56782gY.A01(AbstractC93734aB.A06(this.A0J), this.A0H) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A05)) * 31 * 31 * 31;
        int iIntValue = this.A08.intValue();
        switch (iIntValue) {
            case 1:
                str = "SCROLL_TO_END";
                break;
            case 2:
                str = "SEND_HOTLIKE_ACTION";
                break;
            case 3:
                str = "OPEN_WWAI";
                break;
            default:
                str = "NONE";
                break;
        }
        return AbstractC56782gY.A01((((((((((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A07, AbstractC56782gY.A01((AbstractC93754aD.A05(str, iIntValue, iA03) + AbstractC56782gY.A00()) * 31, this.A0K)), this.A0I) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0E)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A0C)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A0F) + AbstractC93734aB.A02(this.A06);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C146146rz() {
        C29V c29v = C29V.A09;
        Integer num = C0RG.A00;
        this(null, c29v, null, null, null, null, null, new C6s0(num, 36.0f, EnumC45451zD.A06.A00(), EnumC45451zD.A03.A00()), num, null, null, null, false, false, false, false, false);
    }
}
