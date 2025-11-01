package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39903Iwm {
    public static final EnumC39903Iwm[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC39903Iwm[] A02;
    public static final EnumC39903Iwm A03;
    public static final EnumC39903Iwm A04;
    public static final EnumC39903Iwm A05;
    public static final EnumC39903Iwm A06;
    public static final EnumC39903Iwm A07;
    public static final EnumC39903Iwm A08;
    public static final EnumC39903Iwm A09;
    public final int value;

    static {
        EnumC39903Iwm enumC39903Iwm = new EnumC39903Iwm("None", 0, 0);
        A08 = enumC39903Iwm;
        EnumC39903Iwm enumC39903Iwm2 = new EnumC39903Iwm("InvalidFormat", 1, 1);
        A04 = enumC39903Iwm2;
        EnumC39903Iwm enumC39903Iwm3 = new EnumC39903Iwm("InvalidSignature", 2, 2);
        A06 = enumC39903Iwm3;
        EnumC39903Iwm enumC39903Iwm4 = new EnumC39903Iwm("KeyMissing", 3, 3);
        A07 = enumC39903Iwm4;
        EnumC39903Iwm enumC39903Iwm5 = new EnumC39903Iwm("InvalidKey", 4, 4);
        A05 = enumC39903Iwm5;
        EnumC39903Iwm enumC39903Iwm6 = new EnumC39903Iwm("InsufficientAccess", 5, 5);
        A03 = enumC39903Iwm6;
        EnumC39903Iwm enumC39903Iwm7 = new EnumC39903Iwm("UnknownError", 6, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        A09 = enumC39903Iwm7;
        EnumC39903Iwm[] enumC39903IwmArr = {enumC39903Iwm, enumC39903Iwm2, enumC39903Iwm3, enumC39903Iwm4, enumC39903Iwm5, enumC39903Iwm6, enumC39903Iwm7};
        A02 = enumC39903IwmArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC39903IwmArr);
        A01 = c268916yA00;
        A00 = (EnumC39903Iwm[]) c268916yA00.toArray(new EnumC39903Iwm[0]);
    }

    public EnumC39903Iwm(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC39903Iwm valueOf(String str) {
        return (EnumC39903Iwm) Enum.valueOf(EnumC39903Iwm.class, str);
    }

    public static EnumC39903Iwm[] values() {
        return (EnumC39903Iwm[]) A02.clone();
    }
}
