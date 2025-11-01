package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKn[] A01;
    public static final FKn A02;
    public static final FKn A03;
    public static final FKn A04;

    static {
        FKn fKn = new FKn("DOWNLOADED", 0);
        A02 = fKn;
        FKn fKn2 = new FKn("IN_STORE", 1);
        A03 = fKn2;
        FKn fKn3 = new FKn(MessageAvailabilityResponseId$Companion.NOT_AVAILABLE, 2);
        A04 = fKn3;
        FKn[] fKnArr = {fKn, fKn2, fKn3};
        A01 = fKnArr;
        A00 = AbstractC269016z.A00(fKnArr);
    }

    public FKn(String str, int i) {
    }

    public static FKn valueOf(String str) {
        return (FKn) Enum.valueOf(FKn.class, str);
    }

    public static FKn[] values() {
        return (FKn[]) A01.clone();
    }
}
