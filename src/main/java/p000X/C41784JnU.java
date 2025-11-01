package p000X;

import com.facebook.common.dextricks.Constants;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JnU */
/* loaded from: classes8.dex */
public final class C41784JnU {
    public float A00;
    public InterfaceC44169KsD A01;
    public InterfaceC44170KsE A02;
    public ImageAspectRatio A03;
    public ImagineGeneratedMedia A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;
    public boolean A09;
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

    public static /* synthetic */ C41784JnU A01(InterfaceC44169KsD interfaceC44169KsD, InterfaceC44170KsE interfaceC44170KsE, C41784JnU c41784JnU, ImagineGeneratedMedia imagineGeneratedMedia, String str, String str2, String str3, float f, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        InterfaceC44169KsD interfaceC44169KsD2 = interfaceC44169KsD;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        boolean z7 = z6;
        boolean z8 = z5;
        boolean z9 = z4;
        boolean z10 = z3;
        boolean z11 = z2;
        boolean z12 = z;
        float f2 = f;
        if ((i & 1) != 0) {
            imagineGeneratedMedia2 = c41784JnU.A04;
        }
        if ((i & 2) != 0) {
            interfaceC44169KsD2 = c41784JnU.A01;
        }
        if ((i & 4) != 0) {
            str6 = c41784JnU.A05;
        }
        List list = c41784JnU.A08;
        if ((i & 16) != 0) {
            f2 = c41784JnU.A00;
        }
        if ((i & 32) != 0) {
            z12 = c41784JnU.A0I;
        }
        if ((i & 64) != 0) {
            z11 = c41784JnU.A0G;
        }
        if ((i & 128) != 0) {
            z10 = c41784JnU.A09;
        }
        if ((i & 256) != 0) {
            z9 = c41784JnU.A0J;
        }
        if ((i & 512) != 0) {
            str5 = c41784JnU.A06;
        }
        if ((i & 1024) != 0) {
            interfaceC44170KsE = c41784JnU.A02;
        }
        boolean z13 = c41784JnU.A0B;
        boolean z14 = c41784JnU.A0H;
        boolean z15 = c41784JnU.A0D;
        boolean z16 = c41784JnU.A0E;
        ImageAspectRatio imageAspectRatio = c41784JnU.A03;
        boolean z17 = c41784JnU.A0A;
        boolean z18 = c41784JnU.A0K;
        if ((i & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            z8 = c41784JnU.A0C;
        }
        if ((i & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            z7 = c41784JnU.A0F;
        }
        if ((i & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
            str4 = c41784JnU.A07;
        }
        C18O.A1Q(interfaceC44169KsD2, 1, str5);
        C24750yX.A0G(imageAspectRatio, 15);
        C41784JnU c41784JnU2 = new C41784JnU();
        c41784JnU2.A04 = imagineGeneratedMedia2;
        c41784JnU2.A01 = interfaceC44169KsD2;
        c41784JnU2.A05 = str6;
        c41784JnU2.A08 = list;
        c41784JnU2.A00 = f2;
        c41784JnU2.A0I = z12;
        c41784JnU2.A0G = z11;
        c41784JnU2.A09 = z10;
        c41784JnU2.A0J = z9;
        c41784JnU2.A06 = str5;
        c41784JnU2.A02 = interfaceC44170KsE;
        c41784JnU2.A0B = z13;
        c41784JnU2.A0H = z14;
        c41784JnU2.A0D = z15;
        c41784JnU2.A0E = z16;
        c41784JnU2.A03 = imageAspectRatio;
        c41784JnU2.A0A = z17;
        c41784JnU2.A0K = z18;
        c41784JnU2.A0C = z8;
        c41784JnU2.A0F = z7;
        c41784JnU2.A07 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41784JnU2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41784JnU) {
                C41784JnU c41784JnU = (C41784JnU) obj;
                if (!C24750yX.areEqual(this.A04, c41784JnU.A04) || !C24750yX.areEqual(this.A01, c41784JnU.A01) || !C24750yX.areEqual(this.A05, c41784JnU.A05) || !C24750yX.areEqual(this.A08, c41784JnU.A08) || Float.compare(this.A00, c41784JnU.A00) != 0 || this.A0I != c41784JnU.A0I || this.A0G != c41784JnU.A0G || this.A09 != c41784JnU.A09 || this.A0J != c41784JnU.A0J || !C24750yX.areEqual(this.A06, c41784JnU.A06) || !C24750yX.areEqual(this.A02, c41784JnU.A02) || this.A0B != c41784JnU.A0B || this.A0H != c41784JnU.A0H || this.A0D != c41784JnU.A0D || this.A0E != c41784JnU.A0E || this.A03 != c41784JnU.A03 || this.A0A != c41784JnU.A0A || this.A0K != c41784JnU.A0K || this.A0C != c41784JnU.A0C || this.A0F != c41784JnU.A0F || !C24750yX.areEqual(this.A07, c41784JnU.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass001.A04(this.A06, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01((((AnonymousClass002.A03(this.A01, AnonymousClass001.A00(this.A04) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A08)) * 31, this.A00), this.A0I), this.A0G), this.A09), this.A0J)) + AnonymousClass001.A00(this.A02)) * 31, this.A0B), this.A0H), this.A0D), this.A0E)), this.A0A), this.A0K), this.A0C), this.A0F) + AbstractC93734aB.A04(this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineEditLandingPageUiState(currentMedia=");
        sbA0k.append(this.A04);
        sbA0k.append(", editState=");
        sbA0k.append(this.A01);
        sbA0k.append(", currentEditSuggestion=");
        sbA0k.append(this.A05);
        sbA0k.append(", suggestionsList=");
        sbA0k.append(this.A08);
        sbA0k.append(", trueAspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", isUndoAvailable=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isRedoAvailable=");
        sbA0k.append(this.A0G);
        sbA0k.append(", actionButtonEnabled=");
        sbA0k.append(this.A09);
        sbA0k.append(", reportButtonEnabled=");
        sbA0k.append(this.A0J);
        sbA0k.append(", promptBarPlaceholder=");
        sbA0k.append(this.A06);
        sbA0k.append(", lastAction=");
        sbA0k.append(this.A02);
        sbA0k.append(", isAnimateEnabled=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isRegenerateEnabled=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isEditBackdropMode=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isEmuEditEnabled=");
        sbA0k.append(this.A0E);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A03);
        sbA0k.append(", isAddMeEnabled=");
        sbA0k.append(this.A0A);
        sbA0k.append(", shouldShowFeedbackInPopover=");
        sbA0k.append(this.A0K);
        sbA0k.append(", isBaseScreen=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isPromptBarEnabled=");
        sbA0k.append(this.A0F);
        sbA0k.append(", promptBarText=");
        return AbstractC22360AkL.A0t(this.A07, sbA0k);
    }
}
