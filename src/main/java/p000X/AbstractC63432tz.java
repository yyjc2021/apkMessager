package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.PathShape;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListTailFetchLoading;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.2tz */
/* loaded from: classes2.dex */
public abstract class AbstractC63432tz extends C1GB implements C4E5, C44F, C4AQ, C4BA {
    public static final C45441zC[] A03 = new C45441zC[0];
    public AnonymousClass205 A00;
    public String A01;
    public final String A02;

    public AbstractC63432tz(String str) {
        this.A02 = str;
    }

    @NeverInline
    public static final InterfaceC44101Kr7 A0C(C41681s6 c41681s6) {
        return C1GB.A01(c41681s6).A06;
    }

    public int A0H(InterfaceC49842Hl interfaceC49842Hl) {
        if (!(this instanceof C2IL)) {
            return 0;
        }
        boolean z = ((C2IL) this).A0e;
        ClickableSpan[] clickableSpanArr = ((C50102Io) interfaceC49842Hl).A08;
        if (!z || clickableSpanArr == null) {
            return 0;
        }
        return clickableSpanArr.length;
    }

    public final SparseArray A0I() {
        AnonymousClass205 anonymousClass205A0J = A0J();
        SparseArray sparseArray = anonymousClass205A0J.A05;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray sparseArray2 = new SparseArray();
        anonymousClass205A0J.A05 = sparseArray2;
        return sparseArray2;
    }

    public final AnonymousClass205 A0J() {
        AnonymousClass205 anonymousClass205 = this.A00;
        if (anonymousClass205 != null) {
            return anonymousClass205;
        }
        AnonymousClass205 anonymousClass2052 = new AnonymousClass205();
        this.A00 = anonymousClass2052;
        return anonymousClass2052;
    }

    public InterfaceC75353cu A0K() {
        return null;
    }

