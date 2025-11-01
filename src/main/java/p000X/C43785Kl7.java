package p000X;

import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kl7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43785Kl7 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2594$t = 1;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43785Kl7(Object obj, Object obj2, Object obj3, String str, int i) {
        super(1);
        this.A03 = obj;
        this.A04 = str;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        if (this.f2594$t != 0) {
            InspirationViewModel inspirationViewModel = ((C38524IOr) this.A03).A02;
            String str2 = this.A04;
            C41774JnK c41774JnK = (C41774JnK) this.A01;
            Object obj2 = this.A02;
            EnumC39811IvI enumC39811IvI = EnumC39811IvI.A02;
            if (obj2 == enumC39811IvI) {
                str = c41774JnK.A00 == null ? "gallery" : "image";
            } else {
                str = c41774JnK.A08;
                if (str == null) {
                    str = "";
                }
            }
            int i = this.A00;
            String str3 = obj2 == enumC39811IvI ? c41774JnK.A00 == null ? "gallery" : "image" : c41774JnK.A06;
            String str4 = c41774JnK.A04;
            if (str4 == null) {
                str4 = "";
            }
            C18P.A1I(str2, str);
            C42799KLw c42799KLw = new C42799KLw();
            c42799KLw.A02 = str2;
            c42799KLw.A03 = str;
            c42799KLw.A00 = i;
            c42799KLw.A04 = str3;
            c42799KLw.A01 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            inspirationViewModel.A05(c42799KLw);
        } else {
            Collection collection = (Collection) obj;
            C24750yX.A0G(collection, 0);
            GKT.A00((C31768EsK) this.A02, (G65) this.A01, (GKT) this.A03, C18N.A0d(collection), this.A04, this.A00);
        }
        return C0Es.A00;
    }
}
