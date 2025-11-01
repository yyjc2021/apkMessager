package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39888IwX {
    public static final EnumC39888IwX[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC39888IwX[] A02;
    public static final EnumC39888IwX A03;
    public static final EnumC39888IwX A04;
    public static final EnumC39888IwX A05;
    public final int value;

    static {
        EnumC39888IwX enumC39888IwX = new EnumC39888IwX("NotPresent", 0, 0);
        A05 = enumC39888IwX;
        EnumC39888IwX enumC39888IwX2 = new EnumC39888IwX("Device", 1, 1);
        A04 = enumC39888IwX2;
        EnumC39888IwX enumC39888IwX3 = new EnumC39888IwX("AppFirstParty", 2, 2);
        A03 = enumC39888IwX3;
        EnumC39888IwX[] enumC39888IwXArr = {enumC39888IwX, enumC39888IwX2, enumC39888IwX3, new EnumC39888IwX("Unknown", 3, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)};
        A02 = enumC39888IwXArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC39888IwXArr);
        A01 = c268916yA00;
        A00 = (EnumC39888IwX[]) c268916yA00.toArray(new EnumC39888IwX[0]);
    }

    public EnumC39888IwX(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC39888IwX valueOf(String str) {
        return (EnumC39888IwX) Enum.valueOf(EnumC39888IwX.class, str);
    }

    public static EnumC39888IwX[] values() {
        return (EnumC39888IwX[]) A02.clone();
    }
}
