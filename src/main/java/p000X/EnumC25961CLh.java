package p000X;

import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25961CLh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25961CLh[] A01;
    public static final EnumC25961CLh A02;
    public final int contentDescription = 2132022078;
    public final EnumC34131dQ icon;
    public final Function2 killSwitch;

    static {
        EnumC25961CLh enumC25961CLh = new EnumC25961CLh(EnumC34131dQ.A34, C29090Dmz.A00);
        A02 = enumC25961CLh;
        EnumC25961CLh[] enumC25961CLhArr = {enumC25961CLh};
        A01 = enumC25961CLhArr;
        A00 = AbstractC269016z.A00(enumC25961CLhArr);
    }

    public EnumC25961CLh(EnumC34131dQ enumC34131dQ, Function2 function2) {
        this.icon = enumC34131dQ;
        this.killSwitch = function2;
    }

    public static EnumC25961CLh valueOf(String str) {
        return (EnumC25961CLh) Enum.valueOf(EnumC25961CLh.class, str);
    }

    public static EnumC25961CLh[] values() {
        return (EnumC25961CLh[]) A01.clone();
    }
}
