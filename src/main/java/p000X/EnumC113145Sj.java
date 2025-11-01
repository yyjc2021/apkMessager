package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.EnumSet;
import java.util.Set;
import kotlin.enums.EnumEntries;

/* renamed from: X.5Sj */
/* loaded from: classes4.dex */
public final class EnumC113145Sj extends Enum {
    public static final C5Sk A00;
    public static final Set A01;
    public static final Set A02;
    public static final Set A03;
    public static final C0K4 A04;
    public static final /* synthetic */ EnumEntries A05;
    public static final /* synthetic */ EnumC113145Sj[] A06;
    public static final EnumC113145Sj A07;
    public static final EnumC113145Sj A08;
    public static final EnumC113145Sj A09;
    public static final EnumC113145Sj A0A;
    public static final EnumC113145Sj A0B;
    public static final EnumC113145Sj A0C;
    public static final EnumC113145Sj A0D;
    public static final EnumC113145Sj A0E;
    public static final EnumC113145Sj A0F;
    public static final EnumC113145Sj A0G;
    public static final EnumC113145Sj A0H;
    public static final EnumC113145Sj A0I;
    public static final EnumC113145Sj A0J;
    public static final EnumC113145Sj A0K;
    public final boolean isAllowedOnStickerTray;
    public final boolean isAvatarType;
    public final int serverConstant;

    static {
        EnumC113145Sj enumC113145Sj = new EnumC113145Sj(0, "None", false, 0, true);
        A0I = enumC113145Sj;
        EnumC113145Sj enumC113145Sj2 = new EnumC113145Sj(1, "Love", false, 1, true);
        A0F = enumC113145Sj2;
        EnumC113145Sj enumC113145Sj3 = new EnumC113145Sj(2, "GiftWrap", false, 2, true);
        A0D = enumC113145Sj3;
        EnumC113145Sj enumC113145Sj4 = new EnumC113145Sj(3, "Celebration", false, 3, true);
        A0B = enumC113145Sj4;
        EnumC113145Sj enumC113145Sj5 = new EnumC113145Sj(4, "Fire", false, 4, true);
        A0C = enumC113145Sj5;
        EnumC113145Sj enumC113145Sj6 = new EnumC113145Sj(5, "Halloween", false, 5, false);
        A0E = enumC113145Sj6;
        EnumC113145Sj enumC113145Sj7 = new EnumC113145Sj(6, "NomNomDash", false, 6, false);
        A0H = enumC113145Sj7;
        EnumC113145Sj enumC113145Sj8 = new EnumC113145Sj(7, "NewYears", false, 7, false);
        A0G = enumC113145Sj8;
        EnumC113145Sj enumC113145Sj9 = new EnumC113145Sj(8, "ValentinesDay", false, 8, false);
        A0K = enumC113145Sj9;
        EnumC113145Sj enumC113145Sj10 = new EnumC113145Sj(9, "AvatarHeart", true, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, true);
        A09 = enumC113145Sj10;
        EnumC113145Sj enumC113145Sj11 = new EnumC113145Sj(10, "AvatarAngry", true, 1001, true);
        A07 = enumC113145Sj11;
        EnumC113145Sj enumC113145Sj12 = new EnumC113145Sj(11, "AvatarLaugh", true, 1002, true);
        A0A = enumC113145Sj12;
        EnumC113145Sj enumC113145Sj13 = new EnumC113145Sj(12, "AvatarCry", true, 1003, true);
        A08 = enumC113145Sj13;
        EnumC113145Sj enumC113145Sj14 = new EnumC113145Sj(13, "Unsupported", false, -1, true);
        A0J = enumC113145Sj14;
        EnumC113145Sj[] enumC113145SjArr = {enumC113145Sj, enumC113145Sj2, enumC113145Sj3, enumC113145Sj4, enumC113145Sj5, enumC113145Sj6, enumC113145Sj7, enumC113145Sj8, enumC113145Sj9, enumC113145Sj10, enumC113145Sj11, enumC113145Sj12, enumC113145Sj13, enumC113145Sj14};
        A06 = enumC113145SjArr;
        A05 = AbstractC269016z.A00(enumC113145SjArr);
        A00 = new C5Sk();
        A03 = AbstractC061004r.A0G(new EnumC113145Sj[]{enumC113145Sj2, enumC113145Sj3, enumC113145Sj4, enumC113145Sj5, enumC113145Sj6, enumC113145Sj7, enumC113145Sj8, enumC113145Sj9});
        A02 = AbstractC061004r.A0G(new EnumC113145Sj[]{enumC113145Sj10, enumC113145Sj11, enumC113145Sj12, enumC113145Sj13});
        A04 = AnonymousClass016.A00(C0RG.A00, C113155Sl.A00);
        EnumSet enumSetOf = EnumSet.of(enumC113145Sj2, enumC113145Sj4, enumC113145Sj3, enumC113145Sj5, enumC113145Sj6, enumC113145Sj7, enumC113145Sj8, enumC113145Sj9);
        C24750yX.A0C(enumSetOf);
        A01 = enumSetOf;
    }

    public EnumC113145Sj(int i, String str, boolean z, int i2, boolean z2) {
        super(str, i);
        this.serverConstant = i2;
        this.isAvatarType = z;
        this.isAllowedOnStickerTray = z2;
    }

    public static EnumC113145Sj valueOf(String str) {
        return (EnumC113145Sj) Enum.valueOf(EnumC113145Sj.class, str);
    }

    public static EnumC113145Sj[] values() {
        return (EnumC113145Sj[]) A06.clone();
    }
}
