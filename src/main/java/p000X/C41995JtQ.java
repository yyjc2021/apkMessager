package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtQ */
/* loaded from: classes8.dex */
public final class C41995JtQ {
    public float A00;
    public InterfaceC44169KsD A01;
    public InterfaceC44170KsE A02;
    public ImagineGeneratedMedia A03;
    public ImagineGeneratedMedia A04;
    public EnumC39904Iwn A05;
    public Integer A06;
    public String A07;
    public List A08;
    public Map A09;
    public boolean A0A;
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

    public C41995JtQ() {
        KM1 km1 = KM1.A00;
        Integer num = C0RG.A01;
        C17700kr c17700kr = C17700kr.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        C18O.A1O(km1, 3, c17700kr);
        C24750yX.A0G(c08540FuA0E, 9);
        this.A03 = null;
        this.A04 = null;
        this.A01 = km1;
        this.A0I = true;
        this.A06 = num;
        this.A08 = c17700kr;
        this.A07 = null;
        this.A05 = null;
        this.A09 = c08540FuA0E;
        this.A00 = 1.0f;
        this.A0K = true;
        this.A0G = false;
        this.A0E = false;
        this.A0A = true;
        this.A0H = true;
        this.A0B = true;
        this.A0F = false;
        this.A0D = true;
        this.A02 = null;
        this.A0C = true;
        this.A0J = false;
        this.A0L = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C41995JtQ A01(InterfaceC44169KsD interfaceC44169KsD, InterfaceC44170KsE interfaceC44170KsE, C41995JtQ c41995JtQ, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, EnumC39904Iwn enumC39904Iwn, Integer num, String str, List list, Map map, float f, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        InterfaceC44169KsD interfaceC44169KsD2 = interfaceC44169KsD;
        Map map2 = map;
        EnumC39904Iwn enumC39904Iwn2 = enumC39904Iwn;
        String str2 = str;
        List list2 = list;
        Integer num2 = num;
        ImagineGeneratedMedia imagineGeneratedMedia3 = imagineGeneratedMedia2;
        ImagineGeneratedMedia imagineGeneratedMedia4 = imagineGeneratedMedia;
        boolean z8 = z7;
        boolean z9 = z6;
        boolean z10 = z5;
        boolean z11 = z4;
        boolean z12 = z3;
        boolean z13 = z2;
        float f2 = f;
        boolean z14 = z;
        if ((i & 1) != 0) {
            imagineGeneratedMedia4 = c41995JtQ.A03;
        }
        if ((i & 2) != 0) {
            imagineGeneratedMedia3 = c41995JtQ.A04;
        }
        if ((i & 4) != 0) {
            interfaceC44169KsD2 = c41995JtQ.A01;
        }
        if ((i & 8) != 0) {
            z14 = c41995JtQ.A0I;
        }
        if ((i & 16) != 0) {
            num2 = c41995JtQ.A06;
        }
        if ((i & 32) != 0) {
            list2 = c41995JtQ.A08;
        }
        if ((i & 64) != 0) {
            str2 = c41995JtQ.A07;
        }
        if ((i & 128) != 0) {
            enumC39904Iwn2 = c41995JtQ.A05;
        }
        if ((i & 256) != 0) {
            map2 = c41995JtQ.A09;
        }
        if ((i & 512) != 0) {
            f2 = c41995JtQ.A00;
        }
        boolean z15 = c41995JtQ.A0K;
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            z13 = c41995JtQ.A0G;
        }
        if ((i & 4096) != 0) {
            z12 = c41995JtQ.A0E;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            z11 = c41995JtQ.A0A;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            z10 = c41995JtQ.A0H;
        }
        boolean z16 = c41995JtQ.A0B;
        if ((i & 65536) != 0) {
            z9 = c41995JtQ.A0F;
        }
        if ((i & 131072) != 0) {
            z8 = c41995JtQ.A0D;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            interfaceC44170KsE = c41995JtQ.A02;
        }
        boolean z17 = c41995JtQ.A0C;
        boolean z18 = c41995JtQ.A0J;
        boolean z19 = c41995JtQ.A0L;
        C18O.A1N(interfaceC44169KsD2, 2, list2);
        C24750yX.A0G(map2, 8);
        C41995JtQ c41995JtQ2 = new C41995JtQ();
        c41995JtQ2.A03 = imagineGeneratedMedia4;
        c41995JtQ2.A04 = imagineGeneratedMedia3;
        c41995JtQ2.A01 = interfaceC44169KsD2;
        c41995JtQ2.A0I = z14;
        c41995JtQ2.A06 = num2;
        c41995JtQ2.A08 = list2;
        c41995JtQ2.A07 = str2;
        c41995JtQ2.A05 = enumC39904Iwn2;
        c41995JtQ2.A09 = map2;
        c41995JtQ2.A00 = f2;
        c41995JtQ2.A0K = z15;
        c41995JtQ2.A0G = z13;
        c41995JtQ2.A0E = z12;
        c41995JtQ2.A0A = z11;
        c41995JtQ2.A0H = z10;
        c41995JtQ2.A0B = z16;
        c41995JtQ2.A0F = z9;
        c41995JtQ2.A0D = z8;
        c41995JtQ2.A02 = interfaceC44170KsE;
        c41995JtQ2.A0C = z17;
        c41995JtQ2.A0J = z18;
        c41995JtQ2.A0L = z19;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41995JtQ2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41995JtQ) {
                C41995JtQ c41995JtQ = (C41995JtQ) obj;
                if (!C24750yX.areEqual(this.A03, c41995JtQ.A03) || !C24750yX.areEqual(this.A04, c41995JtQ.A04) || !C24750yX.areEqual(this.A01, c41995JtQ.A01) || this.A0I != c41995JtQ.A0I || this.A06 != c41995JtQ.A06 || !C24750yX.areEqual(this.A08, c41995JtQ.A08) || !C24750yX.areEqual(this.A07, c41995JtQ.A07) || this.A05 != c41995JtQ.A05 || !C24750yX.areEqual(this.A09, c41995JtQ.A09) || Float.compare(this.A00, c41995JtQ.A00) != 0 || this.A0K != c41995JtQ.A0K || this.A0G != c41995JtQ.A0G || this.A0E != c41995JtQ.A0E || this.A0A != c41995JtQ.A0A || this.A0H != c41995JtQ.A0H || this.A0B != c41995JtQ.A0B || this.A0F != c41995JtQ.A0F || this.A0D != c41995JtQ.A0D || !C24750yX.areEqual(this.A02, c41995JtQ.A02) || this.A0C != c41995JtQ.A0C || this.A0J != c41995JtQ.A0J || this.A0L != c41995JtQ.A0L) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        int iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, ((AnonymousClass001.A00(this.A03) * 31) + AnonymousClass001.A00(this.A04)) * 31), this.A0I);
        Integer num = this.A06;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "LOADING";
                    break;
                case 2:
                    str = "ERROR";
                    break;
                default:
                    str = "SUGGESTIONS";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01(AnonymousClass002.A03(this.A09, (((AnonymousClass002.A03(this.A08, (iA01 + iA04) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A05)) * 31), this.A00), this.A0K), this.A0G), this.A0E), this.A0A), this.A0H), this.A0B), this.A0F), this.A0D) + AbstractC93734aB.A02(this.A02)) * 31, this.A0C), this.A0J), this.A0L);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditCanvasLandingPageUiState(currentMedia=");
        sbA0k.append(this.A03);
        sbA0k.append(", parentMedia=");
        sbA0k.append(this.A04);
        sbA0k.append(", editScreenState=");
        sbA0k.append(this.A01);
        sbA0k.append(", showCanvasFooter=");
        sbA0k.append(this.A0I);
        sbA0k.append(", canvasFooterLayoutType=");
        Integer num = this.A06;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "LOADING";
                    break;
                case 2:
                    str = "ERROR";
                    break;
                default:
                    str = "SUGGESTIONS";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", suggestionPills=");
        sbA0k.append(this.A08);
        sbA0k.append(", selectedPillId=");
        sbA0k.append(this.A07);
        sbA0k.append(", selectedPillType=");
        sbA0k.append(this.A05);
        sbA0k.append(", selectedSuggestions=");
        sbA0k.append(this.A09);
        sbA0k.append(", trueAspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", showHeaderButtons=");
        sbA0k.append(this.A0K);
        sbA0k.append(", isUndoAvailable=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isRedoAvailable=");
        sbA0k.append(this.A0E);
        sbA0k.append(", actionButtonEnabled=");
        sbA0k.append(this.A0A);
        sbA0k.append(", reportButtonEnabled=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isAnimateEnabled=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isRegenerateEnabled=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isPromptBarEnabled=");
        sbA0k.append(this.A0D);
        sbA0k.append(", lastAction=");
        sbA0k.append(this.A02);
        sbA0k.append(", isPillBarEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", showDescribeTile=");
        sbA0k.append(this.A0J);
        sbA0k.append(", showUploadTile=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0L);
    }
}
