package p000X;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25965CLl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25965CLl[] A01;
    public static final EnumC25965CLl A02;
    public static final EnumC25965CLl A03;
    public final long cacheRecencyThreshold = 1;
    public final String identifier;
    public final int markerId;
    public final TimeUnit timeUnit;

    static {
        EnumC25965CLl enumC25965CLl = new EnumC25965CLl("ACTIVE_NOW", "active_now", TimeUnit.MINUTES, 0, 201468965);
        A02 = enumC25965CLl;
        EnumC25965CLl enumC25965CLl2 = new EnumC25965CLl("ALL_CONTACTS", "all_contacts", TimeUnit.HOURS, 1, 201459020);
        A03 = enumC25965CLl2;
        EnumC25965CLl[] enumC25965CLlArr = {enumC25965CLl, enumC25965CLl2};
        A01 = enumC25965CLlArr;
        A00 = AbstractC269016z.A00(enumC25965CLlArr);
    }

    public EnumC25965CLl(String str, String str2, TimeUnit timeUnit, int i, int i2) {
        this.markerId = i2;
        this.identifier = str2;
        this.timeUnit = timeUnit;
    }

    public static EnumC25965CLl valueOf(String str) {
        return (EnumC25965CLl) Enum.valueOf(EnumC25965CLl.class, str);
    }

    public static EnumC25965CLl[] values() {
        return (EnumC25965CLl[]) A01.clone();
    }
}
