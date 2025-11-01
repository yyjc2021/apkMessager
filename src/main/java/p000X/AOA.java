package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AOA implements Function {

    /* renamed from: $t */
    public final int f825$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public AOA(int i, Object obj, Object obj2, Object obj3) {
        this.f825$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    public static final int A00(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1685223282) {
            if (iHashCode == -843422361 && str.equals("IN_THREAD_BANNER")) {
                return 0;
            }
        } else if (str.equals("COMPOSER_BLOCK")) {
            return 1;
        }
        C18960nH.A0P("ProactiveWarningNetworkDataParser", "GraphQL proactive warning style %s is unknown", str);
        return -1;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        String strA0k;
        Object obj2;
        HT4 ht4;
        String strA0k2;
        String strA0k3;
        String strA0m;
        int iA00;
        String strA0k4;
        String strA0u;
        String str;
        HT4 ht4A0J;
        String strA0k5;
        HT4 ht4A0J2;
        String strA0k6;
        MediaResource mediaResource;
        switch (this.f825$t) {
            case 0:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                C82g c82g = (C82g) this.A00;
                C82h c82h = (C82h) this.A01;
                synchronized (c82g) {
                    C141526ji c141526ji = c82g.A0B;
                    if (c141526ji != null && graphQLResult != null) {
                        EnumC113315Th enumC113315Th = c82h.A02;
                        if (enumC113315Th == EnumC113315Th.A0H) {
                            synchronized (c141526ji) {
                                if (C141526ji.A00(c141526ji) && !c141526ji.A00) {
                                    c141526ji.A00 = true;
                                    c141526ji.A06.A00(graphQLResult, C82e.A02);
                                }
                            }
                        } else if (enumC113315Th == EnumC113315Th.A0I) {
                            synchronized (c141526ji) {
                                if (C141526ji.A00(c141526ji) && !c141526ji.A01) {
                                    c141526ji.A01 = true;
                                    c141526ji.A06.A00(graphQLResult, C82e.A03);
                                }
                            }
                        }
                    }
                }
                if (graphQLResult != null && (obj2 = ((AbstractC1519679d) graphQLResult).A03) != null) {
                    C273418w.A0G(((C201199ge) this.A02).A05);
                    if (obj2 instanceof C194379Fd) {
                        HT4 ht42 = (HT4) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((HT4) obj2, C194369Fc.class, -754814753, -634702998));
                        if (ht42 != null) {
                            SXP sxp = SXP.A01;
                            if (ht42.A0h(sxp, 50511102) != null && ht42.A0L(-2060497896, C194349Fa.class, 1456241305) != null && ht42.A0Q(C194359Fb.class, -1533078445) != null && ht42.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerProactiveWarningStyle", 1924795214) != null && ht42.A0L(947624312, C9FZ.class, -121656581) != null) {
                                strA0k2 = null;
                                strA0k3 = null;
                                String strA0v = ht42.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerProactiveWarningStyle", 1924795214);
                                if (strA0v == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                iA00 = A00(strA0v);
                                HT4 ht43 = (HT4) ht42.A0Q(C194359Fb.class, -1533078445);
                                strA0k = ht43 != null ? ht43.A0k() : null;
                                if (strA0k == null) {
                                    strA0k = "";
                                }
                                HT4 ht4A0J3 = C18N.A0J(ht42, C194349Fa.class, -2060497896, 1456241305);
                                if (ht4A0J3 == null || (strA0k4 = ht4A0J3.A0k()) == null) {
                                    strA0k4 = "";
                                }
                                strA0u = AbstractC93754aD.A0u(Locale.US, String.valueOf(ht42.A0h(sxp, 50511102)));
                                HT4 ht4A0J4 = C18N.A0J(ht42, C9FZ.class, 947624312, -121656581);
                                if (ht4A0J4 == null || (strA0m = ht4A0J4.A0m()) == null) {
                                    strA0m = "";
                                }
                                String strA0t = ht42.A0t(870073906);
                                str = strA0t != null ? strA0t : "";
                                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht42, C9FY.class, 241352577, 137061831);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Iterator<E> it = immutableListA0x.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    HT4 ht44 = (HT4) next;
                                    if (ht44 != null && (ht4A0J2 = C18N.A0J(ht44, C9FX.class, 102727412, 1537751779)) != null && (strA0k6 = ht4A0J2.A0k()) != null && strA0k6.length() != 0) {
                                        arrayListA0t.add(next);
                                    }
                                }
                                Iterator it2 = arrayListA0t.iterator();
                                while (it2.hasNext()) {
                                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                    String strA0v2 = ht4A0V.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(24), -1759391705);
                                    if (C24750yX.areEqual(strA0v2, "PRIMARY")) {
                                        HT4 ht4A0J5 = C18N.A0J(ht4A0V, C9FX.class, 102727412, 1537751779);
                                        if (ht4A0J5 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        strA0k2 = ht4A0J5.A0k();
                                    } else if (C24750yX.areEqual(strA0v2, "SECONDARY")) {
                                        HT4 ht4A0J6 = C18N.A0J(ht4A0V, C9FX.class, 102727412, 1537751779);
                                        if (ht4A0J6 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        strA0k3 = ht4A0J6.A0k();
                                    } else {
                                        continue;
                                    }
                                }
                                return new ProactiveWarningInfo(strA0u, str, strA0k2, strA0m, strA0k3, strA0k4, strA0k, iA00);
                            }
                        }
                    } else if ((obj2 instanceof C9FW) && (ht4 = (HT4) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x((HT4) obj2, C9FV.class, -2066676923, -853509036))) != null) {
                        SXP sxp2 = SXP.A01;
                        if (ht4.A0h(sxp2, 50511102) != null && ht4.A0L(-2060497896, C9FT.class, 1141017779) != null && ht4.A0Q(C9FU.class, 1995960943) != null && ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerProactiveWarningStyle", 1924795214) != null) {
                            strA0k2 = null;
                            strA0k3 = null;
                            strA0m = "";
                            String strA0v3 = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerProactiveWarningStyle", 1924795214);
                            if (strA0v3 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            iA00 = A00(strA0v3);
                            HT4 ht45 = (HT4) ht4.A0Q(C9FU.class, 1995960943);
                            strA0k = ht45 != null ? ht45.A0k() : null;
                            if (strA0k == null) {
                                strA0k = "";
                            }
                            HT4 ht4A0J7 = C18N.A0J(ht4, C9FT.class, -2060497896, 1141017779);
                            if (ht4A0J7 == null || (strA0k4 = ht4A0J7.A0k()) == null) {
                                strA0k4 = "";
                            }
                            strA0u = AbstractC93754aD.A0u(Locale.US, String.valueOf(ht4.A0h(sxp2, 50511102)));
                            String strA0t2 = ht4.A0t(870073906);
                            str = strA0t2 != null ? strA0t2 : "";
                            ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4, C9FS.class, 241352577, 759194262);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            Iterator<E> it3 = immutableListA0x2.iterator();
                            while (it3.hasNext()) {
                                Object next2 = it3.next();
                                HT4 ht46 = (HT4) next2;
                                if (ht46 != null && (ht4A0J = C18N.A0J(ht46, C9FR.class, 102727412, -1589088517)) != null && (strA0k5 = ht4A0J.A0k()) != null && strA0k5.length() != 0) {
                                    arrayListA0t2.add(next2);
                                }
                            }
                            Iterator it4 = arrayListA0t2.iterator();
                            while (it4.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                                String strA0v4 = ht4A0V2.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(24), -1759391705);
                                if (C24750yX.areEqual(strA0v4, "PRIMARY")) {
                                    HT4 ht4A0J8 = C18N.A0J(ht4A0V2, C9FR.class, 102727412, -1589088517);
                                    if (ht4A0J8 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    strA0k2 = ht4A0J8.A0k();
                                } else if (C24750yX.areEqual(strA0v4, "SECONDARY")) {
                                    HT4 ht4A0J9 = C18N.A0J(ht4A0V2, C9FR.class, 102727412, -1589088517);
                                    if (ht4A0J9 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    strA0k3 = ht4A0J9.A0k();
                                } else {
                                    continue;
                                }
                            }
                            return new ProactiveWarningInfo(strA0u, str, strA0k2, strA0m, strA0k3, strA0k4, strA0k, iA00);
                        }
                    }
                }
                return strA0k;
            case 1:
                if (obj == null) {
                    return this.A02;
                }
                ((C177928Xo) this.A00).A02.Cju(this.A01, obj);
                return obj;
            case 2:
                OperationResult operationResult = (OperationResult) obj;
                MediaResource mediaResource2 = (MediaResource) operationResult.A0A();
                boolean z = operationResult.success;
                C117475fc c117475fc = (C117475fc) this.A00;
                GDM gdm = (GDM) c117475fc.A06.get();
                if (z) {
                    mediaResource = (MediaResource) this.A01;
                    gdm.A00(mediaResource.A10);
                } else {
                    String str2 = operationResult.errorDescription;
                    mediaResource = (MediaResource) this.A01;
                    gdm.A02(str2, mediaResource.A10);
                }
                strA0k = null;
                if (mediaResource2 != null) {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    arrayListA0t3.add(String.valueOf(mediaResource.A04));
                    arrayListA0t3.add(String.valueOf(mediaResource.A00));
                    arrayListA0t3.add(String.valueOf(mediaResource2.A04));
                    arrayListA0t3.add(String.valueOf(mediaResource2.A00));
                    arrayListA0t3.add(String.valueOf(mediaResource.A08));
                    arrayListA0t3.add(String.valueOf(mediaResource.A07));
                    Object obj3 = this.A02;
                    Integer num = C0RG.A00;
                    C117255fF c117255fF = c117475fc.A0F;
                    if (obj3 == num) {
                        c117255fF.A01(mediaResource, mediaResource2);
                        return null;
                    }
                    InterfaceC50553OYf interfaceC50553OYf = c117255fF.A01;
                    synchronized (interfaceC50553OYf) {
                        GLD gldA00 = GLD.A00(mediaResource);
                        C7QA c7qa = new C7QA();
                        c7qa.A00 = mediaResource2;
                        c7qa.A01 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC50553OYf.Cju(gldA00, c7qa);
                    }
                    return null;
                }
                return strA0k;
            default:
                InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
                strA0k = null;
                if (interfaceC22266Aim != null) {
                    ((C8LA) interfaceC22266Aim).A00.A7G(AnonymousClass001.A0v((Collection) this.A01));
                    C24750yX.A0C(C1FJ.A01);
                }
                return strA0k;
        }
    }
}
