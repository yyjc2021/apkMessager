package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public class COD implements EAW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COD[] A01;
    public static final COD A02;
    public static final COD A03;
    public static final COD A04;
    public static final COD A05;
    public static final COD A06;
    public static final COD A07;
    public static final COD A08;
    public static final COD A09;
    public static final COD A0A;
    public static final COD A0B;
    public final EnumC34131dQ iconName;
    public final String promptTextForLogging;
    public final int stringRes;
    public final String type;

    static {
        COD cod = new COD(EnumC34131dQ.A5V, "REPHRASE", "REPHRASE", "rephrase", 0, 2132031618);
        A08 = cod;
        C25702C4z c25702C4z = new C25702C4z();
        A05 = c25702C4z;
        COD cod2 = new COD(EnumC34131dQ.A6Z, "SHORTEN", "SHORTER", "make shorter", 2, 2132033142);
        A0B = cod2;
        COD cod3 = new COD(EnumC34131dQ.A4N, "MAKE_SUPPORTIVE", "SUPPORTIVE", "make supportive", 3, 2132025051);
        A06 = cod3;
        COD cod4 = new COD(EnumC34131dQ.A38, "ADD_EMOJIS", "EMOJI", "add emoji", 4, 2132017963);
        A02 = cod4;
        COD cod5 = new COD(EnumC34131dQ.A4t, "PROOFREAD", "PROOFREAD", "fix grammar", 5, 2132031151);
        A07 = cod5;
        COD cod6 = new COD(EnumC34131dQ.A3E, "ADD_PUNS", "PUNS", "add puns", 6, 2132018002);
        A03 = cod6;
        COD cod7 = new COD(EnumC34131dQ.A36, "SARCASTIC", "SARCASTIC", "make sarcastic", 7, 2132032544);
        A0A = cod7;
        COD cod8 = new COD(EnumC34131dQ.A7m, "RESET", "reset", "revert", 8, 2132031707);
        A09 = cod8;
        C25701C4y c25701C4y = new C25701C4y();
        A04 = c25701C4y;
        COD[] codArr = {cod, c25702C4z, cod2, cod3, cod4, cod5, cod6, cod7, cod8, c25701C4y};
        A01 = codArr;
        A00 = AbstractC269016z.A00(codArr);
    }

    public COD(EnumC34131dQ enumC34131dQ, String str, String str2, String str3, int i, int i2) {
        this.stringRes = i2;
        this.iconName = enumC34131dQ;
        this.type = str2;
        this.promptTextForLogging = str3;
    }

    public static COD valueOf(String str) {
        return (COD) Enum.valueOf(COD.class, str);
    }

    public static COD[] values() {
        return (COD[]) A01.clone();
    }

    @Override // p000X.EAW
    public Drawable As6(Context context, C45761zk c45761zk) {
        C24750yX.A0G(c45761zk, 1);
        return c45761zk.A0A(this.iconName, 0);
    }

    @Override // p000X.EAW
    public String B7x(Context context) {
        if (this instanceof C25702C4z) {
            C24750yX.A0G(context, 0);
            return C18N.A0t(context, 2132025049);
        }
        if (this instanceof C25701C4y) {
            return "";
        }
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, this.stringRes);
    }

    @Override // p000X.EAW
    public String B7y() {
        return this.promptTextForLogging;
    }

    @Override // p000X.EAW
    public String BLV() {
        return this.type;
    }
}
