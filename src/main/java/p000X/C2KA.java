package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.2KA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2KA extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("ThreadTileDrawableComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C2KA() {
        super("ThreadTileDrawableComponent");
        this.A00 = 255;
        this.A01 = 0;
    }

    public static AnonymousClass334 A05(C41681s6 c41681s6) {
        C2KA c2ka = new C2KA();
        AnonymousClass334 anonymousClass334 = new AnonymousClass334(c2ka, c41681s6, 0, 0);
        anonymousClass334.A03 = new String[]{"fbUserSession", "threadTileViewData"};
        BitSet bitSet = new BitSet(2);
        anonymousClass334.A02 = bitSet;
        anonymousClass334.A01 = c2ka;
        anonymousClass334.A00 = c41681s6;
        bitSet.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass334;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C3R5();
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        Integer numValueOf = Integer.valueOf(c49852Hm.A00());
        C3R5 c3r5 = (C3R5) interfaceC49842Hl;
        c3r5.A01 = Integer.valueOf(c49852Hm.A05());
        c3r5.A00 = numValueOf;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C36491HVk c36491HVk = new C36491HVk(context, null, 0);
        c36491HVk.A03();
        return c36491HVk;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C2KA c2ka = (C2KA) c1gb;
        C2KA c2ka2 = (C2KA) c1gb2;
        InterfaceC78183kB interfaceC78183kB = c2ka == null ? null : c2ka.A03;
        InterfaceC78183kB interfaceC78183kB2 = c2ka2 == null ? null : c2ka2.A03;
        Boolean boolA0g = c2ka == null ? null : C18N.A0g();
        Boolean boolA0g2 = c2ka2 == null ? null : C18N.A0g();
        Boolean boolA0g3 = c2ka == null ? null : C18N.A0g();
        Boolean boolA0g4 = c2ka2 == null ? null : C18N.A0g();
        if ((c2ka == null ? null : Integer.valueOf(c2ka.A01)).equals(c2ka2 != null ? Integer.valueOf(c2ka2.A01) : null) && boolA0g.equals(boolA0g2) && boolA0g3.equals(boolA0g4)) {
            return !interfaceC78183kB.equals(interfaceC78183kB2);
        }
        return true;
    }
}
