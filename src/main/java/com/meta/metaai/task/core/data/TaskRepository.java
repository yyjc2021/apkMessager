package com.meta.metaai.task.core.data;

import android.content.Context;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.task.service.TaskNetworkService;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import p000X.AbstractC18140lj;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40508JHb;
import p000X.AbstractC40509JHc;
import p000X.AbstractC40510JHd;
import p000X.AbstractC40511JHe;
import p000X.AbstractC40512JHf;
import p000X.AbstractC40513JHg;
import p000X.AbstractC40514JHh;
import p000X.AbstractC40515JHi;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18M;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C28997Dkn;
import p000X.C39433Iox;
import p000X.C40945JZa;
import p000X.C42465K8p;
import p000X.C42466K8q;
import p000X.C42467K8r;
import p000X.C42472K8w;
import p000X.C43308Kcq;
import p000X.C4JT;
import p000X.C50307OLc;
import p000X.CKR;
import p000X.ECI;
import p000X.EnumC39752IuL;
import p000X.EnumC39894Iwd;
import p000X.EnumC40010IyZ;
import p000X.HT4;
import p000X.ID7;
import p000X.ID8;
import p000X.IDB;
import p000X.IDD;
import p000X.IDF;
import p000X.IDH;
import p000X.IDI;
import p000X.IDK;
import p000X.IDL;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44769L4z;
import p000X.J9Z;
import p000X.JGU;
import p000X.K87;
import p000X.K8A;
import p000X.K8B;
import p000X.K8C;
import p000X.L50;
import p000X.L51;
import p000X.L52;
import p000X.L53;
import p000X.L54;
import p000X.L55;
import p000X.L56;
import p000X.L57;
import p000X.L58;
import p000X.L59;
import p000X.L5A;
import p000X.L5B;
import p000X.L5C;
import p000X.L5D;
import p000X.L5E;
import p000X.L5F;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class TaskRepository {
    public Context A00;
    public AnonymousClass473 A01;
    public TaskNetworkService A02;

    public static final EnumC39894Iwd A00(EnumC40010IyZ enumC40010IyZ) {
        if (enumC40010IyZ != null) {
            int iOrdinal = enumC40010IyZ.ordinal();
            if (iOrdinal == 2) {
                return EnumC39894Iwd.A03;
            }
            if (iOrdinal == 1) {
                return EnumC39894Iwd.A02;
            }
            if (iOrdinal == 6) {
                return EnumC39894Iwd.A06;
            }
            if (iOrdinal == 3) {
                return EnumC39894Iwd.A04;
            }
        }
        return EnumC39894Iwd.A05;
    }

    public static final String A01() {
        String id = TimeZone.getDefault().getID();
        C24750yX.A0C(id);
        return AbstractC93754aD.A0t(AbstractC22352AkD.A0y("-(?=[A-Za-z])").A01(AbstractC22352AkD.A0y("-(?=\\d)").A01(AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(id, "/", "_"), "+", "_P"), "_M"), "_"));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(CKR ckr, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object obj;
        Object obj2;
        Object obj3;
        if (C43308Kcq.A04(25, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 25);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            AbstractC93764aE.A0j(1, str, str2, ckr);
            c43308KcqA02.A00 = 1;
            C43308Kcq c43308KcqA022 = C43308Kcq.A02(taskNetworkService, c43308KcqA02, 33);
            Object objA01 = c43308KcqA022.A01;
            int i3 = c43308KcqA022.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                K8C k8cA00 = AbstractC40514JHh.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = k8cA00.A01;
                graphQlQueryParamSet.A06("thread_id", str);
                graphQlQueryParamSet.A06("mid", str2);
                graphQlQueryParamSet.A06("otid", str3);
                int iOrdinal = ckr.ordinal();
                graphQlQueryParamSet.A06("entry_point", iOrdinal != 1 ? iOrdinal != 0 ? null : "ENTITY_DETECTION" : "LONG_PRESS");
                objA01 = C43308Kcq.A01(c4jt, k8cA00.ACR(), c43308KcqA022);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    obj = null;
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            HT4 ht4 = (HT4) ((L5E) ((C25860CHg) objA18).A00);
            Object obj4 = (L5D) ht4.A0L(257911121, IDL.class, 2107456126);
            String strA0k = (obj4 == null || (obj3 = (L5C) ((HT4) obj4).A0L(-1103823350, IDK.class, -13486493)) == null) ? null : ((HT4) obj3).A0k();
            Object obj5 = (L5D) ht4.A0L(257911121, IDL.class, 2107456126);
            String strA0t = (obj5 == null || (obj2 = (L5C) ((HT4) obj5).A0L(-1103823350, IDK.class, -13486493)) == null) ? null : ((HT4) obj2).A0t(-1315712159);
            J9Z j9z = new J9Z();
            j9z.A00 = strA0k;
            j9z.A01 = strA0t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA18 = AbstractC36435HSq.A18(j9z);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (objA18 instanceof C39433Iox) {
            return null;
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(CKR ckr, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object obj;
        Object obj2;
        Object obj3;
        if (C43308Kcq.A04(26, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            C24750yX.A0H(str, 1, ckr);
            c43308KcqA02.A00 = 1;
            C43308Kcq c43308KcqA022 = C43308Kcq.A02(taskNetworkService, c43308KcqA02, 34);
            Object objA01 = c43308KcqA022.A01;
            int i3 = c43308KcqA022.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                K8B k8bA00 = AbstractC40513JHg.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = k8bA00.A01;
                graphQlQueryParamSet.A06("message", str);
                int iOrdinal = ckr.ordinal();
                graphQlQueryParamSet.A06("entry_point", iOrdinal != 1 ? iOrdinal != 0 ? null : "ENTITY_DETECTION" : "LONG_PRESS");
                objA01 = C43308Kcq.A01(c4jt, k8bA00.ACR(), c43308KcqA022);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    obj = null;
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            HT4 ht4 = (HT4) ((L5B) ((C25860CHg) objA18).A00);
            Object obj4 = (L5A) ht4.A0L(257911121, IDI.class, 825024044);
            String strA0k = (obj4 == null || (obj3 = (L59) ((HT4) obj4).A0L(-1104180851, IDH.class, 1778144902)) == null) ? null : ((HT4) obj3).A0k();
            Object obj5 = (L5A) ht4.A0L(257911121, IDI.class, 825024044);
            String strA0t = (obj5 == null || (obj2 = (L59) ((HT4) obj5).A0L(-1104180851, IDH.class, 1778144902)) == null) ? null : ((HT4) obj2).A0t(-1315712159);
            J9Z j9z = new J9Z();
            j9z.A00 = strA0k;
            j9z.A01 = strA0t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA18 = AbstractC36435HSq.A18(j9z);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (objA18 instanceof C39433Iox) {
            return null;
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(C40945JZa c40945JZa, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        InterfaceC44769L4z interfaceC44769L4z;
        if (C43308Kcq.A04(22, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 22);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            String str2 = c40945JZa.A04;
            Date date = c40945JZa.A05;
            EnumC39894Iwd enumC39894Iwd = c40945JZa.A01;
            C24750yX.A0G(str, 2);
            c43308KcqA02.A00 = 1;
            C43308Kcq c43308KcqA022 = C43308Kcq.A02(taskNetworkService, c43308KcqA02, 28);
            Object objA01 = c43308KcqA022.A01;
            int i3 = c43308KcqA022.A00;
            Object obj = null;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                C42465K8p c42465K8pA00 = AbstractC40508JHb.A00();
                String strA00 = TaskNetworkService.A00(enumC39894Iwd);
                GraphQlQueryParamSet graphQlQueryParamSet = c42465K8pA00.A01;
                graphQlQueryParamSet.A06("cadence", strA00);
                graphQlQueryParamSet.A06("prompt", str2);
                graphQlQueryParamSet.A06("thread_id", str);
                graphQlQueryParamSet.A05("unixtime", Integer.valueOf((int) AbstractC93734aB.A07(date.getTime())));
                graphQlQueryParamSet.A06("user_timezone", A01());
                objA01 = C43308Kcq.A01(c4jt, C42465K8p.A00(c42465K8pA00), c43308KcqA022);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                }
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            Object obj2 = (L50) ((HT4) ((L51) ((C25860CHg) objA18).A00)).A0L(699525079, ID8.class, -448490617);
            objA18 = AbstractC36435HSq.A18((obj2 == null || (interfaceC44769L4z = (InterfaceC44769L4z) ((HT4) obj2).A0L(3552645, ID7.class, 2136346359)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44769L4z));
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (objA18 instanceof C39433Iox) {
            return null;
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(C40945JZa c40945JZa, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(24, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            String str = c40945JZa.A04;
            String str2 = c40945JZa.A03;
            Date date = c40945JZa.A05;
            EnumC39894Iwd enumC39894Iwd = c40945JZa.A01;
            c43308KcqA02.A00 = 1;
            C43308Kcq c43308KcqA022 = C43308Kcq.A02(taskNetworkService, c43308KcqA02, 30);
            Object objA01 = c43308KcqA022.A01;
            int i3 = c43308KcqA022.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                C42467K8r c42467K8rA00 = AbstractC40510JHd.A00();
                String strA00 = TaskNetworkService.A00(enumC39894Iwd);
                GraphQlQueryParamSet graphQlQueryParamSet = c42467K8rA00.A01;
                graphQlQueryParamSet.A06("cadence", strA00);
                graphQlQueryParamSet.A06("prompt", str);
                graphQlQueryParamSet.A06("taskId", str2);
                graphQlQueryParamSet.A05("unixtime", Integer.valueOf((int) AbstractC93734aB.A07(date.getTime())));
                graphQlQueryParamSet.A06("user_timezone", A01());
                objA01 = C43308Kcq.A01(c4jt, C42467K8r.A00(c42467K8rA00), c43308KcqA022);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    obj = null;
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA18 = (JGU) objA00;
        if (objA18 instanceof C25860CHg) {
            HT4 ht4 = (HT4) ((L54) ((C25860CHg) objA18).A00);
            Object obj2 = (L53) ht4.A0L(-1171401947, IDB.class, -436045383);
            Boolean boolValueOf = Boolean.valueOf(obj2 != null && ((TreeJNI) obj2).hasFieldValue(-1867169789));
            Object obj3 = (L53) ht4.A0L(-1171401947, IDB.class, -436045383);
            objA18 = AbstractC36435HSq.A18(C18N.A17(boolValueOf, obj3 != null ? ((HT4) obj3).A0t(329868490) : null));
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (objA18 instanceof C39433Iox) {
            return C18N.A17(C18N.A0g(), null);
        }
        throw C18N.A16();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        Object obj;
        if (C28997Dkn.A00(38, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 38);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            Date date = new Date();
            C24750yX.A0G(str, 1);
            AbstractC36439HSu.A1V(this, str, c28997Dkn, 1);
            if (C43308Kcq.A04(31, c28997Dkn)) {
                throw AnonymousClass001.A0R("i2");
            }
            C43308Kcq c43308KcqA02 = C43308Kcq.A02(taskNetworkService, c28997Dkn, 31);
            Object objA01 = c43308KcqA02.A01;
            int i3 = c43308KcqA02.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                K87 k87A00 = AbstractC40511JHe.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = k87A00.A01;
                graphQlQueryParamSet.A06("thread_id", str);
                graphQlQueryParamSet.A05("gmt_offset_seconds", Integer.valueOf((int) AbstractC93734aB.A07(TimeZone.getDefault().getOffset(date.getTime()))));
                objA01 = C43308Kcq.A01(c4jt, k87A00.ACR(), c43308KcqA02);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 != c0ay) {
                    }
                    return c0ay;
                }
                obj = null;
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 != c0ay) {
            }
            return c0ay;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        str = c28997Dkn.A02;
        C0AX.A01(objA00);
        Object objA18 = (JGU) objA00;
        c0ay = null;
        if (objA18 instanceof C25860CHg) {
            ImmutableList immutableListA0c = ((HT4) ((L56) ((C25860CHg) objA18).A00)).A0c(-559012620, IDD.class, 509749831);
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
            Iterator<E> it = immutableListA0c.iterator();
            while (it.hasNext()) {
                HT4 ht4 = (HT4) ((L55) it.next());
                if (ht4.A0m() != null && ht4.A0q() != null && ht4.A0t(1018946139) != null && ht4.A0t(167899322) != null) {
                    String strA0m = ht4.A0m();
                    if (strA0m == null) {
                        strA0m = "";
                    }
                    String strA0q = ht4.A0q();
                    if (strA0q == null) {
                        strA0q = "";
                    }
                    Date dateA14 = ECI.A14(ht4.getIntValue(-1994292436));
                    EnumC39894Iwd enumC39894IwdA00 = A00((EnumC40010IyZ) ht4.A0h(EnumC40010IyZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2116858298));
                    EnumC39752IuL enumC39752IuL = C18M.A00(17).equals(str) ? EnumC39752IuL.A03 : EnumC39752IuL.A02;
                    long time = dateA14.getTime();
                    C40945JZa c40945JZa = new C40945JZa();
                    c40945JZa.A03 = strA0m;
                    c40945JZa.A04 = strA0q;
                    c40945JZa.A05 = dateA14;
                    c40945JZa.A01 = enumC39894IwdA00;
                    c40945JZa.A00 = time;
                    c40945JZa.A02 = enumC39752IuL;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0y.add(c40945JZa);
                }
            }
            objA18 = AbstractC36435HSq.A18(arrayListA0y);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        return c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C50307OLc c50307OLc;
        Object obj;
        C40945JZa c40945JZa;
        if (C50307OLc.A00(3, interfaceC09350Kg)) {
            c50307OLc = (C50307OLc) interfaceC09350Kg;
            int i = c50307OLc.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c50307OLc.A00 = i - Integer.MIN_VALUE;
            } else {
                c50307OLc = new C50307OLc(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c50307OLc.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c50307OLc.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            Date date = new Date();
            C24750yX.A0G(str, 1);
            c50307OLc.A01 = this;
            c50307OLc.A04 = z;
            c50307OLc.A00 = 1;
            if (C43308Kcq.A04(32, c50307OLc)) {
                throw AnonymousClass001.A0R("i2");
            }
            C43308Kcq c43308KcqA02 = C43308Kcq.A02(taskNetworkService, c50307OLc, 32);
            Object objA01 = c43308KcqA02.A01;
            int i3 = c43308KcqA02.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                K8A k8aA00 = AbstractC40512JHf.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = k8aA00.A01;
                graphQlQueryParamSet.A06(AbstractC22351AkC.A00(194), str);
                graphQlQueryParamSet.A05("gmt_offset_seconds", Integer.valueOf((int) AbstractC93734aB.A07(TimeZone.getDefault().getOffset(date.getTime()))));
                objA01 = C43308Kcq.A01(c4jt, k8aA00.ACR(), c43308KcqA02);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 != c0ay) {
                    }
                    return c0ay;
                }
                obj = null;
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 != c0ay) {
            }
            return c0ay;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        z = c50307OLc.A04;
        C0AX.A01(objA00);
        Object objA18 = (JGU) objA00;
        c0ay = null;
        if (objA18 instanceof C25860CHg) {
            Object obj2 = (L57) ((HT4) ((L58) ((C25860CHg) objA18).A00)).A0L(6776916, IDF.class, -2017641806);
            if (obj2 != null) {
                HT4 ht4 = (HT4) obj2;
                if (ht4.A0m() == null || ht4.A0q() == null || ht4.A0t(1018946139) == null || ht4.A0t(167899322) == null) {
                    c40945JZa = null;
                } else {
                    String strA0m = ht4.A0m();
                    if (strA0m == null) {
                        strA0m = "";
                    }
                    String strA0q = ht4.A0q();
                    if (strA0q == null) {
                        strA0q = "";
                    }
                    Date dateA14 = ECI.A14(ht4.getIntValue(-1994292436));
                    EnumC39894Iwd enumC39894IwdA00 = A00((EnumC40010IyZ) ht4.A0h(EnumC40010IyZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2116858298));
                    EnumC39752IuL enumC39752IuL = z ? EnumC39752IuL.A02 : EnumC39752IuL.A03;
                    long time = dateA14.getTime();
                    c40945JZa = new C40945JZa();
                    c40945JZa.A03 = strA0m;
                    c40945JZa.A04 = strA0q;
                    c40945JZa.A05 = dateA14;
                    c40945JZa.A01 = enumC39894IwdA00;
                    c40945JZa.A00 = time;
                    c40945JZa.A02 = enumC39752IuL;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                objA18 = AbstractC36435HSq.A18(c40945JZa);
            }
            return c0ay;
        }
        if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return ((C25860CHg) objA18).A00;
        }
        if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        return c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(23, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 23);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            C24750yX.A0G(list, 1);
            c43308KcqA02.A00 = 1;
            C43308Kcq c43308KcqA022 = C43308Kcq.A02(taskNetworkService, c43308KcqA02, 29);
            Object objA01 = c43308KcqA022.A01;
            int i3 = c43308KcqA022.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                C42466K8q c42466K8qA00 = AbstractC40509JHc.A00();
                c42466K8qA00.A01.A07("task_ids", C18N.A0d(list));
                objA01 = C43308Kcq.A01(c4jt, C42466K8q.A00(c42466K8qA00), c43308KcqA022);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    obj = null;
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA0U = (JGU) objA00;
        if (objA0U instanceof C25860CHg) {
            objA0U = AbstractC36440HSv.A0U(((TreeJNI) ((L52) ((C25860CHg) objA0U).A00)).hasFieldValue(1306184286));
        } else if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA0U instanceof C25860CHg) {
            return ((C25860CHg) objA0U).A00;
        }
        if (objA0U instanceof C39433Iox) {
            return C18N.A0g();
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308KcqA02;
        Object obj;
        if (C43308Kcq.A04(27, interfaceC09350Kg)) {
            c43308KcqA02 = (C43308Kcq) interfaceC09350Kg;
            int i = c43308KcqA02.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308KcqA02.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308KcqA02 = C43308Kcq.A02(this, interfaceC09350Kg, 27);
            }
        }
        Object objA00 = c43308KcqA02.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c43308KcqA02.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            TaskNetworkService taskNetworkService = this.A02;
            C24750yX.A0G(list, 1);
            c43308KcqA02.A00 = 1;
            C43308Kcq c43308KcqA022 = C43308Kcq.A02(taskNetworkService, c43308KcqA02, 35);
            Object objA01 = c43308KcqA022.A01;
            int i3 = c43308KcqA022.A00;
            if (i3 == 0) {
                C0AX.A01(objA01);
                C4JT c4jt = taskNetworkService.A01;
                C42472K8w c42472K8wA00 = AbstractC40515JHi.A00();
                c42472K8wA00.A01.A07("task_ids", C18N.A0d(list));
                objA01 = C43308Kcq.A01(c4jt, C42472K8w.A00(c42472K8wA00), c43308KcqA022);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C25860CHg) {
                Object objA012 = JGU.A01(jgu);
                if (objA012 != null) {
                    objA00 = AbstractC36435HSq.A18(objA012);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    obj = null;
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                obj = ((C39433Iox) jgu).A00;
            }
            objA00 = C39433Iox.A00(obj);
            if (objA00 == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object objA0U = (JGU) objA00;
        if (objA0U instanceof C25860CHg) {
            objA0U = AbstractC36440HSv.A0U(((TreeJNI) ((L5F) ((C25860CHg) objA0U).A00)).hasFieldValue(66161507));
        } else if (!(objA0U instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA0U instanceof C25860CHg) {
            return ((C25860CHg) objA0U).A00;
        }
        if (objA0U instanceof C39433Iox) {
            return C18N.A0g();
        }
        throw C18N.A16();
    }
}
