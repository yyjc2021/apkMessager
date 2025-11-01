package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Keh */
/* loaded from: classes8.dex */
public final class C43395Keh extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2556$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43395Keh(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, boolean z) {
        super(0);
        this.f2556$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A04 = str;
        this.A05 = z;
        this.A01 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        String str;
        boolean z;
        String str2;
        switch (this.f2556$t) {
            case 0:
                C2JG c2jg = (C2JG) this.A01;
                c2jg.A00();
                C2JG c2jg2 = (C2JG) this.A02;
                Object objA00 = c2jg2.A00();
                C24750yX.areEqual(c2jg.A00(), "");
                if (this.A05) {
                    c2jg2.A03("");
                    objA00 = "";
                    str = "";
                    z = false;
                } else {
                    str = this.A04;
                    z = true;
                }
                c2jg.A03(str);
                List listA0y = AbstractC165617oR.A0y(((TreeJNI) this.A00).getBooleanValue(1957333250) ? "" : str, (String) objA00);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA0y) {
                    if (((String) obj).length() > 0) {
                        arrayListA0t.add(obj);
                    }
                }
                AbstractC22354AkF.A1Y(AbstractC12100Xa.A0w(arrayListA0t), ((IKU) this.A03).A01, z);
                break;
            case 1:
                Context context = (Context) this.A00;
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                C41996JtR c41996JtR = (C41996JtR) this.A03;
                Uri uri = (Uri) this.A02;
                String str3 = this.A04;
                boolean z2 = this.A05;
                Function1 function1 = (Function1) this.A01;
                AbstractC93764aE.A13(fbUserSessionA0M, context, uri);
                C24750yX.A0G(function1, 5);
                if (C24750yX.areEqual(uri.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
                    if (((FbVpsController) C273418w.A0D(c41996JtR.A01)).A0K()) {
                        File fileA08 = ((L9S) C273418w.A0D(c41996JtR.A08)).A08(C0RG.A00, "backing_file_copy", ".tmp");
                        if (fileA08 == null) {
                            if (!z2) {
                                C41996JtR.A03(context, c41996JtR);
                            }
                            function1.invoke(AbstractC93754aD.A0y("reason for failure", "Unable to create temp file", C18N.A17("save result", "false")));
                            break;
                        } else {
                            c41996JtR.A0A.A00(uri, new KHI(context, fbUserSessionA0M, c41996JtR, fileA08, str3, function1, z2), fileA08);
                            break;
                        }
                    } else {
                        ((C4LK) C273418w.A0D(c41996JtR.A05)).A01(uri, new C42526KAy(context, uri, fbUserSessionA0M, c41996JtR, str3, function1, z2));
                        break;
                    }
                } else {
                    ListenableFuture listenableFutureA00 = Kb3.A00(ECH.A0p(c41996JtR.A06), uri, c41996JtR, 12);
                    C24750yX.A0C(listenableFutureA00);
                    C1E6.A0D(new KJT(context, uri, fbUserSessionA0M, c41996JtR, function1, str3, 1, z2), listenableFutureA00);
                    break;
                }
            default:
                C38490INj c38490INj = (C38490INj) this.A03;
                if (c38490INj.A00 >= ((List) this.A02).size() - 2 && !((EnumC39956Ixd) this.A01).A00() && this.A05 && (str2 = this.A04) != null && str2.length() > 0) {
                    c38490INj.A04.invoke(((C39450IpE) this.A00).A00);
                }
                return AbstractC165627oS.A0S(41);
        }
        return C0Es.A00;
    }
}
