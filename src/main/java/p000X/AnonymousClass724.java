package p000X;

import com.facebook.orca.R;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.724, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass724 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass724[] A01;
    public static final AnonymousClass724 A02;
    public static final AnonymousClass724 A03;
    public static final AnonymousClass724 A04;
    public static final AnonymousClass724 A05;
    public final int itemId;

    static {
        AnonymousClass724 anonymousClass724 = new AnonymousClass724("WRITE_WITH_AI", 0, R.id._name_removed__res_0x7f0b18b3);
        A05 = anonymousClass724;
        AnonymousClass724 anonymousClass7242 = new AnonymousClass724("RICH_TEXT_BOLD", 1, R.id._name_removed__res_0x7f0b131d);
        A02 = anonymousClass7242;
        AnonymousClass724 anonymousClass7243 = new AnonymousClass724("RICH_TEXT_ITALIC", 2, R.id._name_removed__res_0x7f0b131e);
        A03 = anonymousClass7243;
        AnonymousClass724 anonymousClass7244 = new AnonymousClass724("RICH_TEXT_STRIKETHROUGH", 3, R.id._name_removed__res_0x7f0b131f);
        A04 = anonymousClass7244;
        AnonymousClass724[] anonymousClass724Arr = {anonymousClass724, anonymousClass7242, anonymousClass7243, anonymousClass7244};
        A01 = anonymousClass724Arr;
        A00 = AbstractC269016z.A00(anonymousClass724Arr);
    }

    public AnonymousClass724(String str, int i, int i2) {
        this.itemId = i2;
    }

    public static AnonymousClass724 valueOf(String str) {
        return (AnonymousClass724) Enum.valueOf(AnonymousClass724.class, str);
    }

    public static AnonymousClass724[] values() {
        return (AnonymousClass724[]) A01.clone();
    }
}
