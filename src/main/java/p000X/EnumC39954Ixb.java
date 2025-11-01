package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.List;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ixb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39954Ixb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39954Ixb[] A01;
    public static final EnumC39954Ixb A02;
    public static final EnumC39954Ixb A03;
    public static final EnumC39954Ixb A04;
    public static final EnumC39954Ixb A05;
    public static final EnumC39954Ixb A06;
    public static final EnumC39954Ixb A07;
    public static final EnumC39954Ixb A08;
    public static final EnumC39954Ixb A09;
    public static final EnumC39954Ixb A0A = new EnumC39954Ixb(EnumC39788Iuv.A03, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, null, C17700kr.A00, 0, false, false, false);
    public static final EnumC39954Ixb A0B;
    public final boolean awaitSnamForDataX;
    public final EnumC39788Iuv category;
    public final List codeNames;
    public final String deviceDisplayName;
    public final String deviceName;
    public final boolean peerVideoSupported;
    public final boolean requireSnam;

    static {
        List listA07 = C24750yX.A07("greatwhite");
        EnumC39788Iuv enumC39788Iuv = EnumC39788Iuv.A02;
        A03 = new EnumC39954Ixb(enumC39788Iuv, "GREATWHITE", "hypernova", "Meta Ray-Ban Display", listA07, 1, true, true, false);
        A05 = new EnumC39954Ixb(enumC39788Iuv, "HAMMERHEAD", "supernova", "Ray-Ban Meta", C24750yX.A07("hammerhead"), 2, false, true, true);
        A04 = new EnumC39954Ixb(enumC39788Iuv, "GREAT_HAMMERHEAD", "supernova2", "Ray-Ban Meta (Gen 2)", AbstractC165617oR.A0y("great_hammerhead", "greathammerhead"), 3, false, true, true);
        A07 = new EnumC39954Ixb(enumC39788Iuv, "MAKO", "paloma", "Oakley Meta Vanguard", C24750yX.A07("mako"), 4, false, true, true);
        A09 = new EnumC39954Ixb(enumC39788Iuv, "SILVERTIP", "supernova3", null, C24750yX.A07("silvertip"), 5, false, true, true);
        A0B = new EnumC39954Ixb(enumC39788Iuv, "ZEBRA", "supernova3_optical", null, C24750yX.A07("zebra"), 6, false, true, true);
        A06 = new EnumC39954Ixb(enumC39788Iuv, "LAGER", "modelo", null, C24750yX.A07("lager"), 7, false, true, true);
        A08 = new EnumC39954Ixb(enumC39788Iuv, "PYLADES", "paloma_lifestyle", "Oakley Meta HSTN", C24750yX.A07("pylades"), 8, false, true, true);
        EnumC39954Ixb enumC39954Ixb = new EnumC39954Ixb(EnumC39788Iuv.A04, "COLADA", "malibu", null, C24750yX.A07("colada"), 9, true, false, false);
        A02 = enumC39954Ixb;
        EnumC39954Ixb[] enumC39954IxbArr = {A0A, A03, A05, A04, A07, A09, A0B, A06, A08, enumC39954Ixb};
        A01 = enumC39954IxbArr;
        A00 = AbstractC269016z.A00(enumC39954IxbArr);
    }

    public EnumC39954Ixb(EnumC39788Iuv enumC39788Iuv, String str, String str2, String str3, List list, int i, boolean z, boolean z2, boolean z3) {
        this.deviceName = str2;
        this.deviceDisplayName = str3;
        this.codeNames = list;
        this.peerVideoSupported = z;
        this.requireSnam = z2;
        this.awaitSnamForDataX = z3;
        this.category = enumC39788Iuv;
    }

    public static EnumC39954Ixb valueOf(String str) {
        return (EnumC39954Ixb) Enum.valueOf(EnumC39954Ixb.class, str);
    }

    public static EnumC39954Ixb[] values() {
        return (EnumC39954Ixb[]) A01.clone();
    }
}
