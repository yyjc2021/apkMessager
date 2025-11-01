package p000X;

import android.os.Bundle;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper$ProfileParam;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TyL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59829TyL implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3442$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C59829TyL(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f3442$t = i;
        this.A00 = obj4;
        this.A01 = obj3;
        this.A02 = obj5;
        this.A03 = obj2;
        this.A04 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listSubList;
        switch (this.f3442$t) {
            case 0:
                MouseWheelScrollingLogic mouseWheelScrollingLogic = (MouseWheelScrollingLogic) this.A00;
                C03G c03g = (C03G) this.A01;
                C23950we c23950we = (C23950we) this.A02;
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.A03;
                C0BN c0bn = (C0BN) this.A04;
                float fA00 = C18N.A00(obj);
                C57333SlX c57333SlXA01 = MouseWheelScrollingLogic.A01(mouseWheelScrollingLogic.A06);
                boolean z = true;
                if (c57333SlXA01 != null) {
                    MouseWheelScrollingLogic.A05(c57333SlXA01, mouseWheelScrollingLogic);
                    C57333SlX c57333SlXA00 = ((C57333SlX) c03g.element).A00(c57333SlXA01);
                    c03g.element = c57333SlXA00;
                    c23950we.element = scrollingLogic.A01(scrollingLogic.A03(c57333SlXA00.A01));
                    c0bn.element = !AbstractC57354Slu.A00(r0 - fA00);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                C0BN c0bn2 = (C0BN) this.A00;
                List list = (List) this.A01;
                C0CN c0cn = (C0CN) this.A02;
                C54076Qnv c54076Qnv = (C54076Qnv) this.A03;
                Bundle bundle = (Bundle) this.A04;
                C54193Qy1 c54193Qy1 = (C54193Qy1) obj;
                C24750yX.A0G(c54193Qy1, 5);
                c0bn2.element = true;
                int iIndexOf = list.indexOf(c54193Qy1);
                if (iIndexOf != -1) {
                    int i = iIndexOf + 1;
                    listSubList = list.subList(c0cn.element, i);
                    c0cn.element = i;
                } else {
                    listSubList = C17700kr.A00;
                }
                C54076Qnv.A03(bundle, c54193Qy1, c54193Qy1.A01, c54076Qnv, listSubList);
                break;
            case 2:
                InterfaceC60101U7x interfaceC60101U7x = (InterfaceC60101U7x) this.A00;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                HTZ htz = (HTZ) this.A02;
                C118825ig c118825ig = (C118825ig) this.A03;
                InterfaceC44543KyP interfaceC44543KyP2 = (InterfaceC44543KyP) this.A04;
                C123565ri c123565ri = (C123565ri) obj;
                C36443HSz c36443HSz = new C36443HSz();
                interfaceC60101U7x.CwG(c36443HSz, c123565ri);
                if (c123565ri.A01 && interfaceC44543KyP != null) {
                    AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyP);
                }
                if (c123565ri.A01 || interfaceC44543KyP2 == null) {
                    return null;
                }
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyP2);
                return null;
            default:
                C34410GQa c34410GQa = (C34410GQa) this.A00;
                ContextualProfileLoggingData contextualProfileLoggingData = (ContextualProfileLoggingData) this.A04;
                User user = (User) this.A03;
                c34410GQa.A09.A0A((C0X0) this.A02, LaunchTimelineHelper$ProfileParam.A00(user.A04(), contextualProfileLoggingData, (String) obj, user.A0a.A00()), C18M.A00(37));
                break;
        }
        return C0Es.A00;
    }
}
