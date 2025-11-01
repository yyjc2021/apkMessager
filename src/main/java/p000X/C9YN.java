package p000X;

import com.facebookpay.offsite.models.message.PayButtonCTAType$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YN[] A01;
    public static final C9YN A02;
    public final String type;

    static {
        C9YN c9yn = new C9YN(PayButtonCTAType$Companion.PAY, 0, "pay");
        A02 = c9yn;
        C9YN[] c9ynArr = {c9yn, new C9YN("REQUEST", 1, "request")};
        A01 = c9ynArr;
        A00 = AbstractC269016z.A00(c9ynArr);
    }

    public C9YN(String str, int i, String str2) {
        this.type = str2;
    }

    public static C9YN valueOf(String str) {
        return (C9YN) Enum.valueOf(C9YN.class, str);
    }

    public static C9YN[] values() {
        return (C9YN[]) A01.clone();
    }
}
