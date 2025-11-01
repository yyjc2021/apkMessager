package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A02' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.OiJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC50999OiJ {
    public static final /* synthetic */ EnumC50999OiJ[] A00;
    public static final EnumC50999OiJ A01;
    public static final EnumC50999OiJ A02;
    public static final EnumC50999OiJ A03;
    public static final EnumC50999OiJ A04;
    public static final EnumC50999OiJ A05;
    public static final EnumC50999OiJ A06;
    public static final EnumC50999OiJ A07;
    public static final EnumC50999OiJ A08;
    public final EnumC51001OiL level;
    public final String value;

    static {
        EnumC50999OiJ enumC50999OiJ = new EnumC50999OiJ(EnumC51001OiL.UNKNOWN, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 0);
        A08 = enumC50999OiJ;
        EnumC51001OiL enumC51001OiL = EnumC51001OiL.ERROR;
        EnumC50999OiJ enumC50999OiJ2 = new EnumC50999OiJ(enumC51001OiL, "CANT_PLAY", "cant_play", 1);
        A02 = enumC50999OiJ2;
        EnumC50999OiJ enumC50999OiJ3 = new EnumC50999OiJ(enumC51001OiL, "PLAYER_ERROR", "player_error", 2);
        A05 = enumC50999OiJ3;
        EnumC51001OiL enumC51001OiL2 = EnumC51001OiL.WARNING;
        EnumC50999OiJ enumC50999OiJ4 = new EnumC50999OiJ(enumC51001OiL2, "NO_AUDIO", "no_audio", 3);
        A04 = enumC50999OiJ4;
        EnumC50999OiJ enumC50999OiJ5 = new EnumC50999OiJ(enumC51001OiL2, "BLACK_SCREEN", "black_screen", 4);
        A01 = enumC50999OiJ5;
        EnumC50999OiJ enumC50999OiJ6 = new EnumC50999OiJ(enumC51001OiL2, "PLAYER_WARNING", "player_warning", 5);
        A07 = enumC50999OiJ6;
        EnumC50999OiJ enumC50999OiJ7 = new EnumC50999OiJ(EnumC51001OiL.INFORMATIONAL, "PLAYER_INFO", "player_info", 6);
        A06 = enumC50999OiJ7;
        EnumC50999OiJ enumC50999OiJ8 = new EnumC50999OiJ(enumC51001OiL2, "CAPTIONING_ERROR", "captioning_error", 7);
        A03 = enumC50999OiJ8;
        A00 = new EnumC50999OiJ[]{enumC50999OiJ, enumC50999OiJ2, enumC50999OiJ3, enumC50999OiJ4, enumC50999OiJ5, enumC50999OiJ6, enumC50999OiJ7, enumC50999OiJ8};
    }

    public EnumC50999OiJ(EnumC51001OiL enumC51001OiL, String str, String str2, int i) {
        this.value = str2;
        this.level = enumC51001OiL;
    }

    public static EnumC50999OiJ valueOf(String str) {
        return (EnumC50999OiJ) Enum.valueOf(EnumC50999OiJ.class, str);
    }

    public static EnumC50999OiJ[] values() {
        return (EnumC50999OiJ[]) A00.clone();
    }
}
