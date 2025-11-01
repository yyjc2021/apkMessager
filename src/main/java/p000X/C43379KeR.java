package p000X;

import android.net.Uri;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.KeR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43379KeR extends C0RQ implements Function0 {
    public final /* synthetic */ C41774JnK $item;
    public final /* synthetic */ int $itemIndex;
    public final /* synthetic */ String $sectionName;
    public final /* synthetic */ EnumC39811IvI $suggestionLayout;
    public final /* synthetic */ C38524IOr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43379KeR(C38524IOr c38524IOr, C41774JnK c41774JnK, EnumC39811IvI enumC39811IvI, String str, int i) {
        super(0);
        this.$suggestionLayout = enumC39811IvI;
        this.this$0 = c38524IOr;
        this.$item = c41774JnK;
        this.$sectionName = str;
        this.$itemIndex = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Uri uri;
        EnumC39811IvI enumC39811IvI;
        String str;
        String str2;
        InspirationViewModel inspirationViewModel;
        C39484Ipn c39484Ipn;
        EnumC39811IvI enumC39811IvI2 = this.$suggestionLayout;
        EnumC39811IvI enumC39811IvI3 = EnumC39811IvI.A02;
        if (enumC39811IvI2 == enumC39811IvI3) {
            InspirationViewModel inspirationViewModel2 = this.this$0.A02;
            uri = this.$item.A00;
            String strValueOf = String.valueOf(uri);
            C39482Ipl c39482Ipl = new C39482Ipl();
            c39482Ipl.A00 = strValueOf;
            c39484Ipn = c39482Ipl;
            inspirationViewModel = inspirationViewModel2;
        } else {
            if (enumC39811IvI2 != EnumC39811IvI.A04 || !C24750yX.areEqual(this.$item.A04, EnumC40035Iz1.A0I.toString())) {
                boolean zAreEqual = C24750yX.areEqual(this.$item.A04, EnumC40035Iz1.A0a.toString());
                InspirationViewModel inspirationViewModel3 = this.this$0.A02;
                C41774JnK c41774JnK = this.$item;
                String str3 = c41774JnK.A07;
                if (zAreEqual) {
                    if (str3 == null) {
                        str3 = c41774JnK.A06;
                    }
                    InspirationViewModel.A03(inspirationViewModel3, str3, false, true);
                } else {
                    if (str3 == null) {
                        str3 = c41774JnK.A06;
                    }
                    InspirationViewModel.A03(inspirationViewModel3, str3, false, false);
                }
                InspirationViewModel inspirationViewModel4 = this.this$0.A02;
                String str4 = this.$sectionName;
                C41774JnK c41774JnK2 = this.$item;
                enumC39811IvI = this.$suggestionLayout;
                if (enumC39811IvI != enumC39811IvI3) {
                    str = c41774JnK2.A00 == null ? "gallery" : "image";
                } else {
                    str = c41774JnK2.A08;
                    if (str == null) {
                        str = "";
                    }
                }
                int i = this.$itemIndex;
                String str5 = enumC39811IvI != enumC39811IvI3 ? c41774JnK2.A00 == null ? "gallery" : "image" : c41774JnK2.A06;
                str2 = c41774JnK2.A04;
                if (str2 == null) {
                    str2 = "";
                }
                C18P.A1I(str4, str);
                C42800KLx c42800KLx = new C42800KLx();
                c42800KLx.A02 = str4;
                c42800KLx.A03 = str;
                c42800KLx.A00 = i;
                c42800KLx.A04 = str5;
                c42800KLx.A01 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                inspirationViewModel4.A05(c42800KLx);
                return C0Es.A00;
            }
            InspirationViewModel inspirationViewModel5 = this.this$0.A02;
            String str6 = this.$item.A06;
            EnumC39783Iuq enumC39783Iuq = inspirationViewModel5.A05;
            uri = null;
            boolean zA1Y = AbstractC22357AkI.A1Y(enumC39783Iuq);
            C39484Ipn c39484Ipn2 = new C39484Ipn();
            c39484Ipn2.A01 = str6;
            c39484Ipn2.A00 = enumC39783Iuq;
            c39484Ipn2.A02 = zA1Y;
            c39484Ipn = c39484Ipn2;
            inspirationViewModel = inspirationViewModel5;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        inspirationViewModel.A04(uri, c39484Ipn);
        InspirationViewModel inspirationViewModel42 = this.this$0.A02;
        String str42 = this.$sectionName;
        C41774JnK c41774JnK22 = this.$item;
        enumC39811IvI = this.$suggestionLayout;
        if (enumC39811IvI != enumC39811IvI3) {
        }
        int i2 = this.$itemIndex;
        if (enumC39811IvI != enumC39811IvI3) {
        }
        str2 = c41774JnK22.A04;
        if (str2 == null) {
        }
        C18P.A1I(str42, str);
        C42800KLx c42800KLx2 = new C42800KLx();
        c42800KLx2.A02 = str42;
        c42800KLx2.A03 = str;
        c42800KLx2.A00 = i2;
        c42800KLx2.A04 = str5;
        c42800KLx2.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        inspirationViewModel42.A05(c42800KLx2);
        return C0Es.A00;
    }
}
