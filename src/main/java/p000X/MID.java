package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MID {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MID[] A01;
    public static final MID A02;
    public static final MID A03;
    public static final MID A04;
    public static final MID A05;
    public static final MID A06;
    public static final MID A07;
    public static final MID A08;
    public static final MID A09;
    public static final MID A0A;
    public static final MID A0B;
    public static final MID A0C;
    public static final MID A0D;
    public static final MID A0E;
    public static final MID A0F;
    public static final MID A0G;
    public static final MID A0H;
    public static final MID A0I;
    public static final MID A0J;
    public static final MID A0K;
    public static final MID A0L;
    public static final MID A0M;
    public static final MID A0N;
    public static final MID A0O;
    public static final MID A0P;
    public static final MID A0Q;
    public static final MID A0R;
    public static final MID A0S;
    public static final MID A0T;
    public static final MID A0U;
    public final boolean isLeftProfileIcon;
    public final boolean isRightProfileIcon;
    public SXA leftIcon;
    public final int leftIconHint;
    public int leftText = 0;
    public final SXA rightIcon = null;
    public final int rightIconHint = 0;
    public final int rightText;
    public final boolean showDivider;
    public final int title;
    public final SXA titleIcon;

    static {
        MID mid = new MID(null, null, "ECP_DEFAULT_PUX", 0, 2132021902, 0, 2132021899, false, false, false);
        A05 = mid;
        MID mid2 = new MID(null, null, "ECP_DEFAULT_NUX", 1, 0, 0, 2132021899, false, false, false);
        A03 = mid2;
        SXA sxa = SXA.A0L;
        MID mid3 = new MID(null, sxa, "ECP_DEFAULT_PUX_TO_NUX", 2, 0, 2132021896, 2132021899, false, false, false);
        A06 = mid3;
        MID mid4 = new MID(null, sxa, "ECP_DEFAULT_SELECTION", 3, 0, 2132021896, 0, false, false, false);
        A07 = mid4;
        MID mid5 = new MID(null, sxa, "ECP_DEFAULT_FORM", 4, 0, 2132021896, 0, false, false, false);
        A02 = mid5;
        MID mid6 = new MID(null, null, "ECP_DEFAULT_TERMS", 5, 0, 0, 0, false, false, false);
        A08 = mid6;
        MID mid7 = new MID(null, sxa, "ECP_DEFAULT_PROMO", 6, 0, 2132021896, 0, false, false, false);
        A04 = mid7;
        SXA sxa2 = SXA.A04;
        MID mid8 = new MID(null, sxa2, "ECP_URL_LOADING", 7, 0, 2132021896, 0, false, false, false);
        A0U = mid8;
        SXA sxa3 = SXA.A09;
        MID mid9 = new MID(sxa3, null, "ECP_FB_OFFSITE_METAPAY", 8, 0, 0, 2132021899, false, false, true);
        A0B = mid9;
        MID mid10 = new MID(sxa3, null, "ECP_FB_OFFSITE_METAPAY_CANCEL_CHECKOUT_REWORD", 9, 0, 0, 2132021895, false, false, true);
        A0C = mid10;
        MID mid11 = new MID(sxa3, sxa2, "ECP_IG_OFFSITE_METAPAY", 10, 0, 2132021896, 0, false, false, true);
        A0Q = mid11;
        MID mid12 = new MID(null, null, "ECP_FB_OFFSITE_METACHECKOUT", 11, 2132021898, 0, 2132021899, false, false, true);
        A09 = mid12;
        SXA sxa4 = SXA.A0A;
        MID mid13 = new MID(sxa4, sxa2, "ECP_FB_OFFSITE_METACHECKOUT_BRANDING", 12, 2132021897, 2132021896, 0, false, false, true);
        A0A = mid13;
        MID mid14 = new MID(null, sxa, "ECP_FB_OFFSITE_NUX_TO_PUX", 13, 2132021898, 2132021896, 2132021899, false, false, true);
        A0D = mid14;
        MID mid15 = new MID(null, sxa2, "ECP_IG_OFFSITE_METACHECKOUT", 14, 2132021898, 2132021896, 0, false, false, true);
        A0O = mid15;
        MID mid16 = new MID(sxa4, sxa2, "ECP_IG_OFFSITE_METACHECKOUT_BRANDING", 15, 2132021897, 2132021896, 0, false, false, true);
        A0P = mid16;
        MID mid17 = new MID(null, sxa2, "ECP_IG_DEFAULT", 16, 2132021902, 2132021896, 0, false, false, true);
        A0L = mid17;
        MID mid18 = new MID(null, sxa2, "ECP_IG_DEFAULT_NUX", 17, 2132021900, 2132021896, 0, false, false, true);
        A0M = mid18;
        MID mid19 = new MID(null, sxa, "ECP_IG_PUX_TO_NUX", 18, 0, 2132021896, 0, false, false, true);
        A0R = mid19;
        MID mid20 = new MID(null, sxa, "ECP_IG_SELECTION", 19, 0, 2132021896, 0, false, false, true);
        A0S = mid20;
        MID mid21 = new MID(null, sxa, "ECP_IG_FORM", 20, 0, 2132021896, 0, false, false, true);
        A0N = mid21;
        MID mid22 = new MID(null, sxa2, "ECP_IG_URL_LOADING", 21, 2132021902, 2132021896, 0, false, false, true);
        A0T = mid22;
        MID mid23 = new MID(null, null, "ECP_IAP_NUX_CANCEL_REWORD", 22, 2132021898, 0, 2132021895, true, false, false);
        A0H = mid23;
        MID mid24 = new MID(null, null, "ECP_IAP_PUX_CANCEL_REWORD", 23, 2132021898, 0, 2132021895, true, false, false);
        A0J = mid24;
        MID mid25 = new MID(null, null, "ECP_IAP_NUX", 24, 2132021898, 0, 2132021899, true, false, false);
        A0G = mid25;
        MID mid26 = new MID(null, null, "ECP_IAP_PUX", 25, 2132021898, 0, 2132021899, true, false, false);
        A0I = mid26;
        MID mid27 = new MID(null, sxa, "ECP_IAP_PUX_TO_NUX", 26, 2132021898, 2132021896, 0, false, true, false);
        A0K = mid27;
        MID mid28 = new MID(sxa4, null, "ECP_IAP_INTERSTITIAL", 27, 0, 0, 2132021899, true, false, true);
        A0F = mid28;
        MID mid29 = new MID(null, sxa, "ECP_IAP_ALTERNATIVE_CHECKOUT", 28, 0, 2132021896, 0, false, false, true);
        A0E = mid29;
        MID mid30 = new MID(null, sxa2, "ECP_CONTAINER_FRAGMENT", 29, 0, 2132021896, 0, false, false, false);
        MID[] midArr = new MID[30];
        System.arraycopy(new MID[]{mid, mid2, mid3, mid4, mid5, mid6, mid7, mid8, mid9, mid10, mid11, mid12, mid13, mid14, mid15, mid16, mid17, mid18, mid19, mid20, mid21, mid22, mid23, mid24, mid25, mid26, mid27}, 0, midArr, 0, 27);
        System.arraycopy(new MID[]{mid28, mid29, mid30}, 0, midArr, 27, 3);
        A01 = midArr;
        A00 = AbstractC269016z.A00(midArr);
    }

    public MID(SXA sxa, SXA sxa2, String str, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.title = i2;
        this.titleIcon = sxa;
        this.leftIcon = sxa2;
        this.isLeftProfileIcon = z;
        this.leftIconHint = i3;
        this.isRightProfileIcon = z2;
        this.rightText = i4;
        this.showDivider = z3;
    }

    public static MID valueOf(String str) {
        return (MID) Enum.valueOf(MID.class, str);
    }

    public static MID[] values() {
        return (MID[]) A01.clone();
    }
}
