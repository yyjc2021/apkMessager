package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.Amz */
/* loaded from: classes6.dex */
public final class C22521Amz extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C169547w8 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30142EAc A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C144636p9 A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Set A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0E;
    public static final C865741f A0G = new C865741f(50.0d, 3.0d);
    public static final C273418w A0F = C273518x.A00(82586);

    public C22521Amz() {
        super("ReactionsBarComponent");
    }

    private Drawable A05(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        Object c22522An0 = new C22522An0(this.A04, strA0O);
        Drawable drawableA00 = (Drawable) c41681s6.A0N(c22522An0, strA0O, 1);
        if (drawableA00 == null) {
            C169547w8 c169547w8 = this.A04;
            drawableA00 = c169547w8 != null ? c169547w8.A00() : null;
            c41681s6.A0U(c22522An0, drawableA00, strA0O, 1);
        }
        return drawableA00;
    }

    private List A06(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        Object c22523An1 = new C22523An1(strA0O, ((C25574Byo) C1GB.A01(c41681s6).A00()).A01);
        List list = (List) c41681s6.A0N(c22523An1, strA0O, 0);
        if (list != null) {
            return list;
        }
        List list2 = ((C25574Byo) C1GB.A01(c41681s6).A00()).A01;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(list2, 0);
        for (Object obj : list2) {
            StringBuilder sb = new StringBuilder("REACTION_TRANSITION_KEY_");
            sb.append(obj);
            arrayListA0v.add(C24750yX.A03(sb));
        }
        c41681s6.A0U(c22523An1, arrayListA0v, strA0O, 0);
        return arrayListA0v;
    }

    public static final void A07(C41681s6 c41681s6, Reaction reaction, InterfaceC30142EAc interfaceC30142EAc, CT7 ct7, C144636p9 c144636p9, String str, Set set) {
        String str2;
        long j;
        String str3 = reaction.A01;
        if (C24750yX.areEqual(str3, "")) {
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(-1), "updateState:ReactionsBarComponent.updatePressedReactionIndex");
                return;
            }
            return;
        }
        if (set.contains(str3)) {
            str2 = "REACTION_REMOVED";
            long j2 = CT7.A02;
            j = 0;
            if (j2 != 0) {
                ct7.A01.flowMarkPoint(j2, "REACTION_REMOVED", null);
            }
            interfaceC30142EAc.CpU(str, str3);
        } else {
            str2 = "REACTION_SELECTED";
            long j3 = CT7.A02;
            j = 0;
            if (j3 != 0) {
                ct7.A01.flowMarkPoint(j3, "REACTION_SELECTED", null);
            }
            if (c144636p9 != null) {
                c144636p9.A0A.ChV((AnonymousClass806) C273418w.A0D(c144636p9.A09));
            }
            interfaceC30142EAc.CvT(reaction, str);
        }
        C24750yX.A0G(str3, 2);
        long j4 = CT7.A02;
        if (j4 != j) {
            ct7.A01.flowAnnotate(j4, str2, str3);
        }
        long j5 = CT7.A02;
        if (j5 != j) {
            ct7.A01.flowEndSuccess(j5);
            CT7.A02 = j;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.1s6] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.2Rw, X.49U] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.5rH] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.2Rq[], java.lang.Object[]] */
    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        List listA06 = A06(c41681s6);
        String strA0O = c41681s6.A0O();
        C22529An8 c22529An8 = new C22529An8(strA0O, ((C25574Byo) C1GB.A01(c41681s6).A00()).A01, this.A0A);
        Set setA1B = (Set) c41681s6.A0N(c22529An8, strA0O, 2);
        if (setA1B == null) {
            Set set = this.A0A;
            List list = ((C25574Byo) C1GB.A01(c41681s6).A00()).A01;
            C24750yX.A0I(set, list);
            setA1B = AbstractC165607oQ.A1B();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (set.contains(((Reaction) list.get(i)).A01)) {
                    setA1B.add(Integer.valueOf(i));
                }
            }
            c41681s6.A0U(c22529An8, setA1B, strA0O, 2);
        }
        int size2 = listA06.size() + 1;
        ?? r5 = new AbstractC51872Rq[size2];
        C865741f c865741f = A0G;
        C51912Ru c51912Ru = new C51912Ru(c865741f.A01, c865741f.A00);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "REACTION_BAR_TRANSITION_KEY");
        AbstractC22352AkD.A1L(c51932RwA00);
        c51932RwA00.A01(0.0f);
        AbstractC165607oQ.A1R(c51932RwA00, 50);
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(enumC51922Rv, "REACTION_BAR_TRANSITION_KEY");
        c51932RwA0L.A04(new C125505vU(C0RG.A0N, 50.0f));
        AbstractC165607oQ.A1R(c51932RwA0L, 50);
        r5[0] = AbstractC22357AkI.A0K(c51932RwA00, c51932RwA0L);
        int size3 = listA06.size();
        for (int i2 = 0; i2 < size3; i2++) {
            ?? A00 = AbstractC51872Rq.A00(enumC51922Rv, (String) listA06.get(i2));
            AnonymousClass488 anonymousClass488 = C2IU.A03;
            A00.A03(anonymousClass488);
            A00.A02 = c51912Ru;
            if (i2 > 0) {
                A00.A01(0.0f);
            }
            int i3 = i2 + 1;
            if (setA1B.contains(Integer.valueOf(i2))) {
                C51932Rw c51932RwA02 = AbstractC51872Rq.A02("REACTION_TRANSITION_KEY_SELECTED_BG");
                c51932RwA02.A03(anonymousClass488);
                c51932RwA02.A01(0.0f);
                c51932RwA02.A02(0.0f);
                c51932RwA02.A02 = AbstractC51872Rq.A02;
                A00 = new C123295rH(new C51932Rw[]{A00, c51932RwA02}, 50);
            }
            r5[i3] = A00;
        }
        return new C123295rH((AbstractC51872Rq[]) Arrays.copyOf((Object[]) r5, size2), 50);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        float rawX;
        float rawY;
        String strA0t;
        switch (c89744Gn.A01) {
            case -1336101728:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                View view = c112665Pu.A01;
                MotionEvent motionEvent = c112665Pu.A00;
                List list = (List) c89744Gn.A03[0];
                C22521Amz c22521Amz = (C22521Amz) c4aq;
                C25574Byo c25574Byo = (C25574Byo) C1GB.A01(c41681s6).A00();
                FbUserSession fbUserSession = c22521Amz.A03;
                String str = c22521Amz.A08;
                InterfaceC164647mX interfaceC164647mX = c22521Amz.A05;
                Set set = c22521Amz.A0A;
                InterfaceC30142EAc interfaceC30142EAc = c22521Amz.A06;
                C144636p9 c144636p9 = c22521Amz.A07;
                C169547w8 c169547w8 = c22521Amz.A04;
                Drawable drawableA05 = c22521Amz.A05(c41681s6);
                int i = c25574Byo.A00;
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
                AbstractC22361AkM.A0y(2, str, set, interfaceC30142EAc);
                C24750yX.A0G(view, 9);
                AbstractC165617oR.A1W(motionEvent, 10, list);
                C273418w c273418wA0D = AbstractC22354AkF.A0D();
                C273418w c273418wA00 = C273518x.A00(99930);
                if (motionEvent.getAction() != 3) {
                    C273418w c273418wA002 = C273518x.A00(83013);
                    Context context = c41681s6.A0C;
                    if (AbstractC40721qH.A00(context)) {
                        float[] fArr = new float[2];
                        ((D4T) C273418w.A0D(c273418wA002)).A00(motionEvent, view, fArr);
                        rawX = fArr[0];
                        rawY = fArr[zA0Q ? 1 : 0];
                    } else {
                        rawX = motionEvent.getRawX();
                        rawY = motionEvent.getRawY();
                    }
                    Resources resourcesA0F = C18N.A0F(context);
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    int height = view.getHeight() + iArr[zA0Q ? 1 : 0];
                    int dimensionPixelSize = resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f190092);
                    int i2 = -1;
                    if (rawY >= r1 - dimensionPixelSize && rawY <= height + dimensionPixelSize) {
                        int dimensionPixelSize2 = (((int) rawX) - (iArr[0] + resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b))) / (resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f19000b) + (resourcesA0F.getDimensionPixelSize(2132344832) * 2));
                        int size = list.size();
                        if (drawableA05 != null) {
                            size++;
                        }
                        if (dimensionPixelSize2 >= size || dimensionPixelSize2 < 0) {
                            dimensionPixelSize2 = -1;
                        }
                        i2 = (!AbstractC49292Ff.A00(context) || dimensionPixelSize2 == -1) ? dimensionPixelSize2 : (size - (zA0Q ? 1 : 0)) - dimensionPixelSize2;
                    }
                    if (i != i2) {
                        view.performHapticFeedback(3);
                        if (i2 < list.size()) {
                            InterfaceC77103i2 interfaceC77103i2A0y = AbstractC165627oS.A0y(c273418wA0D);
                            if (i2 != -1) {
                                BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) interfaceC77103i2A0y, ((Reaction) list.get(i2)).A01);
                                if (basicEmojiA03 != null) {
                                    strA0t = basicEmojiA03.A00();
                                    AbstractC49542Gf.A07(view, strA0t);
                                }
                            }
                            if (c41681s6.A02 != null) {
                                c41681s6.A0T(AbstractC165627oS.A0W(Integer.valueOf(i2), 0), "updateState:ReactionsBarComponent.updatePressedReactionIndex");
                            }
                        } else {
                            if (c169547w8 != null && drawableA05 != null) {
                                strA0t = C18N.A0t(c169547w8.A00, 2132031403);
                                AbstractC49542Gf.A07(view, strA0t);
                            }
                            if (c41681s6.A02 != null) {
                            }
                        }
                    }
                    if (motionEvent.getAction() == zA0Q) {
                        if (i2 != list.size()) {
                            Reaction reaction = i2 == -1 ? new Reaction("", C0RG.A00) : (Reaction) list.get(i2);
                            A07(c41681s6, reaction, interfaceC30142EAc, (CT7) C273418w.A0D(c273418wA00), c144636p9, str, set);
                            if (c169547w8 != null) {
                                String str2 = reaction.A01;
                                if (!C24750yX.areEqual(str2, "")) {
                                    c169547w8.A02(interfaceC164647mX, "long_tap", str2, (String) AbstractC12100Xa.A0O(set));
                                }
                            }
                        } else if (c169547w8 != null && drawableA05 != null) {
                            c169547w8.A01(new Db9(fbUserSession, c273418wA00, c41681s6, c169547w8, interfaceC164647mX, interfaceC30142EAc, c144636p9, str, set), new C28459DbA(c41681s6), set);
                        }
                    }
                }
                return Boolean.valueOf(zA0Q);
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view2 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                C18Q.A0W(view2, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0A(C0QJ.A08);
                return null;
            case 1803022739:
                Object obj2 = ((C2KF) obj).A00;
                if (obj2 instanceof View) {
                    AbstractC49542Gf.A03((View) obj2);
                    return null;
                }
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        String strA00;
        C25574Byo c25574Byo = (C25574Byo) C1GB.A01(c41681s6).A00();
        FbUserSession fbUserSession = this.A03;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        Set set = this.A0A;
        boolean z = this.A0D;
        boolean z2 = this.A0E;
        boolean z3 = this.A0B;
        boolean z4 = this.A0C;
        Drawable drawableA05 = A05(c41681s6);
        List listA06 = A06(c41681s6);
        List list = c25574Byo.A01;
        int i4 = c25574Byo.A00;
        boolean z5 = c25574Byo.A02;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1N(fbUserSession, 1, set);
        C24750yX.A0G(list, 12);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A2E(true);
        anonymousClass273A01.A2F(false);
        anonymousClass273A01.A2L(c41681s6.A0P(2132031401));
        anonymousClass273A01.A1A(C01882._name_removed__res_0x7f190043);
        anonymousClass273A01.A2V();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        anonymousClass273A01.A21(anonymousClass277, C01882._name_removed__res_0x7f190058);
        anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19001b);
        anonymousClass273A01.A24(anonymousClass277, anonymousClass273A01.A02.A05(C01882._name_removed__res_0x7f190092));
        anonymousClass273A01.A1i(!z4 ? c41681s6.A0G(C22521Amz.class, "ReactionsBarComponent", new Object[]{list}, -1336101728) : null);
        anonymousClass273A01.A27("REACTIONS_BAR_VIEW_TAG");
        anonymousClass273A01.A1l(c41681s6.A0C(C22521Amz.class, "ReactionsBarComponent"));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(AbstractC22362AkN.A0e(C61682qx.A00(null, C0RG.A00, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19000b)), new C479229a(c41681s6), C01882._name_removed__res_0x7f19000b, 0), C0RG.A0u, true, 2), C0RG.A0I, 0, AbstractC480029j.A02(new C479229a(c41681s6)));
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        int size = list.size();
        int i5 = 0;
        while (i5 < size) {
            Reaction reaction = (Reaction) list.get(i5);
            String str = null;
            Uri uriA01 = ((C120335lm) A0F.A00.get()).A01(reaction.A01, null);
            boolean z6 = i5 == i4;
            if (!z5) {
                str = (String) listA06.get(i5);
            }
            C29X c29x = new C29X(new C29X(c29xA00, new C123305rI(c41681s6, EnumC51922Rv.LOCAL, str)), new C61672qw(C0RG.A0Y, z6 ? 1.5f : 1.0f, 2));
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) interfaceC77103i2A0x, ((Reaction) list.get(i5)).A01);
            if (basicEmojiA03 != null && (strA00 = basicEmojiA03.A00()) != null) {
                c29x = new C29X(c29x, new C61692qy(C0RG.A0N, strA00, 0));
            }
            C29X c29x2 = new C29X(new C29X(new C29X(c29x, new C61692qy(C0RG.A01, "android.widget.Button", 0)), new C61692qy(C0RG.A06, Boolean.valueOf(set.contains(reaction.A01)), 2)), new C61692qy(C0RG.A15, E38.A00, 0));
            if (!z3 || uriA01 == null) {
                C22527An5 c22527An5 = new C22527An5(c41681s6, new C22526An4());
                C22526An4 c22526An4 = c22527An5.A01;
                c22526An4.A01 = fbUserSession;
                BitSet bitSet = c22527An5.A02;
                bitSet.set(0);
                AbstractC49322Fi.A00(c22527An5, c29x2);
                c22526An4.A02 = reaction;
                bitSet.set(1);
                c1gbA2N = c22527An5.A2N();
                C24750yX.A0F(c1gbA2N);
            } else {
                c1gbA2N = new C24923Bnc(uriA01, fbUserSession, c29x2);
            }
            if (set.contains(reaction.A01)) {
                C6G4 c6g4A05 = C6G3.A05(c41681s6);
                int i6 = i2;
                if (z6) {
                    i6 = 0;
                }
                c6g4A05.A2W(i6);
                c6g4A05.A01.A0C = "REACTION_TRANSITION_KEY_SELECTED_BG";
                c6g4A05.A2d(c1gbA2N);
                c6g4A05.A2Y(C01882._name_removed__res_0x7f19001b);
                c6g4A05.A2b(0);
                c6g4A05.A2c(0);
                c6g4A05.A2i(true);
                c1gbA2N = c6g4A05.A2N();
            }
            anonymousClass273A01.A2P(c1gbA2N);
            i5++;
        }
        if (drawableA05 != null) {
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA05, c41681s6, 0);
            c49312FhA0g.A2T(ImageView.ScaleType.CENTER_CROP);
            c49312FhA0g.A2A("reactions_bar_custom_reaction");
            c49312FhA0g.A2H(true);
            c49312FhA0g.A2L(c41681s6.A0P(2132027024));
            c49312FhA0g.A28("android.widget.Button");
            c49312FhA0g.A1h(c41681s6.A08(C22521Amz.class, "ReactionsBarComponent"));
            AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA0g);
        }
        C6G4 c6g4A052 = C6G3.A05(c41681s6);
        c6g4A052.A2W(i);
        c6g4A052.A2Y(2132344938);
        c6g4A052.A2d(anonymousClass273A01.A00);
        c6g4A052.A2Z(C01882._name_removed__res_0x7f190004);
        c6g4A052.A0R();
        c6g4A052.A22(AnonymousClass277.BOTTOM, i3);
        c6g4A052.A2C(z5 ? null : "REACTION_BAR_TRANSITION_KEY");
        c6g4A052.A2i(true);
        if (z2) {
            c6g4A052.A1o(z ? C28u.FLEX_END : C28u.FLEX_START);
            c6g4A052.A22(z ? AnonymousClass277.END : AnonymousClass277.START, AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190058));
        } else {
            c6g4A052.A1o(c28u);
        }
        C6G3 c6g3A2N = c6g4A052.A2N();
        C24750yX.A0F(c6g3A2N);
        return c6g3A2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25574Byo();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25574Byo c25574Byo = (C25574Byo) abstractC64162vT;
        List list = this.A09;
        C24750yX.A0G(list, 4);
        c25574Byo.A00 = -1;
        c25574Byo.A02 = false;
        c25574Byo.A01 = list;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0B), this.A0A, this.A04, Boolean.valueOf(this.A0C), this.A03, Boolean.valueOf(this.A0D), this.A05, this.A08, Integer.valueOf(this.A00), this.A06, this.A09, Integer.valueOf(this.A01), Boolean.valueOf(this.A0E), this.A07, Integer.valueOf(this.A02)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
