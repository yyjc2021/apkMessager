package p000X;

import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMZ extends C1H4 {
    public C40316J9l A00;
    public Function0 A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C40949JZe c40949JZe;
        List listA0p = null;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A09, AbstractC93734aB.A1b(c479229a) ? 1 : 0, AbstractC165627oS.A0E());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A03) {
            c40949JZe = null;
            List list = this.A00.A01;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((Conversation) it.next()).conversationProfilePicUrls);
            }
            listA0p = AbstractC12100Xa.A0p(arrayListA1R, 3);
        } else {
            String strA08 = AbstractC480029j.A08(c2h4A0V, this.A00.A02 ? 2132031166 : 2132031161);
            c40949JZe = new C40949JZe();
            c40949JZe.A05 = strA08;
            c40949JZe.A06 = true;
            c40949JZe.A01 = null;
            c40949JZe.A02 = null;
            c40949JZe.A03 = null;
            c40949JZe.A04 = null;
            c40949JZe.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C43763Kkl c43763KklA00 = C43763Kkl.A00(c2h4A0V, this, 47);
        C38581IQx c38581IQx = new C38581IQx();
        c38581IQx.A04 = null;
        c38581IQx.A02 = c40949JZe;
        c38581IQx.A03 = listA0p;
        c38581IQx.A01 = null;
        c38581IQx.A00 = null;
        c38581IQx.A05 = c43763KklA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c38581IQx, c41681s6, c2h4A0V, c29xA00);
    }
}
