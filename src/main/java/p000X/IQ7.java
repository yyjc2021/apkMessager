package p000X;

import android.view.animation.LinearInterpolator;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ7 extends C1H4 {
    public C29X A00;
    public C36894Hf4 A01;
    public C41784JnU A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function2 A07;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A05(InterfaceC881248q interfaceC881248q, C36894Hf4 c36894Hf4, JUH juh, IQ7 iq7) {
        Function1 function1;
        Object obj;
        Object obj2;
        Function1 function12;
        KM4 km4;
        Function1 function13;
        ImagineGeneratedMedia imagineGeneratedMedia = iq7.A02.A04;
        if (juh instanceof C39491Ipu) {
            Function1 function14 = iq7.A03;
            obj2 = KMT.A00;
            function13 = function14;
        } else if (juh instanceof C39497Iq0) {
            Function1 function15 = iq7.A03;
            obj2 = KMW.A00;
            function13 = function15;
        } else if (juh instanceof C39494Ipx) {
            Function1 function16 = iq7.A03;
            obj2 = KMV.A00;
            function13 = function16;
        } else {
            if (!(juh instanceof C39488Ipr)) {
                if (juh instanceof C39496Ipz) {
                    if (imagineGeneratedMedia == null) {
                        return;
                    }
                    function1 = iq7.A03;
                    obj = KMZ.A00;
                } else if (juh instanceof C39493Ipw) {
                    if (imagineGeneratedMedia == null) {
                        return;
                    }
                    function1 = iq7.A03;
                    obj = KMO.A00;
                } else {
                    if (juh instanceof C39489Ips) {
                        return;
                    }
                    if (juh instanceof C39492Ipv) {
                        if (imagineGeneratedMedia == null) {
                            return;
                        }
                        function1 = iq7.A03;
                        obj = KMN.A00;
                    } else if (juh instanceof C39499Iq2) {
                        function1 = iq7.A03;
                        obj = C42810KMh.A00;
                    } else {
                        if (!(juh instanceof C39498Iq1)) {
                            if (!(juh instanceof C39490Ipt)) {
                                if (!(juh instanceof C39495Ipy)) {
                                    throw C18N.A16();
                                }
                                return;
                            }
                            String str = juh.A03;
                            if (str != null) {
                                Function1 function17 = iq7.A03;
                                KM4 km42 = new KM4();
                                km42.A00 = str;
                                km4 = km42;
                                function12 = function17;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                function12.invoke(km4);
                            }
                            return;
                        }
                        function1 = iq7.A03;
                        obj = KMY.A00;
                    }
                }
                function1.invoke(obj);
                return;
            }
            Function1 function18 = iq7.A03;
            obj2 = KMU.A00;
            function13 = function18;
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0024  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C41784JnU c41784JnU = this.A02;
        boolean z2 = c41784JnU.A01 instanceof KM1;
        ImagineGeneratedMedia imagineGeneratedMedia = c41784JnU.A04;
        if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == EnumC39826IvX.A04) {
            z = true;
        } else {
            z = false;
            if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == EnumC39826IvX.A02) {
            }
        }
        boolean zA00 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A01.A00() : false;
        if (z) {
            if (c41784JnU.A0D) {
                List list = c41784JnU.A08;
                if (list != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(new C39490Ipt(z2, AnonymousClass001.A0h(it)));
                    }
                }
            } else {
                AbstractC16250gj.A1H(new C39491Ipu(z2), new C39497Iq0(z2), new C39494Ipx(z2));
            }
        }
        C09H c09hA1O = AbstractC16950jO.A1O();
        if (c41784JnU.A0A) {
            if (z) {
                if (!zA00 && !c41784JnU.A0D) {
                    c09hA1O.add(new C39492Ipv(z2));
                }
                if (!c41784JnU.A0D) {
                    c09hA1O.add(new C39491Ipu(z2));
                    c09hA1O.add(new C39497Iq0(z2));
                    c09hA1O.add(new C39494Ipx(z2));
                }
            }
        } else if (z) {
            if (!c41784JnU.A0D) {
            }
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
        long jA06 = AbstractC165617oR.A06();
        Integer num = C0RG.A0A;
        C29X c29xA00 = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num, 0, jA0B), 0, jA06).A00(this.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C36627Hac c36627Hac = new C36627Hac(33, c2h4A0V, this);
        Function1 function1 = this.A03;
        Function1 function12 = this.A05;
        Function1 function13 = this.A04;
        Function1 function14 = this.A06;
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        AbstractC22363AkO.A0u(3, function1, function12, function13, function14);
        C38558IPz c38558IPz = new C38558IPz();
        c38558IPz.A01 = c41784JnU;
        c38558IPz.A06 = c36627Hac;
        c38558IPz.A02 = function1;
        c38558IPz.A04 = function12;
        c38558IPz.A03 = function13;
        c38558IPz.A05 = function14;
        c38558IPz.A00 = c29xA0I;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38558IPz);
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0P(null, C0RG.A00, 0), num, 24.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, c29xA0O, EnumC51922Rv.LOCAL, "buttons-appear-disappear");
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0P = AbstractC36437HSs.A0P();
        long jA04 = AbstractC165617oR.A04();
        C36627Hac c36627Hac2 = new C36627Hac(34, c2h4A0V2, this);
        IP7 ip7 = new IP7();
        ip7.A00 = c09hA1P;
        ip7.A01 = c36627Hac2;
        ip7.A03 = false;
        ip7.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(new BtZ(ip7, null, null, null, null, 1, jA04, jA0P, false, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA0X);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
