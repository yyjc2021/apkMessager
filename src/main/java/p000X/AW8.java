package p000X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.google.common.base.Preconditions;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AW8 implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f836$t;
    public final Object A00;

    @NeverInline
    public AW8(Object obj, int i) {
        this.f836$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.9xm] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C180208df c180208df;
        switch (this.f836$t) {
            case 0:
                AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) this.A00;
                Map map = (Map) obj;
                map.put("isSpec", AnonymousClass001.A0K());
                map.put("component", abstractC88894Cm.A00.getSimpleName());
                C1GB c1gb = abstractC88894Cm.A01.A02;
                map.put("location", c1gb != null ? c1gb.getSimpleName() : null);
                break;
            case 1:
                String str = (String) obj;
                OneLineComposerView oneLineComposerView = ((C865541d) this.A00).A0O.A00;
                Set set = OneLineComposerView.A1Z;
                C137526cQ c137526cQ = oneLineComposerView.A0S;
                C136646ar c136646ar = c137526cQ.A00;
                c136646ar.A1P.get();
                FbUserSession fbUserSession = c136646ar.A00;
                Preconditions.checkNotNull(fbUserSession);
                if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322976510791254L) && c136646ar.A00 != null && (c180208df = c136646ar.A0I) != null && c180208df.A01 != null) {
                    String strA0e = C18O.A0e();
                    String strA0e2 = C18O.A0e();
                    Integer num = C0RG.A0E;
                    C24750yX.A0G(str, 1);
                    C21484AOm c21484AOm = new C21484AOm();
                    c21484AOm.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C40946JZb c40946JZb = new C40946JZb(EnumC39756IuP.A03, c21484AOm, str, null, null, null);
                    C41751Jmw c41751Jmw = new C41751Jmw(C0RG.A00, true, false);
                    C24750yX.A0G(strA0e, 1);
                    MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, null, null, null, null, null, null, null, null);
                    C180208df c180208df2 = c136646ar.A0I;
                    boolean zA19 = (c180208df2 != null ? c180208df2.A01 : null).A19();
                    C40971Ja0 c40971Ja0 = new C40971Ja0(metaAILoggingParams, c40946JZb, new Object() { // from class: X.9xm
                        {
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }

                        public boolean equals(Object obj2) {
                            return this == obj2 || (obj2 instanceof C209539xm);
                        }

                        public int hashCode() {
                            return AbstractC56782gY.A00();
                        }

                        public String toString() {
                            return AbstractC10760Rg.A0T("WriteWithAIPREQParams(streamingWithOptimisticResultsEnabled=", ')', false);
                        }
                    }, c41751Jmw, num, strA0e2, null, null, strA0e, null, null, AnonymousClass001.A0t(), 4, true, false, false, false, true, zA19, zA19, false, false);
                    FragmentActivity fragmentActivityRequireActivity = c136646ar.requireActivity();
                    FbUserSession fbUserSession2 = c136646ar.A00;
                    C24750yX.A0G(fbUserSession2, 0);
                    AbstractC40521JHo.A00(fragmentActivityRequireActivity, fbUserSession2, new C21479AOh(str, c137526cQ, 1), null, c40971Ja0);
                    break;
                } else {
                    C0X0 childFragmentManager = c136646ar.getChildFragmentManager();
                    C70z c70z = C70z.A0B;
                    C180208df c180208df3 = c136646ar.A0I;
                    AbstractC202709jS.A00(childFragmentManager, c180208df3 != null ? c180208df3.A01 : null, c70z, str);
                    break;
                }
                break;
            default:
                OneLineComposerView oneLineComposerView2 = (OneLineComposerView) this.A00;
                Uri uri = (Uri) obj;
                AbstractC53412Zr.A0B(new C35921H7l(uri, oneLineComposerView2, 0), oneLineComposerView2.A0w);
                oneLineComposerView2.D1G(oneLineComposerView2.A0w);
                C7Sm c7Sm = ((C136726b0) oneLineComposerView2.A0d.A00).A00.A0A.A02;
                if (c7Sm != null) {
                    c7Sm.A03.Cp4(uri);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
