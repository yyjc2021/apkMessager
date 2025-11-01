package p000X;

import androidx.appcompat.widget.SearchView;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfs[] A01;
    public static final Pfs A02;
    public static final Pfs A03;
    public static final Pfs A04;
    public static final Pfs A05;
    public static final Pfs A06;
    public static final Pfs A07;
    public static final Pfs A08;
    public static final Pfs A09;
    public static final Pfs A0A;
    public static final Pfs A0B;
    public static final Pfs A0C;
    public static final Pfs A0D;
    public static final Pfs A0E;
    public static final Pfs A0F;
    public static final Pfs A0G;
    public static final Pfs A0H;
    public static final Pfs A0I;
    public static final Pfs A0J;
    public static final Pfs A0K;
    public final String shortName;

    static {
        Pfs pfs = new Pfs("ENCODING_RISK", 0, "er");
        A04 = pfs;
        Pfs pfs2 = new Pfs("BANDWIDTH_RISK", 1, "br");
        A02 = pfs2;
        Pfs pfs3 = new Pfs("MULTIPLIER", 2, "m");
        A06 = pfs3;
        Pfs pfs4 = new Pfs("NEXT_ENCODING_RISK", 3, "ner");
        A08 = pfs4;
        Pfs pfs5 = new Pfs("NEXT_BANDWIDTH_RISK", 4, "nbr");
        A07 = pfs5;
        Pfs pfs6 = new Pfs("NEXT_MULTIPLIER", 5, SearchView.IME_OPTION_NO_MICROPHONE);
        A09 = pfs6;
        Pfs pfs7 = new Pfs("RISK_REWARD_RATIO", 6, "rrr");
        A0G = pfs7;
        Pfs pfs8 = new Pfs("VIRTUAL_BUFFER", 7, "vb");
        A0K = pfs8;
        Pfs pfs9 = new Pfs("PERSONALIZED_ABR_LEVEL", 8, "pa");
        A0C = pfs9;
        Pfs pfs10 = new Pfs("OTHER_BITRATE_KBPS", 9, "obk");
        A0A = pfs10;
        Pfs pfs11 = new Pfs("BITRATE_BOOST_FACTOR", 10, "bbf");
        A03 = pfs11;
        Pfs pfs12 = new Pfs("SLOPE_BASED_RISK_REWARD_SLOPE_LOWER", 11, "sbrrsl");
        A0I = pfs12;
        Pfs pfs13 = new Pfs("SLOPE_BASED_RISK_REWARD_SLOPE_DIFFERENTIAL", 12, "sbrrsd");
        A0H = pfs13;
        Pfs pfs14 = new Pfs("MOS_OVERRIDE", 13, "mo");
        A05 = pfs14;
        Pfs pfs15 = new Pfs("OVERALL_MOS", 14, "om");
        A0B = pfs15;
        Pfs pfs16 = new Pfs("RATIONAL_GAMBLER_RISK", 15, "rgl");
        A0F = pfs16;
        Pfs pfs17 = new Pfs("RATIONAL_GAMBLER_MAX_RISK", 16, "rgml");
        A0D = pfs17;
        Pfs pfs18 = new Pfs("RATIONAL_GAMBLER_REWARD", 17, "rgw");
        A0E = pfs18;
        Pfs pfs19 = new Pfs("UPLOAD_QUALITY_CLASS", 18, "uqc");
        A0J = pfs19;
        Pfs[] pfsArr = {pfs, pfs2, pfs3, pfs4, pfs5, pfs6, pfs7, pfs8, pfs9, pfs10, pfs11, pfs12, pfs13, pfs14, pfs15, pfs16, pfs17, pfs18, pfs19};
        A01 = pfsArr;
        A00 = AbstractC269016z.A00(pfsArr);
    }

    public Pfs(String str, int i, String str2) {
        this.shortName = str2;
    }

    public static Pfs valueOf(String str) {
        return (Pfs) Enum.valueOf(Pfs.class, str);
    }

    public static Pfs[] values() {
        return (Pfs[]) A01.clone();
    }
}
