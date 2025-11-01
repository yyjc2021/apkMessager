package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.2iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57712iE extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Path A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CallerContext A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53512a1 A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53612aB A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53562a6 A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    public C57712iE() {
        super("UserTileFrescoComponent");
    }

    public static AnonymousClass333 A05(C41681s6 c41681s6) {
        C57712iE c57712iE = new C57712iE();
        AnonymousClass333 anonymousClass333 = new AnonymousClass333(c57712iE, c41681s6, 0, 0);
        anonymousClass333.A03 = new String[]{"fbUserSession", "params"};
        BitSet bitSet = new BitSet(2);
        anonymousClass333.A02 = bitSet;
        anonymousClass333.A01 = c57712iE;
        anonymousClass333.A00 = c41681s6;
        bitSet.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass333;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C3R6();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C3RA();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        C53F c53f;
        C33V c33v = (C33V) c41681s6.A0I().A00();
        C4AG c4agCiG = null;
        C53512a1 c53512a1 = this.A0B;
        CallerContext callerContext = this.A0A;
        int i = this.A04;
        Path path = this.A06;
        float f = this.A00;
        EnumC53562a6 enumC53562a6 = this.A0D;
        int i2 = this.A05;
        float f2 = this.A01;
        Typeface typeface = this.A07;
        boolean z = this.A0E;
        boolean z2 = this.A0F;
        int i3 = this.A03;
        int i4 = this.A02;
        C53612aB c53612aB = this.A0C;
        Drawable drawable = this.A08;
        c41681s6.A0L(InterfaceC53862aa.class);
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        C70153Jn c70153Jn = c33v.A00;
        C1075053c.A00();
        C1075053c.A00();
        c70153Jn.A01(path, typeface, drawable, callerContext, contextChain, c41681s6, c53512a1, c53612aB, enumC53562a6, f2, f, i, i3, i2, i4, z2, z);
        C40983JaD c40983JaDA00 = c70153Jn.A00();
        if (c40983JaDA00 != null && (c53f = c40983JaDA00.A0D) != null) {
            c4agCiG = C1075053c.A02().CiG(C1075053c.A03().A03(c41681s6.A0C.getResources(), null, null, null, c53f, c40983JaDA00.A01(i), callerContext, false), null, C0RG.A00, callerContext, "OnPrepare");
        }
        ((C3RA) C1GB.A01(c41681s6).A06).A00 = c4agCiG;
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        Integer numValueOf;
        Integer num;
        int iA00 = this.A04;
        Context context = c41681s6.A0C;
        if (iA00 <= 0) {
            iA00 = C0CS.A00(context, 50.0f);
        }
        Integer numValueOf2 = Integer.valueOf((c49852Hm.A05() - c49852Hm.A02()) - c49852Hm.A03());
        Integer numValueOf3 = Integer.valueOf((c49852Hm.A00() - c49852Hm.A04()) - c49852Hm.A01());
        if (iA00 <= 0) {
            num = numValueOf2;
            numValueOf = numValueOf3;
        } else {
            numValueOf = Integer.valueOf(iA00);
            num = numValueOf;
        }
        C3R6 c3r6 = (C3R6) interfaceC49842Hl;
        c3r6.A03 = numValueOf2;
        c3r6.A02 = numValueOf3;
        c3r6.A01 = num;
        c3r6.A00 = numValueOf;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0d() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C3R6 c3r6 = (C3R6) interfaceC49842Hl;
        ((C2K6) obj).A02(c3r6.A01.intValue(), c3r6.A00.intValue());
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        if (c41681s6.A0L(ContextChain.class) != null) {
            if (c41681s6.A0L(ContextChain.class).equals(c41681s62.A0L(ContextChain.class))) {
            }
        }
        if (c41681s62.A0L(ContextChain.class) != null) {
            return false;
        }
        if (c41681s6.A0L(InterfaceC53862aa.class) == null) {
            return c41681s62.A0L(InterfaceC53862aa.class) == null;
        }
        c41681s6.A0L(InterfaceC53862aa.class);
        c41681s62.A0L(InterfaceC53862aa.class);
        throw AnonymousClass001.A0R("equals");
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C2K6();
    }
}
