package p000X;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import java.util.ArrayList;

/* renamed from: X.5d6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116085d6 {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final Context A05;
    public final C116015cw A06;
    public final AbrContextAwareConfiguration A07;
    public final C115825ca A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final int A0G;
    public final boolean A0H;
    public volatile int A0I;
    public volatile int A0J;
    public volatile String A0K;
    public volatile String A0L;
    public volatile boolean A0M;

    public C116085d6(Context context, C116015cw c116015cw, AbrContextAwareConfiguration abrContextAwareConfiguration, C115825ca c115825ca) {
        this.A08 = c115825ca;
        this.A05 = context;
        this.A06 = c116015cw;
        this.A07 = abrContextAwareConfiguration;
        this.A02 = abrContextAwareConfiguration.getMaxWidthCell();
        this.A03 = abrContextAwareConfiguration.getMaxWidthInlinePlayer();
        this.A0F = abrContextAwareConfiguration.getShouldAvoidOnCellular();
        this.A09 = abrContextAwareConfiguration.getBypassWidthLimitsStories();
        this.A0A = abrContextAwareConfiguration.getBypassWidthLimitsStoriesPrefetch();
        this.A0B = abrContextAwareConfiguration.getBypassWidthLimitsSponsoredVerticalVideos();
        this.A00 = abrContextAwareConfiguration.getScreenWidthMultiplierLandscapeVideo();
        this.A01 = abrContextAwareConfiguration.getScreenWidthMultiplierPortraitVideo();
        C115315be c115315be = abrContextAwareConfiguration.abrSetting;
        this.A04 = c115315be.maxWidthSphericalVideo;
        this.A0G = c115315be.minMosConstraintLimit;
        this.A0H = c115315be.treatShortFormAsStories;
        this.A0E = abrContextAwareConfiguration.shouldAvoidOnABR();
        this.A0D = c115315be.enablePhysicalDisplaySize;
        this.A0C = c115315be.enableLandscapeDisplayFix;
    }

    public static int A00(Context context, C132756Mc[] c132756McArr, float f, float f2, boolean z, boolean z2) {
        C132756Mc c132756Mc;
        int i;
        WindowManager windowManager;
        Display defaultDisplay;
        Display.Mode mode;
        if (context == null) {
            return Integer.MAX_VALUE;
        }
        int length = c132756McArr.length;
        if (length != 0) {
            C132756Mc c132756Mc2 = c132756McArr[0];
            if (c132756Mc2.A0Q < c132756Mc2.A0D) {
                f = f2;
            }
        }
        if (f < 1.0f) {
            f = 1.0f;
        }
        int physicalWidth = C18O.A08(context).widthPixels;
        int physicalHeight = C18O.A08(context).heightPixels;
        if (z && (windowManager = (WindowManager) context.getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && (mode = defaultDisplay.getMode()) != null) {
            physicalWidth = mode.getPhysicalWidth();
            physicalHeight = mode.getPhysicalHeight();
        }
        return (int) (((!z2 || physicalWidth <= physicalHeight || length <= 0 || (i = (c132756Mc = c132756McArr[0]).A0D) <= 0) ? physicalWidth : Math.min(physicalWidth, (physicalHeight * c132756Mc.A0Q) / i)) * f);
    }

    private int A01(C132756Mc[] c132756McArr) {
        int i;
        int i2;
        if (!AbstractC116985ea.A05(c132756McArr[0].A0X)) {
            int i3 = this.A0G;
            if (i3 > 0) {
                int iA06 = A06(c132756McArr);
                i = Integer.MAX_VALUE;
                int i4 = 0;
                for (C132756Mc c132756Mc : c132756McArr) {
                    float fA00 = MosScoreCalculation.A00(c132756Mc, iA06, this.A07.abrSetting.usePlaybackCsvqm);
                    if (fA00 > 0.0f) {
                        if (fA00 >= i3 && (i2 = c132756Mc.A05) < i) {
                            i = i2;
                        }
                        int i5 = c132756Mc.A05;
                        if (i5 > i4) {
                            i4 = i5;
                        }
                    }
                }
                int i6 = i4;
                if (i == Integer.MAX_VALUE) {
                    return i6;
                }
            }
            return 0;
        }
        i = Integer.MAX_VALUE;
        for (C132756Mc c132756Mc2 : c132756McArr) {
            if (c132756Mc2.A05 < i) {
                i = c132756Mc2.A05;
            }
        }
        return i;
    }

    public static C132756Mc A02(C132756Mc[] c132756McArr, int i) {
        for (C132756Mc c132756Mc : c132756McArr) {
            if (c132756Mc.A05 == i) {
                return c132756Mc;
            }
        }
        return null;
    }

    private boolean A03(String str, String str2) {
        return "fb_stories".equalsIgnoreCase(str) || (this.A0H && ("fb_shorts_viewer".equalsIgnoreCase(str2) || "fb_shorts_native_in_feed_unit".equalsIgnoreCase(str2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A04(C132756Mc c132756Mc, ArrayList arrayList, C132756Mc[] c132756McArr, int i, int i2, boolean z) {
        int length;
        int i3;
        int i4;
        C132756Mc c132756McA02;
        Pfq pfq;
        int iMin;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayListA0t = arrayList;
        if (arrayList == null) {
            arrayListA0t = AnonymousClass001.A0t();
        }
        boolean z2 = false;
        C132756Mc c132756Mc2 = c132756McArr[0];
        int i9 = 1;
        while (true) {
            length = c132756McArr.length;
            if (i9 >= length) {
                break;
            }
            if (c132756McArr[i9].A05 > c132756Mc2.A05) {
                c132756Mc2 = c132756McArr[i9];
            }
            i9++;
        }
        if (c132756Mc2 == null || (i3 = c132756Mc2.A0Q) <= 0) {
            i3 = Integer.MAX_VALUE;
        }
        int i10 = -1;
        if (c132756Mc2 == null || (i4 = c132756Mc2.A05) <= 0) {
            i4 = -1;
        }
        int iA00 = A00(this.A05, c132756McArr, this.A00, this.A01, this.A0D, this.A0C);
        if (this.A0K != null) {
            String str = this.A0K;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                C132756Mc c132756Mc3 = c132756McArr[i11];
                if (c132756Mc3.A0Y != null && c132756Mc3.A0Y.equals(str)) {
                    this.A0I = c132756Mc3.A05;
                    break;
                }
                i11++;
            }
        }
        C115825ca c115825ca = this.A08;
        boolean zA02 = c115825ca == null ? false : c115825ca.A02();
        C116015cw c116015cw = this.A06;
        Boolean bool = c116015cw.A01;
        String str2 = c116015cw.A05;
        String str3 = c116015cw.A06;
        if ((c116015cw.A0D && this.A0B && this.A0M) || ((this.A09 && A03(str2, str3)) || ((this.A0A && A03(str2, str3)) || "messaging".equals(str2) || "messenger_story".equals(str2)))) {
            arrayListA0t.add(Pfq.A05);
            if (c132756Mc2 == null || (i3 = c132756Mc2.A0Q) <= 0) {
                i3 = Integer.MAX_VALUE;
            }
        } else if (zA02) {
            if (this.A0E) {
                if (length <= 0 || this.A0I >= c132756McArr[0].A05) {
                    arrayListA0t.add(Pfq.A0D);
                } else {
                    arrayListA0t.add(Pfq.A02);
                    i4 = this.A0I;
                    c132756McA02 = A02(c132756McArr, i4);
                    if (c132756McA02 != null) {
                    }
                }
            } else if (!"full_screen".equals(c116015cw.A07) || (bool != null && !bool.booleanValue())) {
                arrayListA0t.add(Pfq.A0C);
                i3 = this.A03;
            }
        } else if (this.A0F) {
            String str4 = this.A0L;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                C132756Mc c132756Mc4 = c132756McArr[i12];
                if (c132756Mc4.A0Y != null && c132756Mc4.A0Y.equals(str4)) {
                    this.A0J = c132756Mc4.A05;
                    break;
                }
                i12++;
            }
            i4 = this.A0J;
            if (!this.A0E || this.A0I >= this.A0J) {
                pfq = (length <= 0 || this.A0J >= c132756McArr[0].A05) ? Pfq.A0D : z ? Pfq.A04 : Pfq.A03;
            } else {
                i4 = this.A0I;
                pfq = Pfq.A02;
            }
            arrayListA0t.add(pfq);
            c132756McA02 = A02(c132756McArr, i4);
            if (c132756McA02 != null) {
                i3 = c132756McA02.A0Q;
            }
        } else {
            arrayListA0t.add(Pfq.A06);
            i3 = this.A02;
        }
        if (i3 > iA00) {
            arrayListA0t.add(Pfq.A0F);
        }
        if (!c116015cw.A0C || (i8 = this.A04) <= 0) {
            iMin = Math.min(iA00, i3);
            i10 = i4;
        } else {
            iMin = Math.max(iA00, i8);
        }
        if (c132756Mc != null && (i5 = c132756Mc.A0Q) < iMin) {
            AbrContextAwareConfiguration abrContextAwareConfiguration = this.A07;
            C115315be c115315be = abrContextAwareConfiguration.abrSetting;
            float f = c115315be.dropRenderFrameRatioForPreventAbrUp;
            if (f < 1.0f && i >= c115315be.minFramesDropForPreventAbrUp && i2 >= c115315be.minFramesRenderedForPreventAbrUp) {
                float f2 = i + i2;
                if (i >= f * f2) {
                    int i13 = c115315be.minWatchableMos;
                    int iA06 = A06(c132756McArr);
                    float fA00 = MosScoreCalculation.A00(c132756Mc, iA06, abrContextAwareConfiguration.abrSetting.usePlaybackCsvqm);
                    float f3 = abrContextAwareConfiguration.abrSetting.minWidthMultiplierFrameDrop;
                    if (i13 <= 0 || fA00 <= 0.0f) {
                        i6 = 0;
                        int iMax = (f3 > 0.0f || iMin == Integer.MAX_VALUE) ? iMin : (int) (iMin * Math.max(f3, (abrContextAwareConfiguration.abrSetting.frameDropFactor * i2) / f2));
                        if (z2) {
                            if (abrContextAwareConfiguration.abrSetting.forceCurrentNoWatchableFormatFrameDrop) {
                                arrayListA0t.add(Pfq.A0B);
                                iMin = i5;
                            } else if (iMax < iMin) {
                                arrayListA0t.add(Pfq.A09);
                                iMin = iMax;
                            }
                        } else if (iMax >= iMin || iMax < i6) {
                            arrayListA0t.add(Pfq.A08);
                            iMin = i6;
                        }
                    } else {
                        float f4 = i13;
                        if (fA00 < f4) {
                            i6 = 0;
                            for (C132756Mc c132756Mc5 : c132756McArr) {
                                if (MosScoreCalculation.A00(c132756Mc5, iA06, abrContextAwareConfiguration.abrSetting.usePlaybackCsvqm) >= f4 && (i7 = c132756Mc5.A0Q) < iMin) {
                                    i6 = i7;
                                    z2 = true;
                                }
                            }
                        }
                        if (f3 > 0.0f) {
                            if (z2) {
                            }
                        }
                    }
                }
            }
        }
        int i14 = 0;
        for (C132756Mc c132756Mc6 : c132756McArr) {
            if (c132756Mc6.A0Q <= iMin && c132756Mc6.A05 > i14) {
                i14 = c132756Mc6.A05;
            }
        }
        if (i10 < 0 || i14 < i10) {
            i10 = i14;
        }
        if (c115825ca != null) {
            c115825ca.A02();
        }
        arrayListA0t.toString();
        int iA01 = A01(c132756McArr);
        if (iA01 <= i10) {
            return i10;
        }
        arrayListA0t.add(Pfq.A0A);
        return iA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A05(String str, String str2, ArrayList arrayList, C132756Mc[] c132756McArr, boolean z) {
        int iMax;
        long aocDefaultLimitUnintentionalKbps;
        long aocDefaultLimitIntentionalKbps;
        int iA04;
        int maxWidthToPrefetch;
        ArrayList arrayListA0t = arrayList;
        if (arrayList == null) {
            arrayListA0t = AnonymousClass001.A0t();
        }
        if (str != null) {
            this.A06.A05 = str;
        }
        if (str2 != null) {
            this.A06.A06 = str2;
        }
        int length = c132756McArr.length;
        if (length == 0) {
            return 0;
        }
        C132756Mc c132756Mc = c132756McArr[0];
        for (int i = 1; i < length; i++) {
            if (c132756McArr[i].A05 > c132756Mc.A05) {
                c132756Mc = c132756McArr[i];
            }
        }
        int i2 = c132756Mc == null ? 0 : c132756Mc.A05;
        boolean z2 = this.A0E;
        if (z2) {
            if (this.A0A) {
                C116015cw c116015cw = this.A06;
                if (!A03(c116015cw.A05, c116015cw.A06)) {
                }
            }
            iMax = 0;
            for (int i3 = length - 1; i3 >= 0; i3--) {
                if (!C6PB.A00(c132756McArr[i3]).A0C) {
                    iMax = Math.max(iMax, c132756McArr[i3].A05);
                }
            }
            this.A0I = iMax;
            C132756Mc c132756McA02 = A02(c132756McArr, this.A0I);
            if (c132756McA02 != null) {
                this.A0K = c132756McA02.A0Y;
            }
        } else {
            iMax = i2;
        }
        C115825ca c115825ca = this.A08;
        if ((c115825ca == null || !c115825ca.A02()) && this.A0F) {
            if (this.A0A) {
                C116015cw c116015cw2 = this.A06;
                if (A03(c116015cw2.A05, c116015cw2.A06)) {
                    iA04 = A04(null, arrayListA0t, c132756McArr, -1, -1, z);
                }
            }
            AbrContextAwareConfiguration abrContextAwareConfiguration = this.A07;
            if (abrContextAwareConfiguration != null) {
                aocDefaultLimitIntentionalKbps = abrContextAwareConfiguration.getAocDefaultLimitIntentionalKbps();
                aocDefaultLimitUnintentionalKbps = abrContextAwareConfiguration.getAocDefaultLimitUnintentionalKbps();
            } else {
                aocDefaultLimitUnintentionalKbps = 0;
                aocDefaultLimitIntentionalKbps = 0;
            }
            C116015cw c116015cw3 = this.A06;
            int iA00 = C6PJ.A00(c116015cw3.A01, c116015cw3.A07, c116015cw3.A03, c132756McArr, aocDefaultLimitUnintentionalKbps, aocDefaultLimitIntentionalKbps, abrContextAwareConfiguration.getAbrDurationForIntentional(), z, abrContextAwareConfiguration.useMaxBitrateForAOCIfLower());
            arrayListA0t.add(iA00 == i2 ? Pfq.A0D : z ? Pfq.A04 : Pfq.A03);
            int iA002 = A00(this.A05, c132756McArr, this.A00, this.A01, this.A0D, this.A0C);
            iA04 = 0;
            for (C132756Mc c132756Mc2 : c132756McArr) {
                if (c132756Mc2.A0Q <= iA002 && c132756Mc2.A05 > iA04) {
                    iA04 = c132756Mc2.A05;
                }
            }
            if (iA04 < iA00) {
                arrayListA0t.add(Pfq.A0F);
            } else {
                iA04 = iA00;
            }
        }
        if (iMax < iA04) {
            arrayListA0t.add(Pfq.A02);
            iA04 = iMax;
        }
        if (!z2 && (maxWidthToPrefetch = this.A07.getMaxWidthToPrefetch()) > 0) {
            int i4 = 0;
            for (C132756Mc c132756Mc3 : c132756McArr) {
                if (c132756Mc3.A0Q <= maxWidthToPrefetch && c132756Mc3.A05 > i4) {
                    i4 = c132756Mc3.A05;
                }
            }
            if (i4 == 0) {
                i4 = Integer.MAX_VALUE;
                for (C132756Mc c132756Mc4 : c132756McArr) {
                    if (c132756Mc4.A05 < i4) {
                        i4 = c132756Mc4.A05;
                    }
                }
            }
            if (i4 > 0) {
                if (this.A06.A0C) {
                    iA04 = i4;
                } else if (i4 < iA04) {
                    arrayListA0t.add(Pfq.A0E);
                    iA04 = i4;
                }
            }
        }
        int iA01 = A01(c132756McArr);
        if (iA04 < iA01) {
            arrayListA0t.add(Pfq.A0A);
            iA04 = iA01;
        }
        if (c115825ca != null) {
            c115825ca.A02();
        }
        arrayListA0t.toString();
        return iA04;
    }

    public int A06(C132756Mc[] c132756McArr) {
        if (this.A05 != null) {
            return AbstractC93764aE.A04(c132756McArr, C18O.A08(r1).widthPixels);
        }
        return 0;
    }
}
