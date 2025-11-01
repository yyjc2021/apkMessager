package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier.AdminSuggestedActionsItemSupplierImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6G extends C45I {

    /* renamed from: $t */
    public final int f1051$t;
    public final Object A00;

    @NeverInline
    public B6G(Object obj, int i) {
        this.f1051$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01a8  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        HT4 ht4A0K;
        EnumC25914CJm enumC25914CJm;
        String strA0q;
        String strA0j;
        CM6 cm6;
        Integer num;
        String strA0l;
        TreeJNI treeJNIA0L;
        boolean z;
        switch (this.f1051$t) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    throw AnonymousClass001.A0T("Error while creating AI Group Activity: null thread key returned");
                }
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    B4A b4a = (B4A) this.A00;
                    c22367AkTA0G.A0K(b4a.requireContext(), C2ON.A03, ThreadKey.A03(number.longValue()), Long.valueOf(AbstractC22358AkJ.A0C(b4a.A04)), EnumC28021Bz.A2d.toString(), false);
                    return;
                }
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d, 0);
                AdminSuggestedActionsItemSupplierImplementation adminSuggestedActionsItemSupplierImplementation = (AdminSuggestedActionsItemSupplierImplementation) this.A00;
                HT4 ht4 = (HT4) abstractC1519679d.A03;
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, BAW.class, 1842863589, 438752056)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J, BAV.class, -1465288305, -1054969569)) == null) {
                    return;
                }
                ImmutableList immutableListA0c = ht4A0K.A0c(110132110, BAU.class, -1494850551);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator<E> it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    CM8 cm8 = CM8.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    if (ht4A0V.A0g(cm8) != null) {
                        CM8 cm82 = (CM8) ht4A0V.A0g(cm8);
                        if (cm82 == null) {
                            enumC25914CJm = EnumC25914CJm.A04;
                            strA0q = ht4A0V.A0q();
                            if (strA0q == null) {
                                strA0q = "";
                            }
                            String strA0r = AbstractC22356AkH.A0r(ht4A0V, -969115637);
                            strA0j = ht4A0V.A0j();
                            if (strA0j == null) {
                                strA0j = "";
                            }
                            int intValue = ht4A0V.getIntValue(1468892626);
                            int intValue2 = ht4A0V.getIntValue(-392851860);
                            cm6 = (CM6) ht4A0V.A0f(CM6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (cm6 == null) {
                                num = C0RG.A00;
                                int intValue3 = ht4A0V.getIntValue(-759907106);
                                boolean booleanValue = ht4A0V.getBooleanValue(1375792975);
                                String strA0r2 = AbstractC22356AkH.A0r(ht4A0V, -1684815471);
                                String strA0r3 = AbstractC22356AkH.A0r(ht4A0V, -1407947947);
                                strA0l = ht4A0V.A0l();
                                if (strA0l == null) {
                                    strA0l = "";
                                }
                                arrayListA0y.add(new BSe(enumC25914CJm, num, strA0q, strA0r, strA0j, strA0r2, strA0r3, AbstractC22356AkH.A0r(ht4A0V, 1253013930), strA0l, intValue, intValue2, intValue3, booleanValue));
                            } else {
                                int iOrdinal = cm6.ordinal();
                                if (iOrdinal == 1) {
                                    num = C0RG.A01;
                                } else if (iOrdinal == 2) {
                                    num = C0RG.A0C;
                                } else if (iOrdinal == 3) {
                                    num = C0RG.A0N;
                                }
                                int intValue32 = ht4A0V.getIntValue(-759907106);
                                boolean booleanValue2 = ht4A0V.getBooleanValue(1375792975);
                                String strA0r22 = AbstractC22356AkH.A0r(ht4A0V, -1684815471);
                                String strA0r32 = AbstractC22356AkH.A0r(ht4A0V, -1407947947);
                                strA0l = ht4A0V.A0l();
                                if (strA0l == null) {
                                }
                                arrayListA0y.add(new BSe(enumC25914CJm, num, strA0q, strA0r, strA0j, strA0r22, strA0r32, AbstractC22356AkH.A0r(ht4A0V, 1253013930), strA0l, intValue, intValue2, intValue32, booleanValue2));
                            }
                        } else {
                            int iOrdinal2 = cm82.ordinal();
                            if (iOrdinal2 == 2) {
                                enumC25914CJm = EnumC25914CJm.A03;
                            } else if (iOrdinal2 == 1) {
                                enumC25914CJm = EnumC25914CJm.A02;
                            } else if (iOrdinal2 == 4) {
                                enumC25914CJm = EnumC25914CJm.A05;
                            }
                            strA0q = ht4A0V.A0q();
                            if (strA0q == null) {
                            }
                            String strA0r4 = AbstractC22356AkH.A0r(ht4A0V, -969115637);
                            strA0j = ht4A0V.A0j();
                            if (strA0j == null) {
                            }
                            int intValue4 = ht4A0V.getIntValue(1468892626);
                            int intValue22 = ht4A0V.getIntValue(-392851860);
                            cm6 = (CM6) ht4A0V.A0f(CM6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (cm6 == null) {
                            }
                        }
                    }
                }
                List listA0m = AbstractC12100Xa.A0m(arrayListA0y);
                if (C24750yX.areEqual(adminSuggestedActionsItemSupplierImplementation.A00, listA0m)) {
                    return;
                }
                adminSuggestedActionsItemSupplierImplementation.A00 = listA0m;
                adminSuggestedActionsItemSupplierImplementation.A05.A00("COMMUNITY_ADMIN_SUGGESTED_ACTIONS", "onSubscribe");
                return;
            case 2:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                C24750yX.A0G(interfaceC50532OXf, 0);
                HT4 ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I == null || (treeJNIA0L = ht4A0I.A0L(795689590, BIK.class, 1339170809)) == null) {
                    return;
                }
                C0WC c0wc = ((C27637Cz4) this.A00).A07;
                BRH brh = (BRH) c0wc.getValue();
                if (treeJNIA0L.hasFieldValue(-1832784749)) {
                    z = treeJNIA0L.getBooleanValue(-1832784749) ? false : true;
                }
                int intValue5 = treeJNIA0L.hasFieldValue(-1965012128) ? treeJNIA0L.getIntValue(-1965012128) : 0;
                boolean booleanValue3 = treeJNIA0L.hasFieldValue(1189249508) ? treeJNIA0L.getBooleanValue(1189249508) : false;
                int intValue6 = treeJNIA0L.hasFieldValue(-364152537) ? treeJNIA0L.getIntValue(-364152537) : 0;
                int intValue7 = treeJNIA0L.hasFieldValue(1640516527) ? treeJNIA0L.getIntValue(1640516527) : 0;
                boolean z2 = brh.A06;
                long j = brh.A03;
                BRH brh2 = new BRH();
                brh2.A05 = z;
                brh2.A02 = intValue5;
                brh2.A04 = booleanValue3;
                brh2.A06 = z2;
                brh2.A01 = intValue6;
                brh2.A03 = j;
                brh2.A00 = intValue7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0wc.DG3(brh2);
                return;
            default:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d2, 0);
                C23114AxQ c23114AxQ = (C23114AxQ) this.A00;
                c23114AxQ.A07 = abstractC1519679d2.A03;
                Object objInvoke = c23114AxQ.A06.invoke(abstractC1519679d2);
                C28391DZc c28391DZc = new C28391DZc();
                c28391DZc.A00 = objInvoke;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c23114AxQ.postValue(c28391DZc);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f1051$t) {
            case 0:
                C24750yX.A0G(th, 0);
                throw new RuntimeException("Error while creating AI Group Activity: ", th);
            case 1:
                return;
            case 2:
                C18960nH.A0H("Data repository", "Failed to fetch privacy checkup setting", th);
                return;
            default:
                C23114AxQ c23114AxQ = (C23114AxQ) this.A00;
                c23114AxQ.A07 = null;
                C28390DZb c28390DZb = new C28390DZb();
                c28390DZb.A00 = th;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c23114AxQ.postValue(c28390DZb);
                return;
        }
    }
}
