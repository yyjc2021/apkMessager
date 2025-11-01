package p000X;

import com.facebook.common.dextricks.Constants;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.JaC */
/* loaded from: classes8.dex */
public final class C40982JaC {
    public MetaAILoggingParams A00;
    public CKR A01;
    public C41779JnP A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Function0 A0C;
    public Function1 A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public /* synthetic */ C40982JaC(CKR ckr, C41779JnP c41779JnP, String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2) {
        String str6 = str2;
        String str7 = str;
        boolean z3 = z;
        String str8 = str5;
        String str9 = str3;
        String strA0e = C18O.A0e();
        String strA0e2 = C18O.A0e();
        str7 = (i & 4) != 0 ? null : str7;
        str6 = (i & 32) != 0 ? null : str6;
        str9 = (i & 64) != 0 ? null : str9;
        str8 = (i & 256) != 0 ? null : str8;
        z3 = (i & 1024) != 0 ? false : z3;
        MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.TASK__BOTTOM_SHEET, null, strA0e2, strA0e, null, ckr.toString(), null, null, null, null, null);
        boolean z4 = (i & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) == 0 ? z2 : false;
        C24750yX.A0H(strA0e, 1, strA0e2);
        this.A04 = strA0e;
        this.A03 = strA0e2;
        this.A0B = str7;
        this.A09 = null;
        this.A0E = true;
        this.A06 = str6;
        this.A05 = str9;
        this.A08 = str4;
        this.A0A = str8;
        this.A02 = c41779JnP;
        this.A0H = z3;
        this.A0F = false;
        this.A01 = ckr;
        this.A00 = metaAILoggingParams;
        this.A0D = null;
        this.A0C = null;
        this.A0I = false;
        this.A07 = null;
        this.A0G = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final String A00() {
        return this.A0E ? this.A0F ? "656175869434325" : C18M.A00(17) : this.A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40982JaC) {
                C40982JaC c40982JaC = (C40982JaC) obj;
                if (!C24750yX.areEqual(this.A04, c40982JaC.A04) || !C24750yX.areEqual(this.A03, c40982JaC.A03) || !C24750yX.areEqual(this.A0B, c40982JaC.A0B) || !C24750yX.areEqual(this.A09, c40982JaC.A09) || this.A0E != c40982JaC.A0E || !C24750yX.areEqual(this.A06, c40982JaC.A06) || !C24750yX.areEqual(this.A05, c40982JaC.A05) || !C24750yX.areEqual(this.A08, c40982JaC.A08) || !C24750yX.areEqual(this.A0A, c40982JaC.A0A) || !C24750yX.areEqual(this.A02, c40982JaC.A02) || this.A0H != c40982JaC.A0H || this.A0F != c40982JaC.A0F || this.A01 != c40982JaC.A01 || !C24750yX.areEqual(this.A00, c40982JaC.A00) || !C24750yX.areEqual(this.A0D, c40982JaC.A0D) || !C24750yX.areEqual(this.A0C, c40982JaC.A0C) || this.A0I != c40982JaC.A0I || !C24750yX.areEqual(this.A07, c40982JaC.A07) || this.A0G != c40982JaC.A0G) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, (AnonymousClass001.A04(this.A08, (((AbstractC56782gY.A01((((AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A09)) * 31, this.A0E) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A0A)) * 31), this.A0H), this.A0F))) + AnonymousClass001.A00(this.A0D)) * 31) + AnonymousClass001.A00(this.A0C)) * 31, this.A0I) + AbstractC93734aB.A04(this.A07)) * 31, this.A0G);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAITaskParams(creationSessionId=");
        AbstractC36440HSv.A1Q(sbA0k, this.A04);
        sbA0k.append(this.A03);
        sbA0k.append(", taskId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", otid=");
        sbA0k.append(this.A09);
        sbA0k.append(", forceMetaAIThreadId=");
        sbA0k.append(this.A0E);
        sbA0k.append(ECE.A00(1));
        AbstractC36440HSv.A1I(sbA0k, this.A06);
        sbA0k.append(this.A05);
        sbA0k.append(", nonMetaAiThreadId=");
        sbA0k.append(this.A08);
        sbA0k.append(", prepopulatedMessage=");
        sbA0k.append(this.A0A);
        sbA0k.append(", uiConfig=");
        sbA0k.append(this.A02);
        sbA0k.append(", isE2EE=");
        sbA0k.append(this.A0H);
        sbA0k.append(", igMetaAIThread=");
        sbA0k.append(this.A0F);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A01);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A00);
        sbA0k.append(", taskCreationSuccessCallback=");
        sbA0k.append(this.A0D);
        sbA0k.append(", taskCreationFailureCallback=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isViewOnly=");
        sbA0k.append(this.A0I);
        sbA0k.append(", metaAiThreadId=");
        sbA0k.append(this.A07);
        sbA0k.append(", isBotThread=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0G);
    }
}
