package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46614MHw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46614MHw[] A01;
    public static final EnumC46614MHw A02;
    public static final EnumC46614MHw A03;
    public final int errorCode;
    public final String message;

    static {
        EnumC46614MHw enumC46614MHw = new EnumC46614MHw("FAILED_TO_BIND_TO_SERVICE", 0, 0, "Failed to bind to service");
        A02 = enumC46614MHw;
        EnumC46614MHw enumC46614MHw2 = new EnumC46614MHw("SECURITY_EXCEPTION_UPON_BINDING_TO_SERVICE", 1, 1, "Security exception upon binding to service");
        A03 = enumC46614MHw2;
        EnumC46614MHw[] enumC46614MHwArr = {enumC46614MHw, enumC46614MHw2};
        A01 = enumC46614MHwArr;
        A00 = AbstractC269016z.A00(enumC46614MHwArr);
    }

    public EnumC46614MHw(String str, int i, int i2, String str2) {
        this.errorCode = i2;
        this.message = str2;
    }

    public static EnumC46614MHw valueOf(String str) {
        return (EnumC46614MHw) Enum.valueOf(EnumC46614MHw.class, str);
    }

    public static EnumC46614MHw[] values() {
        return (EnumC46614MHw[]) A01.clone();
    }
}
