package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Bff */
/* loaded from: classes6.dex */
public final class C24430Bff extends C1H4 {
    public FbUserSession A00;
    public ImmutableList A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C53482Zy c53482ZyA05;
        C53512a1 c53512a1A02;
        C24750yX.A0G(c479229a, 0);
        C51282Os c51282Os = (C51282Os) AbstractC29061Hl.A06(this.A00, 16785);
        ImmutableList immutableList = this.A01;
        int size = immutableList.size();
        boolean z = this.A03;
        int iMin = Math.min(size, 3);
        boolean z2 = false;
        boolean z3 = false;
        if (size > iMin) {
            z3 = true;
            iMin--;
        }
        int i = size - iMin;
        if (z && iMin > 1) {
            z2 = true;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i2 = 0; i2 < iMin; i2++) {
            UserKey userKey = ((ParticipantInfo) immutableList.get(i2)).A0G;
            C24750yX.A0B(userKey);
            boolean zA1T = C18O.A1T(i2);
            boolean z4 = this.A02;
            C41681s6 c41681s6 = c479229a.A06;
            if (z2) {
                c53482ZyA05 = C53462Zw.A05(c41681s6, C01942._name_removed__res_0x7f1f0014);
                c53482ZyA05.A01.A0G = true;
            } else {
                c53482ZyA05 = C53462Zw.A05(c41681s6, C01942._name_removed__res_0x7f1f0012);
            }
            C24750yX.A0F(c53482ZyA05);
            if (z4) {
                c53512a1A02 = c51282Os.A01(userKey);
            } else {
                if (zA1T) {
                    c53482ZyA05.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f1900be);
                }
                c53512a1A02 = C53512a1.A02(userKey);
            }
            c53482ZyA05.A2P(c53512a1A02);
            arrayListA0t.add(c53482ZyA05.A2N());
        }
        if (z3) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, C01942._name_removed__res_0x7f1f0012);
            Context contextA00 = AbstractC480329m.A00(c479229a);
            Resources resources = contextA00.getResources();
            C24750yX.A0F(resources);
            C24750yX.A0G(resources, 1);
            C22682Api c22682Api = new C22682Api(new C22683Apj(resources, Typeface.create("sans-serif", 0), contextA00.getColor(C01872._name_removed__res_0x7f180023), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a), contextA00.getColor(C01872._name_removed__res_0x7f180024), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c)));
            c22682Api.A00 = i;
            c22682Api.invalidateSelf();
            c49312FhA05.A2S(c22682Api);
            arrayListA0t.add(c49312FhA05.A2N());
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0T(c41681s62, c2h4A0V);
    }
}
