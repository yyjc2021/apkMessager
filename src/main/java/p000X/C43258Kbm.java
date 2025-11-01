package p000X;

import android.graphics.RadialGradient;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kbm */
/* loaded from: classes8.dex */
public final class C43258Kbm implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2487$t;
    public final Object A00;
    public final Object A01;

    public C43258Kbm(Object obj, Object obj2, int i) {
        this.f2487$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(JGU jgu, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        C43258Kbm c43258Kbm;
        if (C43306Kco.A02(22, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 22);
            }
        }
        Object obj = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (jgu instanceof C25860CHg) {
                InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                c43306KcoA01.A01 = this;
                if (C43306Kco.A00(jgu, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
                    return c0ay;
                }
                c43258Kbm = this;
                ((C0CN) c43258Kbm.A01).element = 0;
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                if (((C0CN) this.A01).element <= 0 && C43306Kco.A00(jgu, c43306KcoA01, (InterfaceC17470kT) this.A00, 2) == c0ay) {
                    return c0ay;
                }
            }
        } else if (i2 == 1) {
            c43258Kbm = (C43258Kbm) c43306KcoA01.A01;
            C0AX.A01(obj);
            ((C0CN) c43258Kbm.A01).element = 0;
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1021:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:1051:0x084b A[PHI: r6 r10
      0x084b: PHI (r6v40 java.util.List) = (r6v37 java.util.List), (r6v46 java.util.List) binds: [B:1061:0x0892, B:1369:0x084b] A[DONT_GENERATE, DONT_INLINE]
      0x084b: PHI (r10v12 com.google.common.collect.ImmutableList) = (r10v11 com.google.common.collect.ImmutableList), (r10v14 com.google.common.collect.ImmutableList) binds: [B:1061:0x0892, B:1369:0x084b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x0890 A[PHI: r10
      0x0890: PHI (r10v11 com.google.common.collect.ImmutableList) = 
      (r10v10 com.google.common.collect.ImmutableList)
      (r10v10 com.google.common.collect.ImmutableList)
      (r10v14 com.google.common.collect.ImmutableList)
     binds: [B:1041:0x07fe, B:1043:0x0810, B:1367:0x0890] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1063:0x0895 A[PHI: r6
      0x0895: PHI (r6v38 java.util.List) = (r6v37 java.util.List), (r6v40 java.util.List) binds: [B:1061:0x0892, B:1373:0x0895] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1066:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:1070:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:1272:0x0cc9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1288:0x0d05  */
    /* JADX WARN: Removed duplicated region for block: B:1322:0x0de4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:842:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:877:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:896:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:912:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:951:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:969:0x0689 A[PHI: r2 r4 r5 r6 r12
      0x0689: PHI (r2v44 X.0AY) = (r2v38 X.0AY), (r2v48 X.0AY) binds: [B:953:0x062f, B:914:0x0572] A[DONT_GENERATE, DONT_INLINE]
      0x0689: PHI (r4v105 ??) = (r4v178 ??), (r4v179 ??) binds: [B:953:0x062f, B:914:0x0572] A[DONT_GENERATE, DONT_INLINE]
      0x0689: PHI (r5v76 X.0kT) = (r5v119 X.0kT), (r5v120 X.0kT) binds: [B:953:0x062f, B:914:0x0572] A[DONT_GENERATE, DONT_INLINE]
      0x0689: PHI (r6v54 int) = (r6v51 int), (r6v56 int) binds: [B:953:0x062f, B:914:0x0572] A[DONT_GENERATE, DONT_INLINE]
      0x0689: PHI (r12v22 X.JGU) = (r12v19 X.JGU), (r12v24 X.JGU) binds: [B:953:0x062f, B:914:0x0572] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:980:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:985:0x06db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:996:0x0702  */
    /* JADX WARN: Type inference failed for: r0v217, types: [X.Kcp] */
    /* JADX WARN: Type inference failed for: r0v235 */
    /* JADX WARN: Type inference failed for: r0v236 */
    /* JADX WARN: Type inference failed for: r10v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.L68] */
    /* JADX WARN: Type inference failed for: r1v49, types: [X.0Es] */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v58, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v105 */
    /* JADX WARN: Type inference failed for: r4v107, types: [X.Kcp] */
    /* JADX WARN: Type inference failed for: r4v109, types: [X.Kcp] */
    /* JADX WARN: Type inference failed for: r4v157, types: [X.IpD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v174 */
    /* JADX WARN: Type inference failed for: r4v175 */
    /* JADX WARN: Type inference failed for: r4v178 */
    /* JADX WARN: Type inference failed for: r4v179 */
    /* JADX WARN: Type inference failed for: r4v180 */
    /* JADX WARN: Type inference failed for: r4v181 */
    /* JADX WARN: Type inference failed for: r4v182 */
    /* JADX WARN: Type inference failed for: r4v183 */
    /* JADX WARN: Type inference failed for: r4v93, types: [X.Kcp] */
    /* JADX WARN: Type inference failed for: r4v99, types: [X.Kcp] */
    /* JADX WARN: Type inference failed for: r8v11, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws JSONException {
        C0AY c0ay;
        Object objA00;
        J9V j9v;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String strA0t;
        C43306Kco c43306KcoA01;
        Object obj6;
        C0AY c0ay2;
        Object obj7;
        Object obj8;
        ArrayList arrayListA0q;
        ArrayList arrayListA0t;
        ArrayList arrayListA0q2;
        String str;
        String strA0t2;
        Object obj9;
        J9X j9x;
        Object obj10;
        Object obj11;
        Object obj12;
        L67 l67AgE;
        Object objB7u;
        C39587Ird c39587Ird;
        ArrayList arrayList;
        Object objB7u2;
        String strA0s;
        Object objB7u3;
        String strA0t3;
        L67 l67AgE2;
        Object objB7u4;
        L67 l67AgE3;
        Object objB7u5;
        Object objB7u6;
        ?? A0y;
        Object obj13;
        String strA0n;
        String string;
        String strA0n2;
        Object obj14;
        Enum enumA0h;
        Object value;
        C41848JqT c41848JqT;
        C0CN c0cn;
        C0WC c0wc;
        Object value2;
        String str2;
        String str3;
        int i;
        C40921JYa c40921JYa;
        int i2;
        C43306Kco c43306KcoA012;
        Object obj15;
        int i3;
        Object objA01;
        InterfaceC17470kT interfaceC17470kT;
        C43306Kco c43306Kco;
        InterfaceC17470kT interfaceC17470kT2;
        C43306Kco c43306Kco2;
        InterfaceC44182KsQ interfaceC44182KsQ;
        InterfaceC17470kT interfaceC17470kT3;
        C43306Kco c43306Kco3;
        Object obj16;
        ImmutableList immutableListA0x;
        List listA0A;
        ?? A1R;
        J90 j90;
        InterfaceC44182KsQ interfaceC44182KsQ2;
        Iterator it;
        Object obj17;
        C43306Kco c43306KcoA013;
        Function2 function2;
        C0WC c0wc2;
        ?? c43307Kcp;
        int i4;
        InterfaceC17470kT interfaceC17470kT4;
        Object value3;
        ?? A1S;
        C43307Kcp c43307Kcp2;
        C0AY c0ay3;
        int i5;
        JGU jgu;
        ?? A1S2;
        InterfaceC17470kT interfaceC17470kT5;
        C43306Kco c43306Kco4;
        InterfaceC44182KsQ interfaceC44182KsQ3;
        ?? A1S3;
        Object objA17;
        InterfaceC17470kT interfaceC17470kT6;
        Object obj18;
        InterfaceC17470kT interfaceC17470kT7;
        C41904JrQ c41904JrQ;
        Object obj19;
        InterfaceC44689L1x interfaceC44689L1x;
        L28 l28A0h;
        C41974Jss c41974Jss;
        Object obj20;
        InterfaceC60216UDy interfaceC60216UDyA01;
        Object obj21;
        L2H l2h;
        L28 l28A0h2;
        Object obj22;
        L2E l2e;
        C40355JAy c40355JAyA00;
        Object objA9Y;
        Object obj23;
        InterfaceC17470kT interfaceC17470kT8;
        C43306Kco c43306Kco5;
        ?? c43307Kcp3;
        Object obj24;
        String strA0p;
        Object obj25;
        Object obj26;
        C39448IpC c39448IpC;
        Object obj27;
        Object obj28;
        Object obj29;
        Object obj30;
        Object obj31;
        Object obj32;
        HT4 ht4;
        String strA0n3;
        Object obj33;
        EnumC39834Ivf enumC39834Ivf;
        switch (this.f2487$t) {
            case 0:
                obj33 = ((IFH) obj).A02;
                if (obj33 != EnumC39834Ivf.A08) {
                    enumC39834Ivf = EnumC39834Ivf.A03;
                    if (obj33 == enumC39834Ivf) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A1R(this.A01);
                AbstractC42831uN.A04(null, (C4D0) this.A00);
                return C0Es.A00;
            case 1:
                obj33 = ((IFH) obj).A02;
                enumC39834Ivf = EnumC39834Ivf.A06;
                if (obj33 == enumC39834Ivf) {
                    AbstractC22352AkD.A1R(this.A01);
                    AbstractC42831uN.A04(null, (C4D0) this.A00);
                }
                return C0Es.A00;
            case 2:
                if (C43307Kcp.A01(28, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp4 = (C43307Kcp) interfaceC09350Kg;
                    int i6 = c43307Kcp4.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp4.A00 = i6 - Integer.MIN_VALUE;
                        c43307Kcp3 = c43307Kcp4;
                    } else {
                        c43307Kcp3 = new C43307Kcp(this, interfaceC09350Kg, 28);
                    }
                    obj6 = c43307Kcp3.A02;
                    c0ay2 = C0AY.A02;
                    int i7 = c43307Kcp3.A00;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj6);
                    } else {
                        C0AX.A01(obj6);
                        InterfaceC17470kT interfaceC17470kT9 = (InterfaceC17470kT) this.A00;
                        Object objA18 = (JGU) obj;
                        if (objA18 instanceof C25860CHg) {
                            HT4 ht42 = (HT4) ((L18) ((C25860CHg) objA18).A00);
                            Object obj34 = (L17) ht42.A0L(-528124489, I91.class, -573335200);
                            if (obj34 == null || (obj27 = (L16) ((HT4) obj34).A0L(-340323263, I90.class, 1808156561)) == null || (obj28 = (L15) ((HT4) obj27).A0W(C38136I8z.class, -927141042, 841959765, 920494430)) == null || (obj29 = (L14) ((HT4) obj28).A0L(-413102376, C38135I8y.class, 887444875)) == null || (obj30 = (L13) AbstractC12100Xa.A0X(AbstractC22354AkF.A0q((HT4) obj29, C38134I8x.class, 1496357089))) == null || (obj31 = (L12) ((HT4) obj30).A0T(C38133I8w.class, -285395158)) == null || (obj32 = (L11) ((HT4) obj31).A0R(C38132I8v.class, -324374868)) == null || (strA0n3 = (ht4 = (HT4) obj32).A0n()) == null) {
                                Object obj35 = (L17) ht42.A0L(-528124489, I91.class, -573335200);
                                if (obj35 == null || (obj25 = (L16) ((HT4) obj35).A0L(-340323263, I90.class, 1808156561)) == null || (obj26 = (L10) ((HT4) obj25).A0W(C38131I8u.class, -1766585850, 288972895, -1238394657)) == null || (strA0p = ((HT4) obj26).A0p()) == null) {
                                    strA0p = "Unknown error";
                                }
                                C39448IpC c39448IpC2 = new C39448IpC();
                                c39448IpC2.A00 = strA0p;
                                c39448IpC = c39448IpC2;
                            } else {
                                String strA0t4 = ht4.A0t(37109963);
                                if (strA0t4 == null) {
                                    strA0t4 = "";
                                }
                                String strA0t5 = ht4.A0t(1847552473);
                                String str4 = strA0t5 != null ? strA0t5 : "";
                                ?? c39449IpD = new C39449IpD();
                                c39449IpD.A00 = strA0n3;
                                c39449IpD.A01 = strA0t4;
                                c39449IpD.A02 = str4;
                                c39448IpC = c39449IpD;
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            objA18 = AbstractC36435HSq.A18(c39448IpC);
                        } else if (!(objA18 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        if (objA18 instanceof C25860CHg) {
                            obj24 = ((C25860CHg) objA18).A00;
                        } else {
                            if (!(objA18 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            String strValueOf = String.valueOf(((C39433Iox) objA18).A00);
                            C24750yX.A0G(strValueOf, 1);
                            C39448IpC c39448IpC3 = new C39448IpC();
                            c39448IpC3.A00 = strValueOf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj24 = c39448IpC3;
                        }
                        c43307Kcp3.A00 = 1;
                        c43306Kco5 = c43307Kcp3;
                        interfaceC17470kT8 = interfaceC17470kT9;
                        obj23 = obj24;
                        if (interfaceC17470kT8.emit(obj23, c43306Kco5) == c0ay2) {
                            return c0ay2;
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                if (C43307Kcp.A01(33, interfaceC09350Kg)) {
                    c43307Kcp2 = (C43307Kcp) interfaceC09350Kg;
                    int i8 = c43307Kcp2.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp2.A00 = i8 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp2 = new C43307Kcp(this, interfaceC09350Kg, 33);
                    }
                    obj15 = c43307Kcp2.A02;
                    c0ay3 = C0AY.A02;
                    int i9 = c43307Kcp2.A00;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        InterfaceC17470kT interfaceC17470kT10 = (InterfaceC17470kT) this.A01;
                        JGU jgu2 = (JGU) obj;
                        if (jgu2 instanceof C25860CHg) {
                            ((C40907JXk) ((C41610JkQ) this.A00).A02.getValue()).A00(921179746, "fetch_characters_home_success");
                            Object obj36 = (L20) JGU.A01(jgu2);
                            if (obj36 == null || (obj19 = (InterfaceC44691L1z) ((HT4) obj36).A0L(1844657781, C38157I9u.class, -385625110)) == null) {
                                c41904JrQ = new C41904JrQ(EnumC39956Ixd.A09, null, 6);
                            } else {
                                HT4 ht43 = (HT4) obj19;
                                Object obj37 = (InterfaceC44690L1y) ht43.A0L(-1494237465, C38156I9t.class, -904473617);
                                if (obj37 != null) {
                                    ImmutableList immutableListA0b = ((HT4) obj37).A0b(1037690279, C38154I9r.class);
                                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                                    Iterator it2 = immutableListA0b.iterator();
                                    while (it2.hasNext()) {
                                        HT4 ht44 = (HT4) ((InterfaceC44688L1w) it2.next());
                                        InterfaceC44793L5x interfaceC44793L5x = (InterfaceC44793L5x) ht44.A0T(C38153I9q.class, -2045439899);
                                        if (interfaceC44793L5x == null || interfaceC44793L5x.A9Y() == null) {
                                            Object obj38 = (InterfaceC44793L5x) ht44.A0T(C38153I9q.class, -2045439899);
                                            if (obj38 != null && (obj20 = (L27) ((HT4) obj38).A0W(IA2.class, 997428435, -1148830851, -581192006)) != null) {
                                                HT4 ht45 = (HT4) obj20;
                                                Object obj39 = (L2K) AbstractC165607oQ.A0H(ht45, IAF.class, 378459068, -1184988984);
                                                Boolean bool = true;
                                                Object obj40 = bool.equals(ht45.getBooleanVariable("fetch_section_titles_only")) ? null : (L2J) ht45.A0K(-1614441619, IAE.class, 310866315);
                                                HT4 ht46 = (HT4) obj39;
                                                EnumC56818SXa enumC56818SXa = (EnumC56818SXa) ht46.A0h(EnumC56818SXa.A0i, -1308851074);
                                                String strA13 = enumC56818SXa == EnumC56818SXa.A0l ? "YOUR_AIS" : AbstractC36437HSs.A13(ht46, 434195637);
                                                if (obj40 == null || (obj22 = (L2I) ((HT4) obj40).A0L(107944136, IAD.class, -1105561856)) == null) {
                                                    interfaceC60216UDyA01 = U5H.A01;
                                                    c41974Jss = new C41974Jss(EnumC39956Ixd.A04, (obj40 != null || (obj21 = (L2I) ((HT4) obj40).A0L(107944136, IAD.class, -1105561856)) == null || (l2h = (L2H) ((HT4) obj21).A0S(IAC.class, 1280449447)) == null || (l28A0h2 = AbstractC36439HSu.A0h(l2h)) == null) ? C41908JrX.A00() : C41610JkQ.A01(l28A0h2), enumC56818SXa, strA13, ht46.A0l(), interfaceC60216UDyA01, U5H.A01);
                                                    arrayListA0y.add(c41974Jss);
                                                } else {
                                                    ImmutableList immutableListA0b2 = ((HT4) obj22).A0b(1242804871, IAB.class);
                                                    ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0b2);
                                                    Iterator it3 = immutableListA0b2.iterator();
                                                    while (it3.hasNext()) {
                                                        Object obj41 = (L2F) ((HT4) ((L2G) it3.next())).A0T(IAA.class, -1015267505);
                                                        if (obj41 != null && (l2e = (L2E) AbstractC165607oQ.A0H((HT4) obj41, IA9.class, -1409495869, 1197996566)) != null && (c40355JAyA00 = JGX.A00(l2e, null, null, false)) != null) {
                                                            arrayListA0y2.add(c40355JAyA00);
                                                        }
                                                    }
                                                    interfaceC60216UDyA01 = TSj.A01(arrayListA0y2);
                                                    if (interfaceC60216UDyA01 == null) {
                                                    }
                                                    if (obj40 != null) {
                                                        c41974Jss = new C41974Jss(EnumC39956Ixd.A04, (obj40 != null || (obj21 = (L2I) ((HT4) obj40).A0L(107944136, IAD.class, -1105561856)) == null || (l2h = (L2H) ((HT4) obj21).A0S(IAC.class, 1280449447)) == null || (l28A0h2 = AbstractC36439HSu.A0h(l2h)) == null) ? C41908JrX.A00() : C41610JkQ.A01(l28A0h2), enumC56818SXa, strA13, ht46.A0l(), interfaceC60216UDyA01, U5H.A01);
                                                        arrayListA0y.add(c41974Jss);
                                                    }
                                                }
                                            }
                                        } else {
                                            InterfaceC44793L5x interfaceC44793L5x2 = (InterfaceC44793L5x) ht44.A0T(C38153I9q.class, -2045439899);
                                            if (interfaceC44793L5x2 != null && (objA9Y = interfaceC44793L5x2.A9Y()) != null) {
                                                EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A04;
                                                HT4 ht47 = (HT4) objA9Y;
                                                String strA0u = AbstractC36438HSt.A0u(ht47, 434195637);
                                                EnumC56818SXa enumC56818SXa2 = (EnumC56818SXa) ht47.A0h(EnumC56818SXa.A0i, 110371416);
                                                String strA0l = ht47.A0l();
                                                U5H u5h = U5H.A01;
                                                c41974Jss = new C41974Jss(enumC39956Ixd, C41908JrX.A00(), enumC56818SXa2, strA0u, strA0l, u5h, u5h);
                                                arrayListA0y.add(c41974Jss);
                                            }
                                        }
                                    }
                                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0y));
                                    for (Object obj42 : arrayListA0y) {
                                        linkedHashMapA0s.put(((C41974Jss) obj42).A04, obj42);
                                    }
                                    InterfaceC56208RyC interfaceC56208RyCA03 = TSj.A03(linkedHashMapA0s);
                                    if (interfaceC56208RyCA03 == null) {
                                        interfaceC56208RyCA03 = C59921Tzu.A03;
                                        C24750yX.A0K(interfaceC56208RyCA03, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap<K of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf>");
                                    }
                                    EnumC39956Ixd enumC39956Ixd2 = EnumC39956Ixd.A09;
                                    Object obj43 = (InterfaceC44690L1y) ht43.A0L(-1494237465, C38156I9t.class, -904473617);
                                    C41908JrX c41908JrXA00 = (obj43 == null || (interfaceC44689L1x = (InterfaceC44689L1x) ((HT4) obj43).A0S(C38155I9s.class, 2103998783)) == null || (l28A0h = AbstractC36439HSu.A0h(interfaceC44689L1x)) == null) ? C41908JrX.A00() : C41610JkQ.A01(l28A0h);
                                    C18P.A1J(enumC39956Ixd2, c41908JrXA00);
                                    C41904JrQ c41904JrQ2 = new C41904JrQ();
                                    c41904JrQ2.A00 = enumC39956Ixd2;
                                    c41904JrQ2.A02 = interfaceC56208RyCA03;
                                    c41904JrQ2.A01 = c41908JrXA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c41904JrQ = c41904JrQ2;
                                }
                            }
                        } else {
                            C24750yX.A0K(jgu2, "null cannot be cast to non-null type com.meta.kotlin.Try.Failure<com.meta.metaai.shared.graphql.GraphQLError>");
                            String string2 = ((C39433Iox) jgu2).A00.toString();
                            C41610JkQ c41610JkQ = (C41610JkQ) this.A00;
                            ((C40907JXk) c41610JkQ.A02.getValue()).A00(921179746, "fetch_characters_home_start_failed");
                            QuickPerformanceLogger quickPerformanceLogger = ((C40907JXk) c41610JkQ.A02.getValue()).A00;
                            if (quickPerformanceLogger != null) {
                                quickPerformanceLogger.markerAnnotate(921179746, "error", string2);
                            }
                            c41904JrQ = new C41904JrQ(EnumC39956Ixd.A02, new C41908JrX(null, null, false, false, null, string2), 2);
                        }
                        c43307Kcp2.A00 = 1;
                        interfaceC17470kT7 = interfaceC17470kT10;
                        obj18 = c41904JrQ;
                        if (interfaceC17470kT7.emit(obj18, c43307Kcp2) == c0ay3) {
                            return c0ay3;
                        }
                    }
                }
                return C0Es.A00;
            case 4:
                if (C43307Kcp.A01(38, interfaceC09350Kg)) {
                    c43307Kcp2 = (C43307Kcp) interfaceC09350Kg;
                    int i10 = c43307Kcp2.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp2.A00 = i10 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp2 = new C43307Kcp(this, interfaceC09350Kg, 38);
                    }
                    obj15 = c43307Kcp2.A02;
                    c0ay3 = C0AY.A02;
                    int i11 = c43307Kcp2.A00;
                    i5 = 1;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        interfaceC17470kT6 = (InterfaceC17470kT) this.A00;
                        objA17 = ((C41904JrQ) obj).A02.get("RECENTS_SECTION_ID");
                        c43307Kcp2.A00 = i5;
                        interfaceC17470kT7 = interfaceC17470kT6;
                        obj18 = objA17;
                        if (interfaceC17470kT7.emit(obj18, c43307Kcp2) == c0ay3) {
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                J9K j9k = (J9K) obj;
                if (j9k != null) {
                    AbstractC37241HlX abstractC37241HlX = (AbstractC37241HlX) this.A01;
                    float f = j9k.A01;
                    CQB cqb = ((C22606AoP) ((C0WF) this.A00).getValue()).A08;
                    RadialGradient radialGradient = AbstractC37241HlX.A0R;
                    C24750yX.A0G(cqb, 1);
                    if (!cqb.equals(C25868CHo.A00)) {
                        boolean z = cqb.equals(C25866CHm.A00) ? false : true;
                        float fMin = z ? 0.0f : (Math.min(Math.max((f - 0.7f) / 0.3f, 0.0f), 1.0f) * 1.0f) + 0.3f;
                        abstractC37241HlX.A06 = (int) (Math.min(Math.max(fMin, 0.0f), 0.5f) * 255.0f);
                        abstractC37241HlX.A04 = Math.min(Math.max(fMin + 1.0f, 1.0f), 1.5f);
                        abstractC37241HlX.invalidate();
                    }
                }
                return C0Es.A00;
            case 6:
                if (C43307Kcp.A01(42, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp5 = (C43307Kcp) interfaceC09350Kg;
                    int i12 = c43307Kcp5.A00;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp5.A00 = i12 - Integer.MIN_VALUE;
                        c43307Kcp = c43307Kcp5;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 42);
                    }
                    obj15 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i13 = c43307Kcp.A00;
                    i4 = 1;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        interfaceC17470kT4 = (InterfaceC17470kT) this.A01;
                        jgu = (JGU) obj;
                        c43307Kcp = c43307Kcp;
                        interfaceC17470kT4 = interfaceC17470kT4;
                        if (jgu instanceof C39433Iox) {
                            A1S = C24750yX.A07(new C39564IrE((ImagineError) ((C39433Iox) jgu).A00));
                        } else {
                            if (!(jgu instanceof C25860CHg)) {
                                throw C18N.A16();
                            }
                            PromptSummaryData promptSummaryData = (PromptSummaryData) this.A00;
                            Object obj44 = ((C25860CHg) jgu).A00;
                            if (promptSummaryData != null) {
                                Iterable iterable = (Iterable) obj44;
                                A1S3 = AnonymousClass177.A1S(iterable);
                                Iterator it4 = iterable.iterator();
                                while (it4.hasNext()) {
                                    A1S3.add(ImagineGeneratedMedia.A00(promptSummaryData, (ImagineGeneratedMedia) it4.next(), null, null, null, null, 4192255));
                                }
                            } else {
                                A1S3 = obj44;
                            }
                            List list = (List) A1S3;
                            A1S = AnonymousClass177.A1S(list);
                            Iterator it5 = list.iterator();
                            while (it5.hasNext()) {
                                A1S.add(new C39565IrF((ImagineGeneratedMedia) it5.next()));
                            }
                        }
                        c43307Kcp.A00 = i4;
                        interfaceC44182KsQ3 = A1S;
                        c43306Kco4 = c43307Kcp;
                        interfaceC17470kT5 = interfaceC17470kT4;
                        objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 7:
                if (C43307Kcp.A01(43, interfaceC09350Kg)) {
                    c43307Kcp2 = (C43307Kcp) interfaceC09350Kg;
                    int i14 = c43307Kcp2.A00;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp2.A00 = i14 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp2 = new C43307Kcp(this, interfaceC09350Kg, 43);
                    }
                    obj15 = c43307Kcp2.A02;
                    c0ay3 = C0AY.A02;
                    int i15 = c43307Kcp2.A00;
                    i5 = 1;
                    if (i15 != 0) {
                        if (i15 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    }
                    C0AX.A01(obj15);
                    interfaceC17470kT6 = (InterfaceC17470kT) this.A01;
                    objA17 = C18N.A17(this.A00, obj);
                    c43307Kcp2.A00 = i5;
                    interfaceC17470kT7 = interfaceC17470kT6;
                    obj18 = objA17;
                    if (interfaceC17470kT7.emit(obj18, c43307Kcp2) == c0ay3) {
                    }
                }
                return C0Es.A00;
            case 8:
                if (C43307Kcp.A01(45, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp6 = (C43307Kcp) interfaceC09350Kg;
                    int i16 = c43307Kcp6.A00;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp6.A00 = i16 - Integer.MIN_VALUE;
                        c43307Kcp = c43307Kcp6;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 45);
                    }
                    obj15 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i17 = c43307Kcp.A00;
                    i4 = 1;
                    if (i17 != 0) {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        interfaceC17470kT4 = (InterfaceC17470kT) this.A01;
                        jgu = (JGU) obj;
                        c43307Kcp = c43307Kcp;
                        interfaceC17470kT4 = interfaceC17470kT4;
                        if (!(jgu instanceof C39433Iox)) {
                            if (!(jgu instanceof C25860CHg)) {
                                throw C18N.A16();
                            }
                            PromptSummaryData promptSummaryData2 = (PromptSummaryData) this.A00;
                            Object obj45 = ((C25860CHg) jgu).A00;
                            if (promptSummaryData2 != null) {
                                Iterable iterable2 = (Iterable) obj45;
                                A1S2 = AnonymousClass177.A1S(iterable2);
                                Iterator it6 = iterable2.iterator();
                                while (it6.hasNext()) {
                                    A1S2.add(ImagineGeneratedMedia.A00(promptSummaryData2, (ImagineGeneratedMedia) it6.next(), null, null, null, null, 4192255));
                                }
                            } else {
                                A1S2 = obj45;
                            }
                            List list2 = (List) A1S2;
                            A1S = AnonymousClass177.A1S(list2);
                            Iterator it7 = list2.iterator();
                            while (it7.hasNext()) {
                                A1S.add(new C39565IrF((ImagineGeneratedMedia) it7.next()));
                            }
                        }
                        c43307Kcp.A00 = i4;
                        interfaceC44182KsQ3 = A1S;
                        c43306Kco4 = c43307Kcp;
                        interfaceC17470kT5 = interfaceC17470kT4;
                        objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 9:
                if (C43307Kcp.A01(46, interfaceC09350Kg)) {
                    c43307Kcp2 = (C43307Kcp) interfaceC09350Kg;
                    int i18 = c43307Kcp2.A00;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp2.A00 = i18 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp2 = new C43307Kcp(this, interfaceC09350Kg, 46);
                    }
                    obj15 = c43307Kcp2.A02;
                    c0ay3 = C0AY.A02;
                    int i19 = c43307Kcp2.A00;
                    i5 = 1;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    }
                    C0AX.A01(obj15);
                    interfaceC17470kT6 = (InterfaceC17470kT) this.A01;
                    objA17 = C18N.A17(this.A00, obj);
                    c43307Kcp2.A00 = i5;
                    interfaceC17470kT7 = interfaceC17470kT6;
                    obj18 = objA17;
                    if (interfaceC17470kT7.emit(obj18, c43307Kcp2) == c0ay3) {
                    }
                }
                return C0Es.A00;
            case 10:
                if (C43307Kcp.A01(47, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp7 = (C43307Kcp) interfaceC09350Kg;
                    int i20 = c43307Kcp7.A00;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp7.A00 = i20 - Integer.MIN_VALUE;
                        c43307Kcp = c43307Kcp7;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 47);
                    }
                    obj15 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i21 = c43307Kcp.A00;
                    i4 = 1;
                    if (i21 != 0) {
                        if (i21 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        interfaceC17470kT4 = (InterfaceC17470kT) this.A00;
                        C03R c03r = (C03R) obj;
                        C40957JZm c40957JZm = (C40957JZm) c03r.first;
                        J15 j15 = (J15) c03r.second;
                        C0WC c0wc3 = ((ImagineGenerationImageRepository) this.A01).A0C;
                        do {
                            value3 = c0wc3.getValue();
                        } while (!c0wc3.AH4(value3, ImagineGenerationImageRepository.A02(c40957JZm, (J9P) value3, j15, false)));
                        A1S = C0Es.A00;
                        c43307Kcp.A00 = i4;
                        interfaceC44182KsQ3 = A1S;
                        c43306Kco4 = c43307Kcp;
                        interfaceC17470kT5 = interfaceC17470kT4;
                        objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 11:
                function2 = (Function2) this.A00;
                c0wc2 = ((C37454Hqy) this.A01).A0E;
                function2.invoke(c0wc2.getValue(), obj);
                return C0Es.A00;
            case 12:
                function2 = (Function2) this.A00;
                c0wc2 = ((C37453Hqx) this.A01).A0J;
                function2.invoke(c0wc2.getValue(), obj);
                return C0Es.A00;
            case 13:
                InterfaceC44181KsP interfaceC44181KsP = (InterfaceC44181KsP) obj;
                ImagineEditCanvasRepository imagineEditCanvasRepository = ((C37453Hqx) this.A01).A03;
                ImagineGeneratedMedia imagineGeneratedMedia = ((C41763Jn8) this.A00).A02;
                imagineEditCanvasRepository.A08(interfaceC44181KsP, imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null);
                return C0Es.A00;
            case 14:
                function2 = (Function2) this.A00;
                c0wc2 = ((C37451Hqs) this.A01).A0C;
                function2.invoke(c0wc2.getValue(), obj);
                return C0Es.A00;
            case 15:
                if (C43306Kco.A02(13, interfaceC09350Kg)) {
                    C43306Kco c43306Kco6 = (C43306Kco) interfaceC09350Kg;
                    int i22 = c43306Kco6.A00;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        c43306Kco6.A00 = i22 - Integer.MIN_VALUE;
                        c43306KcoA013 = c43306Kco6;
                    } else {
                        c43306KcoA013 = C43306Kco.A01(this, interfaceC09350Kg, 13);
                    }
                    obj15 = c43306KcoA013.A02;
                    c0ay = C0AY.A02;
                    int i23 = c43306KcoA013.A00;
                    i3 = 1;
                    if (i23 != 0) {
                        if (i23 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        InterfaceC17470kT interfaceC17470kT11 = (InterfaceC17470kT) this.A00;
                        K8L k8l = (K8L) obj;
                        c43306Kco = c43306KcoA013;
                        interfaceC17470kT = interfaceC17470kT11;
                        if (k8l.A01 == null) {
                            objA01 = (InterfaceC39441nf) k8l.A00.BAr();
                            c43306Kco3 = c43306KcoA013;
                            interfaceC17470kT3 = interfaceC17470kT11;
                            obj16 = (InterfaceC44728L3k) objA01;
                            immutableListA0x = null;
                            if (obj16 != null || (obj17 = (InterfaceC44727L3j) ((HT4) obj16).A0L(-631292529, C38202IBn.class, -935093243)) == null) {
                                listA0A = C17700kr.A00;
                                if (immutableListA0x != null) {
                                    it = immutableListA0x.iterator();
                                    while (it.hasNext()) {
                                        Object obj46 = (InterfaceC44725L3h) ((HT4) ((InterfaceC44726L3i) it.next())).A0W(C38200IBl.class, 1076942640, -606779209, 808513136);
                                        if (obj46 != null) {
                                            ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x((HT4) obj46, C38199IBk.class, 111433583, 1598604382);
                                            A1R = AnonymousClass177.A1R(immutableListA0x2);
                                            Iterator it8 = immutableListA0x2.iterator();
                                            while (it8.hasNext()) {
                                                AbstractC42037JuK.A0D(A1R, it8);
                                            }
                                            C24750yX.A0G(A1R, i3);
                                            j90 = new J90();
                                            j90.A00 = A1R;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (listA0A.isEmpty() || !A1R.isEmpty()) {
                                                C42853KNy c42853KNy = new C42853KNy();
                                                c42853KNy.A01 = listA0A;
                                                c42853KNy.A00 = j90;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                interfaceC44182KsQ2 = c42853KNy;
                                            } else {
                                                interfaceC44182KsQ2 = C42854KNz.A00;
                                            }
                                            interfaceC44182KsQ = interfaceC44182KsQ2;
                                            c43306Kco2 = c43306Kco3;
                                            interfaceC17470kT2 = interfaceC17470kT3;
                                            c43306Kco2.A00 = i3;
                                            interfaceC44182KsQ3 = interfaceC44182KsQ;
                                            c43306Kco4 = c43306Kco2;
                                            interfaceC17470kT5 = interfaceC17470kT2;
                                            objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                                            if (objA00 == c0ay) {
                                            }
                                        }
                                    }
                                    A1R = C17700kr.A00;
                                    C24750yX.A0G(A1R, i3);
                                    j90 = new J90();
                                    j90.A00 = A1R;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (listA0A.isEmpty()) {
                                        C42853KNy c42853KNy2 = new C42853KNy();
                                        c42853KNy2.A01 = listA0A;
                                        c42853KNy2.A00 = j90;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC44182KsQ2 = c42853KNy2;
                                        interfaceC44182KsQ = interfaceC44182KsQ2;
                                        c43306Kco2 = c43306Kco3;
                                        interfaceC17470kT2 = interfaceC17470kT3;
                                        c43306Kco2.A00 = i3;
                                        interfaceC44182KsQ3 = interfaceC44182KsQ;
                                        c43306Kco4 = c43306Kco2;
                                        interfaceC17470kT5 = interfaceC17470kT2;
                                        objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                                        if (objA00 == c0ay) {
                                        }
                                    }
                                } else {
                                    A1R = C17700kr.A00;
                                    C24750yX.A0G(A1R, i3);
                                    j90 = new J90();
                                    j90.A00 = A1R;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (listA0A.isEmpty()) {
                                    }
                                }
                            } else {
                                immutableListA0x = AbstractC165607oQ.A0x((HT4) obj17, C38201IBm.class, 111433583, 1935546615);
                                Iterator it9 = immutableListA0x.iterator();
                                while (it9.hasNext()) {
                                    InterfaceC44721L3d interfaceC44721L3d = (InterfaceC44721L3d) ((HT4) ((InterfaceC44726L3i) it9.next())).A0W(C38196IBh.class, 374350253, -433490554, -792907871);
                                    if (interfaceC44721L3d != null && (listA0A = AbstractC42037JuK.A0A(interfaceC44721L3d)) != null) {
                                        it = immutableListA0x.iterator();
                                        while (it.hasNext()) {
                                        }
                                        A1R = C17700kr.A00;
                                        C24750yX.A0G(A1R, i3);
                                        j90 = new J90();
                                        j90.A00 = A1R;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        if (listA0A.isEmpty()) {
                                        }
                                    }
                                }
                                listA0A = C17700kr.A00;
                                if (immutableListA0x != null) {
                                }
                            }
                        }
                        interfaceC44182KsQ = C42854KNz.A00;
                        c43306Kco2 = c43306Kco;
                        interfaceC17470kT2 = interfaceC17470kT;
                        c43306Kco2.A00 = i3;
                        interfaceC44182KsQ3 = interfaceC44182KsQ;
                        c43306Kco4 = c43306Kco2;
                        interfaceC17470kT5 = interfaceC17470kT2;
                        objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 16:
                if (C43306Kco.A02(14, interfaceC09350Kg)) {
                    C43306Kco c43306Kco7 = (C43306Kco) interfaceC09350Kg;
                    int i24 = c43306Kco7.A00;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        c43306Kco7.A00 = i24 - Integer.MIN_VALUE;
                        c43306KcoA012 = c43306Kco7;
                    } else {
                        c43306KcoA012 = C43306Kco.A01(this, interfaceC09350Kg, 14);
                    }
                    obj15 = c43306KcoA012.A02;
                    c0ay = C0AY.A02;
                    int i25 = c43306KcoA012.A00;
                    i3 = 1;
                    if (i25 != 0) {
                        if (i25 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj15);
                    } else {
                        C0AX.A01(obj15);
                        InterfaceC17470kT interfaceC17470kT12 = (InterfaceC17470kT) this.A00;
                        JGU jgu3 = (JGU) obj;
                        if (jgu3 instanceof C25860CHg) {
                            objA01 = JGU.A01(jgu3);
                            c43306Kco3 = c43306KcoA012;
                            interfaceC17470kT3 = interfaceC17470kT12;
                            obj16 = (InterfaceC44728L3k) objA01;
                            immutableListA0x = null;
                            if (obj16 != null) {
                                listA0A = C17700kr.A00;
                                if (immutableListA0x != null) {
                                }
                                break;
                            }
                        } else {
                            c43306Kco = c43306KcoA012;
                            interfaceC17470kT = interfaceC17470kT12;
                            if (!(jgu3 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            interfaceC44182KsQ = C42854KNz.A00;
                            c43306Kco2 = c43306Kco;
                            interfaceC17470kT2 = interfaceC17470kT;
                            c43306Kco2.A00 = i3;
                            interfaceC44182KsQ3 = interfaceC44182KsQ;
                            c43306Kco4 = c43306Kco2;
                            interfaceC17470kT5 = interfaceC17470kT2;
                            objA00 = interfaceC17470kT5.emit(interfaceC44182KsQ3, c43306Kco4);
                            if (objA00 == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 17:
                return A00((JGU) obj, interfaceC09350Kg);
            case 18:
                InterfaceC44186KsU interfaceC44186KsU = (InterfaceC44186KsU) obj;
                if (interfaceC44186KsU instanceof KOG) {
                    c0cn = (C0CN) this.A00;
                    if (c0cn.element == 0) {
                        C41848JqT.A00((C41848JqT) C273418w.A0D(((C39573IrP) this.A01).A02), AbstractC22351AkC.A00(527));
                    }
                    c0cn.element++;
                    c41848JqT = (C41848JqT) C273418w.A0D(((C39573IrP) this.A01).A02);
                    String str5 = ((KOG) interfaceC44186KsU).A00;
                    if (str5 != null) {
                        length = str5.length();
                    }
                } else {
                    if (!(interfaceC44186KsU instanceof KOH)) {
                        if (interfaceC44186KsU instanceof KOJ) {
                            String str6 = ((KOJ) interfaceC44186KsU).A00.A00;
                            if (str6.length() == 0) {
                                str6 = "Unknown error";
                            }
                            Exception exc = new Exception(str6);
                            C39573IrP c39573IrP = (C39573IrP) this.A01;
                            C41848JqT c41848JqT2 = (C41848JqT) C273418w.A0D(c39573IrP.A02);
                            if (!(exc instanceof CancellationException)) {
                                String message = exc.getMessage();
                                if (message == null) {
                                    message = AbstractC22351AkC.A00(111);
                                }
                                C41848JqT.A01(c41848JqT2, ECE.A00(11), message);
                            }
                            C0WC c0wc4 = c39573IrP.A06;
                            do {
                                value = c0wc4.getValue();
                            } while (!C41900JrL.A00((C41764Jn9) value, value, C18N.A0t(c39573IrP.A00, 2132026668), c0wc4));
                        } else if (!(interfaceC44186KsU instanceof KOI)) {
                            throw C18N.A16();
                        }
                        c0wc = ((C39573IrP) this.A01).A06;
                        do {
                            value2 = c0wc.getValue();
                            C41764Jn9 c41764Jn9 = (C41764Jn9) value2;
                            str2 = c41764Jn9.A05;
                            str3 = c41764Jn9.A04;
                            i = c41764Jn9.A01;
                            c40921JYa = c41764Jn9.A03;
                            i2 = c41764Jn9.A00;
                            C24750yX.A0G(interfaceC44186KsU, 2);
                        } while (!c0wc.AH4(value2, new C41764Jn9(interfaceC44186KsU, c40921JYa, str2, str3, i, i2)));
                        return C0Es.A00;
                    }
                    C39573IrP c39573IrP2 = (C39573IrP) this.A01;
                    C41848JqT.A00((C41848JqT) C273418w.A0D(c39573IrP2.A02), AbstractC22351AkC.A00(752));
                    c41848JqT = (C41848JqT) C273418w.A0D(c39573IrP2.A02);
                    String str7 = ((KOH) interfaceC44186KsU).A00;
                    length = str7 != null ? str7.length() : 0;
                    c0cn = (C0CN) this.A00;
                }
                C41848JqT.A01(c41848JqT, "total_chunks", String.valueOf(c0cn.element));
                C41848JqT.A01(c41848JqT, "last_chunk_size", String.valueOf(length));
                c0wc = ((C39573IrP) this.A01).A06;
                do {
                    value2 = c0wc.getValue();
                    C41764Jn9 c41764Jn92 = (C41764Jn9) value2;
                    str2 = c41764Jn92.A05;
                    str3 = c41764Jn92.A04;
                    i = c41764Jn92.A01;
                    c40921JYa = c41764Jn92.A03;
                    i2 = c41764Jn92.A00;
                    C24750yX.A0G(interfaceC44186KsU, 2);
                } while (!c0wc.AH4(value2, new C41764Jn9(interfaceC44186KsU, c40921JYa, str2, str3, i, i2)));
                return C0Es.A00;
            case 19:
                if (C43306Kco.A02(27, interfaceC09350Kg)) {
                    C43306Kco c43306Kco8 = (C43306Kco) interfaceC09350Kg;
                    int i26 = c43306Kco8.A00;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        c43306Kco8.A00 = i26 - Integer.MIN_VALUE;
                        c43306KcoA01 = c43306Kco8;
                    } else {
                        c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 27);
                    }
                    obj6 = c43306KcoA01.A02;
                    c0ay2 = C0AY.A02;
                    int i27 = c43306KcoA01.A00;
                    if (i27 != 0) {
                        if (i27 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj6);
                    } else {
                        C0AX.A01(obj6);
                        InterfaceC17470kT interfaceC17470kT13 = (InterfaceC17470kT) this.A00;
                        Object objA182 = (JGU) obj;
                        if (objA182 instanceof C25860CHg) {
                            Object obj47 = (InterfaceC44764L4u) ((HT4) ((InterfaceC44765L4v) ((C25860CHg) objA182).A00)).A0L(2031639124, ID1.class, -123898750);
                            if (obj47 == null || (obj10 = (InterfaceC44763L4t) ((HT4) obj47).A0L(-340323263, ID0.class, 226880006)) == null || (obj11 = (InterfaceC44762L4s) ((HT4) obj10).A0W(C38240ICz.class, 1645303703, -52128656, -1729053348)) == null || (obj12 = (InterfaceC44761L4r) ((HT4) obj11).A0L(-1230291147, C38239ICy.class, -875335437)) == null) {
                                arrayListA0q = null;
                                arrayListA0t = null;
                                arrayListA0q2 = null;
                                str = null;
                                strA0t2 = null;
                            } else {
                                C4GG c4ggA0e = C18N.A0e(AbstractC22354AkF.A0q((HT4) obj12, C38238ICx.class, -1276395129));
                                String strA0s2 = null;
                                arrayListA0q = null;
                                arrayListA0t = null;
                                arrayListA0q2 = null;
                                str = null;
                                strA0t2 = null;
                                while (c4ggA0e.hasNext()) {
                                    ?? r13 = (L68) ((HT4) ((InterfaceC44760L4q) c4ggA0e.next())).A0T(C38237ICw.class, 1297124745);
                                    if (r13 != 0) {
                                        EnumC40002IyR enumC40002IyR = (EnumC40002IyR) ((HT4) r13).A0g(EnumC40002IyR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                        int iOrdinal = enumC40002IyR == null ? -1 : enumC40002IyR.ordinal();
                                        String str8 = "";
                                        if (iOrdinal == 1) {
                                            Object objAgE = r13.AgE();
                                            if (objAgE == null || (obj13 = (InterfaceC44758L4o) ((HT4) objAgE).A0L(-340323263, C38234ICt.class, 913904327)) == null) {
                                                A0y = C17700kr.A00;
                                            } else {
                                                ImmutableList immutableListA0c = ((HT4) obj13).A0c(-413102376, C38233ICs.class, -48000340);
                                                A0y = AbstractC22356AkH.A0y(immutableListA0c);
                                                Iterator it10 = immutableListA0c.iterator();
                                                while (it10.hasNext()) {
                                                    HT4 ht48 = (HT4) ((InterfaceC44757L4n) it10.next());
                                                    Object obj48 = (InterfaceC44756L4m) ht48.A0R(C38232ICr.class, 963916348);
                                                    if (obj48 != null && (strA0n = ((HT4) obj48).A0n()) != null && strA0n.length() > 0) {
                                                        Object objAgE2 = r13.AgE();
                                                        if (objAgE2 == null || (obj14 = (InterfaceC44758L4o) ((HT4) objAgE2).A0L(-340323263, C38234ICt.class, 913904327)) == null || (enumA0h = ((HT4) obj14).A0h(C4SE.A0n, 180726021)) == null || (string = enumA0h.toString()) == null) {
                                                            string = "";
                                                        }
                                                        Object obj49 = (InterfaceC44756L4m) ht48.A0R(C38232ICr.class, 963916348);
                                                        if (obj49 == null || (strA0n2 = ((HT4) obj49).A0n()) == null) {
                                                            strA0n2 = "";
                                                        }
                                                        C39585Irb c39585Irb = new C39585Irb();
                                                        c39585Irb.A01 = strA0n2;
                                                        c39585Irb.A00 = string;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        A0y.add(c39585Irb);
                                                    }
                                                }
                                            }
                                            if (arrayListA0t == null) {
                                                arrayListA0t = AnonymousClass001.A0t();
                                            }
                                            if (!A0y.isEmpty()) {
                                                arrayListA0t.addAll(A0y);
                                            }
                                        } else if (iOrdinal == 2) {
                                            int length = strA0s2 != null ? strA0s2.length() : -1;
                                            L67 l67AgE4 = r13.AgE();
                                            if (l67AgE4 == null || (objB7u6 = l67AgE4.B7u()) == null || (strA0s = ((HT4) objB7u6).A0s()) == null) {
                                                strA0s = "";
                                            }
                                            if (length < strA0s.length() && ((l67AgE3 = r13.AgE()) == null || (objB7u5 = l67AgE3.B7u()) == null || (strA0s2 = ((HT4) objB7u5).A0s()) == null)) {
                                                strA0s2 = "";
                                            }
                                            if (strA0t2 == null && ((l67AgE2 = r13.AgE()) == null || (objB7u4 = l67AgE2.B7u()) == null || (strA0t2 = ((HT4) objB7u4).A0t(1847552473)) == null)) {
                                                strA0t2 = "";
                                            }
                                            if (str == null) {
                                                L67 l67AgE5 = r13.AgE();
                                                if (l67AgE5 != null && (objB7u3 = l67AgE5.B7u()) != null && (strA0t3 = ((HT4) objB7u3).A0t(37109963)) != null) {
                                                    str8 = strA0t3;
                                                }
                                                str = str8;
                                            }
                                        } else if (iOrdinal == 3) {
                                            L67 l67AgE6 = r13.AgE();
                                            if (l67AgE6 != null && (objB7u2 = l67AgE6.B7u()) != null) {
                                                HT4 ht49 = (HT4) objB7u2;
                                                EnumC56817SWz enumC56817SWz = (EnumC56817SWz) ht49.A0h(EnumC56817SWz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1422950858);
                                                Integer numA02 = enumC56817SWz != null ? C41952JsM.A02(enumC56817SWz) : C0RG.A00;
                                                arrayListA0q = C18O.A0q(arrayListA0q);
                                                String strA0s3 = ht49.A0s();
                                                if (strA0s3 == null) {
                                                    strA0s3 = "";
                                                }
                                                String strA0p2 = ht49.A0p();
                                                if (strA0p2 == null) {
                                                    strA0p2 = "";
                                                }
                                                c39587Ird = new C39587Ird(C41952JsM.A00(numA02), C41952JsM.A01(numA02), numA02, strA0s3, strA0p2);
                                                arrayList = arrayListA0q;
                                                arrayList.add(c39587Ird);
                                            }
                                        } else if (iOrdinal == 4 && (l67AgE = r13.AgE()) != null && (objB7u = l67AgE.B7u()) != null) {
                                            HT4 ht410 = (HT4) objB7u;
                                            EnumC56817SWz enumC56817SWz2 = (EnumC56817SWz) ht410.A0h(EnumC56817SWz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1422950858);
                                            Integer numA022 = enumC56817SWz2 != null ? C41952JsM.A02(enumC56817SWz2) : C0RG.A00;
                                            arrayListA0q2 = C18O.A0q(arrayListA0q2);
                                            String strA0s4 = ht410.A0s();
                                            if (strA0s4 == null) {
                                                strA0s4 = "";
                                            }
                                            String strA0p3 = ht410.A0p();
                                            if (strA0p3 == null) {
                                                strA0p3 = "";
                                            }
                                            c39587Ird = new C39587Ird(C41952JsM.A00(numA022), C41952JsM.A01(numA022), numA022, strA0s4, strA0p3);
                                            arrayList = arrayListA0q2;
                                            arrayList.add(c39587Ird);
                                        }
                                    }
                                }
                                if (strA0s2 != null) {
                                    obj9 = null;
                                    j9x = new J9X();
                                    j9x.A00 = strA0s2;
                                    j9x.A01 = false;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                objA182 = AbstractC36435HSq.A18(new C41765JnA(j9x, str, strA0t2, arrayListA0q, arrayListA0t, arrayListA0q2));
                                obj7 = obj9;
                            }
                            obj9 = null;
                            j9x = null;
                            objA182 = AbstractC36435HSq.A18(new C41765JnA(j9x, str, strA0t2, arrayListA0q, arrayListA0t, arrayListA0q2));
                            obj7 = obj9;
                        } else {
                            obj7 = null;
                            if (!(objA182 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                        }
                        if (objA182 instanceof C25860CHg) {
                            obj8 = ((C25860CHg) objA182).A00;
                        } else {
                            obj8 = obj7;
                            if (!(objA182 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                        }
                        c43306KcoA01.A00 = 1;
                        c43306Kco5 = c43306KcoA01;
                        interfaceC17470kT8 = interfaceC17470kT13;
                        obj23 = obj8;
                        if (interfaceC17470kT8.emit(obj23, c43306Kco5) == c0ay2) {
                        }
                    }
                }
                return C0Es.A00;
            case 20:
                if (C43306Kco.A02(28, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA014 = (C43306Kco) interfaceC09350Kg;
                    int i28 = c43306KcoA014.A00;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA014.A00 = i28 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA014 = C43306Kco.A01(this, interfaceC09350Kg, 28);
                    }
                    Object obj50 = c43306KcoA014.A02;
                    c0ay = C0AY.A02;
                    int i29 = c43306KcoA014.A00;
                    if (i29 == 0) {
                        C0AX.A01(obj50);
                        InterfaceC17470kT interfaceC17470kT14 = (InterfaceC17470kT) this.A00;
                        Object objA183 = (JGU) obj;
                        Object obj51 = null;
                        if (objA183 instanceof C25860CHg) {
                            Object obj52 = (InterfaceC44750L4g) ((HT4) ((InterfaceC44751L4h) ((C25860CHg) objA183).A00)).A0L(145842664, C38226ICl.class, 1558764628);
                            if (obj52 == null || (obj2 = (InterfaceC44749L4f) ((HT4) obj52).A0L(-340323263, C38225ICk.class, -1450558315)) == null || (obj3 = (InterfaceC44748L4e) ((HT4) obj2).A0W(C38224ICj.class, 1953093870, -1615134667, 432131710)) == null || (obj4 = (InterfaceC44747L4d) AbstractC36438HSt.A0r((HT4) obj3, C38223ICi.class, -413102376, 752222579)) == null || (obj5 = (InterfaceC44746L4c) ((HT4) obj4).A0L(3556653, C38222ICh.class, -970046018)) == null || (strA0t = ((HT4) obj5).A0t(-340323263)) == null) {
                                j9v = null;
                            } else {
                                try {
                                    JSONObject jSONObjectA18 = C18N.A18(strA0t);
                                    String string3 = jSONObjectA18.getString("question");
                                    JSONArray jSONArray = jSONObjectA18.getJSONArray("options");
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    int length2 = jSONArray.length();
                                    for (int i30 = 0; i30 < length2; i30++) {
                                        String string4 = jSONArray.getString(i30);
                                        C24750yX.A0C(string4);
                                        arrayListA0t2.add(string4);
                                    }
                                    C24750yX.A0F(string3);
                                    C24750yX.A0G(string3, 1);
                                    j9v = new J9V();
                                    j9v.A00 = string3;
                                    j9v.A01 = arrayListA0t2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } catch (JSONException unused) {
                                    j9v = null;
                                }
                            }
                            objA183 = AbstractC36435HSq.A18(j9v);
                        } else if (!(objA183 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        if (objA183 instanceof C25860CHg) {
                            obj51 = ((C25860CHg) objA183).A00;
                        } else if (!(objA183 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        objA00 = C43306Kco.A00(obj51, c43306KcoA014, interfaceC17470kT14, 1);
                        if (objA00 == c0ay) {
                        }
                    } else {
                        if (i29 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj50);
                    }
                }
                return C0Es.A00;
            case 21:
                J9V j9v2 = (J9V) obj;
                if (j9v2 != null) {
                    Function1 function1 = (Function1) this.A00;
                    C39587Ird c39587Ird2 = (C39587Ird) this.A01;
                    String str9 = c39587Ird2.A03;
                    String str10 = c39587Ird2.A04;
                    Integer num = c39587Ird2.A02;
                    AbstractC93764aE.A0k(2, str9, str10, num);
                    C39586Irc c39586Irc = new C39586Irc();
                    c39586Irc.A00 = j9v2;
                    c39586Irc.A02 = str9;
                    c39586Irc.A03 = str10;
                    c39586Irc.A01 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(c39586Irc);
                }
                return C0Es.A00;
            default:
                C40948JZd c40948JZd = (C40948JZd) obj;
                List<C40305J9a> list3 = c40948JZd.A05;
                C41746Jmr c41746Jmr = c40948JZd.A00;
                if (!list3.isEmpty()) {
                    WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) this.A01;
                    InterfaceC44627Kzl interfaceC44627Kzl = (InterfaceC44627Kzl) this.A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                    for (C40305J9a c40305J9a : list3) {
                        int i31 = c40305J9a.A00;
                        JZ7 jz7 = c40305J9a.A01;
                        C24750yX.A0G(jz7, 2);
                        KPV kpv = new KPV();
                        kpv.A00 = i31;
                        kpv.A01 = jz7;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1R.add(kpv);
                    }
                    WriteWithAICreationViewModel.A07(writeWithAICreationViewModel, interfaceC44627Kzl, c40948JZd.A02, c40948JZd.A03, c40948JZd.A04, c40948JZd.A01, arrayListA1R, true, true, false);
                }
                WriteWithAICreationViewModel.A04((WriteWithAICreationViewModel) this.A01, c41746Jmr);
                return C0Es.A00;
        }
    }
}
