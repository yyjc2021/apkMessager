package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sx */
/* loaded from: classes5.dex */
public final class C188018sx extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f549$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C188018sx(int i, Object obj, Object obj2) {
        super(0);
        this.f549$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(C479229a c479229a, C8y1 c8y1, Number number, int i) {
        float fA05 = AbstractC165637oT.A05(c479229a, c8y1.A01.cornerRadiusDp);
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            fArr[i2] = fA05;
            i2++;
        } while (i2 < 8);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(number.intValue());
        shapeDrawable.setAlpha(255);
        if (i == 0) {
            return shapeDrawable;
        }
        float fA052 = AbstractC165637oT.A05(c479229a, 8.0d);
        float fA053 = AbstractC165637oT.A05(c479229a, 4.0d);
        paint.setShadowLayer(fA052, 0.0f, fA053, Color.argb(C09670Ly.A01(38.25f), 0, 0, 0));
        int i3 = (int) fA052;
        return new InsetDrawable((Drawable) shapeDrawable, i3, (int) (fA052 - fA053), i3, (int) (fA053 + fA052));
    }

    public static Object A01(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C188018sx(i, c479229a, obj), objArr);
    }

    public static Object A02(C188018sx c188018sx) {
        C196499Ns c196499Ns = (C196499Ns) c188018sx.A01;
        boolean z = c196499Ns.A05;
        MessageReactionsCount messageReactionsCount = c196499Ns.A02;
        if (!z) {
            ImmutableList immutableList = messageReactionsCount.A01;
            C24750yX.A0C(immutableList);
            return AbstractC12100Xa.A0s(immutableList, new C21670AVq(2));
        }
        C2JG c2jg = (C2JG) c188018sx.A00;
        ImmutableList immutableList2 = messageReactionsCount.A01;
        C24750yX.A0C(immutableList2);
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList2);
        Iterable iterable = (Iterable) c2jg.A00();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : iterable) {
            Iterator it = arrayListA0v.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (C24750yX.areEqual(((MessageReactionCount) next).A02, obj)) {
                        if (next != null) {
                            arrayListA0v.remove(next);
                            arrayListA0t.add(next);
                        }
                    }
                }
            }
        }
        arrayListA0t.addAll(arrayListA0v);
        return C18N.A0d(arrayListA0t);
    }

    public static Object A03(C188018sx c188018sx) {
        C196419Nk c196419Nk = (C196419Nk) c188018sx.A01;
        ImmutableList immutableList = c196419Nk.A06;
        if (!immutableList.isEmpty()) {
            long j = c196419Nk.A00;
            if (j >= 1000) {
                return C0RB.A00(C18N.A0F(((C479229a) c188018sx.A00).A06.A0C), Integer.valueOf((int) j), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
            }
        }
        if (immutableList.isEmpty()) {
            return null;
        }
        long j2 = c196419Nk.A00;
        if (j2 > 1) {
            return String.valueOf(j2);
        }
        return null;
    }

    public static Object A04(C188018sx c188018sx, int i) {
        ThreadKey threadKey;
        long j;
        String str;
        InterfaceC22180Ah9 interfaceC22180Ah9;
        switch (i) {
            case 11:
                C196419Nk c196419Nk = (C196419Nk) c188018sx.A01;
                return c196419Nk.A02.AWd(AbstractC165617oR.A09(c188018sx.A00), c196419Nk.A04, c196419Nk.A08);
            case 12:
            case 13:
            case 14:
            case 18:
            case 21:
            case 26:
            case 27:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                float fA05 = AbstractC165637oT.A05((C479229a) c188018sx.A00, 14.0d);
                MigColorScheme migColorScheme = ((C9KC) c188018sx.A01).A00;
                return AbstractC50172Iv.A03(fA05, migColorScheme.BCJ(), migColorScheme.BCJ());
            case 15:
                C4QM c4qm = (C4QM) c188018sx.A01;
                C479229a c479229a = (C479229a) c188018sx.A00;
                long j2 = c4qm.A02;
                long j3 = c4qm.A03;
                String strA09 = j2 > j3 ? AbstractC480029j.A09(c479229a, Long.valueOf(j3), 2132029387) : String.valueOf(j2);
                Typeface typeface = c4qm.A06 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
                int i2 = c4qm.A01;
                int i3 = c4qm.A00;
                C24750yX.A0G(strA09, 1);
                return new C5G6(typeface, strA09, 14.0f, i2, i3, 20, 4, 0);
            case 16:
                new C22557Anc(((ANR) c188018sx.A01).A00, 17).invoke(c188018sx.A00);
                return C0Es.A00;
            case 17:
                return new C207189sQ((FbUserSession) c188018sx.A00, (C21446ANa) c188018sx.A01);
            case 19:
                InterfaceC22189AhI interfaceC22189AhI = ((C196349Nd) c188018sx.A01).A03;
                if (interfaceC22189AhI != null) {
                    return interfaceC22189AhI.B3z(AbstractC165617oR.A09(c188018sx.A00), C0RG.A01);
                }
                return null;
            case 20:
                C41681s6 c41681s6 = ((C479229a) c188018sx.A00).A06;
                C196329Nb c196329Nb = (C196329Nb) c188018sx.A01;
                return AbstractC210199zU.A00(c41681s6, c196329Nb.A02, c196329Nb.A04.A07.A00);
            case 22:
                ((C2JG) c188018sx.A00).A02();
                C1728385h c1728385h = (C1728385h) c188018sx.A01;
                Long l = c1728385h.A0M;
                if (l != null && (interfaceC22180Ah9 = c1728385h.A09) != null) {
                    interfaceC22180Ah9.DIV(EnumC1728985n.A02, l.longValue(), true);
                }
                return C0Es.A00;
            case 23:
                C9OV c9ov = (C9OV) c188018sx.A01;
                C207189sQ c207189sQ = (C207189sQ) c9ov.A00.A01;
                if (c207189sQ != null) {
                    C5W2 c5w2 = c9ov.A02;
                    boolean z = !AbstractC165627oS.A1Y((C2JG) c188018sx.A00);
                    C24750yX.A0G(c5w2, 0);
                    C21446ANa c21446ANa = c207189sQ.A01;
                    C149226xN c149226xN = c21446ANa.A01;
                    if (z) {
                        if (c149226xN != null) {
                            threadKey = c21446ANa.A00;
                            j = 0;
                            str = "edit_history_message_bubble_see_more";
                            C149226xN.A00(threadKey, c149226xN, c5w2, str, "single_tap", j);
                        }
                    } else if (c149226xN != null) {
                        threadKey = c21446ANa.A00;
                        j = 0;
                        str = "edit_history_message_bubble_see_less";
                        C149226xN.A00(threadKey, c149226xN, c5w2, str, "single_tap", j);
                    }
                }
                ((C2JG) c188018sx.A00).A05(C21837AbC.A00);
                return C0Es.A00;
            case 24:
                C9X3 c9x3 = (C9X3) c188018sx.A01;
                return Integer.valueOf(c9x3.A08.BIY(c9x3.A00, (AbstractC187088rA) c188018sx.A00));
            case 25:
                return ((C9X3) c188018sx.A01).A09.invoke(c188018sx.A00);
            case 29:
                InterfaceC22189AhI interfaceC22189AhI2 = ((C196529Nv) c188018sx.A01).A0B;
                if (interfaceC22189AhI2 != null) {
                    return interfaceC22189AhI2.B3z(AbstractC165617oR.A09(c188018sx.A00), C0RG.A0C);
                }
                return null;
            case 30:
                return new C188248tx(((VideoPlayerParams) c188018sx.A00).A0u, 1);
            case 31:
                C479229a c479229a2 = (C479229a) c188018sx.A00;
                C195969Lr c195969Lr = (C195969Lr) c188018sx.A01;
                String str2 = ((C56862gg) C273418w.A0D(c195969Lr.A00)).A00().format(Long.valueOf(c195969Lr.A04.A00));
                C24750yX.A0C(str2);
                return AbstractC480029j.A09(c479229a2, str2, 2132024757);
            case 32:
                C479229a c479229a3 = (C479229a) c188018sx.A00;
                String strA08 = ((AbstractC187088rA) ((C195969Lr) c188018sx.A01).A03).A05.A0A;
                if (strA08 == null) {
                    strA08 = AbstractC480029j.A08(c479229a3, 2132021512);
                }
                return AbstractC480029j.A09(c479229a3, strA08, 2132024754);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return C9OC.A05((C479229a) c188018sx.A00, (C9OC) c188018sx.A01, false);
            case 34:
                return C9OC.A05((C479229a) c188018sx.A00, (C9OC) c188018sx.A01, true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC272018e.A05(69198);
                C195979Ls c195979Ls = (C195979Ls) c188018sx.A01;
                FbUserSession fbUserSession = c195979Ls.A00;
                Context contextA00 = AbstractC480329m.A00((C479229a) c188018sx.A00);
                C7pV c7pV = c195979Ls.A04;
                C113955Wf c113955Wf = c195979Ls.A03;
                ThreadKey threadKey2 = c195979Ls.A01;
                AbstractC93764aE.A0k(1, fbUserSession, c7pV, c113955Wf);
                C24750yX.A0G(threadKey2, 5);
                C200749fl c200749fl = new C200749fl();
                c200749fl.A01 = fbUserSession;
                c200749fl.A00 = contextA00;
                c200749fl.A06 = c7pV;
                c200749fl.A05 = c113955Wf;
                c200749fl.A03 = threadKey2;
                C0VW c0vw = new C0VW(C9YG.A04);
                c200749fl.A09 = c0vw;
                c200749fl.A0B = new C07290Ad(null, c0vw);
                C0VW c0vwA00 = AbstractC07270Ab.A00(null);
                c200749fl.A08 = c0vwA00;
                c200749fl.A0A = new C07290Ad(null, c0vwA00);
                c200749fl.A02 = C273518x.A00(98347);
                c200749fl.A07 = new C187728sQ(c200749fl, 47);
                c200749fl.A04 = new C39140IhC(77, c200749fl);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c200749fl;
            case 36:
                ((C25062Bpr) c188018sx.A01).A04.removeCallbacks((ATK) c188018sx.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C25062Bpr c25062Bpr = (C25062Bpr) c188018sx.A01;
                if (c25062Bpr.A06 != C9YG.A03) {
                    return AbstractC165627oS.A0S(38);
                }
                ATK atk = new ATK((C45441zC) c188018sx.A00, c25062Bpr);
                c25062Bpr.A04.postDelayed(atk, 30L);
                return new C2JO(new C188018sx(36, atk, c25062Bpr));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return JHS.A00((CharSequence) c188018sx.A00, (List) c188018sx.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C9OO c9oo = (C9OO) c188018sx.A01;
                InterfaceC22290AjA interfaceC22290AjA = c9oo.A05;
                Context contextA09 = AbstractC165617oR.A09(c188018sx.A00);
                InterfaceC164647mX interfaceC164647mX = c9oo.A04;
                return new RichResponseInlineEntityManagerImpl(new RichResponseLatexInlineEntitySpanHandler(interfaceC22290AjA.BIY(contextA09, interfaceC164647mX), (int) contextA09.getResources().getDimension(c9oo.A03.AzN(interfaceC164647mX))), null, null, 29);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C25123Bqq c25123Bqq = (C25123Bqq) c188018sx.A01;
                if (c25123Bqq.A08) {
                    return new C21464ANs();
                }
                boolean z2 = ((AbstractC187088rA) c25123Bqq.A05).A0F;
                boolean zA00 = AbstractC204249mj.A00(AbstractC480329m.A00((C479229a) c188018sx.A00));
                C21463ANr c21463ANr = new C21463ANr();
                c21463ANr.A00 = z2;
                c21463ANr.A01 = zA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c21463ANr;
            case 44:
                C41681s6 c41681s62 = ((C2H4) c188018sx.A00).A00;
                long j4 = C9O1.A07;
                C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
                c62o.setColor(Color.parseColor("#66000000"));
                c62o.setCornerRadius(TypedValue.applyDimension(1, 20.0f, C18O.A08(c41681s62.A0C)));
                return c62o;
            case 45:
                C2H4 c2h4 = (C2H4) c188018sx.A00;
                long j5 = C196569Nz.A02;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 1, AbstractC165617oR.A04());
                C41681s6 c41681s63 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s63);
                C41681s6 c41681s64 = c2h4A0V.A00;
                C190758yW c190758yWA05 = C190768yX.A05(c41681s64);
                PointF pointF = new PointF(0.0f, 0.0f);
                C190768yX c190768yX = c190758yWA05.A00;
                c190768yX.A01 = pointF;
                c190768yX.A00 = new PointF(0.0f, 1.0f);
                c190758yWA05.A0b(20.0f);
                C190758yW.A07(c190758yWA05, c2h4A0V, Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 0, 0), 0);
                C190758yW c190758yWA06 = C190758yW.A06(c41681s64);
                c190758yWA06.A0b(20.0f);
                C190758yW.A07(c190758yWA06, c2h4A0V, 0, Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 0, 0));
                return C2H5.A0A(c41681s63, c2h4A0V, c29xA00);
            case 46:
                C2H4 c2h42 = (C2H4) c188018sx.A00;
                long j6 = C196569Nz.A02;
                C41681s6 c41681s65 = c2h42.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s65);
                EnumC78663l7 enumC78663l7 = EnumC78663l7.A0o;
                Integer num = C0RG.A0C;
                c2h4A0V2.A00(new C78673l8(null, enumC78663l7, num, C0RG.A0T));
                C29Y c29y2 = C29X.A02;
                c2h4A0V2.A00(new C9NZ(C61682qx.A00(null, C0RG.A1G, 0, C8t6.A02(num)), C29W.A08, AbstractC480029j.A08(c2h4A0V2, 2132035614), C0RG.A0N, C0RG.A0h, 1, true));
                return C2H5.A0V(c41681s65, c2h4A0V2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.Collection, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        C6IC c6ic;
        ArrayList arrayList;
        Object linkedHashSet;
        C113955Wf c113955Wf;
        C6IC c6ic2;
        C49302Fg c49302FgA2N;
        Photo photo;
        Integer num;
        int iIntValue;
        int i = this.f549$t;
        switch (i) {
            case 0:
                C9LX c9lx = (C9LX) this.A01;
                return AbstractC204219mg.A00(AbstractC165617oR.A09(this.A00), c9lx.A01, c9lx.A02, c9lx.A03, new AMN(GradientDrawable.Orientation.TOP_BOTTOM), new AMR());
            case 1:
                C9NI c9ni = (C9NI) this.A01;
                return AbstractC204219mg.A00(AbstractC165617oR.A09(this.A00), c9ni.A01, c9ni.A02, c9ni.A03, new AMM(), new AMS(c9ni.A00));
            case 2:
                C9L7 c9l7 = (C9L7) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
                InterfaceC22141AgR interfaceC22141AgR = c9l7.A01;
                Context contextA00 = C41681s6.A00(c479229a.A06);
                c62o.setColor(interfaceC22141AgR.Aku(contextA00, c9l7.A03));
                c62o.setCornerRadius(contextA00.getResources().getDimension(C01882._name_removed__res_0x7f19001f));
                return c62o;
            case 3:
                return new AL9(AbstractC165617oR.A09(this.A00));
            case 4:
                ((C2JG) this.A00).A03(((C94K) this.A01).A06);
                return new C2JO(new C8sD(31));
            case 5:
                AbstractCollection abstractCollection = (AbstractCollection) this.A00;
                linkedHashSet = new LinkedHashSet();
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((MessageReactionCount) it.next()).A02);
                }
                return linkedHashSet;
            case 6:
                C196499Ns c196499Ns = (C196499Ns) this.A01;
                if (!c196499Ns.A05) {
                    return null;
                }
                ((C2JG) this.A00).A05(C187118rD.A00(c196499Ns, 5));
                return null;
            case 7:
                return A02(this);
            case 8:
                C479229a c479229a2 = (C479229a) this.A00;
                C95U c95u = (C95U) this.A01;
                C41681s6 c41681s6 = c479229a2.A06;
                C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                C29Y c29y = C29X.A02;
                C29X c29x = new C29X(null, new C61692qy(C0RG.A00, C28u.CENTER, 1));
                C29W c29w = C29W.A02;
                int i2 = c95u.A00;
                long jA05 = AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f190030);
                Drawable drawable = c95u.A03;
                String strA0Z = AbstractC10760Rg.A0Z(drawable == null ? "+" : "", c95u.A06);
                Typeface typeface = Typeface.DEFAULT;
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                C41681s6 c41681s62 = c2h4.A00;
                C2IM c2imA05 = C2IK.A05(c41681s62, 0);
                c2imA05.A34(strA0Z);
                c2imA05.A2z(null);
                c2imA05.A2o(i2);
                c2imA05.A2s(C2H6.A00(AbstractC480329m.A01(c2h4), jA05));
                c2imA05.A2u(0);
                c2imA05.A2v(typeface);
                c2imA05.A2n(-7829368);
                c2imA05.A2g(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
                c2imA05.A2c(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
                c2imA05.A2e(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
                c2imA05.A2b(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
                c2imA05.A30(c29w);
                c2imA05.A2k(0);
                c2imA05.A31(enumC49722Gy);
                c2imA05.A2h(1.0f);
                c2imA05.A37(false);
                c2imA05.A2m(0);
                c2imA05.A2l(Integer.MAX_VALUE);
                c2imA05.A33(null);
                c2imA05.A32(null);
                c2imA05.A2Y(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
                c2imA05.A2Z(0.0f);
                c2imA05.A39(true);
                c2imA05.A35(false);
                c2imA05.A38(false);
                c2imA05.A36(true);
                c2imA05.A1m(null);
                c2imA05.A2y(null);
                AbstractC49322Fi.A00(c2imA05, c29x);
                c2h4.A00(c2imA05.A2N());
                if (drawable != null) {
                    C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s62, 0);
                    c49312FhA0g.A1K(c95u.A02);
                    c49312FhA0g.A1A(c95u.A01);
                    c49302FgA2N = c49312FhA0g.A2N();
                } else {
                    c49302FgA2N = null;
                }
                c2h4.A00(c49302FgA2N);
                return C2H5.A0g(c41681s6, c2h4, null, null, null, null, null, null, false);
            case 9:
                return A03(this);
            case 10:
                Resources resourcesA0F = C18N.A0F(((C479229a) this.A00).A06.A0C);
                long j = ((C196419Nk) this.A01).A00;
                if (j == 0) {
                    return "";
                }
                String quantityString = resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f12002e, (int) j, String.valueOf(j));
                C24750yX.A0C(quantityString);
                return quantityString;
            case 11:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            default:
                return A04(this, i);
            case 12:
                C94M c94m = (C94M) this.A01;
                long j2 = C94M.A0F;
                Integer numValueOf = Integer.valueOf(c94m.A00);
                Resources resources = AbstractC480329m.A00((C479229a) this.A00).getResources();
                C24750yX.A0C(resources);
                return C0RB.A00(resources, numValueOf, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
            case 13:
                C94M c94m2 = (C94M) this.A01;
                long j3 = C94M.A0F;
                InterfaceC22208Ahj interfaceC22208Ahj = c94m2.A04;
                Context context = ((C479229a) this.A00).A06.A0C;
                C24750yX.A0C(context);
                C64X c64x = new C64X(interfaceC22208Ahj.B8n(context, C0RG.A00, c94m2.A0A));
                c64x.CxJ(true);
                return c64x;
            case 14:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                JWL jwl = (JWL) c1075453g.A00;
                if (jwl != null) {
                    jwl.A00();
                }
                c1075453g.A01(null);
                ((C2JG) this.A01).A03(false);
                return C0Es.A00;
            case 18:
                C188528ud c188528ud = (C188528ud) this.A01;
                c188528ud.A01.CmT(c188528ud.A04, (C187078r9) this.A00);
                return null;
            case 21:
                C188308uH c188308uH = (C188308uH) this.A01;
                linkedHashSet = c188308uH.A0K;
                ((C273418w) this.A00).A00.get();
                C24750yX.A0G(c188308uH.A03, 0);
                boolean zAcD = ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72339421202744607L);
                C24750yX.A0G(linkedHashSet, 0);
                if (zAcD && C85Y.A00(linkedHashSet) && (photo = (Photo) AbstractC12100Xa.A0V(linkedHashSet)) != null && (num = photo.A0B) != null) {
                    int iIntValue2 = num.intValue();
                    arrayList = AnonymousClass001.A0u(iIntValue2);
                    for (int i3 = 0; i3 < iIntValue2; i3++) {
                        arrayList.add(null);
                    }
                    for (Photo photo2 : linkedHashSet) {
                        Integer num2 = photo2.A0A;
                        if (num2 != null && (iIntValue = num2.intValue()) < iIntValue2) {
                            arrayList.set(iIntValue, photo2);
                        }
                    }
                    return arrayList;
                }
                return linkedHashSet;
            case 26:
                Object obj = ((C03G) this.A00).element;
                if (obj != null && (c6ic = ((C188218tu) this.A01).A08) != null) {
                    c6ic.A0B((AbstractC1521779z) obj);
                }
                return C0Es.A00;
            case 27:
                C03G c03g = (C03G) this.A00;
                Object obj2 = c03g.element;
                if (obj2 != null && (c6ic2 = ((C188218tu) this.A01).A08) != null) {
                    c6ic2.Cm7((AbstractC1521779z) obj2);
                }
                return new C2JO(new C188018sx(26, c03g, this.A01));
            case 28:
                InterfaceC22189AhI interfaceC22189AhI = ((C188218tu) this.A01).A0A;
                if (interfaceC22189AhI == null) {
                    return null;
                }
                Context context2 = ((C479229a) this.A00).A06.A0C;
                C24750yX.A0C(context2);
                return interfaceC22189AhI.B3z(context2, C0RG.A0C);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C188298uG c188298uG = (C188298uG) this.A01;
                InterfaceC164647mX interfaceC164647mX = c188298uG.A03;
                linkedHashSet = 0;
                linkedHashSet = 0;
                if ((interfaceC164647mX instanceof C113955Wf) && (c113955Wf = (C113955Wf) interfaceC164647mX) != null) {
                    return c188298uG.A07.AyY(c188298uG.A00, interfaceC164647mX, new C83B(AnonymousClass839.A00(AbstractC480329m.A00((C479229a) this.A00), c113955Wf.A01)), 0);
                }
                return linkedHashSet;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C188298uG c188298uG2 = (C188298uG) this.A01;
                C479229a c479229a3 = (C479229a) this.A00;
                C139186fT c139186fT = c188298uG2.A04;
                InterfaceC164647mX interfaceC164647mX2 = c188298uG2.A03;
                C41681s6 c41681s63 = c479229a3.A06;
                InterfaceC22064Af0 interfaceC22064Af0 = c139186fT.A05;
                C1GB c1gbA00 = interfaceC22064Af0 == null ? null : C2YR.A00(c41681s63, (C2YN) ((C166177pb) c188298uG2.A06).A04.getValue(), interfaceC22064Af0, interfaceC164647mX2);
                arrayList = null;
                if (c1gbA00 != null) {
                    C29Y c29y2 = C29X.A02;
                    C29X c29x2 = new C29X(new C29X(null, new C61692qy(C0RG.A00, new C480229l(c188298uG2.A01.Az7()), 2)), new C61672qw(C0RG.A01, 1.0f, 1));
                    C2H4 c2h42 = new C2H4(c41681s63, new ArrayList());
                    c2h42.A00(c1gbA00);
                    return C2H5.A0H(c41681s63, c2h42, c29x2, null, null, null, null, null, false);
                }
                return arrayList;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                List<C186418px> list = (List) this.A00;
                Object obj3 = this.A01;
                arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
                for (C186418px c186418px : list) {
                    arrayList.add(new AnonymousClass834(null, C6GG.A02, null, new C21257AEm(c186418px, obj3, 2), c186418px.A02, null, null, true));
                }
                return arrayList;
            case 47:
                C8y1 c8y1 = (C8y1) this.A01;
                C479229a c479229a4 = (C479229a) this.A00;
                C190438xx c190438xx = c8y1.A00;
                Integer num3 = c190438xx.A0D;
                boolean z = c190438xx.A0S;
                arrayList = null;
                if (num3 != null) {
                    return A00(c479229a4, c8y1, num3, z ? 1 : 0);
                }
                return arrayList;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                InterfaceC22189AhI interfaceC22189AhI2 = ((C190478y3) this.A01).A02;
                if (interfaceC22189AhI2 != null) {
                    return interfaceC22189AhI2.B3z(AbstractC165617oR.A09(this.A00), C0RG.A00);
                }
                return null;
        }
    }
}
