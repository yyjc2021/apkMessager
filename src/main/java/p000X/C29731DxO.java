package p000X;

import com.encryptedbackups.statemanager.model.UserNotAllowedException;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxO */
/* loaded from: classes6.dex */
public final class C29731DxO extends C0RQ implements Function1 {
    public final /* synthetic */ C22I $future;
    public final /* synthetic */ int[] $qplMarkerIds;
    public final /* synthetic */ boolean $shouldDoInfraQplActions;
    public final /* synthetic */ boolean $shouldReadFromCache;
    public final /* synthetic */ boolean $skipBackupCleanup;
    public final /* synthetic */ C22E this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29731DxO(C22E c22e, C22I c22i, int[] iArr, boolean z, boolean z2, boolean z3) {
        super(1);
        this.this$0 = c22e;
        this.$qplMarkerIds = iArr;
        this.$shouldDoInfraQplActions = z;
        this.$future = c22i;
        this.$shouldReadFromCache = z2;
        this.$skipBackupCleanup = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x032a  */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C22I c22i;
        Exception userNotAllowedException;
        Object objA0y;
        boolean booleanValue;
        Boolean boolA0n;
        boolean booleanValue2;
        Object c22413AlD;
        Object obj2;
        Object obj3;
        String strA0m;
        Long lA0c;
        String strA0m2;
        CZB czb = (CZB) obj;
        C22E c22e = this.this$0;
        int[] iArr = this.$qplMarkerIds;
        if (czb == null) {
            C22E.A06(c22e, "FETCH_BACKUP_STATUS_GRAPHQL_REQUEST_FAIL", iArr);
            C22E.A05(this.this$0, "backup_state", "FETCH_BACKUP_STATUS_ERROR", this.$qplMarkerIds);
            C22E.A07(this.this$0, "EMPTY_GRAPHQL_RESPONSE", this.$qplMarkerIds, this.$shouldDoInfraQplActions);
            c22i = this.$future;
            userNotAllowedException = new C26026COb();
        } else {
            C22E.A06(c22e, "FETCH_BACKUP_STATUS_GRAPHQL_REQUEST_SUCCESS", iArr);
            Object obj4 = czb.A01;
            if (obj4 != null && ((TreeJNI) obj4).getBooleanValue(1484645069)) {
                C22E c22e2 = this.this$0;
                boolean z = this.$shouldReadFromCache;
                boolean z2 = this.$skipBackupCleanup;
                int[] iArr2 = this.$qplMarkerIds;
                C22I c22iA00 = C22I.A00();
                Object obj5 = czb.A00;
                Long lA0g = (obj5 == null || (strA0m2 = ((HT4) obj5).A0m()) == null) ? null : AbstractC18180ln.A0g(strA0m2);
                Object obj6 = czb.A01;
                List<Object> listA0x = obj6 != null ? AbstractC165607oQ.A0x((HT4) obj6, C23393B6o.class, 1144893797, 260141634) : C17700kr.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj7 : listA0x) {
                    String strA0t = null;
                    String strValueOf = String.valueOf(obj7 != null ? ((HT4) obj7).A0h(EnumC25992CMm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1874684019) : null);
                    if (obj7 != null) {
                        strA0t = ((HT4) obj7).A0t(1818719468);
                    }
                    AbstractC22356AkH.A1V(strValueOf, strA0t, arrayListA0t);
                }
                Map mapA08 = C05A.A08(arrayListA0t);
                List<Object> listA0x2 = obj5 != null ? AbstractC165607oQ.A0x((HT4) obj5, C23391B6m.class, -726452311, 749743341) : C17700kr.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0x2);
                for (Object obj8 : listA0x2) {
                    String strA0t2 = null;
                    C03R c03rA17 = C18N.A17(AbstractC26222CZe.A00(C0RG.A01), obj8 != null ? ((HT4) obj8).A0t(1753444799) : null);
                    C03R c03rA172 = C18N.A17(AbstractC26222CZe.A00(C0RG.A0N), String.valueOf(obj8 != null ? ((HT4) obj8).A0h(CMQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1542869117) : null));
                    C03R c03rA173 = C18N.A17(AbstractC26222CZe.A00(C0RG.A00), String.valueOf(obj8 != null ? Long.valueOf(((TreeJNI) obj8).getTimeValue(1932333101)) : null));
                    C03R c03rA174 = C18N.A17(AbstractC26222CZe.A00(C0RG.A0C), obj8 != null ? ((HT4) obj8).A0t(1749397535) : null);
                    C03R c03rA175 = C18N.A17(AbstractC26222CZe.A00(C0RG.A0Y), obj8 != null ? ((HT4) obj8).A0t(1582931097) : null);
                    C03R c03rA176 = C18N.A17(AbstractC26222CZe.A00(C0RG.A0j), String.valueOf(obj8 != null ? ((HT4) obj8).A0h(CMO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -960966117) : null));
                    C03R c03rA177 = C18N.A17(AbstractC26222CZe.A00(C0RG.A0u), String.valueOf(obj8 != null ? ((HT4) obj8).A0h(CMP.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -378907261) : null));
                    C03R c03rA178 = C18N.A17(AbstractC26222CZe.A00(C0RG.A15), String.valueOf(obj8 != null ? ((HT4) obj8).A0h(CMR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -634051276) : null));
                    C03R c03rA179 = C18N.A17(AbstractC26222CZe.A00(C0RG.A1G), obj8 != null ? ((HT4) obj8).A0t(936743266) : null);
                    String strA00 = AbstractC26222CZe.A00(C0RG.A1O);
                    if (obj8 != null) {
                        strA0t2 = ((HT4) obj8).A0t(1971608663);
                    }
                    arrayListA1R.add(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, C18N.A17(strA00, strA0t2)));
                }
                if (obj5 == null || (obj2 = (InterfaceC30167EBb) ((HT4) obj5).A0L(1559801053, C23390B6l.class, -1554390120)) == null) {
                    objA0y = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0b = ((HT4) obj2).A0b(920345476, C23389B6k.class);
                    objA0y = AbstractC22356AkH.A0y(immutableListA0b);
                    Iterator it = immutableListA0b.iterator();
                    while (it.hasNext()) {
                        Object obj9 = (InterfaceC30166EBa) it.next();
                        if (obj9 != null && (obj3 = (EBZ) ((HT4) obj9).A0T(C23388B6j.class, -939170827)) != null && (strA0m = ((HT4) obj3).A0m()) != null && (lA0c = C18O.A0c(strA0m)) != null) {
                            objA0y.add(lA0c);
                        }
                    }
                }
                if (obj5 == null) {
                    Object obj10 = czb.A02;
                    Enum enumA0h = obj10 != null ? ((HT4) obj10).A0h(EnumC25984CMe.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1313416832) : null;
                    if (enumA0h != EnumC25984CMe.STORE_ON_DEVICE_ONLY) {
                        booleanValue = false;
                        if (enumA0h == EnumC25984CMe.BACKUP_CREATED) {
                            booleanValue = true;
                        }
                    }
                    return C0Es.A00;
                }
                booleanValue = ((TreeJNI) obj5).getBooleanValue(-2037306270);
                Object obj11 = czb.A02;
                Boolean boolA0n2 = obj11 != null ? AbstractC22355AkG.A0n((TreeJNI) obj11, 642339455) : null;
                if (obj5 != null) {
                    HT4 ht4 = (HT4) obj5;
                    boolA0n = AbstractC22355AkG.A0n(ht4, -782016992);
                    booleanValue2 = ht4.getBooleanValue(1288758779);
                    String strA0t3 = ht4.A0t(412152791);
                    Long lA0g2 = strA0t3 != null ? AbstractC18180ln.A0g(strA0t3) : null;
                    AnonymousClass224 anonymousClass224 = c22e2.A00;
                    anonymousClass224.A09 = booleanValue;
                    anonymousClass224.A06 = arrayListA1R;
                    C24750yX.A0G(objA0y, 0);
                    anonymousClass224.A05 = objA0y;
                    anonymousClass224.A07 = mapA08;
                    anonymousClass224.A04 = czb.A04;
                    anonymousClass224.A03 = czb.A03;
                    anonymousClass224.A00 = obj5 != null ? AbstractC22355AkG.A0n((TreeJNI) obj5, 943318693) : null;
                    anonymousClass224.A02 = boolA0n2;
                    anonymousClass224.A01 = boolA0n;
                    if (c22e2.A08) {
                        C22E.A04(c22e2, c22iA00, lA0g, objA0y, iArr2, z);
                        c22413AlD = C29133Dng.A00;
                    } else {
                        c22413AlD = new C22413AlD(0, c22e2, lA0g, c22iA00, iArr2, objA0y, z);
                    }
                    C22E.A06(c22e2, "FETCH_BACKUP_STATUS_UPDATE_LOCAL_BACKUP_STATE_START", iArr2);
                    C22C c22c = c22e2.A05;
                    C22570Anp c22570Anp = new C22570Anp(2, c22413AlD, c22e2, iArr2);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22570Anp);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C59089Ti2(c22c, mailboxFutureImplA06, boolA0n, lA0g, lA0g2, arrayListA1R, objA0y, mapA08, booleanValue, booleanValue2, z2), false);
                    final C22E c22e3 = this.this$0;
                    final int[] iArr3 = this.$qplMarkerIds;
                    final boolean z3 = this.$shouldDoInfraQplActions;
                    final C22I c22i2 = this.$future;
                    c22iA00.A04(new C48Y() { // from class: X.3ON
                        @Override // p000X.C48Y
                        public /* bridge */ /* synthetic */ void Ct4(Object obj12) {
                            C22I c22i3;
                            Object c23227AzL;
                            C21n c21n = (C21n) obj12;
                            if (c21n == null) {
                                c21n = C21n.A05;
                            }
                            C22E c22e4 = c22e3;
                            int[] iArr4 = iArr3;
                            C22E.A05(c22e4, "backup_state", c21n.name(), iArr4);
                            AnonymousClass228 anonymousClass228 = c22e4.A02;
                            if (anonymousClass228 != null) {
                                anonymousClass228.A00.A04(c21n);
                            }
                            if (c21n != C21n.A05) {
                                boolean z4 = z3;
                                for (int i : iArr4) {
                                    if (i != 1021652813 || z4) {
                                        c22e4.A07.markerEnd(i, 0, (short) 2);
                                    }
                                }
                                c22i3 = c22i2;
                                c23227AzL = new C93844aN(c21n);
                            } else {
                                C22E.A07(c22e4, null, iArr4, z3);
                                c22i3 = c22i2;
                                c23227AzL = new C23227AzL(new C26026COb());
                            }
                            c22i3.A05(c23227AzL);
                        }
                    });
                    return C0Es.A00;
                }
                boolA0n = null;
                booleanValue2 = false;
                AnonymousClass224 anonymousClass2242 = c22e2.A00;
                anonymousClass2242.A09 = booleanValue;
                anonymousClass2242.A06 = arrayListA1R;
                C24750yX.A0G(objA0y, 0);
                anonymousClass2242.A05 = objA0y;
                anonymousClass2242.A07 = mapA08;
                anonymousClass2242.A04 = czb.A04;
                anonymousClass2242.A03 = czb.A03;
                anonymousClass2242.A00 = obj5 != null ? AbstractC22355AkG.A0n((TreeJNI) obj5, 943318693) : null;
                anonymousClass2242.A02 = boolA0n2;
                anonymousClass2242.A01 = boolA0n;
                if (c22e2.A08) {
                }
                C22E.A06(c22e2, "FETCH_BACKUP_STATUS_UPDATE_LOCAL_BACKUP_STATE_START", iArr2);
                C22C c22c2 = c22e2.A05;
                C22570Anp c22570Anp2 = new C22570Anp(2, c22413AlD, c22e2, iArr2);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c22c2, 2);
                MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, c22570Anp2);
                C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rA0P2, new C59089Ti2(c22c2, mailboxFutureImplA062, boolA0n, lA0g, lA0g2, arrayListA1R, objA0y, mapA08, booleanValue, booleanValue2, z2), false);
                final C22E c22e32 = this.this$0;
                final int[] iArr32 = this.$qplMarkerIds;
                final boolean z32 = this.$shouldDoInfraQplActions;
                final C22I c22i22 = this.$future;
                c22iA00.A04(new C48Y() { // from class: X.3ON
                    @Override // p000X.C48Y
                    public /* bridge */ /* synthetic */ void Ct4(Object obj12) {
                        C22I c22i3;
                        Object c23227AzL;
                        C21n c21n = (C21n) obj12;
                        if (c21n == null) {
                            c21n = C21n.A05;
                        }
                        C22E c22e4 = c22e32;
                        int[] iArr4 = iArr32;
                        C22E.A05(c22e4, "backup_state", c21n.name(), iArr4);
                        AnonymousClass228 anonymousClass228 = c22e4.A02;
                        if (anonymousClass228 != null) {
                            anonymousClass228.A00.A04(c21n);
                        }
                        if (c21n != C21n.A05) {
                            boolean z4 = z32;
                            for (int i : iArr4) {
                                if (i != 1021652813 || z4) {
                                    c22e4.A07.markerEnd(i, 0, (short) 2);
                                }
                            }
                            c22i3 = c22i22;
                            c23227AzL = new C93844aN(c21n);
                        } else {
                            C22E.A07(c22e4, null, iArr4, z32);
                            c22i3 = c22i22;
                            c23227AzL = new C23227AzL(new C26026COb());
                        }
                        c22i3.A05(c23227AzL);
                    }
                });
                return C0Es.A00;
            }
            C22E.A07(this.this$0, "USER_NOT_ALLOWED", this.$qplMarkerIds, this.$shouldDoInfraQplActions);
            c22i = this.$future;
            userNotAllowedException = new UserNotAllowedException();
        }
        C22I.A01(c22i, userNotAllowedException);
        return C0Es.A00;
    }
}
