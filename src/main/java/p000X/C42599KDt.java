package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Set;

/* renamed from: X.KDt */
/* loaded from: classes8.dex */
public final class C42599KDt implements InterfaceC21880Abz {
    public static volatile Integer A0P;
    public int A00;
    public int A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Set A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public Integer A00() {
        if (this.A0A.contains("contentSource")) {
            return this.A02;
        }
        if (A0P == null) {
            synchronized (this) {
                if (A0P == null) {
                    A0P = C0RG.A00;
                }
            }
        }
        return A0P;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42599KDt) {
                C42599KDt c42599KDt = (C42599KDt) obj;
                if (this.A0B != c42599KDt.A0B || !C24750yX.areEqual(this.A03, c42599KDt.A03) || !C24750yX.areEqual(this.A04, c42599KDt.A04) || this.A00 != c42599KDt.A00 || this.A01 != c42599KDt.A01 || A00() != c42599KDt.A00() || !C24750yX.areEqual(this.A05, c42599KDt.A05) || this.A0C != c42599KDt.A0C || this.A0D != c42599KDt.A0D || this.A0E != c42599KDt.A0E || this.A0F != c42599KDt.A0F || this.A0G != c42599KDt.A0G || this.A0H != c42599KDt.A0H || this.A0I != c42599KDt.A0I || this.A0J != c42599KDt.A0J || this.A0K != c42599KDt.A0K || this.A0L != c42599KDt.A0L || this.A0M != c42599KDt.A0M || !C24750yX.areEqual(this.A06, c42599KDt.A06) || !C24750yX.areEqual(this.A07, c42599KDt.A07) || this.A0N != c42599KDt.A0N || this.A0O != c42599KDt.A0O || !C24750yX.areEqual(this.A08, c42599KDt.A08) || !C24750yX.areEqual(this.A09, c42599KDt.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, (((((C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A05(this.A0B))) * 31) + this.A00) * 31) + this.A01) * 31) + AbstractC165647oU.A09(A00())), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L), this.A0M))), this.A0N), this.A0O)));
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaSyncPlaybackViewState{allowAnimations=");
        sbA0k.append(this.A0B);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A03);
        sbA0k.append(", attributionImageUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", chicletPlayerPositionX=");
        sbA0k.append(this.A00);
        sbA0k.append(", chicletPlayerTopMargin=");
        sbA0k.append(this.A01);
        sbA0k.append(", contentSource=");
        Integer numA00 = A00();
        if (numA00 != null) {
            switch (numA00.intValue()) {
                case 1:
                    str = "INSTAGRAM";
                    break;
                case 2:
                    str = "FACEBOOK_VIDEO";
                    break;
                case 3:
                    str = "MESSAGING";
                    break;
                default:
                    str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        AbstractC36440HSv.A1J(sbA0k, str);
        sbA0k.append(this.A05);
        sbA0k.append(", isAutoPlayShowing=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isChicletMode=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isChromeVisible=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isCroppedContent=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isCurrentMediaInfoSelected=");
        sbA0k.append(this.A0G);
        sbA0k.append(AbstractC165597oP.A00(250));
        sbA0k.append(this.A0H);
        sbA0k.append(", isFetchingContent=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isNonInteractableContent=");
        sbA0k.append(this.A0J);
        sbA0k.append(AbstractC165597oP.A00(252));
        sbA0k.append(this.A0K);
        sbA0k.append(AbstractC165597oP.A00(253));
        sbA0k.append(this.A0L);
        sbA0k.append(", isVideo=");
        sbA0k.append(this.A0M);
        sbA0k.append(", placeholderSubtitle=");
        sbA0k.append(this.A06);
        sbA0k.append(", placeholderTitle=");
        sbA0k.append(this.A07);
        sbA0k.append(", showMediaPickerEntry=");
        sbA0k.append(this.A0N);
        sbA0k.append(", showOverflowMenu=");
        sbA0k.append(this.A0O);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A08);
        sbA0k.append(", title=");
        return AbstractC165647oU.A0b(this.A09, sbA0k);
    }
}
