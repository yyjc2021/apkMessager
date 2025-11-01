package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC135166Vm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC135166Vm[] A01;
    public static final EnumC135166Vm A02;
    public static final EnumC135166Vm A03;
    public static final EnumC135166Vm A04;

    static {
        EnumC135166Vm enumC135166Vm = new EnumC135166Vm("UNAVAILABLE", 0);
        A04 = enumC135166Vm;
        EnumC135166Vm enumC135166Vm2 = new EnumC135166Vm("LOADING", 1);
        A02 = enumC135166Vm2;
        EnumC135166Vm enumC135166Vm3 = new EnumC135166Vm("READY", 2);
        A03 = enumC135166Vm3;
        EnumC135166Vm[] enumC135166VmArr = {enumC135166Vm, enumC135166Vm2, enumC135166Vm3};
        A01 = enumC135166VmArr;
        A00 = AbstractC269016z.A00(enumC135166VmArr);
    }

    public EnumC135166Vm(String str, int i) {
    }

    public static EnumC135166Vm valueOf(String str) {
        return (EnumC135166Vm) Enum.valueOf(EnumC135166Vm.class, str);
    }

    public static EnumC135166Vm[] values() {
        return (EnumC135166Vm[]) A01.clone();
    }
}
