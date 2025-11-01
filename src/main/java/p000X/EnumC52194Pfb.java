package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52194Pfb {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC52194Pfb[] A02;
    public static final EnumC52194Pfb A03;
    public static final EnumC52194Pfb A04;
    public static final EnumC52194Pfb A05;
    public static final EnumC52194Pfb A06;
    public static final EnumC52194Pfb A07;
    public static final EnumC52194Pfb A08;
    public final int value;

    static {
        EnumC52194Pfb enumC52194Pfb = new EnumC52194Pfb("DOWNLOAD_IN_PROGRESS", 0, 0);
        A05 = enumC52194Pfb;
        EnumC52194Pfb enumC52194Pfb2 = new EnumC52194Pfb("DOWNLOAD_PAUSED", 1, 1);
        A08 = enumC52194Pfb2;
        EnumC52194Pfb enumC52194Pfb3 = new EnumC52194Pfb("DOWNLOAD_COMPLETED", 2, 2);
        A04 = enumC52194Pfb3;
        EnumC52194Pfb enumC52194Pfb4 = new EnumC52194Pfb("DOWNLOAD_NOT_STARTED", 3, 3);
        A07 = enumC52194Pfb4;
        EnumC52194Pfb enumC52194Pfb5 = new EnumC52194Pfb("DOWNLOAD_ABORTED", 4, 5);
        A03 = enumC52194Pfb5;
        EnumC52194Pfb enumC52194Pfb6 = new EnumC52194Pfb("DOWNLOAD_NOT_REQUESTED", 5, 6);
        A06 = enumC52194Pfb6;
        EnumC52194Pfb[] enumC52194PfbArr = {enumC52194Pfb, enumC52194Pfb2, enumC52194Pfb3, enumC52194Pfb4, enumC52194Pfb5, enumC52194Pfb6};
        A02 = enumC52194PfbArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC52194PfbArr);
        A01 = c268916yA00;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c268916yA00));
        for (Object obj : c268916yA00) {
            C18N.A1M(obj, linkedHashMap, ((EnumC52194Pfb) obj).value);
        }
        A00 = linkedHashMap;
    }

    public EnumC52194Pfb(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC52194Pfb valueOf(String str) {
        return (EnumC52194Pfb) Enum.valueOf(EnumC52194Pfb.class, str);
    }

    public static EnumC52194Pfb[] values() {
        return (EnumC52194Pfb[]) A02.clone();
    }
}
