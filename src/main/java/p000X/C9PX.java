package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PX extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    public C9PX() {
        super("BadgeIcon");
        this.A03 = 15;
    }

    public static C9JV A05(C41681s6 c41681s6) {
        C9PX c9px = new C9PX();
        C9JV c9jv = new C9JV(c9px, c41681s6, 0, 0);
        c9jv.A03 = new String[]{"cornerRadius", "fbUserSession", "icon"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9jv.A02 = bitSetA1D;
        c9jv.A00 = c9px;
        c9jv.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jv;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Drawable drawable = this.A04;
        int i = this.A01;
        int i2 = this.A02;
        int i3 = this.A00;
        int i4 = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C195289Jb c195289JbA05 = C197049Px.A05(c41681s6);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2P(i2);
        c2ggA05.A2T(drawable);
        c195289JbA05.A00.A05 = c2ggA05.A2N();
        BitSet bitSet = c195289JbA05.A02;
        bitSet.set(0);
        C197049Px c197049Px = c195289JbA05.A00;
        c197049Px.A03 = i;
        bitSet.set(1);
        c197049Px.A00 = i3;
        c197049Px.A01 = 0;
        c197049Px.A02 = 0;
        c197049Px.A04 = i4;
        C197049Px c197049PxA2N = c195289JbA05.A2N();
        C24750yX.A0C(c197049PxA2N);
        return c197049PxA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), 0, 0, Integer.valueOf(this.A01), this.A05, this.A04, Integer.valueOf(this.A02), Integer.valueOf(this.A03)};
    }
}
