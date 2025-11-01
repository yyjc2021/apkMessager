package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeH[] A01;
    public static final PeH A02;
    public static final PeH A03;
    public static final PeH A04;

    static {
        PeH peH = new PeH("DOWNLOAD_IN_PROGRESS", 0);
        A04 = peH;
        PeH peH2 = new PeH("DOWNLOAD_FAILED", 1);
        A03 = peH2;
        PeH peH3 = new PeH(MessageAvailabilityResponseId$Companion.AVAILABLE, 2);
        A02 = peH3;
        PeH[] peHArr = {peH, peH2, peH3};
        A01 = peHArr;
        A00 = AbstractC269016z.A00(peHArr);
    }

    public PeH(String str, int i) {
    }

    public static PeH valueOf(String str) {
        return (PeH) Enum.valueOf(PeH.class, str);
    }

    public static PeH[] values() {
        return (PeH[]) A01.clone();
    }
}
