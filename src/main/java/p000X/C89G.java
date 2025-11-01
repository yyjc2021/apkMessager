package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.lang.ref.WeakReference;
import java.util.BitSet;

/* renamed from: X.89G, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C89G extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89C A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C89G() {
        super("AutoPlayInterceptorWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C167227rv c167227rvA07;
        C167207rt c167207rt;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C89D c89d = ((C89Q) anonymousClass260A0I.A00()).A00;
        String str = this.A04;
        PlayerOrigin playerOrigin = this.A02;
        C6I3 c6i3 = this.A01;
        C24750yX.A0G(c89d, 1);
        C24750yX.A0G(str, 3);
        C24750yX.A0G(playerOrigin, 4);
        C24750yX.A0G(c6i3, 5);
        boolean zBooleanValue = ((Boolean) c89d.A00(C89F.A05)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) c89d.A00(C89F.A08)).booleanValue();
        if (zBooleanValue) {
            C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
            Pair pair = (Pair) c131276FwA0z.A0G.peekLast();
            if (C24750yX.areEqual((pair == null || (c167207rt = (C167207rt) pair.first) == null) ? null : c167207rt.A01, str)) {
                C167207rt c167207rt2 = (C167207rt) pair.first;
                if (C24750yX.areEqual(c167207rt2 != null ? c167207rt2.A00 : null, playerOrigin)) {
                    Object obj = pair.second;
                    C24750yX.A0F(obj);
                    c167227rvA07 = (C167227rv) obj;
                }
                c167227rvA07.A0g = false;
                if (!zBooleanValue2) {
                }
            } else {
                c167227rvA07 = c131276FwA0z.A07(playerOrigin, str);
                c167227rvA07.A0g = false;
                if (!zBooleanValue2) {
                    C9JF c9jfA05 = C196899Pi.A05(c41681s6);
                    C196899Pi c196899Pi = c9jfA05.A01;
                    c196899Pi.A01 = str;
                    BitSet bitSet = c9jfA05.A02;
                    bitSet.set(1);
                    c196899Pi.A00 = playerOrigin;
                    bitSet.set(0);
                    c9jfA05.A0R();
                    c9jfA05.A0Q();
                    AbstractC88894Cm.A00(c9jfA05.A02, c9jfA05.A03);
                    c9jfA05.A0D();
                    return c9jfA05.A01;
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C89Q();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(final C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C89C c89c = this.A03;
        C6I3 c6i3 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c89c, 2);
        C24750yX.A0G(c6i3, 3);
        ((C89Q) abstractC64162vT).A00 = c89c.A00(new InterfaceC21896AcG(c41681s6) { // from class: X.89R
            public final C41681s6 A00;
            public final WeakReference A01;

            {
                boolean zAcD;
                C189008vR c189008vR = (C189008vR) C272118f.A01(66682);
                if (c189008vR.A01) {
                    zAcD = c189008vR.A00;
                } else {
                    zAcD = ((MobileConfigUnsafeContext) c189008vR.A06).AcD(C1DO.A09, 36316177579911840L);
                    c189008vR.A00 = zAcD;
                    c189008vR.A01 = true;
                }
                if (zAcD) {
                    this.A01 = AbstractC93734aB.A1C(c41681s6);
                } else {
                    this.A00 = c41681s6;
                }
            }
        }, AbstractC23750vr.A07(C89F.A05, C89F.A08)).A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A02, this.A01, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
