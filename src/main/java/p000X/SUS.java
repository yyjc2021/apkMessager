package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* loaded from: classes11.dex */
public final class SUS extends Enum {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ SUS[] A02;
    public static final SUS A03;
    public static final SUS A04;
    public static final SUS A05;
    public static final SUS A06;
    public static final SUS A07;
    public static final SUS A08;
    public static final SUS A09;
    public static final SUS A0A;
    public static final SUS A0B;
    public static final SUS A0C;
    public static final SUS A0D;
    public static final SUS A0E;

    static {
        SUS sus = new SUS("START_DOWNLOAD_URL", 0);
        A09 = sus;
        SUS sus2 = new SUS("FAILED_DOWNLOAD_URL", 1);
        A05 = sus2;
        SUS sus3 = new SUS("START_DOWNLOAD", 2);
        A08 = sus3;
        SUS sus4 = new SUS("WAITING_DOWNLOAD", 3);
        A0D = sus4;
        SUS sus5 = new SUS("RUNNING_DOWNLOAD", 4);
        A07 = sus5;
        SUS sus6 = new SUS("CANCEL_DOWNLOAD", 5);
        A03 = sus6;
        SUS sus7 = new SUS("SUCCESS_DOWNLOAD", 6);
        A0B = sus7;
        SUS sus8 = new SUS("FAILED_DOWNLOAD", 7);
        A04 = sus8;
        SUS sus9 = new SUS("START_INSTALL", 8);
        A0A = sus9;
        SUS sus10 = new SUS("FAILED_INSTALL", 9);
        A06 = sus10;
        SUS sus11 = new SUS("SUCCESS_INSTALL", 10);
        A0C = sus11;
        SUS sus12 = new SUS("WAITING_WIFI_FOR_DOWNLOAD", 11);
        A0E = sus12;
        SUS[] susArr = {sus, sus2, sus3, sus4, sus5, sus6, sus7, sus8, sus9, sus10, sus11, sus12};
        A02 = susArr;
        A01 = AbstractC269016z.A00(susArr);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put(sus5, ImmutableSet.A03(sus3, sus5));
        builder.put(sus6, ImmutableSet.A05(sus3, sus5, sus, sus2));
        ImmutableMap immutableMapA16 = ECF.A16(builder, sus7, ImmutableSet.A03(sus3, sus5));
        C24750yX.A0C(immutableMapA16);
        A00 = immutableMapA16;
    }

    public SUS(String str, int i) {
        super(str, i);
    }

    public static SUS valueOf(String str) {
        return (SUS) Enum.valueOf(SUS.class, str);
    }

    public static SUS[] values() {
        return (SUS[]) A02.clone();
    }
}
