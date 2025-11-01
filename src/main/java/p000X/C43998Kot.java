package p000X;

import android.widget.ImageView;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kot, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43998Kot extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2614$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43998Kot(int i, long j, Object obj, Object obj2) {
        super(2);
        this.f2614$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = j;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f2614$t) {
            case 0:
                boolean zA0Q = C24750yX.A0Q(0, obj, obj2);
                CSH csh = (CSH) this.A02;
                Object obj3 = this.A01;
                long j = this.A00;
                CTF ctf = (CTF) C273418w.A0D(csh.A01);
                C24750yX.A0G(obj3, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06(C18M.A00(1172), String.valueOf(j));
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(ctf.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I5F.class, null, "CommunityHighlightsContentQuery", null, "fbandroid", null, -394999503, 0, 619956338L, 619956338L, false, zA0Q)));
                C273418w.A0J(ctf.A02, new C28520DcA(2, obj2, ctf, obj), settableFutureA0T);
                return settableFutureA0T;
            case 1:
                C24750yX.A0I(obj, obj2);
                Object obj4 = this.A01;
                Object obj5 = this.A02;
                C22687Apn c22687Apn = new C22687Apn(12, obj2, obj5, obj, obj4);
                C29110DnJ c29110DnJ = new C29110DnJ(4, this.A00, obj5, obj2);
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36314262024560866L)) {
                    c29110DnJ.invoke();
                    c22687Apn.invoke();
                } else {
                    c22687Apn.invoke();
                    c29110DnJ.invoke();
                }
                return C0Es.A00;
            default:
                C120955my c120955my = (C120955my) obj;
                J9Q j9q = (J9Q) obj2;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my, j9q);
                InterfaceC44174KsI interfaceC44174KsI = j9q.A01;
                C29X c29x = (C29X) AbstractC93744aC.A0h((Map) this.A01, j9q.A00);
                long j2 = this.A00;
                InterfaceC162197iL interfaceC162197iLA02 = interfaceC44174KsI instanceof KNB ? C5LL.A02(((KNB) interfaceC44174KsI).A00.A02, null) : null;
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0).A00(c29x);
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC22361AkM.A0O(AbstractC22362AkN.A0L(null, 8.0d, 0), C0RG.A0Y, zA0Q2 ? 1 : 0), C0RG.A01, num, 100.0f, 0);
                C43989Kok c43989Kok = new C43989Kok(interfaceC44174KsI, 36);
                return AbstractC22354AkF.A0b(new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, null, c29xA0Q, interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, 400, null, null, null, c43989Kok, MapboxConstants.ANIMATION_DURATION_SHORT, j2, zA0Q2, false), c41681s6, c2h4A0V, c29xA00);
        }
    }
}
