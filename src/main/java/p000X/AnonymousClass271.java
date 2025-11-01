package p000X;

import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.271 */
/* loaded from: classes2.dex */
public final class AnonymousClass271 extends AbstractC63432tz {

    @Prop(optional = true)
    public C28u A00;

    @Prop(optional = true)
    public C28u A01;

    @Prop(optional = true)
    public EnumC49622Gn A02;

    @Prop(optional = true)
    public EnumC25949CKv A03;

    @Prop(optional = true)
    public List A04;

    @Prop(optional = true)
    public boolean A05;

    @Prop(optional = true)
    public final Integer A06;

    public AnonymousClass271(String str) {
        super(str == null ? "Row" : str);
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
        this.A03 = null;
        this.A05 = false;
        this.A06 = null;
        this.A04 = null;
    }

    public static final AnonymousClass273 A05(C41681s6 c41681s6) {
        return AbstractC474926y.A01(c41681s6, null);
    }

    @Override // p000X.AbstractC63432tz, p000X.C1GB
    public C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2) {
        C24750yX.A0G(c466623n, 0);
        C24750yX.A0G(anonymousClass260, 1);
        C41681s6 c41681s6 = anonymousClass260.A05;
        C29G c29g = new C29G();
        c29g.A0U = this.A05 ? C29M.ROW_REVERSE : C29M.ROW;
        C28u c28u = this.A01;
        if (c28u != null) {
            c29g.A0T = c28u;
        }
        C28u c28u2 = this.A00;
        if (c28u2 != null) {
            c29g.A0S = c28u2;
        }
        EnumC49622Gn enumC49622Gn = this.A02;
        if (enumC49622Gn != null) {
            c29g.A0W = enumC49622Gn;
        }
        EnumC25949CKv enumC25949CKv = this.A03;
        if (enumC25949CKv != null) {
            c29g.A0Y = enumC25949CKv;
        }
        Integer num = this.A06;
        if (num != null) {
            EnumC681138n enumC681138n = EnumC681138n.ROW;
            c29g.A0Z = num;
            c29g.A0V = enumC681138n;
        }
        List list = this.A04;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1GB c1gb = (C1GB) it.next();
                if (c466623n.BXu()) {
                    c29g = null;
                    break;
                }
                if (c466623n.A00()) {
                    C24750yX.A0G(c1gb, 0);
                    List arrayList = c29g.A0f;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        c29g.A0f = arrayList;
                    }
                    arrayList.add(c1gb);
                } else {
                    c29g.A0D(c1gb, c41681s6, c466623n);
                }
            }
        }
        return new C2G3(super.A00, c29g);
    }

    public AnonymousClass271(C28u c28u, C28u c28u2, EnumC49622Gn enumC49622Gn, EnumC25949CKv enumC25949CKv, Integer num, List list, boolean z) {
        super("Row");
        this.A00 = c28u;
        this.A01 = c28u2;
        this.A02 = enumC49622Gn;
        this.A03 = enumC25949CKv;
        this.A05 = z;
        this.A06 = num;
        this.A04 = list;
    }
}
