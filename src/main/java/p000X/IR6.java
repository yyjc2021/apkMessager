package p000X;

import android.view.animation.LinearInterpolator;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IR6 extends C1H4 {
    public float A00;
    public C29X A01;
    public C36894Hf4 A02;
    public C39513IqG A03;
    public Function1 A04;
    public Function2 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final List A05(boolean z, boolean z2) {
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.add(new C39491Ipu(z2));
        c09hA1O.add(new C39497Iq0(z2));
        c09hA1O.add(new C39494Ipx(z2));
        if (z) {
            c09hA1O.add(new C39488Ipr(null, null, null, 2132026477, true, z2, false, false));
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A06(InterfaceC881248q interfaceC881248q, C36894Hf4 c36894Hf4, JUH juh, IR6 ir6, C41744Jmp c41744Jmp) {
        Function1 function1;
        Object obj;
        Object obj2;
        Function1 function12;
        KM4 km4;
        Function1 function13;
        ImagineGeneratedMedia imagineGeneratedMedia = ir6.A03.A04;
        if (juh instanceof C39491Ipu) {
            Function1 function14 = ir6.A04;
            obj2 = KMT.A00;
            function13 = function14;
        } else if (juh instanceof C39497Iq0) {
            Function1 function15 = ir6.A04;
            obj2 = KMW.A00;
            function13 = function15;
        } else if (juh instanceof C39494Ipx) {
            Function1 function16 = ir6.A04;
            obj2 = KMV.A00;
            function13 = function16;
        } else {
            if (!(juh instanceof C39488Ipr)) {
                if (juh instanceof C39496Ipz) {
                    if (imagineGeneratedMedia == null) {
                        return;
                    }
                    function1 = ir6.A04;
                    obj = KMZ.A00;
                } else {
                    if (!(juh instanceof C39493Ipw)) {
                        if (juh instanceof C39489Ips) {
                            if (imagineGeneratedMedia == null) {
                                return;
                            }
                            Function1 function17 = ir6.A04;
                            function17.invoke(KMX.A00);
                            if (ir6.A0D && c41744Jmp != null) {
                                ir6.A05.invoke(imagineGeneratedMedia, c41744Jmp);
                                return;
                            }
                            KM6 km6 = new KM6();
                            km6.A00 = imagineGeneratedMedia;
                            km4 = km6;
                            function12 = function17;
                        } else if (juh instanceof C39492Ipv) {
                            if (imagineGeneratedMedia == null) {
                                return;
                            }
                            function1 = ir6.A04;
                            obj = KMN.A00;
                        } else if (juh instanceof C39499Iq2) {
                            function1 = ir6.A04;
                            obj = C42810KMh.A00;
                        } else if (juh instanceof C39498Iq1) {
                            function1 = ir6.A04;
                            obj = KMY.A00;
                        } else {
                            if (!(juh instanceof C39490Ipt)) {
                                if (!(juh instanceof C39495Ipy)) {
                                    throw C18N.A16();
                                }
                                return;
                            }
                            String str = juh.A03;
                            if (str == null) {
                                return;
                            }
                            Function1 function18 = ir6.A04;
                            KM4 km42 = new KM4();
                            km42.A00 = str;
                            km4 = km42;
                            function12 = function18;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        function12.invoke(km4);
                    }
                    if (imagineGeneratedMedia == null) {
                        return;
                    }
                    function1 = ir6.A04;
                    obj = KMO.A00;
                }
                function1.invoke(obj);
                return;
            }
            Function1 function19 = ir6.A04;
            obj2 = KMU.A00;
            function13 = function19;
        }
        function13.invoke(obj2);
        c36894Hf4.A07();
        String strA08 = AbstractC480029j.A08(interfaceC881248q, juh.A00);
        KM5 km5 = new KM5();
        km5.A00 = strA08;
        km4 = km5;
        function12 = function13;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function12.invoke(km4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.1H4, X.IP7] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        ?? A05;
        BtZ btZ;
        C24750yX.A0G(c479229a, 0);
        C39513IqG c39513IqG = this.A03;
        boolean z2 = c39513IqG.A01 instanceof KM1;
        ImagineGeneratedMedia imagineGeneratedMedia = c39513IqG.A04;
        if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == EnumC39826IvX.A04) {
            z = true;
        } else {
            z = false;
            if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == EnumC39826IvX.A02) {
            }
        }
        boolean zA00 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A01.A00() : false;
        if (!z) {
            A05 = C17700kr.A00;
        } else if (this.A09) {
            List list = c39513IqG.A06;
            if (list != null) {
                A05 = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    A05.add(new C39490Ipt(z2, AnonymousClass001.A0h(it)));
                }
            } else {
                A05 = C17700kr.A00;
            }
        } else {
            A05 = A05(this.A06, z2);
        }
        C09H c09hA1O = AbstractC16950jO.A1O();
        if (this.A07 && z && !zA00 && !this.A09) {
            c09hA1O.add(new C39492Ipv(z2));
        }
        if (this.A0C && z && !this.A09) {
            c09hA1O.addAll(A05(this.A06, z2));
        }
        if (imagineGeneratedMedia != null) {
            for (EditSuggestionResponse editSuggestionResponse : imagineGeneratedMedia.A0I) {
                if (editSuggestionResponse instanceof EditSuggestionResponse.Loading) {
                    c09hA1O.add(new C39495Ipy(true));
                } else if (editSuggestionResponse instanceof EditSuggestionResponse.Success) {
                    c09hA1O.add(new C39490Ipt(z2, ((EditSuggestionResponse.Success) editSuggestionResponse).A00));
                } else if (!(editSuggestionResponse instanceof EditSuggestionResponse.Failure)) {
                    throw C18N.A16();
                }
            }
        }
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("buttons-appear-disappear");
        c51932RwA0P.A01(0.0f);
        AbstractC22358AkJ.A14(new LinearInterpolator(), c479229a, c51932RwA0P, MapboxConstants.ANIMATION_DURATION_SHORT);
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        long jA06 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A0x);
        Integer num = C0RG.A0A;
        C29X c29xA00 = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num, 0, jA0B), 0, jA06).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z3 = this.A08;
        boolean z4 = this.A0B;
        boolean z5 = this.A09;
        float f = this.A00;
        long jA04 = AbstractC42038JuL.A04(c2h4A0V, EnumC40024Iyo.A0B);
        C36627Hac c36627Hac = new C36627Hac(28, c2h4A0V, this);
        Function1 function1 = this.A04;
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C24750yX.A0G(function1, 8);
        IQH iqh = new IQH();
        iqh.A03 = c39513IqG;
        iqh.A06 = z3;
        iqh.A08 = z4;
        iqh.A07 = z5;
        iqh.A00 = f;
        iqh.A01 = jA04;
        iqh.A05 = c36627Hac;
        iqh.A04 = function1;
        iqh.A02 = c29xA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(iqh);
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, C0RG.A00, 0), num, 24.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, c29xA0O, EnumC51922Rv.LOCAL, "buttons-appear-disappear");
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (c39513IqG.A02 instanceof C39507IqA) {
            C36627Hac c36627Hac2 = new C36627Hac(29, c2h4A0V2, this);
            boolean z6 = this.A0A;
            ?? ip7 = new IP7();
            ip7.A00 = A05;
            ip7.A01 = c36627Hac2;
            ip7.A03 = z5;
            ip7.A02 = z6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            btZ = ip7;
        } else {
            long jA0P = AbstractC36437HSs.A0P();
            long jA042 = AbstractC165617oR.A04();
            boolean z7 = this.A0A;
            C36627Hac c36627Hac3 = new C36627Hac(30, c2h4A0V2, this);
            IP7 ip72 = new IP7();
            ip72.A00 = c09hA1P;
            ip72.A01 = c36627Hac3;
            ip72.A03 = false;
            ip72.A02 = z7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            btZ = new BtZ(ip72, null, null, null, null, 1, jA042, jA0P, false, true);
        }
        AbstractC165627oS.A1I(btZ, c41681s62, c2h4A0V2, c2h4A0V, c29xA0X);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