    public C1GB A0L() {
        return null;
    }

    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        return C26D.A01(c41681s6, null, 0).A00;
    }

    public InterfaceC49842Hl A0N() {
        return null;
    }

    public InterfaceC44101Kr7 A0O() {
        return null;
    }

    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        return null;
    }

    public void A0Q(int i, Object obj) {
        throw AnonymousClass001.A0T("Components that have dynamic Props must override this method");
    }

    public void A0R(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (!(this instanceof C53592a9)) {
            if (this instanceof C2IL) {
                C2IL c2il = (C2IL) this;
                CharSequence charSequence = c2il.A0d;
                boolean z = c2il.A0g;
                C24750yX.A0G(accessibilityNodeInfoCompat, 2);
                if (view != null && view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                CharSequence charSequenceA03 = null;
                if (charSequence != null) {
                    charSequenceA03 = charSequence;
                    if (charSequence instanceof Spanned) {
                        C37165Hjj[] c37165HjjArr = (C37165Hjj[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), C37165Hjj.class);
                        C24750yX.A0F(c37165HjjArr);
                        if (c37165HjjArr.length != 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                            for (C37165Hjj c37165Hjj : c37165HjjArr) {
                                String str = c37165Hjj.A00;
                                if (str != null && str.length() != 0) {
                                    spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c37165Hjj), spannableStringBuilder.getSpanEnd(c37165Hjj), (CharSequence) str);
                                }
                            }
                            charSequenceA03 = C24750yX.A03(spannableStringBuilder);
                        }
                    }
                }
                CharSequence charSequence2 = contentDescription;
                if (contentDescription == null) {
                    charSequence2 = charSequenceA03;
                }
                accessibilityNodeInfo.setText(charSequence2);
                if (contentDescription == null) {
                    contentDescription = charSequenceA03;
                }
                accessibilityNodeInfoCompat.A0E(contentDescription);
                accessibilityNodeInfoCompat.A08(256);
                accessibilityNodeInfoCompat.A08(512);
                accessibilityNodeInfo.setMovementGranularities(11);
                if (z) {
                    return;
                }
                accessibilityNodeInfo.setMultiLine(true);
                return;
            }
            if (!(this instanceof C57712iE)) {
                return;
            }
        }
        accessibilityNodeInfoCompat.A0C("android.widget.ImageView");
    }

    public void A0S(InterfaceC75353cu interfaceC75353cu) {
    }

    public void A0T(C41681s6 c41681s6) {
    }

    public void A0U(C41681s6 c41681s6) {
        C81403qE c81403qE;
        if (this instanceof C2SV) {
            C52062Sk c52062Sk = (C52062Sk) C1GB.A01(c41681s6).A00();
            C4A9 c4a9 = c52062Sk.A05;
            C52072Sm c52072Sm = c52062Sk.A07;
            c4a9.AO1();
            c52072Sm.A00();
            return;
        }
        if (!(this instanceof C52152Su) || (c81403qE = ((C81323q6) C1GB.A01(c41681s6).A00()).A03) == null) {
            return;
        }
        C34671GdP c34671GdP = c81403qE.A01;
        if (c34671GdP != null) {
            c34671GdP.A00.A0E(ECE.A00(41));
        }
        c81403qE.A01 = null;
        c81403qE.A00 = null;
    }

    public void A0V(C41681s6 c41681s6) {
    }

    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
    }

    public void A0X(C41681s6 c41681s6, String str) {
    }

    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        if (this instanceof C2IL) {
            C50102Io c50102Io = (C50102Io) interfaceC49842Hl;
            C50102Io c50102Io2 = (C50102Io) interfaceC49842Hl2;
            c50102Io.A08 = c50102Io2.A08;
            c50102Io.A05 = c50102Io2.A05;
            c50102Io.A09 = c50102Io2.A09;
            c50102Io.A00 = c50102Io2.A00;
            c50102Io.A06 = c50102Io2.A06;
            c50102Io.A07 = c50102Io2.A07;
            c50102Io.A02 = c50102Io2.A02;
            c50102Io.A01 = c50102Io2.A01;
            c50102Io.A03 = c50102Io2.A03;
            c50102Io.A04 = c50102Io2.A04;
            return;
        }
        if (this instanceof C53592a9) {
            C53692aJ c53692aJ = (C53692aJ) interfaceC49842Hl;
            C53692aJ c53692aJ2 = (C53692aJ) interfaceC49842Hl2;
            c53692aJ.A00 = c53692aJ2.A00;
            c53692aJ.A01 = c53692aJ2.A01;
            c53692aJ.A02 = c53692aJ2.A02;
            c53692aJ.A03 = c53692aJ2.A03;
            return;
        }
        if (this instanceof C2KA) {
            C3R5 c3r5 = (C3R5) interfaceC49842Hl;
            C3R5 c3r52 = (C3R5) interfaceC49842Hl2;
            c3r5.A00 = c3r52.A00;
            c3r5.A01 = c3r52.A01;
            return;
        }
        if (this instanceof C57712iE) {
            C3R6 c3r6 = (C3R6) interfaceC49842Hl;
            C3R6 c3r62 = (C3R6) interfaceC49842Hl2;
            c3r6.A00 = c3r62.A00;
            c3r6.A01 = c3r62.A01;
            c3r6.A02 = c3r62.A02;
            c3r6.A03 = c3r62.A03;
        }
    }

    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        if (this instanceof C57712iE) {
            ((C3RA) interfaceC44101Kr7).A00 = ((C3RA) interfaceC44101Kr72).A00;
        }
    }

    public boolean A0a() {
        return false;
    }

    public boolean A0b() {
        return false;
    }

    public boolean A0c() {
        return false;
    }

    public boolean A0d() {
        return false;
    }

    public boolean A0e() {
        return false;
    }

    public boolean A0f() {
        return false;
    }

    public boolean A0g() {
        return false;
    }

    public boolean A0h() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0070, code lost:
    
        if (r3 != null) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0i(C1GB c1gb, boolean z) {
        if (z && (c1gb instanceof AbstractC63432tz)) {
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            if (abstractC63432tz == null) {
                return false;
            }
            AnonymousClass205 anonymousClass205 = this.A00;
            AnonymousClass205 anonymousClass2052 = abstractC63432tz.A00;
            if (anonymousClass205 == null) {
                if (anonymousClass2052 != null) {
                    return false;
                }
            } else if (!anonymousClass205.isEquivalentTo(anonymousClass2052)) {
                return false;
            }
        }
        if (C1GB.isEfficientEqualityConfigEnabled(this)) {
            Boolean boolA0K = AnonymousClass001.A0K();
            if (this != c1gb) {
                boolean z2 = false;
                if (c1gb != null && getClass() == c1gb.getClass()) {
                    if (this.mId != c1gb.mId) {
                        Object[] props = getProps();
                        Object[] props2 = c1gb.getProps();
                        if (props != null && props2 != null) {
                            int length = props.length;
                            if (length == props2.length) {
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        z2 = true;
                                        break;
                                    }
                                    Object obj = props[i];
                                    Object obj2 = props2[i];
                                    if (!(((obj instanceof C1GB) && (obj2 instanceof C1GB)) ? C82753sd.A05((C1GB) obj, (C1GB) obj2, z) : C2HV.A02(obj, obj2))) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                        }
                    }
                }
                boolA0K = Boolean.valueOf(z2);
            }
            return boolA0K.booleanValue();
        }
        return A0z(c1gb, z);
    }

    public C45441zC[] A0j() {
        return A03;
    }

    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return c45111yW;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0376  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        Object obj2;
        Object obj3;
        boolean zCMn;
        Object[] objArr;
        boolean zValueOf;
        MontageBucketPreview montageBucketPreview;
        if (!(this instanceof C57722iF)) {
            if (this instanceof C460420m) {
                int i = c89744Gn.A01;
                obj2 = null;
                if (i == -1351902487) {
                    C4AQ c4aq = c89744Gn.A00.A01;
                    C460720p c460720p = (C460720p) c89744Gn.A03[0];
                    C460420m c460420m = (C460420m) c4aq;
                    FbUserSession fbUserSession = c460420m.A01;
                    InterfaceC883249o interfaceC883249o = c460420m.A02;
                    ImmutableList immutableList = c460420m.A05;
                    int i2 = c460420m.A00;
                    C18Q.A0W(fbUserSession, interfaceC883249o, immutableList);
                    C24750yX.A0G(c460720p, 5);
                    C45621zW c45621zW = (C45621zW) C272118f.A01(67738);
                    C272118f.A01(101295);
                    EnumC34711eb enumC34711eb = c460720p.A02;
                    if (enumC34711eb == EnumC34711eb.A0D) {
                        EnumC34711eb enumC34711eb2 = ((C460720p) immutableList.get(i2)).A02;
                        int i3 = c460720p.A01.A00;
                        Integer numValueOf = Integer.valueOf(i3);
                        Integer numA00 = AbstractC69013Dz.A00(enumC34711eb2);
                        C24750yX.A0G(numA00, 1);
                        GRh.A00(FOU.A0Q, CNR.SINGLE_CLICK, AbstractC33218Flu.A00(numA00), null, null, FNY.A01, numValueOf != null ? C18N.A0l(i3) : null, null, null, null, C34831en.A00() ? "menu_tab" : "left_nav");
                    }
                    interfaceC883249o.Cg6(enumC34711eb, C0RG.A00);
                    C42271tO c42271tO = c460720p.A01;
                    EnumC34711eb enumC34711eb3 = ((C460720p) immutableList.get(i2)).A02;
                    if (c42271tO.A00 > 0) {
                        ((EDC) C273418w.A0D(c45621zW.A01)).A01(C45621zW.A00(enumC34711eb3), C45621zW.A01(enumC34711eb), c42271tO);
                        return null;
                    }
                } else {
                    if (i == -1048037474) {
                        C1GB.A04(c89744Gn, obj);
                        return null;
                    }
                    if (i == 71235917) {
                        C1GF c1gf = c89744Gn.A00;
                        C4AQ c4aq2 = c1gf.A01;
                        C41681s6 c41681s6 = c1gf.A00;
                        EnumC34711eb enumC34711eb4 = (EnumC34711eb) c89744Gn.A03[0];
                        C460420m c460420m2 = (C460420m) c4aq2;
                        FbUserSession fbUserSession2 = c460420m2.A01;
                        InterfaceC883249o interfaceC883249o2 = c460420m2.A02;
                        C34551e9 c34551e9 = c460420m2.A03;
                        C24750yX.A0G(c41681s6, 0);
                        C18P.A1I(fbUserSession2, interfaceC883249o2);
                        C24750yX.A0G(enumC34711eb4, 4);
                        if (c34551e9 == null || !c34551e9.A01(enumC34711eb4.tabFinderKey)) {
                            C70383Kt c70383Kt = (C70383Kt) C272118f.A01(67443);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            EnumC52182Pen enumC52182Pen = (EnumC52182Pen) C70383Kt.A01.get(enumC34711eb4);
                            if (enumC52182Pen != null) {
                                c70383Kt.A00.A00(contextA00, fbUserSession2, enumC52182Pen);
                                zCMn = true;
                            }
                        } else {
                            zCMn = interfaceC883249o2.Bhy(enumC34711eb4);
                        }
                    }
                }
                return obj2;
            }
            if (this instanceof C51592Qe) {
                int i4 = c89744Gn.A01;
                obj2 = null;
                if (i4 == -1048037474) {
                    C1GB.A04(c89744Gn, obj);
                    return null;
                }
                if (i4 != 1378299283 && i4 == 1489149912) {
                    InterfaceC875945w interfaceC875945w = ((C51592Qe) c89744Gn.A00.A01).A03;
                    C24750yX.A0G(interfaceC875945w, 2);
                    interfaceC875945w.Cjl(new OnThreadListTailFetchLoading());
                    return null;
                }
            } else if (this instanceof C45431zB) {
                obj2 = null;
                switch (c89744Gn.A01) {
                    case -2130534783:
                        C41681s6 c41681s62 = c89744Gn.A00.A00;
                        C24750yX.A0G(c41681s62, 0);
                        AbstractC35411fv.A03(C41681s6.A00(c41681s62), false);
                        return null;
                    case -1048037474:
                        C1GB.A04(c89744Gn, obj);
                        return null;
                    case -411486533:
                        C1GF c1gf2 = c89744Gn.A00;
                        C4AQ c4aq3 = c1gf2.A01;
                        C41681s6 c41681s63 = c1gf2.A00;
                        C45431zB c45431zB = (C45431zB) c4aq3;
                        FbUserSession fbUserSession3 = c45431zB.A01;
                        C4C3 c4c3 = c45431zB.A06;
                        C0X0 c0x0 = c45431zB.A00;
                        C24750yX.A0G(c41681s63, 0);
                        C18Q.A0W(fbUserSession3, c4c3, c0x0);
                        AbstractC272018e.A05(82271);
                        C3KE.A00("long_click");
                        zCMn = c4c3.CMn(C41681s6.A00(c41681s63), c0x0);
                        break;
                    case -308674430:
                        C45431zB c45431zB2 = (C45431zB) c89744Gn.A00.A01;
                        FbUserSession fbUserSession4 = c45431zB2.A01;
                        C4C3 c4c32 = c45431zB2.A06;
                        C42271tO c42271tO2 = c45431zB2.A03;
                        C18P.A1I(fbUserSession4, c4c32);
                        EDC edc = (EDC) AbstractC272018e.A05(99711);
                        AbstractC272018e.A05(82271);
                        C3KE.A00("drawer_click");
                        if (c42271tO2 != null && c42271tO2.A00 > 0) {
                            edc.A01(null, C2GH.DRAWER, c42271tO2);
                        }
                        c4c32.CFt();
                        return null;
                    case 68042634:
                        C1GF c1gf3 = c89744Gn.A00;
                        C4AQ c4aq4 = c1gf3.A01;
                        C41681s6 c41681s64 = c1gf3.A00;
                        C45431zB c45431zB3 = (C45431zB) c4aq4;
                        FbUserSession fbUserSession5 = c45431zB3.A01;
                        C4C3 c4c33 = c45431zB3.A06;
                        C0X0 c0x02 = c45431zB3.A00;
                        C24750yX.A0G(c41681s64, 0);
                        C18Q.A0W(fbUserSession5, c4c33, c0x02);
                        AbstractC272018e.A05(82271);
                        C3KE.A00("drawer_long_click");
                        zCMn = c4c33.CFw(C41681s6.A00(c41681s64), c0x02);
                        break;
                    case 1154961974:
                        C1GF c1gf4 = c89744Gn.A00;
                        C4AQ c4aq5 = c1gf4.A01;
                        C41681s6 c41681s65 = c1gf4.A00;
                        C45431zB c45431zB4 = (C45431zB) c4aq5;
                        C4C3 c4c34 = c45431zB4.A06;
                        FbUserSession fbUserSession6 = c45431zB4.A01;
                        C42271tO c42271tO3 = c45431zB4.A04;
                        C24750yX.A0G(c41681s65, 0);
                        C18Q.A0W(c4c34, fbUserSession6, c42271tO3);
                        EDC edc2 = (EDC) AbstractC272018e.A05(99711);
                        AbstractC272018e.A05(82271);
                        C25U c25u = (C25U) C272118f.A01(16730);
                        int i5 = c42271tO3.A00;
                        c25u.A01 = Integer.valueOf(i5);
                        C3KE.A00("click");
                        if (i5 > 0) {
                            edc2.A01(null, C2GH.INBOX_PROFILE_IMAGE, c42271tO3);
                        }
                        c4c34.CMm(C41681s6.A00(c41681s65));
                        return null;
                }
            } else {
                if (this instanceof AnonymousClass206) {
                    int i6 = c89744Gn.A01;
                    obj3 = null;
                    if (i6 == -1048037474) {
                        C1GB.A04(c89744Gn, obj);
                        return null;
                    }
                    if (i6 == -261757268) {
                        C1GF c1gf5 = c89744Gn.A00;
                        C4AQ c4aq6 = c1gf5.A01;
                        C41681s6 c41681s66 = c1gf5.A00;
                        C4D7 c4d7 = ((AnonymousClass206) c4aq6).A02;
                        boolean zA0V = C24750yX.A0V(c41681s66, c4d7);
                        c4d7.CDM(C41681s6.A00(c41681s66));
                        return Boolean.valueOf(zA0V);
                    }
                    return obj3;
                }
                if (this instanceof C2SV) {
                    int i7 = c89744Gn.A01;
                    if (i7 == -1873243140) {
                        C1GF c1gf6 = c89744Gn.A00;
                        C2SV.A06(c1gf6.A00, (C44481xR) c89744Gn.A03[0], ((C2SV) c1gf6.A01).A0Z);
                        return AnonymousClass001.A0K();
                    }
                    obj2 = null;
                    if (i7 == -1048037474) {
                        C1GB.A04(c89744Gn, obj);
                        return null;
                    }
                } else {
                    boolean z = this instanceof C2GF;
                    int i8 = c89744Gn.A01;
                    if (!z) {
                        if (i8 != C1GB.ERROR_EVENT_HANDLER_ID) {
                            return null;
                        }
                        C41681s6 c41681s67 = c89744Gn.A00.A00;
                        C06D.A02(c41681s67);
                        C89744Gn c89744Gn2 = c41681s67.A0I().A02;
                        C06D.A02(c89744Gn2);
                        c89744Gn2.A00(obj);
                        return null;
                    }
                    obj2 = null;
                    if (i8 == -1048037474) {
                        C1GB.A04(c89744Gn, obj);
                        return null;
                    }
                    if (i8 == 466811311) {
                        C27632Cyy c27632Cyy = (C27632Cyy) obj;
                        C4AQ c4aq7 = c89744Gn.A00.A01;
                        C0U5 c0u5 = c27632Cyy.A01;
                        View view = c27632Cyy.A00;
                        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                        String str = ((C2GF) c4aq7).A03;
                        C24750yX.A0J(c0u5, view);
                        C24750yX.A0G(accessibilityNodeInfoCompat, 4);
                        c0u5.A0Z(view, accessibilityNodeInfoCompat);
                        if (str != null) {
                            accessibilityNodeInfoCompat.A0E(str);
                        }
                        accessibilityNodeInfoCompat.A0L(true);
                        return null;
                    }
                }
            }
            return obj2;
        }
        obj3 = null;
        switch (c89744Gn.A01) {
            case -1932591986:
                C1GF c1gf7 = c89744Gn.A00;
                C57722iF c57722iF = (C57722iF) c1gf7.A01;
                C41F c41f = (C41F) C1GB.A01(c1gf7.A00).A00();
                C56512ft c56512ft = c57722iF.A03;
                C44791xx c44791xx = c57722iF.A01;
                FbUserSession fbUserSession7 = c57722iF.A00;
                C81393qD c81393qD = c41f.A00;
                C18Q.A0J(1, c56512ft, c44791xx, fbUserSession7, c81393qD);
                c44791xx.A02(fbUserSession7, c56512ft);
                MontageBucketPreview montageBucketPreview2 = c56512ft.A01;
                if (montageBucketPreview2 != null) {
                    String str2 = montageBucketPreview2.A06.f3830id;
                    C24750yX.A0C(str2);
                    c81393qD.A06(fbUserSession7, c56512ft.AxD().A0A, Long.parseLong(str2));
                    return null;
                }
                return obj3;
            case -1351902487:
                C57722iF c57722iF2 = (C57722iF) c89744Gn.A00.A01;
                C56512ft c56512ft2 = c57722iF2.A03;
                InterfaceC90114Ij interfaceC90114Ij = c57722iF2.A02;
                C2QP c2qp = c57722iF2.A05;
                FbUserSession fbUserSession8 = c57722iF2.A00;
                AbstractC127115ys abstractC127115ys = c57722iF2.A04;
                C24750yX.A0J(interfaceC90114Ij, c2qp);
                C24750yX.A0G(fbUserSession8, 4);
                C57722iF.A08(fbUserSession8, c56512ft2, abstractC127115ys, c2qp, C0RG.A0Y);
                if (c56512ft2 != null) {
                    interfaceC90114Ij.Bvt(c56512ft2);
                    return null;
                }
                return obj3;
            case -1336101728:
                C41681s6 c41681s68 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                zCMn = false;
                int iA0Q = C24750yX.A0Q(0, c41681s68, motionEvent);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == iA0Q || action == 3) && c41681s68.A02 != null) {
                        objArr = new Object[iA0Q];
                        zValueOf = false;
                        objArr[0] = zValueOf;
                        c41681s68.A0S(new C52122Sr(objArr, 0), "updateState:MontageInboxCloseConnectionComponent.updatePressedState");
                        break;
                    }
                } else if (c41681s68.A02 != null) {
                    objArr = new Object[iA0Q];
                    zValueOf = Boolean.valueOf((boolean) iA0Q);
                    objArr[0] = zValueOf;
                    c41681s68.A0S(new C52122Sr(objArr, 0), "updateState:MontageInboxCloseConnectionComponent.updatePressedState");
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -164054742:
                C1GF c1gf8 = c89744Gn.A00;
                C57722iF c57722iF3 = (C57722iF) c1gf8.A01;
                C41F c41f2 = (C41F) C1GB.A01(c1gf8.A00).A00();
                C56512ft c56512ft3 = c57722iF3.A03;
                InterfaceC90114Ij interfaceC90114Ij2 = c57722iF3.A02;
                C2QP c2qp2 = c57722iF3.A05;
                FbUserSession fbUserSession9 = c57722iF3.A00;
                C81393qD c81393qD2 = c41f2.A00;
                AbstractC127115ys abstractC127115ys2 = c57722iF3.A04;
                C24750yX.A0J(interfaceC90114Ij2, c2qp2);
                C18P.A1K(fbUserSession9, c81393qD2);
                C30337EIt c30337EIt = (C30337EIt) C272118f.A01(101140);
                C30337EIt.A00(c30337EIt).markerStart(13248089);
                if (c56512ft3 == null || (montageBucketPreview = c56512ft3.A01) == null) {
                    C57722iF.A08(fbUserSession9, c56512ft3, abstractC127115ys2, c2qp2, C0RG.A0Y);
                    c30337EIt.A01();
                    return null;
                }
                C57722iF.A08(fbUserSession9, c56512ft3, abstractC127115ys2, c2qp2, C0RG.A0C);
                if (C18N.A1X(((C36251hR) C272118f.A01(98436)).A00, 36322959329742382L)) {
                    String str3 = c56512ft3.A03.A17;
                    C24750yX.A0C(str3);
                    interfaceC90114Ij2.C96(c56512ft3, C0RG.A00, str3);
                } else {
                    interfaceC90114Ij2.CFk(c56512ft3, montageBucketPreview.A03.A00);
                }
                String str4 = montageBucketPreview.A06.f3830id;
                C24750yX.A0C(str4);
                long j = Long.parseLong(str4);
                InboxTrackableItem inboxTrackableItemAxD = c56512ft3.AxD();
                c81393qD2.A05(fbUserSession9, inboxTrackableItemAxD != null ? inboxTrackableItemAxD.A0A : null, j);
                return null;
            case 71235917:
                C4AQ c4aq8 = c89744Gn.A00.A01;
                View view2 = ((C208549vb) obj).A00;
                C57722iF c57722iF4 = (C57722iF) c4aq8;
                C56512ft c56512ft4 = c57722iF4.A03;
                InterfaceC90114Ij interfaceC90114Ij3 = c57722iF4.A02;
                C24750yX.A0J(interfaceC90114Ij3, view2);
                if (c56512ft4 == null) {
                    zCMn = false;
                    break;
                } else {
                    zCMn = interfaceC90114Ij3.Bvu(view2, c56512ft4);
                    break;
                }
            case 1512330173:
                C57722iF c57722iF5 = (C57722iF) c89744Gn.A00.A01;
                C56512ft c56512ft5 = c57722iF5.A03;
                InterfaceC90114Ij interfaceC90114Ij4 = c57722iF5.A02;
                C2QP c2qp3 = c57722iF5.A05;
                FbUserSession fbUserSession10 = c57722iF5.A00;
                AbstractC127115ys abstractC127115ys3 = c57722iF5.A04;
                C24750yX.A0J(interfaceC90114Ij4, c2qp3);
                C24750yX.A0G(fbUserSession10, 4);
                if (c56512ft5 != null) {
                    interfaceC90114Ij4.Bvt(c56512ft5);
                    C57722iF.A08(fbUserSession10, c56512ft5, abstractC127115ys3, c2qp3, C0RG.A0Y);
                    return null;
                }
                return obj3;
            case 1803022739:
                C57722iF c57722iF6 = (C57722iF) c89744Gn.A00.A01;
                C56512ft c56512ft6 = c57722iF6.A03;
                C44791xx c44791xx2 = c57722iF6.A01;
                C2QP c2qp4 = c57722iF6.A05;
                FbUserSession fbUserSession11 = c57722iF6.A00;
                AbstractC127115ys abstractC127115ys4 = c57722iF6.A04;
                C18Q.A0J(1, c56512ft6, c44791xx2, c2qp4, fbUserSession11);
                C57722iF.A08(fbUserSession11, c56512ft6, abstractC127115ys4, c2qp4, C0RG.A00);
                c44791xx2.A01(fbUserSession11, c56512ft6);
                return null;
            case 1940903615:
                C57722iF c57722iF7 = (C57722iF) c89744Gn.A00.A01;
                C56512ft c56512ft7 = c57722iF7.A03;
                InterfaceC90114Ij interfaceC90114Ij5 = c57722iF7.A02;
                C2QP c2qp5 = c57722iF7.A05;
                FbUserSession fbUserSession12 = c57722iF7.A00;
                AbstractC127115ys abstractC127115ys5 = c57722iF7.A04;
                C24750yX.A0J(interfaceC90114Ij5, c2qp5);
                C24750yX.A0G(fbUserSession12, 4);
                C57722iF.A08(fbUserSession12, c56512ft7, abstractC127115ys5, c2qp5, (c56512ft7 == null || c56512ft7.A02 == null) ? C0RG.A0Y : C0RG.A01);
                if (c56512ft7 != null) {
                    MontageBucketPreview montageBucketPreview3 = c56512ft7.A01;
                    if (montageBucketPreview3 != null && montageBucketPreview3.A0C) {
                        String str5 = c56512ft7.A03.A17;
                        C24750yX.A0C(str5);
                        interfaceC90114Ij5.C96(c56512ft7, C0RG.A0C, str5);
                    }
                    Object objA01 = C272118f.A01(98436);
                    if (C18N.A1X(((C36251hR) objA01).A00, 36322959329742382L)) {
                        if (objA01 == null) {
                            objA01 = C272118f.A01(98436);
                        }
                        if (!C18N.A1X(((C36251hR) objA01).A00, 36322959330070065L)) {
                            String str6 = c56512ft7.A03.A17;
                            C24750yX.A0C(str6);
                            interfaceC90114Ij5.C96(c56512ft7, C0RG.A01, str6);
                            return null;
                        }
                    }
                    interfaceC90114Ij5.Bvv(c56512ft7);
                    return null;
                }
                return obj3;
            default:
                return obj3;
        }
        return Boolean.valueOf(zCMn);
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0385 A[PHI: r2
      0x0385: PHI (r2v16 X.26u) = (r2v14 X.26u), (r2v27 X.26u) binds: [B:342:0x0332, B:346:0x0383] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int length;
        Uri uriA0C;
        AnonymousClass273 anonymousClass273;
        int size;
        int iMin;
        Uri uriA04;
        C53512a1 c53512a1A00;
        C49312Fh c49312Fh;
        Path pathA00;
        C1GB c1gbA2N;
        C26u c26uA01;
        Path pathA002;
        String str;
        C5GI c5giA2N;
        C1GB c1gbA00;
        int i;
        Path pathA003;
        C5GJ c5gjA05;
        if (this instanceof C56852gf) {
            C56852gf c56852gf = (C56852gf) this;
            C53292Zf c53292Zf = c56852gf.A03;
            MigColorScheme migColorScheme = c56852gf.A08;
            List list = c56852gf.A0D;
            C89744Gn c89744Gn = c56852gf.A02;
            EnumC53342Zk enumC53342Zk = c56852gf.A06;
            EnumC53342Zk enumC53342Zk2 = c56852gf.A07;
            String str2 = c56852gf.A0C;
            int i2 = c56852gf.A00;
            EnumC53302Zg enumC53302Zg = c56852gf.A04;
            String str3 = c56852gf.A0B;
            EnumC53302Zg enumC53302Zg2 = c56852gf.A05;
            ImmutableList immutableList = c56852gf.A09;
            CharSequence charSequence = c56852gf.A0A;
            boolean z = c56852gf.A0E;
            CallerContext callerContext = c56852gf.A01;
            boolean zA00 = C0DB.A00(list);
            if (!zA00) {
                Preconditions.checkArgument(zA00);
                throw C0RU.createAndThrow();
            }
            Context context = c41681s6.A0C;
            FbUserSession fbUserSessionA05 = C1BN.A05(context);
            if (list.size() == 1) {
                Object objA08 = AbstractC53412Zr.A08(immutableList, 0);
                Object obj = list.get(0);
                if (enumC53302Zg == EnumC53302Zg.CIRCULAR) {
                    float f = c53292Zf.A06;
                    float f2 = c53292Zf.A05;
                    float f3 = c53292Zf.A01;
                    float f4 = c53292Zf.A04;
                    if (!enumC53342Zk.showCutoutForBadge) {
                        boolean z2 = enumC53342Zk2.showCutoutForBadge;
                        c1gbA00 = AbstractC53452Zv.A00(fbUserSessionA05, c41681s6, i2 == 0 ? EnumC53392Zp.A04 : EnumC53392Zp.A05, f, f2, f3, f4, i2, z2);
                    }
                } else {
                    float f5 = c53292Zf.A02;
                    if (i2 == 0) {
                        c1gbA00 = null;
                    } else {
                        AnonymousClass332 anonymousClass332A05 = C33U.A05(c41681s6);
                        anonymousClass332A05.A01.A00 = ((AbstractC88894Cm) anonymousClass332A05).A02.A01(f5);
                        BitSet bitSet = anonymousClass332A05.A02;
                        bitSet.set(0);
                        anonymousClass332A05.A01.A01 = i2;
                        bitSet.set(1);
                        anonymousClass332A05.A0R();
                        anonymousClass332A05.A1v(AnonymousClass277.LEFT, 0.0f);
                        anonymousClass332A05.A13(0.0f);
                        AbstractC88894Cm.A00(anonymousClass332A05.A02, anonymousClass332A05.A03);
                        anonymousClass332A05.A0D();
                        c1gbA00 = anonymousClass332A05.A01;
                    }
                }
                float f6 = c1gbA00 == null ? c53292Zf.A06 : enumC53302Zg == EnumC53302Zg.ROUND_RECT ? c53292Zf.A06 - (c53292Zf.A04 * 2.0f) : c53292Zf.A03;
                c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A2S(EnumC49622Gn.CENTER);
                c26uA01.A2R(C28u.CENTER);
                int i3 = c53292Zf.A06;
                float f7 = i3;
                c26uA01.A0p(f7);
                c26uA01.A0a(f7);
                c26uA01.A2P(c1gbA00);
                EnumC53342Zk enumC53342Zk3 = EnumC53342Zk.A0G;
                c26uA01.A2P(enumC53342Zk2 == enumC53342Zk3 ? null : C1GB.A03(fbUserSessionA05, c41681s6, enumC53342Zk2, migColorScheme, i3));
                boolean z3 = c1gbA00 != null;
                float f8 = enumC53302Zg != EnumC53302Zg.ROUND_RECT ? 0.0f : c53292Zf.A02;
                int iA00 = C0CS.A00(context, f6);
                C53512a1 c53512a1 = new C53512a1(null, null, new PicSquare(new PicSquareUrlWithSize(iA00, obj.toString())), EnumC53502a0.PIC_SQUARE, null, enumC53342Zk.tileBadge, null, 0);
                C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, 0);
                c53482ZyA05.A0p(f6);
                c53482ZyA05.A0a(f6);
                c53482ZyA05.A2P(c53512a1);
                if ((enumC53342Zk.showCutoutForBadge || enumC53342Zk2.showCutoutForBadge) && enumC53342Zk2 != enumC53342Zk3) {
                    i = c53292Zf.A05;
                    pathA003 = AbstractC53442Zu.A00(context, f7, f6, i, z3 ? c53292Zf.A01 : c53292Zf.A00);
                } else {
                    int iA002 = C0CS.A00(context, f8);
                    if (!enumC53342Zk.showCutoutForBadge) {
                        boolean z4 = enumC53342Zk2.showCutoutForBadge;
                        i = c53292Zf.A05;
                        pathA003 = AbstractC53442Zu.A01(context, f7, f6, i, z3 ? c53292Zf.A01 : c53292Zf.A00, iA002, z4);
                    }
                }
                C53462Zw c53462Zw = c53482ZyA05.A01;
                c53462Zw.A07 = pathA003;
                c53462Zw.A05 = iA00;
                c53462Zw.A0E = str3;
                if (callerContext == null) {
                    callerContext = C56852gf.A0F;
                }
                c53462Zw.A0A = callerContext;
                str = "android.view.View";
                c53482ZyA05.A28("android.view.View");
                c26uA01.A2P(c53482ZyA05.A2N());
                if (enumC53342Zk == enumC53342Zk3) {
                    c5gjA05 = null;
                } else {
                    c5gjA05 = C5GI.A05(c41681s6);
                    c5gjA05.A2S(fbUserSessionA05);
                    c5gjA05.A2R(i3);
                    c5gjA05.A2Q(i);
                    c5gjA05.A2P(c1gbA00 != null ? c53292Zf.A01 : c53292Zf.A00);
                    c5gjA05.A2T(enumC53342Zk);
                    c5gjA05.A01.A07 = str2;
                    c5gjA05.A2U(migColorScheme);
                }
                c26uA01.A2O(c5gjA05);
                c26uA01.A1a(c89744Gn);
                String strA00 = AbstractC53572a7.A00(context, enumC53342Zk, objA08 != null ? ImmutableList.m411of(objA08) : null, charSequence, false, z);
                boolean zIsEmpty = strA00.isEmpty();
                if (!zIsEmpty) {
                    c26uA01.A2L(strA00);
                }
                if (c89744Gn != null) {
                    str = "android.widget.Button";
                } else if (!zIsEmpty) {
                    str = "android.widget.ImageView";
                }
            } else {
                Uri uri = (Uri) list.get(0);
                Object objA082 = AbstractC53412Zr.A08(immutableList, 0);
                Uri uri2 = (Uri) list.get(1);
                String str4 = (String) AbstractC53412Zr.A08(immutableList, 1);
                c26uA01 = C26D.A01(c41681s6, null, 0);
                int i4 = c53292Zf.A06;
                float f9 = i4;
                c26uA01.A0p(f9);
                c26uA01.A0a(f9);
                CallerContext callerContext2 = callerContext;
                int i5 = c53292Zf.A09;
                float f10 = i5;
                int iA003 = C0CS.A00(context, f10);
                EnumC53502a0 enumC53502a0 = EnumC53502a0.USER_URI;
                C53512a1 c53512a12 = new C53512a1(uri, null, null, enumC53502a0, null, null, null, 0);
                C53482Zy c53482ZyA052 = C53462Zw.A05(c41681s6, 0);
                c53482ZyA052.A2P(c53512a12);
                int iOrdinal = enumC53302Zg2.ordinal();
                if (iOrdinal == 0) {
                    float fA01 = AbstractC53522a2.A01();
                    C24750yX.A0G(context, 0);
                    int i6 = i4 - (i5 / 2);
                    pathA002 = AbstractC53542a4.A00(((float) Math.hypot(i6 - r12, r12 - i6)) / f10, 3.0f / f10, fA01, C0CS.A00(context, f10));
                } else {
                    if (iOrdinal != 1) {
                        throw AnonymousClass002.A05(enumC53302Zg2, "Unknown shape: ", AnonymousClass001.A0k());
                    }
                    float fA012 = AbstractC53522a2.A01();
                    float f11 = c53292Zf.A02;
                    C24750yX.A0G(context, 0);
                    int i7 = i4 - (i5 / 2);
                    pathA002 = AbstractC53542a4.A01(((float) Math.hypot(i7 - r12, r12 - i7)) / f10, 3.0f / f10, fA012, C0CS.A00(context, f10), C0CS.A00(context, f11));
                }
                C53462Zw c53462Zw2 = c53482ZyA052.A01;
                c53462Zw2.A07 = pathA002;
                c53462Zw2.A05 = iA003;
                c53482ZyA052.A0R();
                c53482ZyA052.A1v(AnonymousClass277.END, 0.0f);
                c53482ZyA052.A13(0.0f);
                if (callerContext == null) {
                    callerContext2 = C56852gf.A0F;
                }
                c53462Zw2.A0A = callerContext2;
                str = "android.view.View";
                c53482ZyA052.A28("android.view.View");
                c26uA01.A2P(c53482ZyA052.A2N());
                int iA004 = C0CS.A00(context, f10);
                C53512a1 c53512a13 = new C53512a1(uri2, null, null, enumC53502a0, null, null, null, 0);
                C53482Zy c53482ZyA053 = C53462Zw.A05(c41681s6, 0);
                c53482ZyA053.A2P(c53512a13);
                C53462Zw c53462Zw3 = c53482ZyA053.A01;
                c53462Zw3.A0F = true;
                c53462Zw3.A05 = iA004;
                c53482ZyA053.A0R();
                c53482ZyA053.A1v(AnonymousClass277.START, 0.0f);
                c53482ZyA053.A12(0.0f);
                if (callerContext == null) {
                    callerContext = C56852gf.A0F;
                }
                c53462Zw3.A0A = callerContext;
                c53482ZyA053.A28("android.view.View");
                c26uA01.A2P(c53482ZyA053.A2N());
                if (enumC53342Zk == EnumC53342Zk.A0G) {
                    c5giA2N = null;
                } else {
                    C5GJ c5gjA052 = C5GI.A05(c41681s6);
                    c5gjA052.A2S(fbUserSessionA05);
                    c5gjA052.A2R(i4);
                    c5gjA052.A2Q(c53292Zf.A05);
                    c5gjA052.A2P(c53292Zf.A00);
                    c5gjA052.A2T(enumC53342Zk);
                    c5gjA052.A01.A07 = str2;
                    c5gjA052.A2U(migColorScheme);
                    c5giA2N = c5gjA052.A2N();
                }
                c26uA01.A2P(c5giA2N);
                c26uA01.A1a(c89744Gn);
                ImmutableList.Builder builder = ImmutableList.builder();
                if (str4 != null && str4.length() != 0) {
                    builder.add((Object) str4);
                    builder.add(objA082);
                }
                String strA002 = AbstractC53572a7.A00(context, enumC53342Zk, C1C4.A01(builder), charSequence, false, z);
                if (!strA002.isEmpty()) {
                    c26uA01.A2L(strA002);
                }
                if (c89744Gn != null) {
                }
            }
            c26uA01.A28(str);
            return c26uA01.A00;
        }
        if (!(this instanceof C56832gd)) {
            if (!(this instanceof C51592Qe)) {
                if (!(this instanceof C38599IRq)) {
                    return this instanceof C2GM ? this : C26D.A01(c41681s6, null, 0).A00;
                }
                C38599IRq c38599IRq = (C38599IRq) this;
                FbUserSession fbUserSession = c38599IRq.A00;
                L02 l02 = c38599IRq.A01;
                C118825ig c118825ig = c38599IRq.A02;
                C35261ff c35261ff = (C35261ff) C272118f.A01(16661);
                C36611i3 c36611i3 = (C36611i3) C1C7.A04(fbUserSession, 16671);
                C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession, 16670);
                MigColorScheme migColorSchemeA00 = JEP.A00(c118825ig);
                String string = l02.getString(58);
                C53292Zf c53292Zf2 = new C53292Zf(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, (int) l02.Ap7(54, 0.0f), 0, 0, 0);
                String string2 = l02.getString(59);
                try {
                    length = string2.length();
                } catch (Exception unused) {
                }
                if (length == 6) {
                    C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
                    c53402ZqA05.A2P(fbUserSession);
                    c53402ZqA05.A2S(C18N.A0a(string));
                    c53402ZqA05.A2R(migColorSchemeA00);
                    c53402ZqA05.A2Q(c53292Zf2);
                    c53402ZqA05.A2R(migColorSchemeA00);
                    return c53402ZqA05.A2N();
                }
                if (length == 8) {
                    ThreadKey threadKeyA0A = ThreadKey.A0A(Long.parseLong(string));
                    ThreadSummary threadSummaryA05 = c36611i3.A05(threadKeyA0A);
                    if (threadSummaryA05 == null) {
                        Uri.Builder builderA01 = ((C83353tw) c36571hz.A01.get()).A01(null);
                        builderA01.appendQueryParameter("tid", AbstractC10760Rg.A0W("t_", threadKeyA0A.A0w()));
                        uriA0C = builderA01.build();
                    } else if (threadSummaryA05.A1B.size() > 2 && c36571hz.A0C(threadSummaryA05) != null) {
                        uriA0C = c36571hz.A0C(threadSummaryA05);
                    }
                    if (uriA0C != null) {
                        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
                        c57392hgA05.A2P(uriA0C);
                        c57392hgA05.A2R(migColorSchemeA00);
                        c57392hgA05.A2Q(c53292Zf2);
                        return c57392hgA05.A2N();
                    }
                } else {
                    c35261ff.A01(AbstractC10760Rg.A0Z("unexpected_mig_profile_picture_id_type_", string2));
                }
                C138096dR c138096dR = new C138096dR(c41681s6, new C138086dQ());
                C138086dQ c138086dQ = c138096dR.A01;
                c138086dQ.A01 = migColorSchemeA00;
                BitSet bitSet2 = c138096dR.A02;
                bitSet2.set(0);
                c138086dQ.A00 = c53292Zf2;
                bitSet2.set(1);
                return c138096dR.A2N();
            }
            C51592Qe c51592Qe = (C51592Qe) this;
            FbUserSession fbUserSession2 = c51592Qe.A00;
            C477428f c477428f = c51592Qe.A01;
            MigColorScheme migColorScheme2 = c51592Qe.A02;
            boolean z5 = c51592Qe.A04;
            boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession2);
            C24750yX.A0J(c477428f, migColorScheme2);
            int iIntValue = c477428f.A00.intValue();
            if (((iIntValue == 0 || iIntValue == 2) ? C0RG.A01 : C0RG.A00).intValue() != zA0Q) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                C28u c28u = C28u.CENTER;
                anonymousClass273A01.A1o(c28u);
                C2GG c2ggA05 = C2GF.A05(c41681s6);
                c2ggA05.A2S(C01892.msgr_ic_down_chevron);
                c2ggA05.A2P(z5 ? migColorScheme2.B7P() : 0);
                c2ggA05.A0a(24.0f);
                c2ggA05.A0p(24.0f);
                c2ggA05.A0w(28.0f);
                anonymousClass273A01.A2O(c2ggA05);
                String str5 = c477428f.A01;
                C29T c29t = C29T.A09;
                C29V c29v = C29V.A09;
                C29Y c29y = C29X.A02;
                anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61692qy.A01(null, C0RG.A00, c28u, zA0Q ? 1 : 0), C0RG.A09, 0, Double.doubleToRawLongBits(28.0d)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, str5, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, zA0Q, false, false, false, false));
                anonymousClass273 = anonymousClass273A01;
            } else {
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0Y(1.0f);
                C28u c28u2 = C28u.CENTER;
                anonymousClass273A012.A2R(c28u2);
                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A013.A0Y(1.0f);
                anonymousClass273A012.A2O(anonymousClass273A013);
                C57702iD c57702iDA05 = C57692iC.A05(c41681s6);
                c57702iDA05.A1o(c28u2);
                c57702iDA05.A0p(36.0f);
                c57702iDA05.A0a(36.0f);
                C18Q.A0O(c57702iDA05);
                anonymousClass273A012.A2P(c57702iDA05.A01);
                AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A014.A0Y(1.0f);
                anonymousClass273A012.A2O(anonymousClass273A014);
                C1GE c1ge = C1GE.A03;
                anonymousClass273A012.A1l(c41681s6.A06(c1ge, C51592Qe.class, "InboxMoreThreadsComponent", null, 1489149912));
                anonymousClass273A012.A1f(c41681s6.A06(c1ge, C51592Qe.class, "InboxMoreThreadsComponent", null, 1378299283));
                anonymousClass273 = anonymousClass273A012;
            }
            AnonymousClass271 anonymousClass271 = anonymousClass273.A00;
            AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A015.A0a(56.0f);
            anonymousClass273A015.A0Y(1.0f);
            anonymousClass273A015.A2P(anonymousClass271);
            return anonymousClass273A015.A00;
        }
        C56832gd c56832gd = (C56832gd) this;
        FbUserSession fbUserSession3 = c56832gd.A06;
        C56812gb c56812gb = c56832gd.A08;
        MigColorScheme migColorScheme3 = c56832gd.A07;
        int i8 = c56832gd.A02;
        int iA005 = c56832gd.A05;
        int iA006 = c56832gd.A03;
        int iA007 = c56832gd.A04;
        boolean z6 = c56832gd.A0A;
        int i9 = c56832gd.A00;
        boolean z7 = c56832gd.A0B;
        int i10 = c56832gd.A01;
        List list2 = c56832gd.A09;
        boolean zA0Q2 = C24750yX.A0Q(0, c41681s6, fbUserSession3);
        C24750yX.A0J(c56812gb, migColorScheme3);
        if (i8 <= 0) {
            throw C18N.A0k();
        }
        List list3 = c56812gb.A01;
        List list4 = c56812gb.A00;
        if (list3 != null) {
            size = list3.size();
        } else {
            if (list4 == null) {
                return null;
            }
            size = list4.size();
        }
        if (size == 0) {
            return null;
        }
        if (i9 != -1 && i9 < size) {
            C18960nH.A0N("MigFacepileSpec", "Expected customUserCount >= userModelListSize, but got %s and %s", AnonymousClass001.A1a(Integer.valueOf(i9), size));
        }
        if (z7) {
            Preconditions.checkArgument(AnonymousClass001.A1N(i10), "cutoutBackgroundColor must be set when usePillShapeOverflowTile is true", i10);
        }
        if (iA005 == -1) {
            iA005 = C0CS.A00(C41681s6.A00(c41681s6), 16.0f);
        }
        if (iA006 == -1) {
            iA006 = C0CS.A00(C41681s6.A00(c41681s6), 2.0f);
        }
        if (iA007 == -1) {
            iA007 = C0CS.A00(C41681s6.A00(c41681s6), 4.0f);
        }
        boolean z8 = false;
        if ((z6 || i9 != -1) && Math.max(size, i9) > i8) {
            z8 = true;
            iMin = Math.min(i8 - 1, size);
        } else {
            iMin = Math.min(size, i8);
        }
        AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A016.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A016.A00.A05 = zA0Q2;
        if (z8) {
            Integer numValueOf = Integer.valueOf(Math.max(size, i9) - iMin);
            Context context2 = c41681s6.A0C;
            String strA0N = AbstractC10760Rg.A0N(C0RB.A00(C18N.A0F(context2), numValueOf, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), zA0Q2, zA0Q2, false), '+');
            if (z7) {
                float f12 = iA005;
                C5G6 c5g6 = new C5G6(C2I4.A03.A00(context2), strA0N, f12 / 1.4f, migColorScheme3.B7S(), migColorScheme3.Aoq(), iA005, Math.round(f12 / 2.3f), iA005 / 9);
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2S(c5g6);
                c49312FhA05.A1y(AnonymousClass277.START, -iA007);
                c49312FhA05.A1J(c5g6.getIntrinsicWidth());
                c49312FhA05.A19(iA005);
                c1gbA2N = c49312FhA05.A2N();
            } else {
                AnonymousClass273 anonymousClass273A017 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A017.A2R(C28u.CENTER);
                C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A34(strA0N);
                c2imA05.A2o(migColorScheme3.B7S());
                c2imA05.A2w(Layout.Alignment.ALIGN_CENTER);
                c2imA05.A0Y(1.0f);
                float f13 = iA005;
                c2imA05.A2j(C0CS.A01(context2, f13) / 3.0f);
                c2imA05.A2v(C2I4.A03.A00(context2));
                anonymousClass273A017.A2O(c2imA05);
                anonymousClass273A017.A1J(iA005);
                anonymousClass273A017.A19(iA005);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new PathShape(AbstractC53542a4.A00((iA005 - iA007) / f13, iA006 / f13, 180.0f, iA005), f13, f13));
                shapeDrawable.getPaint().setColor(migColorScheme3.Aoq());
                anonymousClass273A017.A1Q(shapeDrawable);
                anonymousClass273A017.A1y(AnonymousClass277.START, -iA007);
                c1gbA2N = anonymousClass273A017.A00;
            }
            anonymousClass273A016.A2P(c1gbA2N);
        }
        for (int i11 = iMin - 1; -1 < i11; i11--) {
            if (list3 != null) {
                c53512a1A00 = C53512a1.A03((UserKey) list3.get(i11));
            } else if (list4 != null) {
                try {
                    uriA04 = C0C4.A04(C18N.A0w(list4, i11));
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA04 == null) {
                    uriA04 = Uri.EMPTY;
                }
                c53512a1A00 = C53512a1.A00(uriA04);
            }
            boolean zA1T = C18O.A1T(i11);
            float fA00 = list2 != null ? C18N.A00(list2.get(i11)) : 1.0f;
            AnonymousClass273 anonymousClass273A018 = AbstractC474926y.A01(c41681s6, null);
            if (z7) {
                C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                int i12 = (iA006 * 2) + iA005;
                shapeDrawable2.setIntrinsicWidth(i12);
                shapeDrawable2.setIntrinsicHeight(i12);
                shapeDrawable2.getPaint().setColor(i10);
                c49312FhA052.A2S(shapeDrawable2);
                c49312FhA052.A0R();
                int i13 = -iA006;
                c49312FhA052.A22(AnonymousClass277.TOP, i13);
                c49312FhA052.A22(AnonymousClass277.START, i13 + (zA1T ? -iA007 : 0));
                c49312Fh = c49312FhA052;
            } else {
                c49312Fh = null;
            }
            anonymousClass273A018.A2O(c49312Fh);
            C53482Zy c53482ZyA054 = C53462Zw.A05(c41681s6, 0);
            c53482ZyA054.A1J(iA005);
            c53482ZyA054.A19(iA005);
            c53482ZyA054.A2P(c53512a1A00);
            if (zA1T) {
                float f14 = iA005;
                pathA00 = AbstractC53542a4.A00((iA005 - iA007) / f14, iA006 / f14, 180.0f, iA005);
            } else {
                float f15 = iA005;
                RectF rectF = new RectF(0.0f, 0.0f, f15, f15);
                pathA00 = new Path();
                pathA00.addOval(rectF, Path.Direction.CW);
                pathA00.close();
            }
            C53462Zw c53462Zw4 = c53482ZyA054.A01;
            c53462Zw4.A07 = pathA00;
            c53462Zw4.A05 = iA005;
            c53482ZyA054.A1y(AnonymousClass277.START, zA1T ? -iA007 : 0);
            c53482ZyA054.A0U(fA00);
            c53462Zw4.A0A = C56832gd.A0C;
            anonymousClass273A018.A2O(c53482ZyA054);
            anonymousClass273A016.A2P(anonymousClass273A018.A00);
        }
        return anonymousClass273A016.A00;
    }

    public AbstractC64162vT A0n() {
        if (this instanceof C52152Su) {
            return new C81323q6();
        }
        if (this instanceof C57722iF) {
            return new C41F();
        }
        if (this instanceof C57712iE) {
            return new C33V();
        }
        throw AnonymousClass001.A0T("createStateContainer has not been implemented!");
    }

    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (!(this instanceof C2SV)) {
            return null;
        }
        int i = c52052Sj.A02;
        if (i == -1505688212) {
            throw AnonymousClass001.A0R("position");
        }
        if (i == -1017305181) {
            ((C52062Sk) C1GB.A01(c52052Sj.A00).A00()).A04.A03();
            return null;
        }
        if (i != -238194236) {
            return null;
        }
        C41681s6 c41681s6 = c52052Sj.A00;
        int i2 = ((JLC) obj).A00;
        C44481xR c44481xR = ((C52062Sk) C1GB.A01(c41681s6).A00()).A01;
        C3AL c3al = new C3AL();
        c3al.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!c44481xR.A0E) {
            return null;
        }
        synchronized (c44481xR) {
            c44481xR.A09.AET(c3al);
        }
        return null;
    }

    public void A0p(C41681s6 c41681s6) {
        if (this instanceof C53462Zw) {
            C53462Zw c53462Zw = (C53462Zw) this;
            ComponentsSystrace.A01("onLoadStyle");
            TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A2a);
            Drawable drawable = typedArrayA03.getDrawable(0);
            typedArrayA03.recycle();
            TypedArray typedArrayA032 = c41681s6.A03(0, AbstractC43441vY.A2Z);
            int dimensionPixelSize = typedArrayA032.getDimensionPixelSize(4, 0);
            Integer numValueOf = Integer.valueOf(dimensionPixelSize);
            boolean z = typedArrayA032.getBoolean(0, false);
            Boolean boolValueOf = Boolean.valueOf(z);
            float dimension = typedArrayA032.getDimension(1, 0.0f);
            Float fValueOf = Float.valueOf(dimension);
            boolean z2 = typedArrayA032.getBoolean(3, false);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            int color = typedArrayA032.getColor(2, C53472Zx.A0U);
            Integer numValueOf2 = Integer.valueOf(color);
            typedArrayA032.recycle();
            TypedArray typedArrayA033 = c41681s6.A03(0, AbstractC43441vY.A07);
            Context context = c41681s6.A0C;
            C53622aC c53622aCA00 = AbstractC121705oC.A00(context, typedArrayA033);
            typedArrayA033.recycle();
            TypedArray typedArrayA034 = c41681s6.A03(0, AbstractC43441vY.A2Y);
            EnumC53562a6 enumC53562a6 = EnumC53562a6.values()[typedArrayA034.getInt(2, 0)];
            int color2 = typedArrayA034.getColor(1, context.getColor(C01872._name_removed__res_0x7f1800e6));
            Integer numValueOf3 = Integer.valueOf(color2);
            float dimensionPixelSize2 = typedArrayA034.getDimensionPixelSize(0, C0CS.A05(context.getResources(), C01882._name_removed__res_0x7f1900c6));
            Float fValueOf2 = Float.valueOf(dimensionPixelSize2);
            typedArrayA034.recycle();
            ComponentsSystrace.A00();
            if (boolValueOf != null) {
                c53462Zw.A0F = z;
            }
            if (numValueOf != null) {
                c53462Zw.A05 = dimensionPixelSize;
            }
            if (numValueOf2 != null) {
                c53462Zw.A04 = color;
            }
            if (boolValueOf2 != null) {
                c53462Zw.A0H = z2;
            }
            if (drawable != null) {
                c53462Zw.A09 = drawable;
            }
            if (enumC53562a6 != null) {
                c53462Zw.A0D = enumC53562a6;
            }
            if (numValueOf3 != null) {
                c53462Zw.A06 = color2;
            }
            if (fValueOf2 != null) {
                c53462Zw.A01 = dimensionPixelSize2;
            }
            if (fValueOf != null) {
                c53462Zw.A00 = dimension;
            }
            c53462Zw.A0C = c53622aCA00;
            return;
        }
        if (this instanceof C2IL) {
            C2IL c2il = (C2IL) this;
            C187058r7 c187058r7 = new C187058r7();
            C187058r7 c187058r72 = new C187058r7();
            C187058r7 c187058r73 = new C187058r7();
            C187058r7 c187058r74 = new C187058r7();
            C187058r7 c187058r75 = new C187058r7();
            C187058r7 c187058r76 = new C187058r7();
            C187058r7 c187058r77 = new C187058r7();
            C187058r7 c187058r78 = new C187058r7();
            C187058r7 c187058r79 = new C187058r7();
            C187058r7 c187058r710 = new C187058r7();
            C187058r7 c187058r711 = new C187058r7();
            C187058r7 c187058r712 = new C187058r7();
            C187058r7 c187058r713 = new C187058r7();
            C187058r7 c187058r714 = new C187058r7();
            C187058r7 c187058r715 = new C187058r7();
            C187058r7 c187058r716 = new C187058r7();
            C187058r7 c187058r717 = new C187058r7();
            C187058r7 c187058r718 = new C187058r7();
            C187058r7 c187058r719 = new C187058r7();
            C187058r7 c187058r720 = new C187058r7();
            C187058r7 c187058r721 = new C187058r7();
            C187058r7 c187058r722 = new C187058r7();
            C187058r7 c187058r723 = new C187058r7();
            C187058r7 c187058r724 = new C187058r7();
            C187058r7 c187058r725 = new C187058r7();
            C187058r7 c187058r726 = new C187058r7();
            C187058r7 c187058r727 = new C187058r7();
            C24750yX.A0G(c41681s6, 0);
            C41990JtL.A02(c41681s6, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76, c187058r77, c187058r78, c187058r79, c187058r710, c187058r711, c187058r712, c187058r713, c187058r714, c187058r715, c187058r716, c187058r717, c187058r718, c187058r719, c187058r720, c187058r721, c187058r722, c187058r723, c187058r724, c187058r725, c187058r726, c187058r727);
            Object obj = c187058r7.A00;
            if (obj != null) {
                c2il.A0V = (TextUtils.TruncateAt) obj;
            }
            Object obj2 = c187058r72.A00;
            if (obj2 != null) {
                c2il.A01 = C18N.A00(obj2);
            }
            Object obj3 = c187058r73.A00;
            if (obj3 != null) {
                c2il.A0i = AnonymousClass001.A1U(obj3);
            }
            Object obj4 = c187058r74.A00;
            if (obj4 != null) {
                c2il.A08 = C18N.A00(obj4);
            }
            Object obj5 = c187058r75.A00;
            if (obj5 != null) {
                c2il.A0K = AnonymousClass001.A01(obj5);
            }
            Object obj6 = c187058r76.A00;
            if (obj6 != null) {
                c2il.A0H = AnonymousClass001.A01(obj6);
            }
            Object obj7 = c187058r77.A00;
            if (obj7 != null) {
                c2il.A0J = AnonymousClass001.A01(obj7);
            }
            Object obj8 = c187058r78.A00;
            if (obj8 != null) {
                c2il.A0G = AnonymousClass001.A01(obj8);
            }
            Object obj9 = c187058r79.A00;
            if (obj9 != null) {
                c2il.A0L = AnonymousClass001.A01(obj9);
            }
            Object obj10 = c187058r710.A00;
            if (obj10 != null) {
                c2il.A0I = AnonymousClass001.A01(obj10);
            }
            Object obj11 = c187058r711.A00;
            if (obj11 != null) {
                c2il.A0g = AnonymousClass001.A1U(obj11);
            }
            Object obj12 = c187058r712.A00;
            if (obj12 != null) {
                c2il.A0d = (CharSequence) obj12;
            }
            Object obj13 = c187058r713.A00;
            if (obj13 != null) {
                c2il.A0S = (ColorStateList) obj13;
            }
            Object obj14 = c187058r714.A00;
            if (obj14 != null) {
                c2il.A0F = AnonymousClass001.A01(obj14);
            }
            Object obj15 = c187058r715.A00;
            if (obj15 != null) {
                c2il.A0A = AnonymousClass001.A01(obj15);
            }
            Object obj16 = c187058r716.A00;
            if (obj16 != null) {
                c2il.A0Q = AnonymousClass001.A01(obj16);
            }
            Object obj17 = c187058r717.A00;
            if (obj17 != null) {
                c2il.A0Y = (C29W) obj17;
            }
            Object obj18 = c187058r718.A00;
            if (obj18 != null) {
                c2il.A09 = AnonymousClass001.A01(obj18);
            }
            Object obj19 = c187058r719.A00;
            if (obj19 != null) {
                c2il.A0D = AnonymousClass001.A01(obj19);
            }
            Object obj20 = c187058r720.A00;
            if (obj20 != null) {
                c2il.A0E = AnonymousClass001.A01(obj20);
            }
            Object obj21 = c187058r721.A00;
            if (obj21 != null) {
                c2il.A0R = AnonymousClass001.A01(obj21);
            }
            Object obj22 = c187058r722.A00;
            if (obj22 != null) {
                c2il.A07 = C18N.A00(obj22);
            }
            Object obj23 = c187058r723.A00;
            if (obj23 != null) {
                c2il.A05 = C18N.A00(obj23);
            }
            Object obj24 = c187058r724.A00;
            if (obj24 != null) {
                c2il.A06 = C18N.A00(obj24);
            }
            Object obj25 = c187058r725.A00;
            if (obj25 != null) {
                c2il.A0O = AnonymousClass001.A01(obj25);
            }
            Object obj26 = c187058r726.A00;
            if (obj26 != null) {
                c2il.A0Z = (EnumC49722Gy) obj26;
            }
            Object obj27 = c187058r727.A00;
            if (obj27 != null) {
                c2il.A0T = (Typeface) obj27;
                return;
            }
            return;
        }
        if (this instanceof C2IK) {
            C2IK c2ik = (C2IK) this;
            C187058r7 c187058r728 = new C187058r7();
            C187058r7 c187058r729 = new C187058r7();
            C187058r7 c187058r730 = new C187058r7();
            C187058r7 c187058r731 = new C187058r7();
            C187058r7 c187058r732 = new C187058r7();
            C187058r7 c187058r733 = new C187058r7();
            C187058r7 c187058r734 = new C187058r7();
            C187058r7 c187058r735 = new C187058r7();
            C187058r7 c187058r736 = new C187058r7();
            C187058r7 c187058r737 = new C187058r7();
            C187058r7 c187058r738 = new C187058r7();
            C187058r7 c187058r739 = new C187058r7();
            C187058r7 c187058r740 = new C187058r7();
            C187058r7 c187058r741 = new C187058r7();
            C187058r7 c187058r742 = new C187058r7();
            C187058r7 c187058r743 = new C187058r7();
            C187058r7 c187058r744 = new C187058r7();
            C187058r7 c187058r745 = new C187058r7();
            C187058r7 c187058r746 = new C187058r7();
            C187058r7 c187058r747 = new C187058r7();
            C187058r7 c187058r748 = new C187058r7();
            C187058r7 c187058r749 = new C187058r7();
            C187058r7 c187058r750 = new C187058r7();
            C187058r7 c187058r751 = new C187058r7();
            C187058r7 c187058r752 = new C187058r7();
            C187058r7 c187058r753 = new C187058r7();
            C187058r7 c187058r754 = new C187058r7();
            C24750yX.A0G(c41681s6, 0);
            C41990JtL.A02(c41681s6, c187058r728, c187058r729, c187058r730, c187058r731, c187058r732, c187058r733, c187058r734, c187058r735, c187058r736, c187058r737, c187058r738, c187058r739, c187058r740, c187058r741, c187058r742, c187058r743, c187058r744, c187058r745, c187058r746, c187058r747, c187058r748, c187058r749, c187058r750, c187058r751, c187058r752, c187058r753, c187058r754);
            Object obj28 = c187058r728.A00;
            if (obj28 != null) {
                c2ik.A0V = (TextUtils.TruncateAt) obj28;
            }
            Object obj29 = c187058r729.A00;
            if (obj29 != null) {
                c2ik.A01 = C18N.A00(obj29);
            }
            Object obj30 = c187058r730.A00;
            if (obj30 != null) {
                c2ik.A0i = AnonymousClass001.A1U(obj30);
            }
            Object obj31 = c187058r731.A00;
            if (obj31 != null) {
                c2ik.A08 = C18N.A00(obj31);
            }
            Object obj32 = c187058r732.A00;
            if (obj32 != null) {
                c2ik.A0K = AnonymousClass001.A01(obj32);
            }
            Object obj33 = c187058r733.A00;
            if (obj33 != null) {
                c2ik.A0H = AnonymousClass001.A01(obj33);
            }
            Object obj34 = c187058r734.A00;
            if (obj34 != null) {
                c2ik.A0J = AnonymousClass001.A01(obj34);
            }
            Object obj35 = c187058r735.A00;
            if (obj35 != null) {
                c2ik.A0G = AnonymousClass001.A01(obj35);
            }
            Object obj36 = c187058r736.A00;
            if (obj36 != null) {
                c2ik.A0L = AnonymousClass001.A01(obj36);
            }
            Object obj37 = c187058r737.A00;
            if (obj37 != null) {
                c2ik.A0I = AnonymousClass001.A01(obj37);
            }
            Object obj38 = c187058r738.A00;
            if (obj38 != null) {
                c2ik.A0g = AnonymousClass001.A1U(obj38);
            }
            Object obj39 = c187058r739.A00;
            if (obj39 != null) {
                c2ik.A0d = (CharSequence) obj39;
            }
            Object obj40 = c187058r740.A00;
            if (obj40 != null) {
                c2ik.A0S = (ColorStateList) obj40;
            }
            Object obj41 = c187058r741.A00;
            if (obj41 != null) {
                c2ik.A0F = AnonymousClass001.A01(obj41);
            }
            Object obj42 = c187058r742.A00;
            if (obj42 != null) {
                c2ik.A0A = AnonymousClass001.A01(obj42);
            }
            Object obj43 = c187058r743.A00;
            if (obj43 != null) {
                c2ik.A0Q = AnonymousClass001.A01(obj43);
            }
            Object obj44 = c187058r744.A00;
            if (obj44 != null) {
                c2ik.A0Y = (C29W) obj44;
            }
            Object obj45 = c187058r745.A00;
            if (obj45 != null) {
                c2ik.A09 = AnonymousClass001.A01(obj45);
            }
            Object obj46 = c187058r746.A00;
            if (obj46 != null) {
                c2ik.A0D = AnonymousClass001.A01(obj46);
            }
            Object obj47 = c187058r747.A00;
            if (obj47 != null) {
                c2ik.A0E = AnonymousClass001.A01(obj47);
            }
            Object obj48 = c187058r748.A00;
            if (obj48 != null) {
                c2ik.A0R = AnonymousClass001.A01(obj48);
            }
            Object obj49 = c187058r749.A00;
            if (obj49 != null) {
                c2ik.A07 = C18N.A00(obj49);
            }
            Object obj50 = c187058r750.A00;
            if (obj50 != null) {
                c2ik.A05 = C18N.A00(obj50);
            }
            Object obj51 = c187058r751.A00;
            if (obj51 != null) {
                c2ik.A06 = C18N.A00(obj51);
            }
            Object obj52 = c187058r752.A00;
            if (obj52 != null) {
                c2ik.A0O = AnonymousClass001.A01(obj52);
            }
            Object obj53 = c187058r753.A00;
            if (obj53 != null) {
                c2ik.A0Z = (EnumC49722Gy) obj53;
            }
            Object obj54 = c187058r754.A00;
            if (obj54 != null) {
                c2ik.A0T = (Typeface) obj54;
                return;
            }
            return;
        }
        if (this instanceof C2II) {
            C2II c2ii = (C2II) this;
            C187058r7 c187058r755 = new C187058r7();
            C187058r7 c187058r756 = new C187058r7();
            C187058r7 c187058r757 = new C187058r7();
            C187058r7 c187058r758 = new C187058r7();
            C187058r7 c187058r759 = new C187058r7();
            C187058r7 c187058r760 = new C187058r7();
            C187058r7 c187058r761 = new C187058r7();
            C187058r7 c187058r762 = new C187058r7();
            C187058r7 c187058r763 = new C187058r7();
            C187058r7 c187058r764 = new C187058r7();
            C187058r7 c187058r765 = new C187058r7();
            C187058r7 c187058r766 = new C187058r7();
            C187058r7 c187058r767 = new C187058r7();
            C187058r7 c187058r768 = new C187058r7();
            C187058r7 c187058r769 = new C187058r7();
            C187058r7 c187058r770 = new C187058r7();
            C187058r7 c187058r771 = new C187058r7();
            C187058r7 c187058r772 = new C187058r7();
            C187058r7 c187058r773 = new C187058r7();
            C187058r7 c187058r774 = new C187058r7();
            C187058r7 c187058r775 = new C187058r7();
            C187058r7 c187058r776 = new C187058r7();
            C187058r7 c187058r777 = new C187058r7();
            C187058r7 c187058r778 = new C187058r7();
            C187058r7 c187058r779 = new C187058r7();
            C187058r7 c187058r780 = new C187058r7();
            C187058r7 c187058r781 = new C187058r7();
            C24750yX.A0G(c41681s6, 0);
            C41990JtL.A02(c41681s6, c187058r755, c187058r756, c187058r757, c187058r758, c187058r759, c187058r760, c187058r761, c187058r762, c187058r763, c187058r764, c187058r765, c187058r766, c187058r767, c187058r768, c187058r769, c187058r770, c187058r771, c187058r772, c187058r773, c187058r774, c187058r775, c187058r776, c187058r777, c187058r778, c187058r779, c187058r780, c187058r781);
            Object obj55 = c187058r755.A00;
            if (obj55 != null) {
                c2ii.A0R = (TextUtils.TruncateAt) obj55;
            }
            Object obj56 = c187058r756.A00;
            if (obj56 != null) {
                c2ii.A00 = C18N.A00(obj56);
            }
            Object obj57 = c187058r757.A00;
            if (obj57 != null) {
                c2ii.A0d = AnonymousClass001.A1U(obj57);
            }
            Object obj58 = c187058r758.A00;
            if (obj58 != null) {
                c2ii.A06 = C18N.A00(obj58);
            }
            Object obj59 = c187058r759.A00;
            if (obj59 != null) {
                c2ii.A0G = AnonymousClass001.A01(obj59);
            }
            Object obj60 = c187058r760.A00;
            if (obj60 != null) {
                c2ii.A0D = AnonymousClass001.A01(obj60);
            }
            Object obj61 = c187058r761.A00;
            if (obj61 != null) {
                c2ii.A0F = AnonymousClass001.A01(obj61);
            }
            Object obj62 = c187058r762.A00;
            if (obj62 != null) {
                c2ii.A0C = AnonymousClass001.A01(obj62);
            }
            Object obj63 = c187058r763.A00;
            if (obj63 != null) {
                c2ii.A0H = AnonymousClass001.A01(obj63);
            }
            Object obj64 = c187058r764.A00;
            if (obj64 != null) {
                c2ii.A0E = AnonymousClass001.A01(obj64);
            }
            Object obj65 = c187058r765.A00;
            if (obj65 != null) {
                c2ii.A0b = AnonymousClass001.A1U(obj65);
            }
            Object obj66 = c187058r766.A00;
            if (obj66 != null) {
                c2ii.A0Y = (CharSequence) obj66;
            }
            Object obj67 = c187058r767.A00;
            if (obj67 != null) {
                c2ii.A0O = (ColorStateList) obj67;
            }
            Object obj68 = c187058r768.A00;
            if (obj68 != null) {
                c2ii.A0B = AnonymousClass001.A01(obj68);
            }
            Object obj69 = c187058r769.A00;
            if (obj69 != null) {
                c2ii.A08 = AnonymousClass001.A01(obj69);
            }
            Object obj70 = c187058r770.A00;
            if (obj70 != null) {
                c2ii.A0M = AnonymousClass001.A01(obj70);
            }
            Object obj71 = c187058r771.A00;
            if (obj71 != null) {
                c2ii.A0T = (C29W) obj71;
            }
            Object obj72 = c187058r772.A00;
            if (obj72 != null) {
                c2ii.A07 = AnonymousClass001.A01(obj72);
            }
            Object obj73 = c187058r773.A00;
            if (obj73 != null) {
                c2ii.A09 = AnonymousClass001.A01(obj73);
            }
            Object obj74 = c187058r774.A00;
            if (obj74 != null) {
                c2ii.A0A = AnonymousClass001.A01(obj74);
            }
            Object obj75 = c187058r775.A00;
            if (obj75 != null) {
                c2ii.A0N = AnonymousClass001.A01(obj75);
            }
            Object obj76 = c187058r776.A00;
            if (obj76 != null) {
                c2ii.A05 = C18N.A00(obj76);
            }
            Object obj77 = c187058r777.A00;
            if (obj77 != null) {
                c2ii.A03 = C18N.A00(obj77);
            }
            Object obj78 = c187058r778.A00;
            if (obj78 != null) {
                c2ii.A04 = C18N.A00(obj78);
            }
            Object obj79 = c187058r779.A00;
            if (obj79 != null) {
                c2ii.A0K = AnonymousClass001.A01(obj79);
            }
            Object obj80 = c187058r780.A00;
            if (obj80 != null) {
                c2ii.A0U = (EnumC49722Gy) obj80;
            }
            Object obj81 = c187058r781.A00;
            if (obj81 != null) {
                c2ii.A0P = (Typeface) obj81;
            }
        }
    }

    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
    }

    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        int iA00;
        Context context;
        if (this instanceof C53592a9) {
            iA00 = ((C53592a9) this).A04;
            context = c41681s6.A0C;
            int i3 = C53472Zx.A0U;
        } else {
            if (!(this instanceof C57712iE)) {
                if (this instanceof C33U) {
                    C24750yX.A0G(c44301x5, 4);
                    AbstractC53732aN.A04(c44301x5, i, i2);
                    return;
                }
                if (!(this instanceof C2KB)) {
                    throw C18P.A0d(this, "You must override onMeasure() if you return true in canMeasure(), Component is: ", AnonymousClass001.A0k());
                }
                C2KB c2kb = (C2KB) this;
                int measuredHeight = 0;
                C18O.A1M(c41681s6, 0, c44301x5);
                View viewAMD = c2kb.A02.AMD(C41681s6.A00(c41681s6));
                C24750yX.A0K(viewAMD, "null cannot be cast to non-null type V of com.facebook.litho.ViewCompatComponent");
                viewAMD.setLayoutParams(new ViewGroup.LayoutParams(c44301x5.A01, c44301x5.A00));
                C3CP c3cp = c2kb.A01;
                if (c3cp == null) {
                    throw AnonymousClass001.A0O();
                }
                c3cp.A01(viewAMD);
                if (viewAMD.getVisibility() == 8) {
                    c44301x5.A01 = 0;
                } else {
                    viewAMD.measure(i, i2);
                    c44301x5.A01 = viewAMD.getMeasuredWidth();
                    measuredHeight = viewAMD.getMeasuredHeight();
                }
                c44301x5.A00 = measuredHeight;
                if (c2kb.A01 == null) {
                    throw AnonymousClass001.A0O();
                }
                return;
            }
            iA00 = ((C57712iE) this).A04;
            context = c41681s6.A0C;
        }
        if (iA00 <= 0) {
            iA00 = C0CS.A00(context, 50.0f);
        }
        if (iA00 <= 0) {
            c44301x5.A01 = 0;
            c44301x5.A00 = 0;
            return;
        }
        if (View.MeasureSpec.getMode(i) == 0 && View.MeasureSpec.getMode(i2) == 0) {
            c44301x5.A01 = iA00;
            c44301x5.A00 = iA00;
            return;
        }
        C24750yX.A0G(c44301x5, 5);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i) > iA00) {
            i = View.MeasureSpec.makeMeasureSpec(iA00, Integer.MIN_VALUE);
        }
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i2) > iA00) {
            i2 = View.MeasureSpec.makeMeasureSpec(iA00, Integer.MIN_VALUE);
        }
        AbstractC53732aN.A03(c44301x5, 1.0f, i, i2);
    }

    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ListenableFuture listenableFutureATr;
        if (this instanceof C2JN) {
            C24750yX.A0G(obj, 1);
            ((C2K6) obj).A03(((C2JN) this).A00, null);
            return;
        }
        if (this instanceof C2KA) {
            C2KA c2ka = (C2KA) this;
            C36491HVk c36491HVk = (C36491HVk) obj;
            FbUserSession fbUserSession = c2ka.A02;
            InterfaceC78183kB interfaceC78183kB = c2ka.A03;
            boolean z = c2ka.A04;
            int i = c2ka.A01;
            C3R5 c3r5 = (C3R5) interfaceC49842Hl;
            Integer num = c3r5.A01;
            Integer num2 = c3r5.A00;
            C02S c02s = (C02S) C272118f.A01(131140);
            Executor executor = (Executor) C272118f.A01(16440);
            C53962ak c53962ak = (C53962ak) C272118f.A01(65898);
            Preconditions.checkNotNull(interfaceC78183kB);
            int iB2h = interfaceC78183kB.B2h();
            c36491HVk.A05(iB2h);
            if (i != 0) {
                c36491HVk.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            }
            c36491HVk.A05 = false;
            c36491HVk.A06 = z;
            EnumC49252Fb enumC49252Fb = c02s.A02 == C02P.A0Q ? EnumC49252Fb.SMALL : EnumC49252Fb.DEFAULT;
            int i2 = 0;
            while (i2 < iB2h) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Uri uriAnu = interfaceC78183kB.Anu(i2, iIntValue, iIntValue2);
                ImmutableList immutableListBMX = interfaceC78183kB.BMX();
                UserKey userKey = (immutableListBMX == null || immutableListBMX.size() <= i2) ? null : (UserKey) immutableListBMX.get(i2);
                InterfaceC76023eN interfaceC76023eNB7i = interfaceC78183kB.B7i();
                if (interfaceC76023eNB7i == null) {
                    listenableFutureATr = C1E6.A09(interfaceC78183kB.BMH(iIntValue, iIntValue2).get(i2));
                } else if (userKey != null) {
                    listenableFutureATr = interfaceC76023eNB7i.ATr(userKey.f3830id);
                } else {
                    i2++;
                }
                C1E6.A0E(new KJS(uriAnu, fbUserSession, enumC49252Fb, c53962ak, userKey, c36491HVk, i2), listenableFutureATr, executor);
                i2++;
            }
            return;
        }
        if (this instanceof C57712iE) {
            C57712iE c57712iE = (C57712iE) this;
            C33V c33v = (C33V) c41681s6.A0I().A00();
            C2K6 c2k6 = (C2K6) obj;
            C53512a1 c53512a1 = c57712iE.A0B;
            boolean z2 = c57712iE.A0F;
            boolean z3 = c57712iE.A0E;
            int i3 = c57712iE.A04;
            int i4 = c57712iE.A03;
            Drawable drawable = c57712iE.A08;
            EnumC53562a6 enumC53562a6 = c57712iE.A0D;
            int i5 = c57712iE.A05;
            float f = c57712iE.A01;
            Typeface typeface = c57712iE.A07;
            float f2 = c57712iE.A00;
            C53612aB c53612aB = c57712iE.A0C;
            int i6 = c57712iE.A02;
            Path path = c57712iE.A06;
            CallerContext callerContext = c57712iE.A0A;
            c41681s6.A0L(InterfaceC53862aa.class);
            C70153Jn c70153Jn = c33v.A00;
            ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
            C4AG c4ag = ((C3RA) C1GB.A01(c41681s6).A06).A00;
            C3R6 c3r6 = (C3R6) interfaceC49842Hl;
            int iIntValue3 = c3r6.A03.intValue();
            int iIntValue4 = c3r6.A02.intValue();
            C40983JaD c40983JaDA00 = c70153Jn.A00();
            c70153Jn.A01(path, typeface, drawable, callerContext, contextChain, c41681s6, c53512a1, c53612aB, enumC53562a6, f, f2, i3, i4, i5, i6, z2, z3);
            ReqContext reqContextA04 = C03H.A04("UserTileFrescoComponentSpec", ReqContextTypeResolver.resolveName("ui_components"));
            try {
                C40983JaD c40983JaDA002 = c70153Jn.A00();
                if (c40983JaDA002 != null) {
                    if (c2k6.A00 != null && c40983JaDA00 != null && c40983JaDA00 != c40983JaDA002) {
                        ComponentsSystrace.A01("onDetach");
                        if (!c40983JaDA00.A0N) {
                            c40983JaDA00.A0N = true;
                            c40983JaDA00.A0C = null;
                        }
                        c40983JaDA00.A02();
                        ComponentsSystrace.A00();
                    }
                    Drawable drawable2 = c40983JaDA002.A08;
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, iIntValue3, iIntValue4);
                    }
                    Drawable drawable3 = c40983JaDA002.A07;
                    if (drawable3 != null) {
                        drawable3.setBounds(0, 0, iIntValue3, iIntValue4);
                    }
                    Drawable drawable4 = c40983JaDA002.A08;
                    Preconditions.checkNotNull(drawable4);
                    ComponentsSystrace.A01("createDrawableMatrix");
                    C2HL c2hlA00 = C2HL.A01.A00(drawable4, null, iIntValue3, iIntValue4);
                    ComponentsSystrace.A00();
                    ComponentsSystrace.A01("mountMatrixDrawable");
                    c2k6.A03(drawable4, c2hlA00);
                    ComponentsSystrace.A00();
                    ComponentsSystrace.A01("userTileFrescoController:onAttach");
                    c40983JaDA002.A04();
                    ComponentsSystrace.A00();
                    if (c4ag != null) {
                        c4ag.AGF();
                    }
                }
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
    }

    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
    }

    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C2K6 c2k6;
        if (this instanceof C49752Hb) {
            ComponentHost componentHost = (ComponentHost) obj;
            if (componentHost.isPressed()) {
                componentHost.setPressed(false);
            }
            componentHost.setClipChildren(true);
            componentHost.A0E = false;
            return;
        }
        if (this instanceof C2JN) {
            C24750yX.A0G(obj, 1);
            c2k6 = (C2K6) obj;
        } else {
            if (!(this instanceof C53592a9)) {
                if (this instanceof C2IL) {
                    C2KV c2kv = (C2KV) obj;
                    CharSequence charSequence = ((C2IL) this).A0d;
                    C24750yX.A0G(c2kv, 1);
                    c2kv.A07();
                    if (charSequence instanceof C2KW) {
                        C37159Hjd c37159Hjd = (C37159Hjd) ((C2KW) charSequence);
                        if (c2kv == c37159Hjd.A00) {
                            c37159Hjd.A00 = null;
                        }
                        c37159Hjd.A01();
                        return;
                    }
                    return;
                }
                if (this instanceof C2KA) {
                    C36491HVk c36491HVk = (C36491HVk) obj;
                    for (int i = 0; i < c36491HVk.A01; i++) {
                        c36491HVk.A04(i);
                    }
                    c36491HVk.setColorFilter(null);
                    c36491HVk.setAlpha(255);
                    return;
                }
                if (this instanceof C57712iE) {
                    C33V c33v = (C33V) c41681s6.A0I().A00();
                    C2K6 c2k62 = (C2K6) obj;
                    C4AG c4ag = ((C3RA) C1GB.A01(c41681s6).A06).A00;
                    C40983JaD c40983JaDA00 = c33v.A00.A00();
                    if (c40983JaDA00 != null) {
                        if (!c40983JaDA00.A0N) {
                            c40983JaDA00.A0N = true;
                            c40983JaDA00.A0C = null;
                        }
                        c40983JaDA00.A02();
                    }
                    c2k62.A01();
                    if (c4ag != null) {
                        c4ag.AGF();
                        return;
                    }
                    return;
                }
                return;
            }
            c2k6 = (C2K6) obj;
            C53472Zx c53472ZxA00 = ((C53642aE) C1GB.A01(c41681s6).A00()).A00.A00();
            c53472ZxA00.A05();
            c53472ZxA00.A03();
        }
        c2k6.A01();
    }

    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) throws Throwable {
        if (!(this instanceof C52152Su)) {
            if (!(this instanceof C57722iF)) {
                if (this instanceof C57712iE) {
                    ((C33V) abstractC64162vT).A00 = (C70153Jn) AbstractC272018e.A05(114831);
                    return;
                }
                return;
            }
            C41F c41f = (C41F) abstractC64162vT;
            Object objA05 = AbstractC272018e.A05(81982);
            if (objA05 != null) {
                c41f.A00 = (C81393qD) objA05;
                return;
            }
            return;
        }
        C81323q6 c81323q6 = (C81323q6) abstractC64162vT;
        FbUserSession fbUserSession = ((C52152Su) this).A00;
        C18O.A1O(c41681s6, 0, fbUserSession);
        C81333q7 c81333q7 = (C81333q7) C1C7.A01(null, null, fbUserSession, 83209);
        AbstractC272018e.A05(68418);
        FbUserSession fbUserSession2 = c81333q7.A01;
        C81343q8 c81343q8 = (C81343q8) AbstractC29061Hl.A06(fbUserSession2, 82481);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(c41681s6.A0P(2132029195), c41681s6.A0P(2132029198), c41681s6.A0P(2132029203));
        if (C35791gc.A02(fbUserSession2)) {
            arrayListA1E.add(c41681s6.A0P(2132029200));
        }
        arrayListA1E.addAll(c81343q8.A01);
        Object obj = arrayListA1E.get(c81333q7.A00.A05(arrayListA1E.size()));
        C24750yX.A0C(obj);
        String str = (String) obj;
        Object objA052 = AbstractC272018e.A05(81982);
        Object objA08 = AbstractC272018e.A08(C41681s6.A00(c41681s6), null, 101268);
        Object objA01 = C272118f.A01(98442);
        if (str != null) {
            c81323q6.A04 = str;
        }
        if (objA052 != null) {
            c81323q6.A01 = (C81393qD) objA052;
        }
        if (objA08 != null) {
            c81323q6.A03 = (C81403qE) objA08;
        }
        if (objA01 != null) {
            c81323q6.A02 = (C81413qF) objA01;
        }
        c81323q6.A00 = 0;
    }

    public boolean A0x() {
        return false;
    }

    public boolean A0y() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:1282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1339:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1353:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        Object obj;
        Object obj2;
        boolean zEquals;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (this instanceof C2JN) {
            C2JN c2jn = (C2JN) this;
            if (c2jn != c1gb) {
                if (c1gb == null || !(c1gb instanceof C2JN)) {
                    return false;
                }
                return AbstractC77023hq.A00(c2jn.A00, ((C2JN) c1gb).A00);
            }
        } else if (this instanceof C2IL) {
            C2IL c2il = (C2IL) this;
            if (c2il != c1gb) {
                if (c1gb == null || c2il.getClass() != c1gb.getClass()) {
                    return false;
                }
                C2IL c2il2 = (C2IL) c1gb;
                if (c2il.A0e != c2il2.A0e) {
                    return false;
                }
                C29W c29w = c2il.A0Y;
                C29W c29w2 = c2il2.A0Y;
                if (c29w != null) {
                    if (!c29w.equals(c29w2)) {
                        return false;
                    }
                } else if (c29w2 != null) {
                    return false;
                }
                if (c2il.A09 != c2il2.A09 || Float.compare(c2il.A00, c2il2.A00) != 0 || c2il.A0f != c2il2.A0f) {
                    return false;
                }
                CharSequence charSequence = c2il.A0c;
                CharSequence charSequence2 = c2il2.A0c;
                if (charSequence != null) {
                    if (!charSequence.equals(charSequence2)) {
                        return false;
                    }
                } else if (charSequence2 != null) {
                    return false;
                }
                C45441zC c45441zC = c2il.A0X;
                C45441zC c45441zC2 = c2il2.A0X;
                if (c45441zC != null) {
                    if (!c45441zC.equals(c45441zC2)) {
                        return false;
                    }
                } else if (c45441zC2 != null) {
                    return false;
                }
                TextUtils.TruncateAt truncateAt = c2il.A0V;
                TextUtils.TruncateAt truncateAt2 = c2il2.A0V;
                if (truncateAt != null) {
                    if (!truncateAt.equals(truncateAt2)) {
                        return false;
                    }
                } else if (truncateAt2 != null) {
                    return false;
                }
                if (Float.compare(c2il.A01, c2il2.A01) != 0 || c2il.A0A != c2il2.A0A || c2il.A0B != c2il2.A0B || c2il.A0C != c2il2.A0C || c2il.A0D != c2il2.A0D || c2il.A0g != c2il2.A0g || c2il.A0E != c2il2.A0E || Float.compare(c2il.A02, c2il2.A02) != 0 || Float.compare(c2il.A03, c2il2.A03) != 0 || c2il.A0F != c2il2.A0F || c2il.A0G != c2il2.A0G || c2il.A0H != c2il2.A0H || c2il.A0I != c2il2.A0I || c2il.A0J != c2il2.A0J || c2il.A0K != c2il2.A0K || c2il.A0L != c2il2.A0L || c2il.A0h != c2il2.A0h || c2il.A0M != c2il2.A0M || c2il.A0N != c2il2.A0N || Float.compare(c2il.A04, c2il2.A04) != 0 || c2il.A0O != c2il2.A0O || Float.compare(c2il.A05, c2il2.A05) != 0 || Float.compare(c2il.A06, c2il2.A06) != 0 || Float.compare(c2il.A07, c2il2.A07) != 0 || c2il.A0i != c2il2.A0i || Float.compare(c2il.A08, c2il2.A08) != 0) {
                    return false;
                }
                InterfaceC44461Kx3 interfaceC44461Kx3 = c2il.A0a;
                InterfaceC44461Kx3 interfaceC44461Kx32 = c2il2.A0a;
                if (interfaceC44461Kx3 != null) {
                    if (!interfaceC44461Kx3.equals(interfaceC44461Kx32)) {
                        return false;
                    }
                } else if (interfaceC44461Kx32 != null) {
                    return false;
                }
                CharSequence charSequence3 = c2il.A0d;
                CharSequence charSequence4 = c2il2.A0d;
                if (charSequence3 != null) {
                    if (!charSequence3.equals(charSequence4)) {
                        return false;
                    }
                } else if (charSequence4 != null) {
                    return false;
                }
                Layout.Alignment alignment = c2il.A0U;
                Layout.Alignment alignment2 = c2il2.A0U;
                if (alignment != null) {
                    if (!alignment.equals(alignment2)) {
                        return false;
                    }
                } else if (alignment2 != null) {
                    return false;
                }
                if (c2il.A0P != c2il2.A0P) {
                    return false;
                }
                ColorStateList colorStateList = c2il.A0S;
                ColorStateList colorStateList2 = c2il2.A0S;
                if (colorStateList != null) {
                    if (!colorStateList.equals(colorStateList2)) {
                        return false;
                    }
                } else if (colorStateList2 != null) {
                    return false;
                }
                InterfaceC90634Ku interfaceC90634Ku = c2il.A0W;
                InterfaceC90634Ku interfaceC90634Ku2 = c2il2.A0W;
                if (interfaceC90634Ku != null) {
                    if (!interfaceC90634Ku.equals(interfaceC90634Ku2)) {
                        return false;
                    }
                } else if (interfaceC90634Ku2 != null) {
                    return false;
                }
                if (c2il.A0Q != c2il2.A0Q || c2il.A0R != c2il2.A0R) {
                    return false;
                }
                InterfaceC44335Kuv interfaceC44335Kuv = c2il.A0b;
                InterfaceC44335Kuv interfaceC44335Kuv2 = c2il2.A0b;
                if (interfaceC44335Kuv != null) {
                    if (!interfaceC44335Kuv.equals(interfaceC44335Kuv2)) {
                        return false;
                    }
                } else if (interfaceC44335Kuv2 != null) {
                    return false;
                }
                Typeface typeface = c2il.A0T;
                Typeface typeface2 = c2il2.A0T;
                if (typeface != null) {
                    if (!typeface.equals(typeface2)) {
                        return false;
                    }
                } else if (typeface2 != null) {
                    return false;
                }
                obj = c2il.A0Z;
                obj2 = c2il2.A0Z;
                if (obj != null) {
                    zEquals = obj.equals(obj2);
                    if (zEquals) {
                        return false;
                    }
                }
                if (obj2 != null) {
                    return false;
                }
            }
        } else if (this instanceof C26T) {
            C26T c26t = (C26T) this;
            if (c26t != c1gb) {
                if (!(c1gb instanceof C26T)) {
                    return false;
                }
                C26T c26t2 = (C26T) c1gb;
                if (c26t.mId != c26t2.mId) {
                    List list = c26t.A04;
                    List list2 = c26t2.A04;
                    if (list != null) {
                        if (list2 == null || list.size() != list2.size()) {
                            return false;
                        }
                        int i = 0;
                        for (Object obj3 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            if (!C82753sd.A05((C1GB) obj3, (C1GB) list2.get(i), z)) {
                                return false;
                            }
                            i = i2;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                    if (c26t.A01 != c26t2.A01 || c26t.A00 != c26t2.A00 || c26t.A02 != c26t2.A02) {
                        return false;
                    }
                    z4 = c26t.A05;
                    z5 = c26t2.A05;
                    if (z4 == z5) {
                        return false;
                    }
                }
            }
        } else if (this instanceof AnonymousClass271) {
            AnonymousClass271 anonymousClass271 = (AnonymousClass271) this;
            if (anonymousClass271 != c1gb) {
                if (!(c1gb instanceof AnonymousClass271)) {
                    return false;
                }
                AnonymousClass271 anonymousClass2712 = (AnonymousClass271) c1gb;
                if (anonymousClass271.mId != anonymousClass2712.mId) {
                    List list3 = anonymousClass271.A04;
                    List list4 = anonymousClass2712.A04;
                    if (list3 != null) {
                        if (list4 == null || list3.size() != list4.size()) {
                            return false;
                        }
                        int i3 = 0;
                        for (Object obj4 : list3) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            if (!C82753sd.A05((C1GB) obj4, (C1GB) list4.get(i3), z)) {
                                return false;
                            }
                            i3 = i4;
                        }
                    } else if (list4 != null) {
                        return false;
                    }
                    if (anonymousClass271.A01 != anonymousClass2712.A01 || anonymousClass271.A00 != anonymousClass2712.A00 || anonymousClass271.A02 != anonymousClass2712.A02) {
                        return false;
                    }
                    z4 = anonymousClass271.A05;
                    z5 = anonymousClass2712.A05;
                    if (z4 == z5) {
                    }
                }
            }
        } else {
            if (this instanceof C2GM) {
                C2GM c2gm = (C2GM) this;
                if (c2gm == c1gb) {
                    return true;
                }
                if (!(c1gb instanceof C2GM)) {
                    return false;
                }
                C2GM c2gm2 = (C2GM) c1gb;
                if (c2gm.mId != c2gm2.mId) {
                    return C82753sd.A05(c2gm.A00, c2gm2.A00, z);
                }
                return true;
            }
            if (this instanceof C57692iC) {
                if (this != c1gb) {
                    return c1gb != null && getClass() == c1gb.getClass();
                }
                return true;
            }
            if (this instanceof C2KA) {
                C2KA c2ka = (C2KA) this;
                if (c2ka != c1gb) {
                    if (c1gb == null || c2ka.getClass() != c1gb.getClass()) {
                        return false;
                    }
                    C2KA c2ka2 = (C2KA) c1gb;
                    if (c2ka.A04 != c2ka2.A04) {
                        return false;
                    }
                    FbUserSession fbUserSession = c2ka.A02;
                    FbUserSession fbUserSession2 = c2ka2.A02;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (c2ka.A00 != c2ka2.A00) {
                        return false;
                    }
                    InterfaceC78183kB interfaceC78183kB = c2ka.A03;
                    InterfaceC78183kB interfaceC78183kB2 = c2ka2.A03;
                    if (interfaceC78183kB != null) {
                        if (!interfaceC78183kB.equals(interfaceC78183kB2)) {
                            return false;
                        }
                    } else if (interfaceC78183kB2 != null) {
                        return false;
                    }
                    int i5 = c2ka.A01;
                    z3 = c2ka2.A01;
                    z2 = i5;
                    if (z2 != z3) {
                        return false;
                    }
                }
            } else if (this instanceof C57712iE) {
                C57712iE c57712iE = (C57712iE) this;
                if (c57712iE != c1gb) {
                    if (c1gb == null || c57712iE.getClass() != c1gb.getClass()) {
                        return false;
                    }
                    C57712iE c57712iE2 = (C57712iE) c1gb;
                    if (c57712iE.A0E != c57712iE2.A0E || c57712iE.A02 != c57712iE2.A02) {
                        return false;
                    }
                    C53612aB c53612aB = c57712iE.A0C;
                    C53612aB c53612aB2 = c57712iE2.A0C;
                    if (c53612aB != null) {
                        if (!c53612aB.equals(c53612aB2)) {
                            return false;
                        }
                    } else if (c53612aB2 != null) {
                        return false;
                    }
                    if (c57712iE.A0F != c57712iE2.A0F) {
                        return false;
                    }
                    CallerContext callerContext = c57712iE.A0A;
                    CallerContext callerContext2 = c57712iE2.A0A;
                    if (callerContext != null) {
                        if (!callerContext.equals(callerContext2)) {
                            return false;
                        }
                    } else if (callerContext2 != null) {
                        return false;
                    }
                    Path path = c57712iE.A06;
                    Path path2 = c57712iE2.A06;
                    if (path != null) {
                        if (!path.equals(path2)) {
                            return false;
                        }
                    } else if (path2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession3 = c57712iE.A09;
                    FbUserSession fbUserSession4 = c57712iE2.A09;
                    if (fbUserSession3 != null) {
                        if (!fbUserSession3.equals(fbUserSession4)) {
                            return false;
                        }
                    } else if (fbUserSession4 != null) {
                        return false;
                    }
                    if (c57712iE.A03 != c57712iE2.A03) {
                        return false;
                    }
                    Drawable drawable = c57712iE.A08;
                    Drawable drawable2 = c57712iE2.A08;
                    if (drawable != null) {
                        if (!drawable.equals(drawable2)) {
                            return false;
                        }
                    } else if (drawable2 != null) {
                        return false;
                    }
                    C53512a1 c53512a1 = c57712iE.A0B;
                    C53512a1 c53512a12 = c57712iE2.A0B;
                    if (c53512a1 != null) {
                        if (!c53512a1.equals(c53512a12)) {
                            return false;
                        }
                    } else if (c53512a12 != null) {
                        return false;
                    }
                    if (Float.compare(c57712iE.A00, c57712iE2.A00) != 0 || c57712iE.A04 != c57712iE2.A04) {
                        return false;
                    }
                    EnumC53562a6 enumC53562a6 = c57712iE.A0D;
                    EnumC53562a6 enumC53562a62 = c57712iE2.A0D;
                    if (enumC53562a6 != null) {
                        if (!enumC53562a6.equals(enumC53562a62)) {
                            return false;
                        }
                    } else if (enumC53562a62 != null) {
                        return false;
                    }
                    if (c57712iE.A05 != c57712iE2.A05 || Float.compare(c57712iE.A01, c57712iE2.A01) != 0) {
                        return false;
                    }
                    Typeface typeface3 = c57712iE.A07;
                    if (typeface3 != null) {
                        zEquals = typeface3.equals(c57712iE2.A07);
                        if (zEquals) {
                        }
                    } else {
                        obj2 = c57712iE2.A07;
                        if (obj2 != null) {
                        }
                    }
                }
            } else if (this instanceof C53592a9) {
                C53592a9 c53592a9 = (C53592a9) this;
                if (c53592a9 != c1gb) {
                    if (c1gb == null || c53592a9.getClass() != c1gb.getClass()) {
                        return false;
                    }
                    C53592a9 c53592a92 = (C53592a9) c1gb;
                    if (c53592a9.A0E != c53592a92.A0E || c53592a9.A02 != c53592a92.A02) {
                        return false;
                    }
                    C53612aB c53612aB3 = c53592a9.A0B;
                    C53612aB c53612aB4 = c53592a92.A0B;
                    if (c53612aB3 != null) {
                        if (!c53612aB3.equals(c53612aB4)) {
                            return false;
                        }
                    } else if (c53612aB4 != null) {
                        return false;
                    }
                    if (c53592a9.A0F != c53592a92.A0F) {
                        return false;
                    }
                    String str = c53592a9.A0D;
                    String str2 = c53592a92.A0D;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    Path path3 = c53592a9.A06;
                    Path path4 = c53592a92.A06;
                    if (path3 != null) {
                        if (!path3.equals(path4)) {
                            return false;
                        }
                    } else if (path4 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession5 = c53592a9.A09;
                    FbUserSession fbUserSession6 = c53592a92.A09;
                    if (fbUserSession5 != null) {
                        if (!fbUserSession5.equals(fbUserSession6)) {
                            return false;
                        }
                    } else if (fbUserSession6 != null) {
                        return false;
                    }
                    if (c53592a9.A03 != c53592a92.A03) {
                        return false;
                    }
                    Drawable drawable3 = c53592a9.A08;
                    Drawable drawable4 = c53592a92.A08;
                    if (drawable3 != null) {
                        if (!drawable3.equals(drawable4)) {
                            return false;
                        }
                    } else if (drawable4 != null) {
                        return false;
                    }
                    C53512a1 c53512a13 = c53592a9.A0A;
                    C53512a1 c53512a14 = c53592a92.A0A;
                    if (c53512a13 != null) {
                        if (!c53512a13.equals(c53512a14)) {
                            return false;
                        }
                    } else if (c53512a14 != null) {
                        return false;
                    }
                    if (c53592a9.A0G != c53592a92.A0G || Float.compare(c53592a9.A00, c53592a92.A00) != 0 || c53592a9.A04 != c53592a92.A04) {
                        return false;
                    }
                    EnumC53562a6 enumC53562a63 = c53592a9.A0C;
                    EnumC53562a6 enumC53562a64 = c53592a92.A0C;
                    if (enumC53562a63 != null) {
                        if (!enumC53562a63.equals(enumC53562a64)) {
                            return false;
                        }
                    } else if (enumC53562a64 != null) {
                        return false;
                    }
                    if (c53592a9.A05 != c53592a92.A05 || Float.compare(c53592a9.A01, c53592a92.A01) != 0) {
                        return false;
                    }
                    obj = c53592a9.A07;
                    obj2 = c53592a92.A07;
                    if (obj != null) {
                    }
                    if (obj2 != null) {
                    }
                }
            } else if (this instanceof C33U) {
                C33U c33u = (C33U) this;
                if (c33u != c1gb) {
                    if (c1gb == null || c33u.getClass() != c1gb.getClass()) {
                        return false;
                    }
                    C33U c33u2 = (C33U) c1gb;
                    if (c33u.A00 != c33u2.A00 || c33u.A01 != c33u2.A01) {
                        return false;
                    }
                    int i6 = c33u.A02;
                    z3 = c33u2.A02;
                    z2 = i6;
                    if (z2 != z3) {
                    }
                }
            } else if (this instanceof C2G9) {
                C2G9 c2g9 = (C2G9) this;
                if (c2g9 != c1gb) {
                    if (c1gb == null || c2g9.getClass() != c1gb.getClass()) {
                        return false;
                    }
                    C2G9 c2g92 = (C2G9) c1gb;
                    Integer num = c2g9.A07;
                    Integer num2 = c2g92.A07;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 != null) {
                        return false;
                    }
                    if (c2g9.A00 != c2g92.A00) {
                        return false;
                    }
                    CharSequence charSequence5 = c2g9.A06;
                    CharSequence charSequence6 = c2g92.A06;
                    if (charSequence5 != null) {
                        if (!charSequence5.equals(charSequence6)) {
                            return false;
                        }
                    } else if (charSequence6 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession7 = c2g9.A05;
                    FbUserSession fbUserSession8 = c2g92.A05;
                    if (fbUserSession7 != null) {
                        if (!fbUserSession7.equals(fbUserSession8)) {
                            return false;
                        }
                    } else if (fbUserSession8 != null) {
                        return false;
                    }
                    Integer num3 = c2g9.A08;
                    Integer num4 = c2g92.A08;
                    if (num3 != null) {
                        if (!num3.equals(num4)) {
                            return false;
                        }
                    } else if (num4 != null) {
                        return false;
                    }
                    Drawable drawable5 = c2g9.A03;
                    Drawable drawable6 = c2g92.A03;
                    if (drawable5 != null) {
                        if (!drawable5.equals(drawable6)) {
                            return false;
                        }
                    } else if (drawable6 != null) {
                        return false;
                    }
                    if (c2g9.A01 != c2g92.A01 || c2g9.A02 != c2g92.A02) {
                        return false;
                    }
                    ImageView.ScaleType scaleType = c2g9.A04;
                    ImageView.ScaleType scaleType2 = c2g92.A04;
                    if (scaleType != null) {
                        if (!scaleType.equals(scaleType2)) {
                            return false;
                        }
                    } else if (scaleType2 != null) {
                        return false;
                    }
                    boolean z6 = c2g9.A09;
                    z3 = c2g92.A09;
                    z2 = z6;
                    if (z2 != z3) {
                    }
                }
            } else {
                if (!(this instanceof C2KB) && !(this instanceof C49752Hb)) {
                    return super.isEquivalentProps(c1gb);
                }
                if (this != c1gb) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000X.C4BA
    public final Object A3h(C52052Sj c52052Sj, Object obj, Object[] objArr) throws Exception {
        try {
            return A0o(c52052Sj, obj, objArr);
        } catch (Exception e) {
            C41681s6 c41681s6 = c52052Sj.A00;
            if (c41681s6 == null) {
                throw e;
            }
            C82753sd.A03(c41681s6, e);
            return null;
        }
    }

    @Override // p000X.C4E5
    public boolean ADZ() {
        if ((this instanceof C2KA) || (this instanceof C2IL)) {
            return true;
        }
        return this instanceof C49752Hb ? ((C49752Hb) this).A02.A00 : this instanceof C2JN;
    }

    @Override // p000X.C4E5
    public Object AJp(Context context) {
        Object objCreateMountContent = createMountContent(context);
        if (objCreateMountContent != null) {
            return objCreateMountContent;
        }
        throw AbstractC10760Rg.A06("Component created null mount content, but mount content must never be null! Component: ", getSimpleName());
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x012d  */
    @Override // p000X.C44F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object AOy(C89744Gn c89744Gn, Object obj) throws Throwable {
        ReqContext reqContextA04;
        Object objA0l;
        boolean z;
        C4AQ c4aq;
        Object obj2;
        C1GB c1gb;
        String simpleName;
        C1GB c1gb2;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (c89744Gn.A01 == C1GB.ERROR_EVENT_HANDLER_ID) {
            if (zBc3) {
                ComponentsSystrace.A01(AbstractC10760Rg.A12("onError:", getSimpleName(), "(", C29Z.A00(obj.getClass()), ")"));
            }
            try {
                objA0l = A0l(c89744Gn, obj);
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
                return objA0l;
            } catch (Throwable th) {
                th = th;
                if (zBc3) {
                }
                throw th;
            }
        }
        C24750yX.A0G(obj, 1);
        if (AbstractC29701Kl.A00 == null || C0w1.A00() == C0w0.NONE || !C28581Fi.A06) {
            reqContextA04 = null;
        } else {
            if (!(obj instanceof C4b5) && !(obj instanceof C208549vb) && !(obj instanceof C112665Pu)) {
                z = false;
                if (obj instanceof C133776Qc) {
                }
                c4aq = c89744Gn.A00.A01;
                reqContextA04 = null;
                if (!(c4aq instanceof C1GB)) {
                    C06D.A02(c4aq);
                    if ((c4aq instanceof C42482K9g) && (c1gb2 = ((C42482K9g) c4aq).A04.A02) != null && c1gb2.getSimpleName() != null) {
                    }
                    if (!z && reqContextA04 == null) {
                        reqContextA04 = C03H.A04("litho_event_dispatch", ReqContextTypeResolver.sProvider != null ? 0 : 1);
                    }
                }
                obj2 = c89744Gn.A00.A01;
                if (obj2 instanceof C1GB) {
                    C06D.A02(obj2);
                    if ((obj2 instanceof C42482K9g) && (c1gb = ((C42482K9g) obj2).A04.A02) != null) {
                        simpleName = c1gb.getSimpleName();
                    }
                    reqContextA04 = C03H.A04("litho_event_dispatch", ReqContextTypeResolver.sProvider == null ? 0 : 1);
                    if (!z) {
                        reqContextA04 = C03H.A04("litho_event_dispatch", ReqContextTypeResolver.sProvider != null ? 0 : 1);
                    }
                } else {
                    simpleName = ((C1GB) obj2).getSimpleName();
                }
                if (simpleName != null || (!simpleName.equals("SearchTabComponent") && !simpleName.equals("SearchTypeaheadSimpleKeywordComponent") && !simpleName.equals(AbstractC93724aA.A00(626)) && !simpleName.equals(AbstractC36434HSp.A00(229)) && !simpleName.equals(AbstractC36434HSp.A00(208)))) {
                    reqContextA04 = C03H.A04("litho_event_dispatch", ReqContextTypeResolver.sProvider == null ? 0 : 1);
                }
                if (!z) {
                }
            }
            z = true;
            c4aq = c89744Gn.A00.A01;
            reqContextA04 = null;
            if (!(c4aq instanceof C1GB)) {
            }
            obj2 = c89744Gn.A00.A01;
            if (obj2 instanceof C1GB) {
            }
            if (simpleName != null) {
            }
            reqContextA04 = C03H.A04("litho_event_dispatch", ReqContextTypeResolver.sProvider == null ? 0 : 1);
            if (!z) {
            }
        }
        if (zBc3) {
            ComponentsSystrace.A01(AbstractC10760Rg.A12("onEvent:", getSimpleName(), "(", C29Z.A00(obj.getClass()), ")"));
        }
        try {
            try {
                objA0l = A0l(c89744Gn, obj);
                AbstractC29701Kl.A00(reqContextA04);
                if (zBc3) {
                }
                return objA0l;
            } catch (Exception e) {
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                if (c41681s6 == null) {
                    throw e;
                }
                C82753sd.A03(c41681s6, e);
                AbstractC29701Kl.A00(reqContextA04);
                if (!zBc3) {
                    return null;
                }
                ComponentsSystrace.A00();
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            AbstractC29701Kl.A00(reqContextA04);
            if (zBc3) {
                ComponentsSystrace.A00();
            }
            throw th;
        }
    }

    @Override // p000X.C4AQ
    @Deprecated
    public final C44F Amq() {
        return this;
    }

    @Override // p000X.C4E5
    public Object B6a() {
        return getClass();
    }

    public /* synthetic */ AbstractC63052tF B6b() {
        return C49382Fo.A00;
    }

    @Override // p000X.C4E5
    public Integer B9e() {
        return getMountType() == EnumC472725y.DRAWABLE ? C0RG.A00 : C0RG.A01;
    }

    public C2K3 Byd(int i) {
        return new C2K5(getClass(), i);
    }

    public int Chd() {
        if (this instanceof C2KA) {
            return 6;
        }
        if (!(this instanceof C2KB)) {
            if (this instanceof C49752Hb) {
                return AnonymousClass050.hostComponentPoolSize;
            }
            return 3;
        }
        int i = ((C2KB) this).A00;
        if (i == -1) {
            return 3;
        }
        return i;
    }

    @Override // p000X.C1GB
    public final String getSimpleName() {
        C1GB c1gbA0L = A0L();
        if (c1gbA0L == null) {
            return this.A02;
        }
        String str = this.A02;
        while ((c1gbA0L instanceof AbstractC63432tz) && ((AbstractC63432tz) c1gbA0L).A0L() != null) {
            c1gbA0L = ((AbstractC63432tz) c1gbA0L).A0L();
        }
        return AbstractC10760Rg.A0x(str, "(", c1gbA0L.getSimpleName(), ")");
    }

    @Override // p000X.C1GB
    public final boolean isEquivalentProps(C1GB c1gb) {
        return A0z(c1gb, false);
    }

    @Override // p000X.C1GB, p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return A0i((C1GB) obj, AnonymousClass050.shouldCompareCommonPropsInIsEquivalentTo);
    }

    @Override // p000X.C1GB
    public C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2) {
        C29G c29gA02;
        Object objInvoke;
        Integer numA01 = C1H9.A01("Litho.Resolve.ComponentRendered");
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        C41681s6 c41681s6 = anonymousClass260.A05;
        try {
            if (C1GB.isMountSpec(this)) {
                c29gA02 = new C29G();
                c29gA02.A0U = C29M.COLUMN;
                if (numA01 != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("component", getSimpleName());
                    mapA0w.put("name", AnonymousClass001.A0Y(this));
                    C1H9.A04("Litho.Resolve.ComponentRendered", String.valueOf(c466623n.A06), mapA0w, numA01.intValue());
                }
                if (zBc3) {
                    C18P.A15(this, "render:");
                }
                A0V(c41681s6);
            } else if (C1GB.isLayoutSpec(this)) {
                if (numA01 != null) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    mapA0w2.put("component", getSimpleName());
                    mapA0w2.put("name", AnonymousClass001.A0Y(this));
                    C1H9.A04("Litho.Resolve.ComponentRendered", String.valueOf(c466623n.A06), mapA0w2, numA01.intValue());
                }
                if (zBc3) {
                    C18P.A15(this, "render:");
                }
                C26A c26a = new Function0() { // from class: X.26A
                    public final /* synthetic */ int A00;
                    public final /* synthetic */ int A01;
                    public final /* synthetic */ C41681s6 A02;
                    public final /* synthetic */ C466623n A03;
                    public final /* synthetic */ AbstractC63432tz A04;

                    public /* synthetic */ C26A(C41681s6 c41681s62, C466623n c466623n2, AbstractC63432tz this, int i3, int i22) {
                        abstractC63432tz = this;
                        c466623n = c466623n2;
                        c41681s6 = c41681s62;
                        i = i3;
                        i = i22;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        AbstractC63432tz abstractC63432tz = abstractC63432tz;
                        C41681s6 c41681s62 = c41681s6;
                        return new AnonymousClass297(null, C1GB.isLayoutSpecWithSizeSpec(abstractC63432tz) ? abstractC63432tz.A0M(c41681s62, i, i) : abstractC63432tz.A0m(c41681s62), null);
                    }
                };
                C24750yX.A0G(c466623n2, 1);
                if (AbstractC466123i.A00(c41681s62)) {
                    C03G c03g = new C03G();
                    c41681s62.A0I().A00 = C81873r0.A03.A00(new HTR(32, c26a, c03g), new C61792r9(anonymousClass260, 2), c466623n2.A06);
                    objInvoke = c03g.element;
                    if (objInvoke == null) {
                        throw AnonymousClass001.A0O();
                    }
                } else {
                    objInvoke = c26a.invoke();
                }
                AnonymousClass297 anonymousClass297 = (AnonymousClass297) objInvoke;
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
                if (numA01 != null) {
                    C18N.A1J(numA01);
                }
                C1GB c1gb = (C1GB) anonymousClass297.A01;
                c29gA02 = c1gb != null ? C472525w.A02(c1gb, c41681s62, c466623n2) : new C2G4();
                if (c29gA02 != null) {
                    C472525w.A09(c29gA02, anonymousClass297.A00, anonymousClass297.A02);
                }
            } else {
                c29gA02 = null;
            }
            return new C2G3(this.A00, c29gA02);
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
            if (numA01 != null) {
                C18N.A1J(numA01);
            }
        }
    }

    @Override // p000X.C1GB
    public C2G3 resolveDeferred(C4D3 c4d3, C41681s6 c41681s6, C41681s6 c41681s62) {
        return new C2G3(this.A00, new C2GY(c41681s62, C466223j.A01(c4d3.Acy(), this.mId), c41681s6.A07));
    }

    @Override // p000X.C1GB
    public boolean usesLocalStateContainer() {
        return true;
    }

    public AbstractC63432tz(int i, String str) {
        super(i);
        this.A02 = str;
    }

    @Override // p000X.C1GB
    public final boolean isEquivalentTo(C1GB c1gb) {
        return A0i(c1gb, AnonymousClass050.shouldCompareCommonPropsInIsEquivalentTo);
    }
}
