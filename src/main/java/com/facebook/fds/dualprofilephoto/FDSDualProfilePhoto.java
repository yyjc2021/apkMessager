package com.facebook.fds.dualprofilephoto;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC38277IEm;
import p000X.AbstractC38278IEn;
import p000X.AbstractC480329m;
import p000X.AnonymousClass001;
import p000X.AnonymousClass277;
import p000X.C03R;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1287564u;
import p000X.C18N;
import p000X.C18O;
import p000X.C1GB;
import p000X.C1H4;
import p000X.C24750yX;
import p000X.C28u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2GD;
import p000X.C2H6;
import p000X.C37075Hi8;
import p000X.C41681s6;
import p000X.C41731sB;
import p000X.C479229a;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.EnumC39731Iu0;
import p000X.EnumC39732Iu1;
import p000X.EnumC39734Iu3;
import p000X.EnumC39952IxZ;
import p000X.EnumC41571rt;
import p000X.I1G;
import p000X.I1I;
import p000X.I1L;
import p000X.IEG;
import p000X.IRB;
import p000X.InterfaceC44091Kqw;
import p000X.InterfaceC44240KtM;
import p000X.InterfaceC44241KtN;
import p000X.InterfaceC881248q;
import p000X.JCW;
import p000X.JCY;
import p000X.JCZ;
import p000X.JWS;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class FDSDualProfilePhoto extends C1H4 {
    public static final int[] PRESSED_ENABLED_STATE_SET;
    public static final int PRESS_ANIMATION_DURATION_MS = 0;
    public static final int RELEASE_ANIMATION_DURATION_MS = 100;
    public final AbstractC38277IEm backgroundPhoto;
    public final InterfaceC44091Kqw badgeAddOn;
    public final EnumC39952IxZ dualProfilePhotoSize;
    public final I1L fdsStyle;
    public final AbstractC38278IEn foregroundPhoto;
    public final JWS onClick;
    public final EnumC41571rt parentBackgroundColor;
    public final EnumC39731Iu0 parentContentType;
    public final EnumC39732Iu1 type;
    public static final JCY Companion = new JCY();
    public static final CallerContext CALLER_CONTEXT = CallerContext.A0B("FDSDualProfilePhoto");

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842919;
        iArrA1Z[1] = 16842910;
        PRESSED_ENABLED_STATE_SET = iArrA1Z;
    }

    public /* synthetic */ FDSDualProfilePhoto(AbstractC38278IEn abstractC38278IEn, AbstractC38277IEm abstractC38277IEm, EnumC39952IxZ enumC39952IxZ, EnumC39732Iu1 enumC39732Iu1, InterfaceC44091Kqw interfaceC44091Kqw, JWS jws, EnumC41571rt enumC41571rt, EnumC39731Iu0 enumC39731Iu0, I1L i1l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC38278IEn, abstractC38277IEm, (i & 4) != 0 ? EnumC39952IxZ.A03 : enumC39952IxZ, (i & 8) != 0 ? EnumC39732Iu1.A03 : enumC39732Iu1, (i & 16) != 0 ? null : interfaceC44091Kqw, (i & 32) != 0 ? null : jws, (i & 64) != 0 ? EnumC41571rt.A29 : enumC41571rt, (i & 128) != 0 ? EnumC39731Iu0.A02 : enumC39731Iu0, (i & 256) != 0 ? null : i1l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0095  */
    /* JADX WARN: Type inference failed for: r22v1, types: [X.KtN] */
    /* JADX WARN: Type inference failed for: r23v1, types: [X.4ZN] */
    /* JADX WARN: Type inference failed for: r26v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r26v1, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C1GB ProfilePhoto(InterfaceC881248q interfaceC881248q, String str, String str2, InterfaceC44240KtM interfaceC44240KtM, EnumC39734Iu3 enumC39734Iu3, boolean z, Drawable drawable) {
        InterfaceC44241KtN interfaceC44241KtN;
        I1L i1l;
        long jA04;
        C29X c29x;
        I1I i1iA0F;
        int iOrdinal;
        C28u c28u;
        int iOrdinal2;
        C29X c29xA00;
        C29X c29xA01;
        int iA02 = AbstractC22356AkH.A02(interfaceC881248q, this.dualProfilePhotoSize.mappedSize.DAw());
        int iA022 = AbstractC22356AkH.A02(interfaceC881248q, this.dualProfilePhotoSize.outerBorderWidth);
        int iA023 = AbstractC22356AkH.A02(interfaceC881248q, this.dualProfilePhotoSize.containerSize);
        boolean zA1W = C18O.A1W(this.type, EnumC39732Iu1.A02);
        IEG ieg = new IEG();
        ieg.A02 = iA02;
        ieg.A00 = iA022;
        ieg.A01 = iA023;
        ieg.A04 = zA1W;
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        paintA0V.setAntiAlias(true);
        paintA0V.setDither(true);
        paintA0V.setFilterBitmap(true);
        AbstractC36437HSs.A1E(paintA0V, PorterDuff.Mode.CLEAR);
        ieg.A03 = paintA0V;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        I1G i1g = I1L.A00;
        C2GD c2gd = C2GD.ABSOLUTE;
        I1I i1iA0Q = i1g.A0Q(c2gd);
        EnumC39732Iu1 enumC39732Iu1 = this.type;
        JCZ jcz = JCZ.$redex_init_class;
        int iOrdinal3 = enumC39732Iu1.ordinal();
        if (iOrdinal3 == 0) {
            if (!z) {
                I1I i1iA0P = i1iA0Q.A0P(C28u.FLEX_START);
                long jA042 = AbstractC165617oR.A04();
                C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA042);
                C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA042);
                interfaceC44241KtN = null;
                i1l = (I1L) I1I.A0F(i1iA0P, c2h6A0f, c2h6A0f2, null, null);
                return new IRB(drawable, CALLER_CONTEXT, this.parentBackgroundColor, i1l, interfaceC44240KtM, enumC39734Iu3, interfaceC44241KtN, ieg, str, str2, interfaceC44241KtN, false);
            }
            I1I i1iA0P2 = i1iA0Q.A0P(C28u.FLEX_END);
            jA04 = AbstractC165617oR.A04();
            c29x = null;
            i1iA0F = I1I.A0F(i1iA0P2, null, null, AbstractC22352AkD.A0f(jA04), AbstractC22352AkD.A0f(jA04));
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A0Y;
            C29X c29xA012 = C61692qy.A01(c29x, num, c2gd, 1);
            iOrdinal = this.type.ordinal();
            if (iOrdinal != 0) {
            }
            C29X c29xA013 = C61692qy.A01(c29xA012, C0RG.A00, c28u, 1);
            iOrdinal2 = this.type.ordinal();
            if (iOrdinal2 != 0) {
            }
            C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0j, 1, jA04);
            if (this.parentContentType != EnumC39731Iu0.A03) {
            }
            C29X c29xA003 = AbstractC22361AkM.A0I(c29xA002).A00(c29xA01);
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            return AbstractC165617oR.A0J(new IRB(drawable, CALLER_CONTEXT, this.parentBackgroundColor, (I1L) i1iA0F.A0Q(C2GD.RELATIVE), interfaceC44240KtM, enumC39734Iu3, c29x, c29x, str, str2, c29x, false), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA003);
        }
        if (iOrdinal3 != 1) {
            throw C18N.A16();
        }
        if (!z) {
            I1I i1iA0P3 = i1iA0Q.A0P(C28u.FLEX_END);
            long jA043 = AbstractC165617oR.A04();
            C2H6 c2h6A0f3 = AbstractC22352AkD.A0f(jA043);
            C2H6 c2h6A0f4 = AbstractC22352AkD.A0f(jA043);
            interfaceC44241KtN = null;
            i1l = (I1L) I1I.A0D(i1iA0P3, c2h6A0f3, c2h6A0f4);
            return new IRB(drawable, CALLER_CONTEXT, this.parentBackgroundColor, i1l, interfaceC44240KtM, enumC39734Iu3, interfaceC44241KtN, ieg, str, str2, interfaceC44241KtN, false);
        }
        I1I i1iA0P4 = i1iA0Q.A0P(C28u.FLEX_START);
        jA04 = AbstractC165617oR.A04();
        c29x = null;
        i1iA0F = I1I.A0F(i1iA0P4, AbstractC22352AkD.A0f(jA04), null, null, AbstractC22352AkD.A0f(jA04));
        C29Y c29y2 = C29X.A02;
        Integer num2 = C0RG.A0Y;
        C29X c29xA0122 = C61692qy.A01(c29x, num2, c2gd, 1);
        iOrdinal = this.type.ordinal();
        if (iOrdinal != 0) {
            c28u = C28u.FLEX_END;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            c28u = C28u.FLEX_START;
        }
        C29X c29xA0132 = C61692qy.A01(c29xA0122, C0RG.A00, c28u, 1);
        iOrdinal2 = this.type.ordinal();
        if (iOrdinal2 != 0) {
            c29xA00 = C61682qx.A00(c29xA0132, num2, 1, AbstractC22352AkD.A0f(jA04).A00);
        } else {
            if (iOrdinal2 != 1) {
                throw C18N.A16();
            }
            c29xA00 = AbstractC36438HSt.A0i(c29xA0132, 1, AbstractC22352AkD.A0f(jA04).A00);
        }
        C29X c29xA0022 = C61682qx.A00(c29xA00, C0RG.A0j, 1, jA04);
        if (this.parentContentType != EnumC39731Iu0.A03) {
            c29xA01 = c29x;
        } else {
            C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
            Integer numValueOf = Integer.valueOf(JCW.A00(this.parentBackgroundColor, c41681s6AgU2));
            C2H6 c2h6A0f5 = AbstractC22352AkD.A0f(this.dualProfilePhotoSize.outerBorderWidth);
            C2H6 c2h6A0n = AbstractC36437HSs.A0n((r4.photoSizePx + (AbstractC22356AkH.A02(interfaceC881248q, r0) * 2)) / 2);
            C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6AgU2, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            C41731sB c41731sBA01 = AbstractC480329m.A01(interfaceC881248q);
            if (numValueOf != null) {
                c1287564uA0K.A08(anonymousClass277, numValueOf.intValue());
            }
            AbstractC22355AkG.A1B(c1287564uA0K, c41731sBA01, anonymousClass277, c2h6A0f5.A00);
            c1287564uA0K.A04(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), c2h6A0n.A00));
            c29xA01 = C61692qy.A01(c29x, C0RG.A01, c1287564uA0K.A01(), 1);
        }
        C29X c29xA0032 = AbstractC22361AkM.A0I(c29xA0022).A00(c29xA01);
        C41681s6 c41681s6AgU3 = interfaceC881248q.AgU();
        return AbstractC165617oR.A0J(new IRB(drawable, CALLER_CONTEXT, this.parentBackgroundColor, (I1L) i1iA0F.A0Q(C2GD.RELATIVE), interfaceC44240KtM, enumC39734Iu3, c29x, c29x, str, str2, c29x, false), c41681s6AgU3, AbstractC165627oS.A0V(c41681s6AgU3), c29xA0032);
    }

    public static /* synthetic */ C1GB ProfilePhoto$default(FDSDualProfilePhoto fDSDualProfilePhoto, InterfaceC881248q interfaceC881248q, String str, String str2, InterfaceC44240KtM interfaceC44240KtM, EnumC39734Iu3 enumC39734Iu3, boolean z, Drawable drawable, int i, Object obj) {
        if ((i & 32) != 0) {
            drawable = null;
        }
        return fDSDualProfilePhoto.ProfilePhoto(interfaceC881248q, str, str2, interfaceC44240KtM, enumC39734Iu3, z, drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C03R availabilityBadgeMargin(EnumC39952IxZ enumC39952IxZ, EnumC39732Iu1 enumC39732Iu1) {
        int i;
        int iValueOf;
        int iValueOf2;
        JCZ jcz = JCZ.$redex_init_class;
        int iOrdinal = enumC39732Iu1.ordinal();
        if (iOrdinal == 0) {
            i = 0;
            switch (enumC39952IxZ.ordinal()) {
                case 0:
                case 1:
                case 2:
                    return new C03R(1, 1);
                case 3:
                case 8:
                    iValueOf = 3;
                    iValueOf2 = 1;
                    break;
                case 4:
                case 5:
                    iValueOf = 1;
                    iValueOf2 = Integer.valueOf(i);
                    break;
                case 6:
                    break;
                case 7:
                    iValueOf = 2;
                    iValueOf2 = 1;
                    break;
                default:
                    throw C18N.A16();
            }
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = 4;
            int i2 = 5;
            switch (enumC39952IxZ.ordinal()) {
                case 0:
                    iValueOf = 3;
                    iValueOf2 = 2;
                    break;
                case 1:
                    iValueOf = 5;
                    iValueOf2 = 3;
                    break;
                case 2:
                    iValueOf = 7;
                    iValueOf2 = 3;
                    break;
                case 3:
                    i2 = 8;
                case 4:
                    iValueOf = Integer.valueOf(i2);
                    iValueOf2 = Integer.valueOf(i);
                    break;
                case 5:
                    iValueOf = 5;
                    iValueOf2 = 6;
                    break;
                case 6:
                    iValueOf = 13;
                    iValueOf2 = 7;
                    break;
                case 7:
                    iValueOf = 11;
                    iValueOf2 = 13;
                    break;
                case 8:
                    iValueOf = 18;
                    iValueOf2 = 16;
                    break;
                default:
                    throw C18N.A16();
            }
        }
        return C18N.A17(iValueOf, iValueOf2);
    }

    private final I1L badgeStyle(int i, int i2) {
        return (I1L) I1I.A0F(I1L.A00.A0Q(C2GD.ABSOLUTE), null, null, AbstractC36438HSt.A0n(i2), AbstractC22352AkD.A0f(AbstractC22352AkD.A04(i)));
    }

    private final String contentDescription() {
        throw AnonymousClass001.A0R("getContentDescription");
    }

    private final Drawable createDualPhotoOverlayDrawable(InterfaceC881248q interfaceC881248q) {
        return new C37075Hi8(this, interfaceC881248q);
    }

    private final Drawable maybeAddForegroundPressedStateDrawable(InterfaceC881248q interfaceC881248q) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(PRESSED_ENABLED_STATE_SET, new C37075Hi8(this, interfaceC881248q));
        stateListDrawable.setEnterFadeDuration(0);
        stateListDrawable.setExitFadeDuration(100);
        return stateListDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042 A[PHI: r0
      0x0042: PHI (r0v6 int) = (r0v2 int), (r0v11 int) binds: [B:15:0x003a, B:6:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C03R recentlyActiveBadgeMargin(EnumC39952IxZ enumC39952IxZ, EnumC39732Iu1 enumC39732Iu1) {
        int i;
        int iValueOf;
        int i2;
        JCZ jcz = JCZ.$redex_init_class;
        int iOrdinal = enumC39732Iu1.ordinal();
        if (iOrdinal == 0) {
            int i3 = -4;
            i = -1;
            switch (enumC39952IxZ.ordinal()) {
                case 0:
                    i3 = -5;
                case 1:
                case 2:
                    iValueOf = Integer.valueOf(i3);
                    i2 = 1;
                    return C18N.A17(iValueOf, i2);
                case 3:
                    break;
                case 4:
                case 5:
                    break;
                case 6:
                    iValueOf = 1;
                    i2 = 2;
                    return C18N.A17(iValueOf, i2);
                case 7:
                    iValueOf = 2;
                    i2 = 1;
                    return C18N.A17(iValueOf, i2);
                case 8:
                    break;
                default:
                    throw C18N.A16();
            }
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = 3;
            switch (enumC39952IxZ.ordinal()) {
                case 0:
                    iValueOf = -2;
                    break;
                case 1:
                    return new C03R(0, 0);
                case 2:
                case 4:
                case 5:
                    iValueOf = Integer.valueOf(i);
                    break;
                case 3:
                    iValueOf = 4;
                    break;
                case 6:
                    iValueOf = 10;
                    break;
                case 7:
                    iValueOf = 11;
                    break;
                case 8:
                    iValueOf = 21;
                    i2 = 11;
                    return C18N.A17(iValueOf, i2);
                default:
                    throw C18N.A16();
            }
        }
        i2 = 0;
        return C18N.A17(iValueOf, i2);
    }

    private final C1GB renderBadge() {
        return null;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C24750yX.A0G(C0RG.A00, 1);
        C24750yX.A0G(C0RG.A0C, 1);
        contentDescription();
        throw C0RU.createAndThrow();
    }

    public FDSDualProfilePhoto(AbstractC38278IEn abstractC38278IEn, AbstractC38277IEm abstractC38277IEm, EnumC39952IxZ enumC39952IxZ, EnumC39732Iu1 enumC39732Iu1, InterfaceC44091Kqw interfaceC44091Kqw, JWS jws, EnumC41571rt enumC41571rt, EnumC39731Iu0 enumC39731Iu0, I1L i1l) {
        AbstractC22363AkO.A1U(abstractC38278IEn, abstractC38277IEm, enumC39952IxZ, enumC39732Iu1);
        AbstractC22360AkL.A1Q(enumC41571rt, enumC39731Iu0);
        this.foregroundPhoto = abstractC38278IEn;
        this.backgroundPhoto = abstractC38277IEm;
        this.dualProfilePhotoSize = enumC39952IxZ;
        this.type = enumC39732Iu1;
        this.badgeAddOn = interfaceC44091Kqw;
        this.onClick = jws;
        this.parentBackgroundColor = enumC41571rt;
        this.parentContentType = enumC39731Iu0;
        this.fdsStyle = i1l;
    }
}
