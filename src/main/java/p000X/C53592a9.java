package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Objects;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.2a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53592a9 extends AbstractC63432tz {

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
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53512a1 A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53612aB A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53562a6 A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    public C53592a9() {
        super("UserTileDrawableComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C53692aJ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        Integer numValueOf;
        Integer num;
        int iA00 = this.A04;
        Context context = c41681s6.A0C;
        int i = C53472Zx.A0U;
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
        C53692aJ c53692aJ = (C53692aJ) interfaceC49842Hl;
        c53692aJ.A03 = numValueOf2;
        c53692aJ.A02 = numValueOf3;
        c53692aJ.A01 = num;
        c53692aJ.A00 = numValueOf;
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
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C53642aE();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C53692aJ c53692aJ = (C53692aJ) interfaceC49842Hl;
        ((C2K6) obj).A02(c53692aJ.A01.intValue(), c53692aJ.A00.intValue());
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C53642aE c53642aE = (C53642aE) anonymousClass260A0I.A00();
        C2K6 c2k6 = (C2K6) obj;
        C53512a1 c53512a1 = this.A0A;
        boolean z = this.A0F;
        boolean z2 = this.A0E;
        int i = this.A04;
        int i2 = this.A03;
        boolean z3 = this.A0G;
        Drawable drawable = this.A08;
        EnumC53562a6 enumC53562a6 = this.A0C;
        int i3 = this.A05;
        float f = this.A01;
        Typeface typeface = this.A07;
        float f2 = this.A00;
        C53612aB c53612aB = this.A0B;
        Path path = this.A06;
        int i4 = this.A02;
        c41681s6.A0L(InterfaceC53862aa.class);
        C53652aF c53652aF = c53642aE.A00;
        C53692aJ c53692aJ = (C53692aJ) interfaceC49842Hl;
        int iIntValue = c53692aJ.A03.intValue();
        int iIntValue2 = c53692aJ.A02.intValue();
        C53472Zx c53472ZxA00 = c53652aF.A00();
        c53652aF.A06 = c41681s6.A0C;
        if (z != c53652aF.A0E || z2 != c53652aF.A0D || i != c53652aF.A04 || i2 != c53652aF.A03 || z3 != c53652aF.A0G || drawable != c53652aF.A09 || enumC53562a6 != c53652aF.A0C || i3 != c53652aF.A05 || f != c53652aF.A01 || typeface != c53652aF.A08 || f2 != c53652aF.A00 || !Objects.equal(c53612aB, c53652aF.A0B) || !Objects.equal(path, c53652aF.A07) || !Objects.equal(c53512a1, c53652aF.A0A) || i4 != c53652aF.A02) {
            c53652aF.A0E = z;
            c53652aF.A0D = z2;
            c53652aF.A04 = i;
            c53652aF.A03 = i2;
            c53652aF.A0G = z3;
            c53652aF.A09 = drawable;
            c53652aF.A0C = enumC53562a6;
            c53652aF.A05 = i3;
            c53652aF.A01 = f;
            c53652aF.A08 = typeface;
            c53652aF.A00 = f2;
            c53652aF.A0B = c53612aB;
            c53652aF.A07 = path;
            c53652aF.A0A = c53512a1;
            c53652aF.A02 = i4;
            c53652aF.A0F = true;
        }
        ReqContext reqContextA04 = C03H.A04("UserTileDrawableComponentSpec", ReqContextTypeResolver.resolveName("ui_components"));
        try {
            C53472Zx c53472ZxA002 = c53652aF.A00();
            if (c2k6.A00 != null && c53472ZxA00 != null && c53472ZxA00 != c53472ZxA002) {
                ComponentsSystrace.A01("onDetach");
                c53472ZxA00.A05();
                c53472ZxA00.A03();
                ComponentsSystrace.A00();
            }
            c53472ZxA002.A04.setBounds(0, 0, iIntValue, iIntValue2);
            Drawable drawable2 = c53472ZxA002.A03;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, iIntValue, iIntValue2);
            }
            Drawable drawable3 = c53472ZxA002.A04;
            ComponentsSystrace.A01("createDrawableMatrix");
            C2HL c2hlA00 = C2HL.A01.A00(drawable3, null, iIntValue, iIntValue2);
            ComponentsSystrace.A00();
            ComponentsSystrace.A01("mountMatrixDrawable");
            c2k6.A03(drawable3, c2hlA00);
            ComponentsSystrace.A00();
            ComponentsSystrace.A01("userTileDrawableController:onAttach");
            c53472ZxA002.A04();
            ComponentsSystrace.A00();
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C53642aE) abstractC64162vT).A00 = (C53652aF) AbstractC272018e.A05(16803);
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
