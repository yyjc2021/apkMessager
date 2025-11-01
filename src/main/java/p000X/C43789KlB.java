package p000X;

import com.facebook.orca.R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KlB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43789KlB extends C0RQ implements Function1 {
    public final /* synthetic */ List $contactEntriesWithOnlyRequestedFields;
    public final /* synthetic */ C2JG $isShowingContactEntryDropdown;
    public final /* synthetic */ int $selectedContactEntryIndex;
    public final /* synthetic */ Function1 $setIsShowingContactEntryDropdown;
    public final /* synthetic */ Function1 $setSelectedContactEntryIndex;
    public final /* synthetic */ boolean $shouldShowInPlaceAddNew;
    public final /* synthetic */ boolean $shouldShowInPlaceEdit;
    public final /* synthetic */ C46141Lrv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43789KlB(C46141Lrv c46141Lrv, C2JG c2jg, List list, Function1 function1, Function1 function12, int i, boolean z, boolean z2) {
        super(1);
        this.this$0 = c46141Lrv;
        this.$contactEntriesWithOnlyRequestedFields = list;
        this.$selectedContactEntryIndex = i;
        this.$setSelectedContactEntryIndex = function1;
        this.$isShowingContactEntryDropdown = c2jg;
        this.$setIsShowingContactEntryDropdown = function12;
        this.$shouldShowInPlaceEdit = z;
        this.$shouldShowInPlaceAddNew = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        NG9 ng9 = this.this$0.A01;
        List list = this.$contactEntriesWithOnlyRequestedFields;
        int i = this.$selectedContactEntryIndex;
        Function1 function1 = this.$setSelectedContactEntryIndex;
        boolean zA1Y = AbstractC165627oS.A1Y(this.$isShowingContactEntryDropdown);
        Function1 function12 = this.$setIsShowingContactEntryDropdown;
        C46141Lrv c46141Lrv = this.this$0;
        Integer num = c46141Lrv.A02;
        boolean z = this.$shouldShowInPlaceEdit;
        boolean z2 = this.$shouldShowInPlaceAddNew;
        Function0 function0 = c46141Lrv.A07;
        Function0 function02 = c46141Lrv.A05;
        C08540Fu c08540FuA0E = C05A.A0E();
        AbstractC165637oT.A1P(ng9, list, function1);
        AbstractC22360AkL.A1P(function12, num);
        AbstractC93764aE.A15(function0, function02, c08540FuA0E);
        C38499INs c38499INs = new C38499INs();
        c38499INs.A01 = ng9;
        c38499INs.A03 = list;
        c38499INs.A00 = i;
        c38499INs.A08 = function1;
        c38499INs.A09 = zA1Y;
        c38499INs.A07 = function12;
        c38499INs.A02 = num;
        c38499INs.A0B = z;
        c38499INs.A0A = z2;
        c38499INs.A06 = function0;
        c38499INs.A05 = function02;
        c38499INs.A04 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(c38499INs);
        if (NMV.A03(this.this$0.A01)) {
            AbstractC36440HSv.A11(this.this$0.A01, c2h4, C29W.A08, null, R.string._name_removed__res_0x7f14003a);
        }
        if (NMV.A00(this.this$0.A01)) {
            c2h4.A00(new C24874Bmp(this.this$0.A01));
        }
        return C0Es.A00;
    }
}
