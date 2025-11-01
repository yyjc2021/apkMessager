package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32023Exj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34116G7o A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    public C32023Exj() {
        super("IndexRailListItemRecycler");
    }

    public static C31798EtZ A05(C41681s6 c41681s6) {
        C32023Exj c32023Exj = new C32023Exj();
        C31798EtZ c31798EtZ = new C31798EtZ(c32023Exj, c41681s6, 0, 0);
        c31798EtZ.A03 = new String[]{"fbUserSession", "indexListItemListener", "items"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31798EtZ.A02 = bitSetA1D;
        c31798EtZ.A01 = c32023Exj;
        c31798EtZ.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31798EtZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        int iMin;
        String str;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 1719579098) {
            C112665Pu c112665Pu = (C112665Pu) obj;
            C4AQ c4aq = c89744Gn.A00.A01;
            MotionEvent motionEvent = c112665Pu.A00;
            View view = c112665Pu.A01;
            C32023Exj c32023Exj = (C32023Exj) c4aq;
            ImmutableList immutableList = c32023Exj.A02;
            C34116G7o c34116G7o = c32023Exj.A01;
            C24750yX.A0G(immutableList, 1);
            C18O.A1M(motionEvent, 3, view);
            if (motionEvent.getActionMasked() != 3) {
                float y = motionEvent.getY();
                int top = view.getTop();
                int bottom = view.getBottom();
                view.measure(0, 0);
                float measuredHeight = view.getMeasuredHeight() / immutableList.size();
                float f = top;
                if (y < f) {
                    iMin = 0;
                } else {
                    z = y <= ((float) bottom) && (iMin = Math.min((int) ((y - f) / measuredHeight), immutableList.size() - 1)) != -1;
                }
                InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) immutableList.get(iMin);
                double d = measuredHeight * (iMin + 0.5d);
                if (interfaceC163557ke instanceof C1088359e) {
                    C1088359e c1088359e = (C1088359e) interfaceC163557ke;
                    boolean z2 = ((double) y) > d;
                    if (c1088359e instanceof C1088559g) {
                        C1088559g c1088559g = (C1088559g) c1088359e;
                        str = c1088559g.A01;
                        if (str == null || !z2) {
                            str = c1088559g.A00;
                        }
                    } else {
                        str = c1088359e.A02;
                    }
                    if (c34116G7o != null) {
                        c34116G7o.A00(str, AnonymousClass001.A1P(motionEvent.getActionMasked(), 1));
                    }
                }
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A02;
        boolean zA0V = C24750yX.A0V(c41681s6, fbUserSession);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = fbUserSession;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) immutableList);
        if (immutableListM411of != null) {
            if (c25590Bz4.A01.isEmpty()) {
                c25590Bz4.A01 = immutableListM411of;
            } else {
                c25590Bz4.A01.addAll(immutableListM411of);
            }
        }
        c2SdA05.A2W(c25590Bz4);
        c2SdA05.A2a(zA0V);
        c2SdA05.A2A("list");
        c2SdA05.A2V(c41681s6.A0E(C32023Exj.class, "IndexRailListItemRecycler", 1719579098));
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
