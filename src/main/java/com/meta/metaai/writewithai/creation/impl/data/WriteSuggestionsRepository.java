package com.meta.metaai.writewithai.creation.impl.data;

import android.app.Application;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41827JoK;
import p000X.AbstractC42501to;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.AnonymousClass189;
import p000X.AnonymousClass473;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C15490fM;
import p000X.C17700kr;
import p000X.C18B;
import p000X.C18N;
import p000X.C209539xm;
import p000X.C22372AkY;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C29001Dkr;
import p000X.C29008Dky;
import p000X.C29026Dlo;
import p000X.C29056DmN;
import p000X.C36447HTf;
import p000X.C36483HVa;
import p000X.C36564HYr;
import p000X.C38248IDh;
import p000X.C38249IDi;
import p000X.C38250IDj;
import p000X.C39433Iox;
import p000X.C40922JYb;
import p000X.C40946JZb;
import p000X.C40947JZc;
import p000X.C40971Ja0;
import p000X.C41076Jbl;
import p000X.C41077Jbm;
import p000X.C41746Jmr;
import p000X.C41751Jmw;
import p000X.C42017Jtt;
import p000X.C42475K8z;
import p000X.C42881KPd;
import p000X.C43308Kcq;
import p000X.C43328KdV;
import p000X.C43329KdW;
import p000X.C43731KkF;
import p000X.C58472je;
import p000X.C8RU;
import p000X.C99824lL;
import p000X.EnumC39756IuP;
import p000X.EnumC44931LCz;
import p000X.EnumC84823wx;
import p000X.HT4;
import p000X.HZG;
import p000X.IE3;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC44198Ksg;
import p000X.InterfaceC44627Kzl;
import p000X.InterfaceC44770L5a;
import p000X.InterfaceC44771L5b;
import p000X.InterfaceC44772L5c;
import p000X.InterfaceC44791L5v;
import p000X.InterfaceC44792L5w;
import p000X.JGU;
import p000X.JZ7;
import p000X.K90;
import p000X.KPZ;
import p000X.L5Z;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class WriteSuggestionsRepository {
    public Application A00;
    public C15490fM A01;
    public AnonymousClass473 A02;
    public C42017Jtt A03;
    public WriteWithAINetworkService A04;

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(WriteSuggestionsRepository writeSuggestionsRepository, InterfaceC44627Kzl interfaceC44627Kzl, C40971Ja0 c40971Ja0, C40971Ja0 c40971Ja02, String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C22712AqD c22712AqD;
        Object obj;
        Object obj2;
        Object obj3;
        if (C22712AqD.A02(39, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(writeSuggestionsRepository, interfaceC09350Kg, 39);
            }
        }
        Object objA04 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA04);
            WriteWithAINetworkService writeWithAINetworkService = writeSuggestionsRepository.A04;
            C22712AqD.A00(writeSuggestionsRepository, c40971Ja0, c40971Ja02, c22712AqD, 1);
            objA04 = writeWithAINetworkService.A04(interfaceC44627Kzl, c40971Ja0, str, c22712AqD);
            obj3 = writeSuggestionsRepository;
            obj2 = c40971Ja0;
            obj = c40971Ja02;
            if (objA04 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj4 = c22712AqD.A03;
            Object obj5 = c22712AqD.A02;
            Object obj6 = c22712AqD.A01;
            C0AX.A01(objA04);
            obj3 = obj6;
            obj2 = obj5;
            obj = obj4;
        }
        return new C36483HVa(2, new C18B(new C22372AkY(obj3, null, 48), (InterfaceC17500kW) objA04), obj, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fd, code lost:
    
        if (r4 != null) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(WriteSuggestionsRepository writeSuggestionsRepository, C40971Ja0 c40971Ja0, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29001Dkr c29001Dkr;
        InterfaceC44198Ksg interfaceC44198Ksg;
        String str;
        WriteSuggestionsRepository writeSuggestionsRepository2 = writeSuggestionsRepository;
        C40971Ja0 c40971Ja02 = c40971Ja0;
        if (C29001Dkr.A00(7, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(writeSuggestionsRepository2, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            interfaceC44198Ksg = c40971Ja02.A02.A01;
            if (interfaceC44198Ksg instanceof C42881KPd) {
                C42881KPd c42881KPd = (C42881KPd) interfaceC44198Ksg;
                str = c42881KPd.A01;
                if (str == null) {
                    AnonymousClass473 anonymousClass473 = writeSuggestionsRepository2.A02;
                    C24750yX.A0G(anonymousClass473, 0);
                    C15490fM c15490fM = (C15490fM) AbstractC36439HSu.A0o(anonymousClass473, C15490fM.class, C43731KkF.A00);
                    String str2 = c42881KPd.A02;
                    str = (String) c15490fM.A00(str2);
                    if (str == null) {
                        EnumC44931LCz enumC44931LCz = EnumC44931LCz.A0U;
                        c29001Dkr.A01 = writeSuggestionsRepository2;
                        c29001Dkr.A02 = c40971Ja02;
                        c29001Dkr.A03 = interfaceC44198Ksg;
                        c29001Dkr.A00 = 2;
                        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                        objA00 = AbstractC42681u7.A00(c29001Dkr, C8RU.A01, new C29026Dlo(enumC44931LCz, writeSuggestionsRepository2, str2, null, 20));
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        str = (String) objA00;
                    }
                }
                AnonymousClass473 anonymousClass4732 = writeSuggestionsRepository2.A02;
                C24750yX.A0G(anonymousClass4732, 0);
                C42881KPd c42881KPd2 = (C42881KPd) interfaceC44198Ksg;
                ((C15490fM) AbstractC36439HSu.A0o(anonymousClass4732, C15490fM.class, C43731KkF.A00)).A01(c42881KPd2.A02, str);
                C40946JZb c40946JZb = new C40946JZb(EnumC39756IuP.A03, new C42881KPd(c42881KPd2.A00, str, null), null, null, null, null);
                String str3 = c40971Ja02.A0A;
                String str4 = c40971Ja02.A06;
                int i3 = c40971Ja02.A00;
                Integer num = c40971Ja02.A05;
                String str5 = c40971Ja02.A0B;
                boolean z = c40971Ja02.A0J;
                C41751Jmw c41751Jmw = c40971Ja02.A04;
                boolean z2 = c40971Ja02.A0H;
                String str6 = c40971Ja02.A07;
                MetaAILoggingParams metaAILoggingParams = c40971Ja02.A01;
                boolean z3 = c40971Ja02.A0D;
                boolean z4 = c40971Ja02.A0E;
                boolean z5 = c40971Ja02.A0G;
                boolean z6 = c40971Ja02.A0F;
                boolean z7 = c40971Ja02.A0L;
                C209539xm c209539xm = c40971Ja02.A03;
                List list = c40971Ja02.A0C;
                return new C40971Ja0(metaAILoggingParams, c40946JZb, c209539xm, c41751Jmw, num, str3, str4, str5, str6, c40971Ja02.A08, c40971Ja02.A09, list, i3, z, z2, z3, z4, z5, z6, z7, c40971Ja02.A0I, c40971Ja02.A0K);
            }
            return null;
        }
        if (i2 == 1) {
            Collection collection = (Collection) c29001Dkr.A06;
            Iterator it = (Iterator) c29001Dkr.A05;
            Collection collection2 = (Collection) c29001Dkr.A04;
            Object obj = c29001Dkr.A03;
            Object obj2 = c29001Dkr.A02;
            Object obj3 = c29001Dkr.A01;
            C0AX.A01(objA00);
            do {
                if (objA00 == null) {
                    objA00 = "";
                }
                collection.add(objA00);
                collection = collection2;
                if (!it.hasNext()) {
                    throw AnonymousClass001.A0R("getMediaType");
                }
                String strA0h = AnonymousClass001.A0h(it);
                EnumC44931LCz enumC44931LCz2 = EnumC44931LCz.A0R;
                c29001Dkr.A01 = obj3;
                c29001Dkr.A02 = obj2;
                c29001Dkr.A03 = obj;
                c29001Dkr.A04 = collection2;
                c29001Dkr.A05 = it;
                c29001Dkr.A06 = collection2;
                c29001Dkr.A00 = 1;
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                objA00 = AbstractC42681u7.A00(c29001Dkr, C8RU.A01, new C29026Dlo(enumC44931LCz2, obj3, strA0h, null, 20));
            } while (objA00 != c0ay);
            return c0ay;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                C0AX.A01(objA00);
                if (objA00 != null) {
                    throw AnonymousClass001.A0R("getStoryReference");
                }
            } else {
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                if (objA00 != null) {
                    throw AnonymousClass001.A0R("getMediaUrl");
                }
            }
            return null;
        }
        interfaceC44198Ksg = (InterfaceC44198Ksg) c29001Dkr.A03;
        c40971Ja02 = (C40971Ja0) c29001Dkr.A02;
        writeSuggestionsRepository2 = (WriteSuggestionsRepository) c29001Dkr.A01;
        C0AX.A01(objA00);
        str = (String) objA00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x016a, code lost:
    
        if (r9 == r7) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d5  */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC44627Kzl interfaceC44627Kzl, C40971Ja0 c40971Ja0, String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29008Dky c29008Dky;
        WriteSuggestionsRepository writeSuggestionsRepository;
        C40971Ja0 c40971Ja02;
        ?? A1R;
        String strA0t;
        List list;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        InterfaceC44770L5a interfaceC44770L5a;
        C40971Ja0 c40971Ja03 = c40971Ja0;
        String str2 = str;
        if (C29008Dky.A02(28, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 28);
            }
        }
        Object objA01 = c29008Dky.A05;
        Object obj = C0AY.A02;
        int i2 = c29008Dky.A00;
        boolean booleanValue = true;
        if (i2 == 0) {
            C0AX.A01(objA01);
            this.A03.A07();
            c29008Dky.A01 = this;
            c29008Dky.A02 = c40971Ja03;
            c29008Dky.A03 = str2;
            c29008Dky.A04 = interfaceC44627Kzl;
            c29008Dky.A00 = 1;
            objA01 = A01(this, c40971Ja03, c29008Dky);
            if (objA01 != obj) {
                writeSuggestionsRepository = this;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            c40971Ja02 = (C40971Ja0) c29008Dky.A02;
            writeSuggestionsRepository = (WriteSuggestionsRepository) c29008Dky.A01;
            C0AX.A01(objA01);
            Object objA18 = (JGU) objA01;
            if (objA18 instanceof C25860CHg) {
                Object obj2 = (InterfaceC44771L5b) ((HT4) ((InterfaceC44772L5c) ((C25860CHg) objA18).A00)).A0L(1480210618, C38250IDj.class, 1687372204);
                String strA1J = (obj2 == null || (interfaceC44770L5a = (InterfaceC44770L5a) AbstractC36439HSu.A0P((HT4) obj2, C38249IDi.class, -36217578)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44770L5a);
                C42017Jtt c42017Jtt = writeSuggestionsRepository.A03;
                if (obj2 != null) {
                    C42017Jtt.A02(c42017Jtt, "query_end");
                    HT4 ht4 = (HT4) obj2;
                    String strA0t5 = ht4.A0t(1387593311);
                    String str3 = XplatRemoteAsset.UNKNOWN;
                    if (strA0t5 == null) {
                        strA0t5 = XplatRemoteAsset.UNKNOWN;
                    }
                    C42017Jtt.A04(c42017Jtt, TraceFieldType.RequestID, strA0t5);
                    String strA0t6 = ht4.A0t(762863301);
                    if (strA0t6 == null) {
                        strA0t6 = XplatRemoteAsset.UNKNOWN;
                    }
                    C42017Jtt.A04(c42017Jtt, "response_id", strA0t6);
                    C42017Jtt.A02(c42017Jtt, "query_first_chunk_received");
                    String strA0t7 = ht4.A0t(-1938755376);
                    if (strA0t7 != null) {
                        C42017Jtt.A04(c42017Jtt, "error_message", strA0t7);
                        C42017Jtt.A00(c42017Jtt);
                        C42017Jtt.A05(c42017Jtt, "error_message", strA0t7);
                        C42017Jtt.A01(c42017Jtt);
                    }
                    C42017Jtt.A03(c42017Jtt, "query_end");
                    String strA0t8 = ht4.A0t(1387593311);
                    if (strA0t8 == null) {
                        strA0t8 = XplatRemoteAsset.UNKNOWN;
                    }
                    C42017Jtt.A05(c42017Jtt, TraceFieldType.RequestID, strA0t8);
                    String strA0t9 = ht4.A0t(762863301);
                    if (strA0t9 != null) {
                        str3 = strA0t9;
                    }
                    C42017Jtt.A05(c42017Jtt, "response_id", str3);
                    C42017Jtt.A03(c42017Jtt, "query_first_chunk_received");
                    Object obj3 = (L5Z) ht4.A0L(-340323263, C38248IDh.class, -840592454);
                    if (obj3 == null || AbstractC93764aE.A0R((HT4) obj3, -1525319953).isEmpty()) {
                        c42017Jtt.A06();
                    }
                    Object obj4 = (L5Z) ht4.A0L(-340323263, C38248IDh.class, -840592454);
                    if (obj4 != null) {
                        ImmutableList immutableListA0R = AbstractC93764aE.A0R((HT4) obj4, -1525319953);
                        A1R = AnonymousClass177.A1R(immutableListA0R);
                        Iterator<E> it = immutableListA0R.iterator();
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            C24750yX.A0F(str4);
                            A1R.add(new JZ7(str4, strA1J, false));
                        }
                    } else {
                        A1R = C17700kr.A00;
                        if (obj2 == null) {
                            strA0t = null;
                            list = A1R;
                        }
                        C41746Jmr c41746Jmr = new C41746Jmr(strA0t, booleanValue);
                        if (obj2 == null) {
                            HT4 ht42 = (HT4) obj2;
                            strA0t2 = ht42.A0t(1387593311);
                            strA0t3 = ht42.A0t(762863301);
                            strA0t4 = ht42.A0t(1270488759);
                        } else {
                            strA0t2 = null;
                            strA0t3 = null;
                            strA0t4 = null;
                        }
                        InterfaceC44198Ksg interfaceC44198Ksg = c40971Ja02 == null ? c40971Ja02.A02.A01 : null;
                        String str5 = interfaceC44198Ksg instanceof C42881KPd ? ((C42881KPd) interfaceC44198Ksg).A02 : null;
                        C24750yX.A0G(list, 1);
                        C40947JZc c40947JZc = new C40947JZc();
                        c40947JZc.A05 = list;
                        c40947JZc.A00 = c41746Jmr;
                        c40947JZc.A02 = strA0t2;
                        c40947JZc.A03 = strA0t3;
                        c40947JZc.A04 = strA0t4;
                        c40947JZc.A01 = str5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objA18 = AbstractC36435HSq.A18(c40947JZc);
                    }
                    HT4 ht43 = (HT4) obj2;
                    strA0t = ht43.A0t(-1938755376);
                    booleanValue = ht43.getBooleanValue(373877113);
                    list = A1R;
                    C41746Jmr c41746Jmr2 = new C41746Jmr(strA0t, booleanValue);
                    if (obj2 == null) {
                    }
                    if (c40971Ja02 == null) {
                    }
                    if (interfaceC44198Ksg instanceof C42881KPd) {
                    }
                    C24750yX.A0G(list, 1);
                    C40947JZc c40947JZc2 = new C40947JZc();
                    c40947JZc2.A05 = list;
                    c40947JZc2.A00 = c41746Jmr2;
                    c40947JZc2.A02 = strA0t2;
                    c40947JZc2.A03 = strA0t3;
                    c40947JZc2.A04 = strA0t4;
                    c40947JZc2.A01 = str5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA18 = AbstractC36435HSq.A18(c40947JZc2);
                }
            } else if (!(objA18 instanceof C39433Iox)) {
                throw C18N.A16();
            }
            if (objA18 instanceof C25860CHg) {
                return ((C25860CHg) objA18).A00;
            }
            if (!(objA18 instanceof C39433Iox)) {
                throw C18N.A16();
            }
            C17700kr c17700kr = C17700kr.A00;
            C41746Jmr c41746Jmr3 = new C41746Jmr(null, true);
            C24750yX.A0G(c17700kr, 1);
            C40947JZc c40947JZc3 = new C40947JZc();
            c40947JZc3.A05 = c17700kr;
            c40947JZc3.A00 = c41746Jmr3;
            c40947JZc3.A02 = null;
            c40947JZc3.A03 = null;
            c40947JZc3.A04 = null;
            c40947JZc3.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40947JZc3;
        }
        interfaceC44627Kzl = (InterfaceC44627Kzl) c29008Dky.A04;
        str2 = (String) c29008Dky.A03;
        c40971Ja03 = (C40971Ja0) c29008Dky.A02;
        writeSuggestionsRepository = (WriteSuggestionsRepository) c29008Dky.A01;
        C0AX.A01(objA01);
        c40971Ja02 = (C40971Ja0) objA01;
        WriteWithAINetworkService writeWithAINetworkService = writeSuggestionsRepository.A04;
        if (c40971Ja02 != null) {
            c40971Ja03 = c40971Ja02;
        }
        c29008Dky.A01 = writeSuggestionsRepository;
        c29008Dky.A02 = c40971Ja02;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        c29008Dky.A00 = 2;
        objA01 = writeWithAINetworkService.A03(interfaceC44627Kzl, c40971Ja03, str2, c29008Dky);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009f, code lost:
    
        if (r12 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC44627Kzl interfaceC44627Kzl, C40971Ja0 c40971Ja0, String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29008Dky c29008Dky;
        WriteSuggestionsRepository writeSuggestionsRepository;
        Object obj;
        InterfaceC17500kW interfaceC17500kW;
        Object obj2;
        Object obj3;
        C40971Ja0 c40971Ja02 = c40971Ja0;
        String str2 = str;
        InterfaceC44627Kzl interfaceC44627Kzl2 = interfaceC44627Kzl;
        if (C29008Dky.A02(29, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 29);
            }
        }
        Object objA01 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c29008Dky.A01 = this;
            C29008Dky.A00(c40971Ja02, str2, interfaceC44627Kzl2, c29008Dky, 1);
            objA01 = A01(this, c40971Ja02, c29008Dky);
            if (objA01 != c0ay) {
                writeSuggestionsRepository = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Object obj4 = c29008Dky.A01;
                C0AX.A01(objA01);
                obj = obj4;
                interfaceC17500kW = (InterfaceC17500kW) objA01;
                obj2 = obj;
                return AbstractC22355AkG.A0c(new C36564HYr(obj2, null, 35), new AnonymousClass189(new C29056DmN(obj2, null, 18), new C18B(new C43329KdW(obj2, null, 48), new AnonymousClass189((Function2) new C43329KdW(obj2, null, 47), interfaceC17500kW, 1), 0), 0));
            }
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            Object obj5 = c29008Dky.A01;
            C0AX.A01(objA01);
            obj3 = obj5;
            interfaceC17500kW = (InterfaceC17500kW) objA01;
            obj2 = obj3;
            return AbstractC22355AkG.A0c(new C36564HYr(obj2, null, 35), new AnonymousClass189(new C29056DmN(obj2, null, 18), new C18B(new C43329KdW(obj2, null, 48), new AnonymousClass189((Function2) new C43329KdW(obj2, null, 47), interfaceC17500kW, 1), 0), 0));
        }
        interfaceC44627Kzl2 = (InterfaceC44627Kzl) c29008Dky.A04;
        str2 = (String) c29008Dky.A03;
        c40971Ja02 = (C40971Ja0) c29008Dky.A02;
        WriteSuggestionsRepository writeSuggestionsRepository2 = (WriteSuggestionsRepository) c29008Dky.A01;
        C0AX.A01(objA01);
        writeSuggestionsRepository = writeSuggestionsRepository2;
        C40971Ja0 c40971Ja03 = (C40971Ja0) objA01;
        boolean z = c40971Ja02.A0L;
        c29008Dky.A01 = writeSuggestionsRepository;
        c29008Dky.A02 = null;
        c29008Dky.A03 = null;
        c29008Dky.A04 = null;
        if (!z) {
            c29008Dky.A00 = 3;
            WriteWithAINetworkService writeWithAINetworkService = writeSuggestionsRepository.A04;
            C24750yX.A0G(str2, 1);
            C24750yX.A0G(interfaceC44627Kzl2, 2);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C06T c06tA02 = null;
            C40946JZb c40946JZb = c40971Ja02.A02;
            C58472je c58472jeA00 = WriteWithAINetworkService.A00(interfaceC44627Kzl2, c40946JZb);
            if (c58472jeA00 != null) {
                c06tA02 = anonymousClass067.A02();
                AbstractC36436HSr.A1J(c06tA02, c58472jeA00, "context");
            }
            String str3 = c40946JZb.A02;
            if (c06tA02 == null) {
                c06tA02 = anonymousClass067.A02();
            }
            C06T.A00(c06tA02, str3, "initial_content");
            InterfaceC44627Kzl.A00(c06tA02, interfaceC44627Kzl2, c40971Ja02, Integer.valueOf(c40971Ja02.A00), str2);
            try {
                Object objA0s = AbstractC36438HSt.A0s(C41076Jbl.class);
                C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAISuggestionsStreamMutation.BuilderForInput");
                C42475K8z c42475K8z = (C42475K8z) objA0s;
                GraphQlQueryParamSet.A00(c06tA02, c42475K8z.A01, "input");
                C99824lL c99824lLA00 = C42475K8z.A00(c42475K8z);
                c99824lLA00.setMaxToleratedCacheAgeMs(0L);
                if (c40971Ja02.A0I) {
                    c99824lLA00.setOverrideRequestURL(EnumC84823wx.A03);
                }
                objA01 = new C36483HVa(3, new C18B(new C22372AkY(writeSuggestionsRepository, null, 49), new C36447HTf(AbstractC41827JoK.A02(writeWithAINetworkService.A02, c99824lLA00), 19)), c40971Ja03, c40971Ja02);
                obj3 = writeSuggestionsRepository;
                interfaceC17500kW = (InterfaceC17500kW) objA01;
                obj2 = obj3;
                return AbstractC22355AkG.A0c(new C36564HYr(obj2, null, 35), new AnonymousClass189(new C29056DmN(obj2, null, 18), new C18B(new C43329KdW(obj2, null, 48), new AnonymousClass189((Function2) new C43329KdW(obj2, null, 47), interfaceC17500kW, 1), 0), 0));
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        }
        c29008Dky.A00 = 2;
        objA01 = A00(writeSuggestionsRepository, interfaceC44627Kzl2, c40971Ja02, c40971Ja03, str2, c29008Dky);
        obj = writeSuggestionsRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(C40971Ja0 c40971Ja0, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        if (C43308Kcq.A04(38, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 38);
            }
        }
        Object objA05 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA05);
            WriteWithAINetworkService writeWithAINetworkService = this.A04;
            c43308KcqA02.A00 = 1;
            objA05 = writeWithAINetworkService.A05(c40971Ja0, c43308KcqA02);
            if (objA05 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA05);
        }
        Object objA18 = (JGU) objA05;
        if (objA18 instanceof C25860CHg) {
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) ((InterfaceC44792L5w) ((C25860CHg) objA18).A00), IE3.class, -1570174326, -2055639974);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
            Iterator<E> it = immutableListA0x.iterator();
            while (it.hasNext()) {
                HT4 ht4 = (HT4) ((InterfaceC44791L5v) it.next());
                String strA0u = AbstractC36438HSt.A0u(ht4, 1634460456);
                String strA0t = ht4.A0t(-2010537344);
                String strA0t2 = ht4.A0t(1396823958);
                EnumC39756IuP enumC39756IuP = EnumC39756IuP.A03;
                KPZ kpz = new KPZ();
                kpz.A03 = strA0u;
                kpz.A01 = strA0t;
                kpz.A02 = strA0t2;
                kpz.A00 = enumC39756IuP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(kpz);
            }
            C40922JYb c40922JYb = new C40922JYb();
            c40922JYb.A00 = arrayListA1R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA18 = AbstractC36435HSq.A18(c40922JYb);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        C40922JYb c40922JYb2 = new C40922JYb();
        c40922JYb2.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40922JYb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29008Dky c29008Dky;
        WriteSuggestionsRepository writeSuggestionsRepository;
        C40971Ja0 c40971Ja0 = null;
        Object obj = null;
        InterfaceC44627Kzl interfaceC44627Kzl = null;
        if (C29008Dky.A02(30, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 30);
            }
        }
        Object objA01 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c29008Dky.A01 = this;
            c29008Dky.A02 = null;
            c29008Dky.A03 = null;
            c29008Dky.A04 = null;
            c29008Dky.A00 = 1;
            objA01 = A01(this, null, c29008Dky);
            if (objA01 == c0ay) {
                return c0ay;
            }
            writeSuggestionsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            interfaceC44627Kzl = (InterfaceC44627Kzl) c29008Dky.A04;
            obj = c29008Dky.A03;
            c40971Ja0 = (C40971Ja0) c29008Dky.A02;
            writeSuggestionsRepository = (WriteSuggestionsRepository) c29008Dky.A01;
            C0AX.A01(objA01);
        }
        WriteWithAINetworkService writeWithAINetworkService = writeSuggestionsRepository.A04;
        C24750yX.A0G(c40971Ja0, 0);
        C24750yX.A0H(obj, 1, interfaceC44627Kzl);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = null;
        C40946JZb c40946JZb = c40971Ja0.A02;
        C58472je c58472jeA00 = WriteWithAINetworkService.A00(interfaceC44627Kzl, c40946JZb);
        if (c58472jeA00 != null) {
            c06tA02 = anonymousClass067.A02();
            AbstractC36436HSr.A1J(c06tA02, c58472jeA00, "context");
        }
        String str = c40946JZb.A02;
        if (c06tA02 == null) {
            c06tA02 = anonymousClass067.A02();
        }
        C06T.A00(c06tA02, str, "initial_content");
        InterfaceC44627Kzl.A00(c06tA02, interfaceC44627Kzl, c40971Ja0, Integer.valueOf(c40971Ja0.A00), obj);
        try {
            Object objA0s = AbstractC36438HSt.A0s(C41077Jbm.class);
            C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAISuggestionsWithTentativeResultsStreamMutation.BuilderForInput");
            K90 k90 = (K90) objA0s;
            GraphQlQueryParamSet.A00(c06tA02, k90.A01, "input");
            C99824lL c99824lLA00 = K90.A00(k90);
            c99824lLA00.setMaxToleratedCacheAgeMs(0L);
            if (c40971Ja0.A0I) {
                c99824lLA00.setOverrideRequestURL(EnumC84823wx.A03);
            }
            return new AnonymousClass189((Function2) new C36564HYr(writeSuggestionsRepository, null, 36), (InterfaceC17500kW) new AnonymousClass189(new C29056DmN(writeSuggestionsRepository, null, 19), new C18B(new C43328KdV(writeSuggestionsRepository, null, 0), new AnonymousClass189((Function2) new C43329KdW(writeSuggestionsRepository, null, 49), (InterfaceC17500kW) new C36483HVa(4, new C18B(new HZG(writeSuggestionsRepository, null), new C36447HTf(AbstractC41827JoK.A02(writeWithAINetworkService.A02, c99824lLA00), 21)), objA01, c40971Ja0), 1), 0), 0), 4);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
