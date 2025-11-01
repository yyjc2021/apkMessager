package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25968CLo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25968CLo[] A01;
    public static final EnumC25968CLo A02;
    public static final EnumC25968CLo A03;
    public static final EnumC25968CLo A04 = new EnumC25968CLo(CAZ.A00(COA.A0k, null), "SEND_MESSAGE_SECTION", 0, 2132032864, 2132032863, 2132032861, 2132032862);
    public static final EnumC25968CLo A05 = new EnumC25968CLo(CAZ.A00(COA.A0f, null), "SEND_PHOTOS_SECTION", 1, 2132032873, 2132032872, 2132032870, 2132032871);
    public final int buttonTitle;
    public final int footer;
    public final AbstractC26053CPw imageData;
    public final int subtitle;
    public final int title;

    static {
        COA coa = COA.A0h;
        A03 = new EnumC25968CLo(CAZ.A00(coa, null), "CREATE_PROMPT_SECTION", 2, 2132021146, 2132021145, 2132021142, 2132021143);
        A02 = new EnumC25968CLo(CAZ.A00(coa, null), "CREATE_POLL_SECTION", 3, 2132021146, 2132021145, 2132021144, 2132021143);
        EnumC25968CLo[] enumC25968CLoArr = {A04, A05, A03, A02, new EnumC25968CLo(CAZ.A00(COA.A0C, null), "SHARE_CHANNEL_SECTION", 4, 2132032978, 2132032977, 2132032975, 2132032976)};
        A01 = enumC25968CLoArr;
        A00 = AbstractC269016z.A00(enumC25968CLoArr);
    }

    public EnumC25968CLo(AbstractC26053CPw abstractC26053CPw, String str, int i, int i2, int i3, int i4, int i5) {
        this.title = i2;
        this.subtitle = i3;
        this.buttonTitle = i4;
        this.footer = i5;
        this.imageData = abstractC26053CPw;
    }

    public static EnumC25968CLo valueOf(String str) {
        return (EnumC25968CLo) Enum.valueOf(EnumC25968CLo.class, str);
    }

    public static EnumC25968CLo[] values() {
        return (EnumC25968CLo[]) A01.clone();
    }
}
