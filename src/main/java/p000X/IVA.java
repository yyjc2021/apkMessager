package p000X;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$layout.C01932;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.CoverImagePlugin;
import java.lang.ref.SoftReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVA extends AbstractC63432tz {
    public static final CallerContext A09 = CallerContext.A0B("CoverImagePluginComponent");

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
    public C167227rv A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HUa A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L6Q A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass899 A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40691JOi A08;

    public IVA() {
        super("CoverImagePluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C42493K9r();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0V(C41681s6 c41681s6) {
        C2CD c2cdA00;
        C6J9 c6j9 = this.A04;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        C24750yX.A0G(c6j9, 1);
        C272118f.A01(147631);
        CallerContext callerContextA05 = CallerContext.A05(contextChain, "CoverImagePluginComponent");
        C24750yX.A0B(c6j9.A01);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36315017934939480L)) {
            if (contextChain != null) {
                String strBGD = mobileConfigUnsafeContext.BGD(36877967888417638L);
                C24750yX.A0C(strBGD);
                List listA0w = C18O.A0w(strBGD, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                if ((listA0w instanceof Collection) && listA0w.isEmpty()) {
                    c2cdA00 = HWW.A0L.A00(c6j9);
                    if (c2cdA00 != null) {
                    }
                } else {
                    Iterator it = listA0w.iterator();
                    while (it.hasNext()) {
                        if (AbstractC18140lj.A0c(AnonymousClass001.A0h(it), contextChain.A00().A04, true)) {
                            break;
                        }
                    }
                    c2cdA00 = HWW.A0L.A00(c6j9);
                    if (c2cdA00 != null) {
                        InterfaceC164697mc interfaceC164697mc = (InterfaceC164697mc) C272118f.A01(114703);
                        Uri uri = c2cdA00.A05;
                        C24750yX.A0C(uri);
                        interfaceC164697mc.CiJ(uri, null, callerContextA05, "OnPrepare");
                    }
                }
            }
        }
        ((C42493K9r) AbstractC63432tz.A0C(c41681s6)).A00 = callerContextA05;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((C42493K9r) interfaceC44101Kr7).A00 = ((C42493K9r) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C6J9 c6j9 = this.A04;
        C24750yX.A0G(c44301x5, 4);
        if (c6j9 != null) {
            AbstractC36439HSu.A1Q(c44301x5, c6j9, i, i2);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        L6Q l6q = this.A06;
        C6J9 c6j9 = this.A04;
        HUa hUa = this.A05;
        AbstractC22360AkL.A1N(abstractC36482HUz, hUa);
        C6IC c6ic = hUa.A00;
        if (c6j9 == null || c6ic == null) {
            return;
        }
        abstractC36482HUz.A0a(c6j9, c6ic, l6q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0137 A[Catch: all -> 0x01a8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:177:0x0137, B:173:0x0124), top: B:216:0x0124 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01a5  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C167227rv c167227rv;
        boolean z;
        boolean zA1U;
        boolean z2;
        VideoPlayerParams videoPlayerParams;
        String str;
        C37858Hyx c37858Hyx;
        HWW hww = (HWW) obj;
        FbUserSession fbUserSession = this.A00;
        C167227rv c167227rv2 = this.A03;
        L6Q l6q = this.A06;
        C6J9 c6j9 = this.A04;
        PlayerOrigin playerOrigin = this.A02;
        C6I3 c6i3 = this.A01;
        HUa hUa = this.A05;
        C40691JOi c40691JOi = this.A08;
        CallerContext callerContext = ((C42493K9r) AbstractC63432tz.A0C(c41681s6)).A00;
        C36445HTc c36445HTc = (C36445HTc) c41681s6.A0L(C36445HTc.class);
        c41681s6.A0L(InterfaceC44096Kr2.class);
        c41681s6.A0L(InterfaceC44097Kr3.class);
        C24750yX.A0H(hww, 1, fbUserSession);
        C24750yX.A0G(callerContext, 13);
        C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
        hww.A01 = callerContext;
        if (!C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin != null ? playerOrigin.A00 : null)) {
            if (C24750yX.areEqual(EnumC131616Hn.A0t.toString(), playerOrigin != null ? playerOrigin.A00 : null)) {
                hww.A06 = true;
            } else {
                if ("fb_shorts_ifr_single_video_feed_unit".equals(playerOrigin != null ? playerOrigin.A01 : null)) {
                }
            }
        }
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || (str = videoPlayerParams.A0u) == null) {
            c167227rv = null;
        } else {
            if (videoPlayerParams.A1i) {
                J0W j0wA09 = c131276FwA0z.A09(playerOrigin, str);
                ImageView imageView = hww.A00;
                c37858Hyx = new C37858Hyx();
                c37858Hyx.A00 = fbUserSession;
                c37858Hyx.A04 = new SoftReference(j0wA09);
                c37858Hyx.A03 = new SoftReference(imageView);
                c37858Hyx.A02 = c40691JOi;
                c37858Hyx.A01 = playerOrigin;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c37858Hyx = null;
            }
            if (c36445HTc != 0) {
                c36445HTc.A01(c37858Hyx);
                c37858Hyx = c36445HTc;
            }
            hww.A02 = c37858Hyx;
            if (c167227rv2 != null) {
                C167327sI c167327sIA04 = c167227rv2.A04();
                boolean z3 = false;
                if (c167327sIA04 != null) {
                    LinkedList linkedList = c131276FwA0z.A0G;
                    Pair pair = (Pair) linkedList.peekLast();
                    C6J9 c6j9BB3 = c167327sIA04.BB3();
                    if (pair != null && c6j9BB3 != null && c6j9BB3.A03 != null && C24750yX.areEqual(((C167207rt) pair.first).A01, c6j9BB3.A03()) && C24750yX.areEqual(((C167227rv) pair.second).A04(), c167327sIA04)) {
                        z3 = true;
                    }
                    pair = z3 ? (Pair) linkedList.peekLast() : null;
                    if (c167227rv2.A04() != null && z3 && pair != null && ((C167227rv) pair.second).A0a) {
                        hww.A05 = true;
                    }
                    c167227rv = c167227rv2;
                } else {
                    z3 = false;
                }
                if (c167227rv2 != null) {
                    if (c167227rv2.A04() != null) {
                        hww.A05 = true;
                    }
                }
                c167227rv = c167227rv2;
            }
        }
        if (hUa != null && hUa.A00 != null) {
            ((AbstractC36482HUz) hww).A04 = c167227rv2;
            if (C6I3.A0Q != c6i3) {
            }
            if (c167227rv == null) {
                zA1U = false;
                z2 = false;
            }
            hww.A0V(c6i3, playerOrigin, c6j9, l6q);
            if (pair != null) {
            }
            if (z) {
            }
            if (playerOrigin != null) {
                return;
            } else {
                return;
            }
        }
        ((C0NH) C272118f.A01(65727)).DBI("CoverImagePluginComponentSpec", "event bus is null");
        ((AbstractC36482HUz) hww).A04 = c167227rv2;
        if (C6I3.A0Q != c6i3) {
            if (!((C115585c8) C272118f.A01(66242)).A0F()) {
                z = C6I3.A09 == c6i3;
            }
        }
        if (c167227rv == null && z) {
            C167327sI c167327sIA042 = c167227rv.A04();
            if (c167327sIA042 != null) {
                z2 = c167327sIA042.A1S();
                AbstractC188128tk abstractC188128tk = c167227rv.A0K;
                zA1U = abstractC188128tk != null ? AnonymousClass001.A1U(abstractC188128tk.A01().first) : false;
            }
        } else {
            zA1U = false;
            z2 = false;
        }
        hww.A0V(c6i3, playerOrigin, c6j9, l6q);
        if (pair != null) {
            ((C167227rv) pair.second).A0a = false;
        }
        if (z) {
            if (!z2) {
                boolean z4 = zA1U ? false : true;
                hww.A0k(z4);
                if (!z2) {
                    int i = zA1U ? 8 : 0;
                    hww.setVisibility(i);
                }
            }
        }
        if (playerOrigin != null || c6j9 == null) {
            return;
        }
        c131276FwA0z.A07(playerOrigin, c6j9.A03()).A0C.put(CoverImagePlugin.class, AbstractC93734aB.A1C(hww));
        return;
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36437HSs.A0o(obj).A0P();
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        FbUserSession fbUserSession = this.A00;
        C167227rv c167227rv = this.A03;
        PlayerOrigin playerOrigin = this.A02;
        C6J9 c6j9 = this.A04;
        C18P.A1I(abstractC36482HUz, fbUserSession);
        C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
        abstractC36482HUz.A04 = null;
        abstractC36482HUz.A0R();
        if (c167227rv != null) {
            J2T j2t = new J2T();
            j2t.A00 = "UNSET";
            Map map = c167227rv.A0B;
            C24750yX.A0B(map);
            map.put("CoverImageVisibility", j2t);
        }
        if (playerOrigin == null || c6j9 == null) {
            return;
        }
        c131276FwA0z.A07(playerOrigin, c6j9.A03()).A0C.remove(CoverImagePlugin.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L84;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IVA iva = (IVA) c1gb;
                HUa hUa = this.A05;
                HUa hUa2 = iva.A05;
                if (hUa == null) {
                    if (hUa2 != null) {
                        return false;
                    }
                }
                C40691JOi c40691JOi = this.A08;
                C40691JOi c40691JOi2 = iva.A08;
                if (c40691JOi != null) {
                    if (!c40691JOi.equals(c40691JOi2)) {
                        return false;
                    }
                } else if (c40691JOi2 != null) {
                    return false;
                }
                C167227rv c167227rv = this.A03;
                C167227rv c167227rv2 = iva.A03;
                if (c167227rv != null) {
                    if (!c167227rv.equals(c167227rv2)) {
                        return false;
                    }
                } else if (c167227rv2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = iva.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                L6Q l6q = this.A06;
                L6Q l6q2 = iva.A06;
                if (l6q != null) {
                    if (!l6q.equals(l6q2)) {
                        return false;
                    }
                } else if (l6q2 != null) {
                    return false;
                }
                PlayerOrigin playerOrigin = this.A02;
                PlayerOrigin playerOrigin2 = iva.A02;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6I3 c6i3 = this.A01;
                C6I3 c6i32 = iva.A01;
                if (c6i3 != null) {
                    if (!c6i3.equals(c6i32)) {
                        return false;
                    }
                } else if (c6i32 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A04;
                C6J9 c6j92 = iva.A04;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A07;
                AnonymousClass899 anonymousClass8992 = iva.A07;
                if (anonymousClass899 != null) {
                    if (!anonymousClass899.equals(anonymousClass8992)) {
                        return false;
                    }
                } else if (anonymousClass8992 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public boolean ADZ() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        if (c41681s6.A0L(C36445HTc.class) != null) {
            if (c41681s6.A0L(C36445HTc.class).equals(c41681s62.A0L(C36445HTc.class))) {
            }
            return false;
        }
        if (c41681s62.A0L(C36445HTc.class) != null) {
            return false;
        }
        if (c41681s6.A0L(InterfaceC44096Kr2.class) != null) {
            c41681s6.A0L(InterfaceC44096Kr2.class);
            c41681s62.A0L(InterfaceC44096Kr2.class);
            throw AnonymousClass001.A0R("equals");
        }
        if (c41681s62.A0L(InterfaceC44096Kr2.class) == null) {
            if (c41681s6.A0L(InterfaceC44097Kr3.class) != null) {
                c41681s6.A0L(InterfaceC44097Kr3.class);
                c41681s62.A0L(InterfaceC44097Kr3.class);
                throw AnonymousClass001.A0R("equals");
            }
            if (c41681s62.A0L(InterfaceC44097Kr3.class) == null) {
                return c41681s6.A0L(ContextChain.class) != null ? c41681s6.A0L(ContextChain.class).equals(c41681s62.A0L(ContextChain.class)) : c41681s62.A0L(ContextChain.class) == null;
            }
        }
        return false;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new CoverImagePlugin(context, A09, null, C01932._name_removed__res_0x7f1e038e);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        IVA iva = (IVA) c1gb;
        IVA iva2 = (IVA) c1gb2;
        C6J9 c6j9 = iva == null ? null : iva.A04;
        C6J9 c6j92 = iva2 != null ? iva2.A04 : null;
        if (c6j9 == null || c6j92 == null) {
            return true;
        }
        return !c6j9.A03().equals(c6j92.A03());
    }
}
