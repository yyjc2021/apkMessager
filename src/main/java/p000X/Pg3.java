package p000X;

import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01914;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pg3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pg3[] A01;
    public static final Pg3 A02;
    public static final Pg3 A03;
    public static final Pg3 A04;
    public static final Pg3 A05;
    public final int contentDescriptionId;
    public final int drawableId;
    public final int styleIndex;

    static {
        Pg3 pg3 = new Pg3("DYNAMIC_REVEAL", 0, 0, C01914.f3745x48c885e, 2132018799);
        A04 = pg3;
        Pg3 pg32 = new Pg3("TYPEWRITER", 1, 1, C01914.f3746x57f6a95d, 2132018802);
        A05 = pg32;
        Pg3 pg33 = new Pg3("CUBE_REVEAL", 2, 2, C01914.f3747x57f6a95e, 2132018798);
        A03 = pg33;
        Pg3 pg34 = new Pg3("CLOSED_CAPTIONS", 3, 3, C01892.camera_icon_set_close_caption_outline_36_white, 2132018797);
        A02 = pg34;
        Pg3[] pg3Arr = {pg3, pg32, pg33, pg34};
        A01 = pg3Arr;
        A00 = AbstractC269016z.A00(pg3Arr);
    }

    public Pg3(String str, int i, int i2, int i3, int i4) {
        this.styleIndex = i2;
        this.drawableId = i3;
        this.contentDescriptionId = i4;
    }

    public static Pg3 valueOf(String str) {
        return (Pg3) Enum.valueOf(Pg3.class, str);
    }

    public static Pg3[] values() {
        return (Pg3[]) A01.clone();
    }
}
