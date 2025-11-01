package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfT[] A01;
    public static final PfT A02;
    public static final PfT A03;
    public static final PfT A04;
    public static final PfT A05;
    public static final PfT A06;
    public final EnumC52250Piv loggerEntryPointValue;

    static {
        PfT pfT = new PfT(EnumC52250Piv.MESSENGER_NOTE_CREATION, "NOTES_SHARE", 0);
        A03 = pfT;
        PfT pfT2 = new PfT(EnumC52250Piv.MESSENGER_NOTE_REPLY, "NOTES_REPLY", 1);
        A02 = pfT2;
        PfT pfT3 = new PfT(EnumC52250Piv.IN_THREAD_VOICE_CALL, "VOICE_CALL", 2);
        A06 = pfT3;
        PfT pfT4 = new PfT(EnumC52250Piv.IN_THREAD_VIDEO_CALL, "VIDEO_CALL", 3);
        A05 = pfT4;
        PfT pfT5 = new PfT(EnumC52250Piv.STORY_REPLY, "STORY_REPLIES", 4);
        A04 = pfT5;
        PfT[] pfTArr = {pfT, pfT2, pfT3, pfT4, pfT5};
        A01 = pfTArr;
        A00 = AbstractC269016z.A00(pfTArr);
    }

    public PfT(EnumC52250Piv enumC52250Piv, String str, int i) {
        this.loggerEntryPointValue = enumC52250Piv;
    }

    public static PfT valueOf(String str) {
        return (PfT) Enum.valueOf(PfT.class, str);
    }

    public static PfT[] values() {
        return (PfT[]) A01.clone();
    }
}
