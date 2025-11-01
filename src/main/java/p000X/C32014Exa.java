package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exa */
/* loaded from: classes7.dex */
public final class C32014Exa extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A04;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "items")
    public List A05;

    public C32014Exa() {
        super("ListItemRecycler");
        this.A05 = Collections.emptyList();
    }

    public static C31881Euy A05(C41681s6 c41681s6) {
        C32014Exa c32014Exa = new C32014Exa();
        C31881Euy c31881Euy = new C31881Euy(c32014Exa, c41681s6, 0, 0);
        c31881Euy.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31881Euy.A02 = bitSetA1D;
        c31881Euy.A01 = c32014Exa;
        c31881Euy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31881Euy;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        List list = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        AbstractC89334Eq abstractC89334Eq = this.A02;
        C52082Sn c52082Sn = this.A04;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = fbUserSession;
        if (list != null) {
            if (c25590Bz4.A01.isEmpty()) {
                c25590Bz4.A01 = list;
            } else {
                c25590Bz4.A01.addAll(list);
            }
        }
        c2SdA05.A2W(c25590Bz4);
        c2SdA05.A2a(true);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0W = false;
        c2sv.A02 = 0;
        c2sv.A06 = 0;
        c2sv.A07 = i;
        c2sv.A00 = i2;
        c2SdA05.A2R(abstractC89334Eq);
        c2SdA05.A2X(c52082Sn);
        c2SdA05.A2A("list");
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), false, this.A03, 0, this.A02, this.A04, 0, this.A05, Integer.valueOf(this.A01)};
    }
}
