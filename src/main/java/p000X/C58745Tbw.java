package p000X;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tbw */
/* loaded from: classes11.dex */
public final class C58745Tbw implements UA9 {
    public C57252Sjh A00;
    public final int A01;
    public final TNE A02;
    public final TFH A03;
    public final U6H A04;
    public final S37 A05;
    public final CharSequence A06;
    public final InterfaceC60178UCi A07;
    public final String A08;
    public final List A09;
    public final List A0A;
    public final boolean A0B;

    /* JADX WARN: Code restructure failed: missing block: B:506:0x00b6, code lost:
    
        r18 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:502:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:818:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:838:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x0780 A[LOOP:5: B:842:0x077e->B:843:0x0780, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:846:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x0833 A[PHI: r4
      0x0833: PHI (r4v9 long) = (r4v8 long), (r4v21 long) binds: [B:609:0x0282, B:885:0x0831] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:887:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:893:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x00b6 A[EDGE_INSN: B:902:0x00b6->B:506:0x00b6 BREAK  A[LOOP:0: B:501:0x00a3->B:540:0x0151], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v166, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v86, types: [X.S3I, android.text.style.MetricAffectingSpan] */
    /* JADX WARN: Type inference failed for: r3v58, types: [X.TXk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v14, types: [android.text.Spannable, android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C58745Tbw(TNE tne, U6H u6h, InterfaceC60178UCi interfaceC60178UCi, String str, List list, List list2) {
        boolean zA1U;
        int size;
        int i;
        boolean z;
        long jA01;
        T8Z t8z;
        C59749Twk c59749Twk;
        String str2;
        TMz tMz;
        long j;
        float fA03;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        int size2;
        ArrayList arrayListA0u;
        int i2;
        String str3;
        float textSize;
        TNE tne2;
        InterfaceC60178UCi interfaceC60178UCi2;
        boolean z4;
        SpannableString spannableString;
        TGU tgu;
        TGU tgu2;
        C57300Skn c57300Skn;
        float fA00;
        C58446TGf c58446TGf;
        ArrayList arrayListA0r;
        int size3;
        int i3;
        C58741Tbs c58741Tbs;
        T8Z t8z2;
        C58741Tbs c58741Tbs2;
        int size4;
        int i4;
        boolean z5;
        int size5;
        int i5;
        int size6;
        int i6;
        int i7;
        int i8;
        int i9;
        S3H s3h;
        TXl tXl;
        C53587QQa c53587QQa;
        C53587QQa c53587QQa2;
        float textSize2;
        Locale locale;
        C53587QQa c53587QQa3;
        this.A08 = str;
        this.A02 = tne;
        this.A09 = list;
        this.A0A = list2;
        this.A04 = u6h;
        this.A07 = interfaceC60178UCi;
        float fAjX = interfaceC60178UCi.AjX();
        S37 s37 = new S37(1);
        ((TextPaint) s37).density = fAjX;
        s37.A02 = TGU.A02;
        s37.A00 = 3;
        s37.A01 = C58449TGk.A03;
        this.A05 = s37;
        C57300Skn c57300Skn2 = tne.A01;
        if (!((c57300Skn2 == null || (c53587QQa3 = c57300Skn2.A00) == null) ? false : AnonymousClass001.A1P(c53587QQa3.A00, 1))) {
            C58752Tc4 c58752Tc4 = (C58752Tc4) AbstractC58751Tc3.A00;
            U7V u7vA00 = c58752Tc4.A00;
            if (u7vA00 != null) {
                C24750yX.A0F(u7vA00);
                zA1U = AnonymousClass001.A1U(u7vA00.getValue());
            } else if (C53770Qaj.A09 != null) {
                u7vA00 = C58752Tc4.A00(c58752Tc4);
                c58752Tc4.A00 = u7vA00;
                C24750yX.A0F(u7vA00);
                zA1U = AnonymousClass001.A1U(u7vA00.getValue());
            } else {
                u7vA00 = AbstractC57777Suz.A00;
                zA1U = AnonymousClass001.A1U(u7vA00.getValue());
            }
        } else {
            zA1U = false;
        }
        this.A0B = zA1U;
        int i10 = tne.A00.A03;
        C59749Twk c59749Twk2 = tne.A02.A09;
        int i11 = 2;
        if (!AnonymousClass001.A1P(i10, 4)) {
            if (i10 == 5) {
                i11 = 3;
            } else if (i10 == 1) {
                i11 = 0;
            } else if (i10 == 2) {
                i11 = 1;
            } else {
                if (i10 != 3 && i10 != Integer.MIN_VALUE) {
                    throw AnonymousClass001.A0P("Invalid TextDirection.");
                }
                int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((c59749Twk2 == null || (locale = ((C57303Skq) c59749Twk2.A01.get(0)).A00) == null) ? Locale.getDefault() : locale);
                if (layoutDirectionFromLocale != 0 && layoutDirectionFromLocale == 1) {
                }
            }
        }
        this.A01 = i11;
        C59842TyY c59842TyY = new C59842TyY(this, 1);
        C58447TGg c58447TGg = tne.A00.A08;
        c58447TGg = c58447TGg == null ? C58447TGg.A02 : c58447TGg;
        boolean z6 = c58447TGg.A01;
        int flags = s37.getFlags();
        s37.setFlags(z6 ? flags | 128 : flags & (-129));
        int i12 = c58447TGg.A00;
        int i13 = 0;
        if (AnonymousClass001.A1P(i12, 1)) {
            s37.setFlags(s37.getFlags() | 64);
        } else if (i12 == 2) {
            s37.getFlags();
            i13 = 1;
        } else {
            if (i12 != 3) {
                s37.getFlags();
                C58741Tbs c58741Tbs3 = tne.A02;
                size = list.size();
                i = 0;
                while (true) {
                    if (i < size) {
                        break;
                    }
                    Object obj = list.get(i);
                    if (((TSL) obj).A02 instanceof C58741Tbs) {
                        z = true;
                        if (obj == null) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
                long j4 = c58741Tbs3.A01;
                jA01 = C58567TSv.A01(j4);
                if (jA01 == 4294967296L) {
                    textSize2 = jA01 == 8589934592L ? s37.getTextSize() * AbstractC56224RyX.A03(j4) : textSize2;
                    t8z = c58741Tbs3.A05;
                    if (t8z != null || c58741Tbs3.A06 != null || c58741Tbs3.A08 != null) {
                        C59566TsV c59566TsV = c58741Tbs3.A08;
                        c59566TsV = c59566TsV == null ? C59566TsV.A04 : c59566TsV;
                        C57301Sko c57301Sko = c58741Tbs3.A06;
                        int i14 = c57301Sko == null ? c57301Sko.A00 : 0;
                        C57301Sko c57301Sko2 = new C57301Sko();
                        c57301Sko2.A00 = i14;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C57302Skp c57302Skp = c58741Tbs3.A07;
                        int i15 = c57302Skp == null ? c57302Skp.A00 : 65535;
                        C57302Skp c57302Skp2 = new C57302Skp();
                        c57302Skp2.A00 = i15;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s37.setTypeface((Typeface) c59842TyY.invoke(t8z, c59566TsV, c57301Sko2, c57302Skp2));
                    }
                    c59749Twk = c58741Tbs3.A09;
                    if (c59749Twk != null) {
                        C59749Twk c59749Twk3 = C59749Twk.A02;
                        if (!c59749Twk.equals(AbstractC57425Sn4.A00())) {
                            ArrayList arrayListA1R = AnonymousClass177.A1R(c59749Twk);
                            Iterator it = c59749Twk.iterator();
                            while (it.hasNext()) {
                                arrayListA1R.add(((C57303Skq) it.next()).A00);
                            }
                            Locale[] localeArr = (Locale[]) arrayListA1R.toArray(new Locale[0]);
                            s37.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
                        }
                    }
                    str2 = c58741Tbs3.A0E;
                    if (str2 != null && !str2.equals("")) {
                        s37.setFontFeatureSettings(str2);
                    }
                    tMz = c58741Tbs3.A0D;
                    if (tMz != null && !tMz.equals(TMz.A02)) {
                        s37.setTextScaleX(s37.getTextScaleX() * tMz.A00);
                        s37.setTextSkewX(s37.getTextSkewX() + tMz.A01);
                    }
                    s37.A02(c58741Tbs3.A0C.Af4());
                    s37.setShader(null);
                    s37.A03(c58741Tbs3.A03);
                    s37.A05(c58741Tbs3.A0B);
                    s37.A04(c58741Tbs3.A04);
                    j = c58741Tbs3.A02;
                    if (C58567TSv.A01(j) == 4294967296L && AbstractC56224RyX.A03(j) != 0.0f) {
                        float textSize3 = s37.getTextSize() * s37.getTextScaleX();
                        float fDF9 = interfaceC60178UCi.DF9(j);
                        if (textSize3 != 0.0f) {
                            fA03 = fDF9 / textSize3;
                            s37.setLetterSpacing(fA03);
                        }
                    } else if (C58567TSv.A01(j) == 8589934592L) {
                        fA03 = AbstractC56224RyX.A03(j);
                        s37.setLetterSpacing(fA03);
                    }
                    j2 = c58741Tbs3.A00;
                    C57304Skr c57304Skr = c58741Tbs3.A0A;
                    if (z && C58567TSv.A01(j) == 4294967296L) {
                        z2 = true;
                        if (AbstractC56224RyX.A03(j) == 0.0f) {
                        }
                    } else {
                        z2 = false;
                    }
                    j3 = TVs.A05;
                    if (j2 != j3) {
                        z3 = j2 != TVs.A04;
                    }
                    boolean z7 = (c57304Skr == null || Float.compare(c57304Skr.A00, 0.0f) == 0) ? false : true;
                    if (z2) {
                        C58741Tbs c58741Tbs4 = new C58741Tbs(null, null, null, null, null, null, null, z7 ? c57304Skr : null, null, C58555TNz.A00(j3), null, null, C58567TSv.A01, j, z3 ? j2 : j3);
                        size2 = this.A09.size() + 1;
                        arrayListA0u = AnonymousClass001.A0u(size2);
                        i2 = 0;
                        while (i2 < size2) {
                            arrayListA0u.add(i2 == 0 ? new TSL(c58741Tbs4, "", 0, this.A08.length()) : this.A09.get(i2 - 1));
                            i2++;
                        }
                    } else if (z3 || z7) {
                        j = C58567TSv.A01;
                        C58741Tbs c58741Tbs42 = new C58741Tbs(null, null, null, null, null, null, null, z7 ? c57304Skr : null, null, C58555TNz.A00(j3), null, null, C58567TSv.A01, j, z3 ? j2 : j3);
                        size2 = this.A09.size() + 1;
                        arrayListA0u = AnonymousClass001.A0u(size2);
                        i2 = 0;
                        while (i2 < size2) {
                        }
                    } else {
                        arrayListA0u = this.A09;
                    }
                    str3 = this.A08;
                    textSize = this.A05.getTextSize();
                    tne2 = this.A02;
                    List list3 = this.A0A;
                    interfaceC60178UCi2 = this.A07;
                    z4 = this.A0B;
                    S3A s3a = AbstractC57776Suy.A00;
                    if (!z4 || C53770Qaj.A09 == null) {
                        spannableString = str3;
                    } else {
                        C57300Skn c57300Skn3 = tne2.A01;
                        CharSequence charSequenceA02 = C53770Qaj.A00().A02(str3, 0, str3.length(), (c57300Skn3 == null || (c53587QQa2 = c57300Skn3.A00) == null) ? 0 : AnonymousClass001.A1P(c53587QQa2.A00, 2));
                        C24750yX.A0F(charSequenceA02);
                        spannableString = charSequenceA02;
                    }
                    if (!arrayListA0u.isEmpty() || !list3.isEmpty() || !C24750yX.areEqual(tne2.A00.A07, C58446TGf.A02) || (tne2.A00.A04 & 1095216660480L) != 0) {
                        spannableString = spannableString instanceof Spannable ? spannableString : new SpannableString(spannableString);
                        tgu = tne2.A02.A0B;
                        tgu2 = TGU.A03;
                        if (C24750yX.areEqual(tgu, tgu2)) {
                            spannableString.setSpan(AbstractC57776Suy.A00, 0, str3.length(), 33);
                        }
                        c57300Skn = tne2.A01;
                        if (c57300Skn == null && (c53587QQa = c57300Skn.A00) != null && c53587QQa.A01) {
                            C58740Tbr c58740Tbr = tne2.A00;
                            if (c58740Tbr.A06 == null) {
                                float fA002 = A00(interfaceC60178UCi2, textSize, c58740Tbr.A04);
                                if (!Float.isNaN(fA002)) {
                                    ?? tXk = new TXk();
                                    tXk.A00 = fA002;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    tXl = tXk;
                                    spannableString.setSpan(tXl, 0, spannableString.length(), 33);
                                }
                                c58446TGf = tne2.A00.A07;
                                if (c58446TGf != null) {
                                }
                                arrayListA0r = C18O.A0r(arrayListA0u);
                                size3 = arrayListA0u.size();
                                while (i3 < size3) {
                                }
                                c58741Tbs = tne2.A02;
                                t8z2 = c58741Tbs.A05;
                                if (t8z2 == null) {
                                    C59566TsV c59566TsV2 = c58741Tbs.A08;
                                    C57301Sko c57301Sko3 = c58741Tbs.A06;
                                    C57302Skp c57302Skp3 = c58741Tbs.A07;
                                    long j5 = C58567TSv.A01;
                                    c58741Tbs2 = new C58741Tbs(null, null, t8z2, c57301Sko3, c57302Skp3, c59566TsV2, null, null, null, C58555TNz.A00(j3), null, null, j5, j5, j3);
                                    if (arrayListA0r.size() <= 1) {
                                    }
                                    size4 = arrayListA0u.size();
                                    z5 = false;
                                    while (i4 < size4) {
                                    }
                                    if (z5) {
                                    }
                                    if (c58446TGf != null) {
                                    }
                                    size5 = arrayListA0u.size();
                                    while (i5 < size5) {
                                    }
                                    size6 = list3.size();
                                    while (i6 < size6) {
                                    }
                                }
                            }
                        } else {
                            C58740Tbr c58740Tbr2 = tne2.A00;
                            C53595QQn c53595QQn = c58740Tbr2.A06;
                            c53595QQn = c53595QQn == null ? C53595QQn.A03 : c53595QQn;
                            fA00 = A00(interfaceC60178UCi2, textSize, c58740Tbr2.A04);
                            if (!Float.isNaN(fA00)) {
                                int length = (spannableString.length() == 0 || C0CQ.A00(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                                int i16 = c53595QQn.A02;
                                tXl = new TXl(fA00, c53595QQn.A00, length, (i16 & 1) > 0, C18O.A1T(i16 & 16), AnonymousClass001.A1P(c53595QQn.A01, 1));
                                spannableString.setSpan(tXl, 0, spannableString.length(), 33);
                            }
                            c58446TGf = tne2.A00.A07;
                            if (c58446TGf != null) {
                                long j6 = c58446TGf.A00;
                                if ((j6 != AbstractC58470THr.A01(0) || c58446TGf.A01 != AbstractC58470THr.A01(0)) && (j6 & 1095216660480L) != 0) {
                                    long j7 = c58446TGf.A01;
                                    if ((j7 & 1095216660480L) != 0) {
                                        long jA012 = C58567TSv.A01(j6);
                                        float fA032 = 0.0f;
                                        float fDF92 = AnonymousClass001.A1O((jA012 > 4294967296L ? 1 : (jA012 == 4294967296L ? 0 : -1))) ? interfaceC60178UCi2.DF9(j6) : jA012 == 8589934592L ? AbstractC56224RyX.A03(j6) * textSize : 0.0f;
                                        long jA013 = C58567TSv.A01(j7);
                                        if (jA013 == 4294967296L) {
                                            fA032 = interfaceC60178UCi2.DF9(j7);
                                        } else if (jA013 == 8589934592L) {
                                            fA032 = AbstractC56224RyX.A03(j7) * textSize;
                                        }
                                        spannableString.setSpan(new LeadingMarginSpan.Standard(AbstractC56225RyY.A04(fDF92), AbstractC56225RyY.A04(fA032)), 0, spannableString.length(), 33);
                                    }
                                }
                            }
                            arrayListA0r = C18O.A0r(arrayListA0u);
                            size3 = arrayListA0u.size();
                            for (i3 = 0; i3 < size3; i3++) {
                                Object obj2 = arrayListA0u.get(i3);
                                TSL tsl = (TSL) obj2;
                                if (tsl.A02 instanceof C58741Tbs) {
                                    C58741Tbs c58741Tbs5 = (C58741Tbs) tsl.A02;
                                    if (c58741Tbs5.A05 != null || c58741Tbs5.A06 != null || c58741Tbs5.A08 != null || ((C58741Tbs) tsl.A02).A07 != null) {
                                        C24750yX.A0K(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                                        arrayListA0r.add(obj2);
                                    }
                                }
                            }
                            c58741Tbs = tne2.A02;
                            t8z2 = c58741Tbs.A05;
                            if (t8z2 == null && c58741Tbs.A06 == null && c58741Tbs.A08 == null && c58741Tbs.A07 == null) {
                                c58741Tbs2 = null;
                            } else {
                                C59566TsV c59566TsV22 = c58741Tbs.A08;
                                C57301Sko c57301Sko32 = c58741Tbs.A06;
                                C57302Skp c57302Skp32 = c58741Tbs.A07;
                                long j52 = C58567TSv.A01;
                                c58741Tbs2 = new C58741Tbs(null, null, t8z2, c57301Sko32, c57302Skp32, c59566TsV22, null, null, null, C58555TNz.A00(j3), null, null, j52, j52, j3);
                            }
                            if (arrayListA0r.size() <= 1) {
                                int size7 = arrayListA0r.size();
                                int i17 = size7 * 2;
                                int[] iArr = new int[i17];
                                int size8 = arrayListA0r.size();
                                for (int i18 = 0; i18 < size8; i18++) {
                                    TSL tsl2 = (TSL) arrayListA0r.get(i18);
                                    iArr[i18] = tsl2.A01;
                                    iArr[i18 + size7] = tsl2.A00;
                                }
                                if (i17 > 1) {
                                    Arrays.sort(iArr);
                                } else if (i17 == 0) {
                                    throw new NoSuchElementException("Array is empty.");
                                }
                                int i19 = iArr[0];
                                for (int i20 = 0; i20 < i17; i20++) {
                                    int i21 = iArr[i20];
                                    if (i21 != i19) {
                                        int size9 = arrayListA0r.size();
                                        C58741Tbs c58741TbsA00 = c58741Tbs2;
                                        for (int i22 = 0; i22 < size9; i22++) {
                                            TSL tsl3 = (TSL) arrayListA0r.get(i22);
                                            if (tsl3.A01 != tsl3.A00 && TSL.A01(tsl3, i19, i21)) {
                                                C58741Tbs c58741Tbs6 = (C58741Tbs) tsl3.A02;
                                                c58741TbsA00 = c58741TbsA00 == null ? c58741Tbs6 : c58741TbsA00.A00(c58741Tbs6);
                                            }
                                        }
                                        if (c58741TbsA00 != null) {
                                            Integer numValueOf = Integer.valueOf(i19);
                                            Integer numValueOf2 = Integer.valueOf(i21);
                                            int iIntValue = numValueOf.intValue();
                                            int iIntValue2 = numValueOf2.intValue();
                                            T8Z t8z3 = c58741TbsA00.A05;
                                            C59566TsV c59566TsV3 = c58741TbsA00.A08;
                                            c59566TsV3 = c59566TsV3 == null ? C59566TsV.A04 : c59566TsV3;
                                            C57301Sko c57301Sko4 = c58741TbsA00.A06;
                                            int i23 = c57301Sko4 != null ? c57301Sko4.A00 : 0;
                                            C57301Sko c57301Sko5 = new C57301Sko();
                                            c57301Sko5.A00 = i23;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C57302Skp c57302Skp4 = c58741TbsA00.A07;
                                            int i24 = c57302Skp4 != null ? c57302Skp4.A00 : 65535;
                                            C57302Skp c57302Skp5 = new C57302Skp();
                                            c57302Skp5.A00 = i24;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            Typeface typeface = (Typeface) c59842TyY.invoke(t8z3, c59566TsV3, c57301Sko5, c57302Skp5);
                                            S3K s3k = new S3K();
                                            s3k.A00 = typeface;
                                            A01(spannableString, s3k, iIntValue, iIntValue2);
                                        }
                                        i19 = i21;
                                    }
                                }
                            } else if (!arrayListA0r.isEmpty()) {
                                C58741Tbs c58741TbsA002 = (C58741Tbs) ((TSL) arrayListA0r.get(0)).A02;
                                c58741TbsA002 = c58741Tbs2 != null ? c58741Tbs2.A00(c58741TbsA002) : c58741TbsA002;
                                int i25 = ((TSL) arrayListA0r.get(0)).A01;
                                int i26 = ((TSL) arrayListA0r.get(0)).A00;
                                T8Z t8z4 = c58741TbsA002.A05;
                                C59566TsV c59566TsV4 = c58741TbsA002.A08;
                                c59566TsV4 = c59566TsV4 == null ? C59566TsV.A04 : c59566TsV4;
                                C57301Sko c57301Sko6 = c58741TbsA002.A06;
                                int i27 = c57301Sko6 != null ? c57301Sko6.A00 : 0;
                                C57301Sko c57301Sko7 = new C57301Sko();
                                c57301Sko7.A00 = i27;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C57302Skp c57302Skp6 = c58741TbsA002.A07;
                                int i28 = c57302Skp6 != null ? c57302Skp6.A00 : 65535;
                                C57302Skp c57302Skp7 = new C57302Skp();
                                c57302Skp7.A00 = i28;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Typeface typeface2 = (Typeface) c59842TyY.invoke(t8z4, c59566TsV4, c57301Sko7, c57302Skp7);
                                S3K s3k2 = new S3K();
                                s3k2.A00 = typeface2;
                                A01(spannableString, s3k2, i25, i26);
                            }
                            size4 = arrayListA0u.size();
                            z5 = false;
                            for (i4 = 0; i4 < size4; i4++) {
                                TSL tslA0a = AbstractC56225RyY.A0a(arrayListA0u, i4);
                                if (tslA0a.A02 instanceof C58741Tbs) {
                                    int i29 = tslA0a.A01;
                                    int i30 = tslA0a.A00;
                                    if (i29 >= 0 && i29 < spannableString.length() && i30 > i29 && i30 <= spannableString.length()) {
                                        C58741Tbs c58741Tbs7 = (C58741Tbs) tslA0a.A02;
                                        C57304Skr c57304Skr2 = c58741Tbs7.A0A;
                                        if (c57304Skr2 != null) {
                                            float f = c57304Skr2.A00;
                                            S3F s3f = new S3F();
                                            s3f.A00 = f;
                                            A01(spannableString, s3f, i29, i30);
                                        }
                                        long jAf4 = c58741Tbs7.A0C.Af4();
                                        if (jAf4 != 16) {
                                            spannableString.setSpan(new ForegroundColorSpan(TSS.A01(jAf4)), i29, i30, 33);
                                        }
                                        TGU tgu3 = c58741Tbs7.A0B;
                                        if (tgu3 != null) {
                                            int i31 = tgu3.A00;
                                            boolean zA1P = AnonymousClass001.A1P(tgu2.A00 | i31, i31);
                                            boolean zA1P2 = AnonymousClass001.A1P(TGU.A01.A00 | i31, i31);
                                            S38 s38 = new S38();
                                            s38.A01 = zA1P;
                                            s38.A00 = zA1P2;
                                            A01(spannableString, s38, i29, i30);
                                        }
                                        THo.A01(spannableString, interfaceC60178UCi2, i29, i30, c58741Tbs7.A01);
                                        String str4 = c58741Tbs7.A0E;
                                        if (str4 != null) {
                                            S3G s3g = new S3G();
                                            s3g.A00 = str4;
                                            A01(spannableString, s3g, i29, i30);
                                        }
                                        TMz tMz2 = c58741Tbs7.A0D;
                                        if (tMz2 != null) {
                                            spannableString.setSpan(new ScaleXSpan(tMz2.A00), i29, i30, 33);
                                            float f2 = tMz2.A01;
                                            S3J s3j = new S3J();
                                            s3j.A00 = f2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            spannableString.setSpan(s3j, i29, i30, 33);
                                        }
                                        THo.A00(spannableString, c58741Tbs7.A09, i29, i30);
                                        long j8 = c58741Tbs7.A00;
                                        if (j8 != 16) {
                                            spannableString.setSpan(new BackgroundColorSpan(TSS.A01(j8)), i29, i30, 33);
                                        }
                                        C58449TGk c58449TGk = c58741Tbs7.A03;
                                        if (c58449TGk != null) {
                                            int iA01 = TSS.A01(c58449TGk.A01);
                                            long j9 = c58449TGk.A02;
                                            float fA003 = AbstractC36440HSv.A00(j9);
                                            float fA033 = AbstractC56224RyX.A03(j9);
                                            float f3 = c58449TGk.A00;
                                            f3 = f3 == 0.0f ? Float.MIN_VALUE : f3;
                                            S39 s39 = new S39();
                                            s39.A03 = iA01;
                                            s39.A00 = fA003;
                                            s39.A01 = fA033;
                                            s39.A02 = f3;
                                            A01(spannableString, s39, i29, i30);
                                        }
                                        SZ6 sz6 = c58741Tbs7.A04;
                                        if (sz6 != null) {
                                            S3C s3c = new S3C();
                                            s3c.A00 = sz6;
                                            A01(spannableString, s3c, i29, i30);
                                        }
                                        long j10 = c58741Tbs7.A02;
                                        if (C58567TSv.A01(j10) == 4294967296L || C58567TSv.A01(j10) == 8589934592L) {
                                            z5 = true;
                                        }
                                    }
                                }
                            }
                            if (z5) {
                                int size10 = arrayListA0u.size();
                                for (int i32 = 0; i32 < size10; i32++) {
                                    TSL tslA0a2 = AbstractC56225RyY.A0a(arrayListA0u, i32);
                                    U6F u6f = (U6F) tslA0a2.A02;
                                    if (u6f instanceof C58741Tbs) {
                                        int i33 = tslA0a2.A01;
                                        int i34 = tslA0a2.A00;
                                        if (i33 >= 0 && i33 < spannableString.length() && i34 > i33 && i34 <= spannableString.length()) {
                                            long j11 = ((C58741Tbs) u6f).A02;
                                            long jA014 = C58567TSv.A01(j11);
                                            if (jA014 == 4294967296L) {
                                                float fDF93 = interfaceC60178UCi2.DF9(j11);
                                                ?? s3i = new S3I();
                                                s3i.A00 = fDF93;
                                                s3h = s3i;
                                            } else if (jA014 == 8589934592L) {
                                                float fA034 = AbstractC56224RyX.A03(j11);
                                                S3H s3h2 = new S3H();
                                                s3h2.A00 = fA034;
                                                s3h = s3h2;
                                            }
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            spannableString.setSpan(s3h, i33, i34, 33);
                                        }
                                    }
                                }
                            }
                            if (c58446TGf != null) {
                                long j12 = c58446TGf.A00;
                                if (C58567TSv.A01(j12) == 4294967296L) {
                                    interfaceC60178UCi2.DF9(j12);
                                }
                            }
                            size5 = arrayListA0u.size();
                            for (i5 = 0; i5 < size5; i5++) {
                                arrayListA0u.get(i5);
                            }
                            size6 = list3.size();
                            for (i6 = 0; i6 < size6; i6++) {
                                TSL tslA0a3 = AbstractC56225RyY.A0a(list3, i6);
                                Sl8 sl8 = (Sl8) tslA0a3.A02;
                                int i35 = tslA0a3.A01;
                                int i36 = tslA0a3.A00;
                                for (Object obj3 : spannableString.getSpans(i35, i36, AbstractC51369Orp.class)) {
                                    spannableString.removeSpan(obj3);
                                }
                                long j13 = sl8.A02;
                                float fA035 = AbstractC56224RyX.A03(j13);
                                long jA015 = C58567TSv.A01(j13);
                                if (jA015 == 4294967296L) {
                                    i7 = 0;
                                } else {
                                    i7 = 2;
                                    if (jA015 == 8589934592L) {
                                        i7 = 1;
                                    }
                                }
                                long j14 = sl8.A01;
                                float fA036 = AbstractC56224RyX.A03(j14);
                                long jA016 = C58567TSv.A01(j14);
                                if (jA016 == 4294967296L) {
                                    i8 = 0;
                                } else {
                                    i8 = 2;
                                    if (jA016 == 8589934592L) {
                                        i8 = 1;
                                    }
                                }
                                float fApI = interfaceC60178UCi2.ApI() * interfaceC60178UCi2.AjX();
                                int i37 = sl8.A00;
                                if (i37 == 1) {
                                    i9 = 0;
                                } else if (i37 == 2) {
                                    i9 = 1;
                                } else if (i37 == 3) {
                                    i9 = 2;
                                } else if (i37 == 4) {
                                    i9 = 3;
                                } else if (i37 == 5) {
                                    i9 = 4;
                                } else if (i37 == 6) {
                                    i9 = 5;
                                } else {
                                    if (i37 != 7) {
                                        throw AnonymousClass001.A0P("Invalid PlaceholderVerticalAlign");
                                    }
                                    i9 = 6;
                                }
                                S3L s3l = new S3L();
                                s3l.A02 = fA035;
                                s3l.A06 = i7;
                                s3l.A00 = fA036;
                                s3l.A03 = i8;
                                s3l.A01 = fApI;
                                s3l.A04 = i9;
                                A01(spannableString, s3l, i35, i36);
                            }
                        }
                    }
                    this.A06 = spannableString;
                    S37 s372 = this.A05;
                    int i38 = this.A01;
                    TFH tfh = new TFH();
                    tfh.A05 = spannableString;
                    tfh.A04 = s372;
                    tfh.A02 = i38;
                    tfh.A00 = Float.NaN;
                    tfh.A01 = Float.NaN;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = tfh;
                }
                textSize2 = interfaceC60178UCi.DF9(j4);
                s37.setTextSize(textSize2);
                t8z = c58741Tbs3.A05;
                if (t8z != null) {
                    C59566TsV c59566TsV5 = c58741Tbs3.A08;
                    if (c59566TsV5 == null) {
                    }
                    C57301Sko c57301Sko8 = c58741Tbs3.A06;
                    if (c57301Sko8 == null) {
                    }
                    C57301Sko c57301Sko22 = new C57301Sko();
                    c57301Sko22.A00 = i14;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C57302Skp c57302Skp8 = c58741Tbs3.A07;
                    if (c57302Skp8 == null) {
                    }
                    C57302Skp c57302Skp22 = new C57302Skp();
                    c57302Skp22.A00 = i15;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    s37.setTypeface((Typeface) c59842TyY.invoke(t8z, c59566TsV5, c57301Sko22, c57302Skp22));
                }
                c59749Twk = c58741Tbs3.A09;
                if (c59749Twk != null) {
                }
                str2 = c58741Tbs3.A0E;
                if (str2 != null) {
                    s37.setFontFeatureSettings(str2);
                }
                tMz = c58741Tbs3.A0D;
                if (tMz != null) {
                    s37.setTextScaleX(s37.getTextScaleX() * tMz.A00);
                    s37.setTextSkewX(s37.getTextSkewX() + tMz.A01);
                }
                s37.A02(c58741Tbs3.A0C.Af4());
                s37.setShader(null);
                s37.A03(c58741Tbs3.A03);
                s37.A05(c58741Tbs3.A0B);
                s37.A04(c58741Tbs3.A04);
                j = c58741Tbs3.A02;
                if (C58567TSv.A01(j) == 4294967296L) {
                    if (C58567TSv.A01(j) == 8589934592L) {
                    }
                }
                j2 = c58741Tbs3.A00;
                C57304Skr c57304Skr3 = c58741Tbs3.A0A;
                if (z) {
                    z2 = false;
                }
                j3 = TVs.A05;
                if (j2 != j3) {
                }
                if (c57304Skr3 == null) {
                }
                if (z2) {
                }
                str3 = this.A08;
                textSize = this.A05.getTextSize();
                tne2 = this.A02;
                List list32 = this.A0A;
                interfaceC60178UCi2 = this.A07;
                z4 = this.A0B;
                S3A s3a2 = AbstractC57776Suy.A00;
                if (z4) {
                    spannableString = str3;
                }
                if (!arrayListA0u.isEmpty()) {
                    spannableString = spannableString instanceof Spannable ? spannableString : new SpannableString(spannableString);
                    tgu = tne2.A02.A0B;
                    tgu2 = TGU.A03;
                    if (C24750yX.areEqual(tgu, tgu2)) {
                    }
                    c57300Skn = tne2.A01;
                    if (c57300Skn == null) {
                        C58740Tbr c58740Tbr22 = tne2.A00;
                        C53595QQn c53595QQn2 = c58740Tbr22.A06;
                        if (c53595QQn2 == null) {
                        }
                        fA00 = A00(interfaceC60178UCi2, textSize, c58740Tbr22.A04);
                        if (!Float.isNaN(fA00)) {
                        }
                        c58446TGf = tne2.A00.A07;
                        if (c58446TGf != null) {
                        }
                        arrayListA0r = C18O.A0r(arrayListA0u);
                        size3 = arrayListA0u.size();
                        while (i3 < size3) {
                        }
                        c58741Tbs = tne2.A02;
                        t8z2 = c58741Tbs.A05;
                        if (t8z2 == null) {
                        }
                    }
                }
                this.A06 = spannableString;
                S37 s3722 = this.A05;
                int i382 = this.A01;
                TFH tfh2 = new TFH();
                tfh2.A05 = spannableString;
                tfh2.A04 = s3722;
                tfh2.A02 = i382;
                tfh2.A00 = Float.NaN;
                tfh2.A01 = Float.NaN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = tfh2;
            }
            s37.getFlags();
        }
        s37.setHinting(i13);
        C58741Tbs c58741Tbs32 = tne.A02;
        size = list.size();
        i = 0;
        while (true) {
            if (i < size) {
            }
            i++;
        }
        long j42 = c58741Tbs32.A01;
        jA01 = C58567TSv.A01(j42);
        if (jA01 == 4294967296L) {
        }
        s37.setTextSize(textSize2);
        t8z = c58741Tbs32.A05;
        if (t8z != null) {
        }
        c59749Twk = c58741Tbs32.A09;
        if (c59749Twk != null) {
        }
        str2 = c58741Tbs32.A0E;
        if (str2 != null) {
        }
        tMz = c58741Tbs32.A0D;
        if (tMz != null) {
        }
        s37.A02(c58741Tbs32.A0C.Af4());
        s37.setShader(null);
        s37.A03(c58741Tbs32.A03);
        s37.A05(c58741Tbs32.A0B);
        s37.A04(c58741Tbs32.A04);
        j = c58741Tbs32.A02;
        if (C58567TSv.A01(j) == 4294967296L) {
        }
        j2 = c58741Tbs32.A00;
        C57304Skr c57304Skr32 = c58741Tbs32.A0A;
        if (z) {
        }
        j3 = TVs.A05;
        if (j2 != j3) {
        }
        if (c57304Skr32 == null) {
        }
        if (z2) {
        }
        str3 = this.A08;
        textSize = this.A05.getTextSize();
        tne2 = this.A02;
        List list322 = this.A0A;
        interfaceC60178UCi2 = this.A07;
        z4 = this.A0B;
        S3A s3a22 = AbstractC57776Suy.A00;
        if (z4) {
        }
        if (!arrayListA0u.isEmpty()) {
        }
        this.A06 = spannableString;
        S37 s37222 = this.A05;
        int i3822 = this.A01;
        TFH tfh22 = new TFH();
        tfh22.A05 = spannableString;
        tfh22.A04 = s37222;
        tfh22.A02 = i3822;
        tfh22.A00 = Float.NaN;
        tfh22.A01 = Float.NaN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = tfh22;
    }

    public static final float A00(InterfaceC60178UCi interfaceC60178UCi, float f, long j) {
        float fA03;
        long jA01 = C58567TSv.A01(j);
        if (jA01 == 4294967296L) {
            if (interfaceC60178UCi.ApI() <= 1.05d) {
                return interfaceC60178UCi.DF9(j);
            }
            fA03 = AbstractC56224RyX.A03(j) / AbstractC56224RyX.A03(interfaceC60178UCi.DFF(f));
        } else {
            if (jA01 != 8589934592L) {
                return Float.NaN;
            }
            fA03 = AbstractC56224RyX.A03(j);
        }
        return fA03 * f;
    }

    public static void A01(Spannable spannable, Object obj, int i, int i2) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannable.setSpan(obj, i, i2, 33);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // p000X.UA9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ArB() {
        C57300Skn c57300Skn;
        C53587QQa c53587QQa;
        C57252Sjh c57252Sjh = this.A00;
        if (c57252Sjh != null && c57252Sjh.A00()) {
            return true;
        }
        if (!this.A0B && ((c57300Skn = this.A02.A01) == null || (c53587QQa = c57300Skn.A00) == null || c53587QQa.A00 != 1)) {
            C58752Tc4 c58752Tc4 = (C58752Tc4) AbstractC58751Tc3.A00;
            U7V u7vA00 = c58752Tc4.A00;
            if (u7vA00 != null) {
                C24750yX.A0F(u7vA00);
                if (AnonymousClass001.A1U(u7vA00.getValue())) {
                    return true;
                }
            } else if (C53770Qaj.A09 != null) {
                u7vA00 = C58752Tc4.A00(c58752Tc4);
                c58752Tc4.A00 = u7vA00;
                C24750yX.A0F(u7vA00);
                if (AnonymousClass001.A1U(u7vA00.getValue())) {
                }
            } else {
                u7vA00 = AbstractC57777Suz.A00;
                if (AnonymousClass001.A1U(u7vA00.getValue())) {
                }
            }
        }
        return false;
    }

    @Override // p000X.UA9
    public float Ay1() {
        return this.A03.A01();
    }

    @Override // p000X.UA9
    public float B0U() {
        float desiredWidth;
        TFH tfh = this.A03;
        float f = tfh.A01;
        if (!Float.isNaN(f)) {
            return f;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(tfh.A04.getTextLocale());
        CharSequence charSequence = tfh.A05;
        int length = charSequence.length();
        C59748Twj c59748Twj = new C59748Twj();
        c59748Twj.A02 = charSequence;
        c59748Twj.A00 = length;
        c59748Twj.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lineInstance.setText(c59748Twj);
        PriorityQueue priorityQueue = new PriorityQueue(10, new C56262RzE(6));
        int next = lineInstance.next();
        int i = next;
        int i2 = 0;
        while (next != -1) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(C18O.A0y(Integer.valueOf(i2), next));
            } else {
                C03R c03r = (C03R) priorityQueue.peek();
                if (c03r != null && AbstractC22356AkH.A04(c03r) - AbstractC22357AkI.A04(c03r) < next - i2) {
                    priorityQueue.poll();
                    priorityQueue.add(C18O.A0y(Integer.valueOf(i2), next));
                }
            }
            next = lineInstance.next();
            i2 = i;
            i = next;
        }
        if (priorityQueue.isEmpty()) {
            desiredWidth = 0.0f;
        } else {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                throw AnonymousClass001.A14();
            }
            C03R c03r2 = (C03R) it.next();
            desiredWidth = Layout.getDesiredWidth(TFH.A00(tfh), AbstractC22357AkI.A04(c03r2), AbstractC22356AkH.A04(c03r2), tfh.A04);
            while (it.hasNext()) {
                C03R c03r3 = (C03R) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(TFH.A00(tfh), AbstractC22357AkI.A04(c03r3), AbstractC22356AkH.A04(c03r3), tfh.A04));
            }
        }
        tfh.A01 = desiredWidth;
        return desiredWidth;
    }
}
