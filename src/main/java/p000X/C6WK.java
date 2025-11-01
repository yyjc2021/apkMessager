package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6WK */
/* loaded from: classes4.dex */
public final class C6WK {
    public String A00;
    public C58462jc A01;
    public C58462jc A02;
    public InterfaceC76673fl A03;
    public final HashMap A08 = new HashMap();
    public final List A04 = new ArrayList();
    public final List A05 = new ArrayList();
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 679);
    public final C0M4 A07 = new C271918d((InterfaceC76673fl) null, 680);

    public C6WK(C45U c45u) {
        this.A03 = c45u.BBz();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00cb, code lost:
    
        if (r1 != null) goto L73;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private InterfaceC164787ml A00(FbUserSession fbUserSession, I5J i5j) {
        String strA0t;
        C7L9 c7l9;
        InterfaceC164787ml interfaceC164787ml;
        String strA0u = i5j.A0u(GraphQLStringDefUtil.A00(), "GraphQLMarketplaceThreadviewItemBannerCtaType");
        String strA0v = i5j.A0v(GraphQLStringDefUtil.A00(), "GraphQLMarketplaceThreadviewItemBannerCtaActionType", 1583758243);
        String strA0t2 = i5j.A0t(-571060750);
        String strA0s = i5j.A0s();
        InterfaceC164787ml interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        interfaceC164787ml2 = null;
        if (strA0u != null && strA0v != null && strA0t2 != null) {
            try {
                switch (strA0v.hashCode()) {
                    case -950105051:
                        if (strA0v.equals("SERVER_MUTATION") && !TextUtils.isEmpty(this.A00)) {
                            C4MP c4mp = (C4MP) this.A07.get();
                            Context context = (Context) AbstractC272018e.A09(this.A03, 66026);
                            String str = this.A00;
                            AbstractC272018e.A0F(c4mp);
                            F0r f0r = new F0r();
                            f0r.A04 = C271818c.A00(16421);
                            f0r.A01 = fbUserSession;
                            f0r.A00 = context;
                            f0r.A03 = C271918d.A00(68401);
                            f0r.A06 = strA0u;
                            f0r.A05 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c7l9 = f0r;
                            AbstractC1518678r abstractC1518678r = (AbstractC1518678r) interfaceC164787ml;
                            abstractC1518678r.A03 = strA0t2;
                            abstractC1518678r.A02 = strA0s;
                            return interfaceC164787ml;
                        }
                        break;
                    case -438581356:
                        if (strA0v.equals("MORE_OPTIONS")) {
                            C7LB c7lb = new C7LB();
                            c7lb.A00 = strA0u;
                            interfaceC164787ml = c7lb;
                            AbstractC1518678r abstractC1518678r2 = (AbstractC1518678r) interfaceC164787ml;
                            abstractC1518678r2.A03 = strA0t2;
                            abstractC1518678r2.A02 = strA0s;
                            return interfaceC164787ml;
                        }
                        break;
                    case 279273946:
                        if (strA0v.equals("OPEN_URL") && (strA0t = i5j.A0t(1852205030)) != null) {
                            AbstractC272018e.A0F((C4MP) this.A06.get());
                            C7L9 c7l92 = new C7L9();
                            c7l92.A01 = strA0u;
                            Uri uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(strA0t);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            c7l92.A00 = uriA04;
                            c7l9 = c7l92;
                            AbstractC1518678r abstractC1518678r22 = (AbstractC1518678r) interfaceC164787ml;
                            abstractC1518678r22.A03 = strA0t2;
                            abstractC1518678r22.A02 = strA0s;
                            return interfaceC164787ml;
                        }
                        break;
                    case 282680236:
                        if (strA0v.equals("OPEN_NATIVE")) {
                            interfaceC164787ml2 = (InterfaceC164787ml) this.A08.get(strA0u);
                            interfaceC164787ml = interfaceC164787ml2;
                            break;
                        }
                        break;
                }
            } finally {
                AbstractC272018e.A0D();
            }
        }
        return interfaceC164787ml2;
    }

    public void A01(C58462jc c58462jc) {
        this.A01 = c58462jc;
        Iterator itA11 = AnonymousClass001.A11(this.A08);
        while (itA11.hasNext()) {
            ((InterfaceC164787ml) itA11.next()).CzD(this.A01);
        }
    }

    public void A02(C58462jc c58462jc) {
        this.A02 = c58462jc;
        Iterator itA11 = AnonymousClass001.A11(this.A08);
        while (itA11.hasNext()) {
            ((InterfaceC164787ml) itA11.next()).D1K(this.A02);
        }
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(this.A03, 65552));
        C58462jc c58462jc2 = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0CX c0cx = C0CW.A01;
        I5J i5j = (I5J) AbstractC93764aE.A0B(AbstractC93764aE.A0B(AbstractC93764aE.A0B(c0cx.A00(c58462jc2), 8), 9).A00(new C187488rs(7)), 10).A00;
        if (AbstractC42030JuA.A09(i5j)) {
            i5j = null;
        }
        I5J i5j2 = (I5J) AbstractC93764aE.A0B(AbstractC93764aE.A0B(AbstractC93764aE.A0B(c0cx.A00(c58462jc2), 11), 12).A00(new C187488rs(8)), 13).A00;
        if (AbstractC42030JuA.A09(i5j2)) {
            i5j2 = null;
        }
        if (i5j != null) {
            arrayListA0t.add(i5j);
        }
        if (i5j2 != null) {
            arrayListA0t.add(i5j2);
        }
        C0CW c0cwA0B = AbstractC93764aE.A0B(AbstractC93764aE.A0B(AbstractC93764aE.A0B(AbstractC93764aE.A0B(c0cx.A00(c58462jc2), 14), 15), 6), 7);
        Object objA0t = AnonymousClass001.A0t();
        Object obj = c0cwA0B.A00;
        if (obj != null) {
            objA0t = obj;
        }
        ArrayList arrayList = (List) objA0t;
        List list = this.A04;
        list.clear();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            InterfaceC164787ml interfaceC164787mlA00 = A00(fbUserSessionA08, (I5J) it.next());
            if (interfaceC164787mlA00 != null) {
                list.add(interfaceC164787mlA00);
            }
        }
        List list2 = this.A05;
        list2.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC164787ml interfaceC164787mlA002 = A00(fbUserSessionA08, (I5J) it2.next());
            if (interfaceC164787mlA002 != null) {
                list2.add(interfaceC164787mlA002);
            }
        }
    }

    public void A03(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC164787ml interfaceC164787ml = (InterfaceC164787ml) it.next();
            this.A08.put(interfaceC164787ml.BLV(), interfaceC164787ml);
        }
    }
}
