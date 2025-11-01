package com.facebook.nativetemplates.p080fb.screens.common;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C0RG;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C272118f;
import p000X.C34878Ggt;
import p000X.C44972LEx;
import p000X.C4XT;
import p000X.C84883x4;
import p000X.ECI;
import p000X.EnumC680238d;
import p000X.EnumC84823wx;
import p000X.FDv;
import p000X.InterfaceC164817mo;
import p000X.InterfaceC90234Iy;

/* loaded from: classes7.dex */
public final class ScreenDataFetch extends C4XT {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ViewerContext A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;
    public FDv A09;
    public C1279360w A0A;

    public static ScreenDataFetch create(C1279360w c1279360w, FDv fDv) {
        ScreenDataFetch screenDataFetch = new ScreenDataFetch();
        screenDataFetch.A0A = c1279360w;
        screenDataFetch.A03 = fDv.A05;
        screenDataFetch.A04 = fDv.A06;
        screenDataFetch.A00 = fDv.A01;
        screenDataFetch.A05 = fDv.A07;
        screenDataFetch.A01 = fDv.A02;
        screenDataFetch.A06 = fDv.A08;
        screenDataFetch.A07 = fDv.A09;
        screenDataFetch.A08 = fDv.A0A;
        screenDataFetch.A02 = fDv.A04;
        screenDataFetch.A09 = fDv;
        return screenDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A0A;
        String str = this.A07;
        String str2 = this.A05;
        String str3 = this.A06;
        String str4 = this.A04;
        int i = this.A00;
        int i2 = this.A01;
        String str5 = this.A03;
        String str6 = this.A08;
        ViewerContext viewerContextBO7 = this.A02;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(c1279360w.A00, 65552);
        C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = null;
        if (str4 != null && !str4.isEmpty()) {
            c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, str4, "form_data");
        }
        C06T c06tA0H = ECI.A0H(anonymousClass067, c84883x4.A00(), "nt_context");
        C06T.A00(c06tA0H, str, "path");
        C06T.A00(c06tA0H, str3, "params");
        String strA00 = AbstractC36434HSp.A00(20);
        if (c06tA02 == null) {
            c06tA02 = anonymousClass067.A02();
        }
        c06tA0H.A0I(c06tA02, strA00);
        if (str6 != null) {
            C06T.A00(c06tA0H, str6, "state_data");
        }
        if (numValueOf == null) {
            numValueOf = 0;
        }
        if (numValueOf2 == null) {
            numValueOf2 = 0;
        }
        C34878Ggt c34878Ggt = new C34878Ggt();
        GraphQlQueryParamSet graphQlQueryParamSet = c34878Ggt.A01;
        GraphQlQueryParamSet.A00(c06tA0H, graphQlQueryParamSet, "params");
        if (str5 != null) {
            graphQlQueryParamSet.A06(AbstractC36434HSp.A00(311), str5);
        }
        if (viewerContextBO7 == null && (viewerContextBO7 = interfaceC90234Iy.BO7()) == null) {
            viewerContextBO7 = ViewerContext.A01;
        }
        C152567Br c152567Br = new C152567Br(null, c34878Ggt);
        c152567Br.A04 = viewerContextBO7;
        if (str2 != null) {
            c152567Br.A07 = "graph_query".equals(str2) ? EnumC84823wx.A04 : null;
        }
        int iIntValue = numValueOf.intValue();
        if (iIntValue == 0 && numValueOf2.intValue() == 0) {
            c152567Br.A01(0L);
            c152567Br.A0B = false;
        } else {
            c152567Br.A01(numValueOf2.intValue());
            c152567Br.A00 = iIntValue;
        }
        return C1281561t.A01(c1279360w, new C139956go(c1279360w, c152567Br, new C44972LEx(c1279360w.A01), C0RG.A01));
    }
}
