package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H8G implements C4LW {

    /* renamed from: $t */
    public final int f2033$t;
    public final Object A00;
    public final String A01;

    public H8G(String str, Object obj, int i) {
        this.f2033$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2033$t) {
            case 0:
                C18960nH.A0H(G4v.A09, "Server error", th);
                break;
            case 1:
                break;
            case 2:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n = (C56319S0n) this.A00;
                    int i = C56319S0n.A1m;
                    c56319S0n.A0T.softReport(AbstractC56223RyW.A00(57), "Exception hiding BubbleTabsContainer", th);
                    break;
                }
                break;
            case 3:
                C24750yX.A0G(th, 0);
                C32987Fgk c32987Fgk = (C32987Fgk) this.A00;
                ((GE2) C273418w.A0D(c32987Fgk.A04)).A04(AbstractC10760Rg.A0x("Location: BusinessInboxFAQDetailsFetcher, Entry Point: ", this.A01, ", Error Message: Fail to fetch FAQ details, ", th.getMessage()));
                c32987Fgk.A06 = "failure";
                break;
            case 4:
                C24750yX.A0G(th, 0);
                th.getMessage();
                G9F g9f = (G9F) ((C35315Gpx) this.A00).A05.getValue();
                String str = this.A01;
                String message = th.getMessage();
                if (g9f.A01 == str.hashCode()) {
                    if (message != null) {
                        C273418w.A0C(g9f.A00).markerAnnotate(628370368, g9f.A01, "error_message", message);
                    }
                    C0M4 c0m4 = g9f.A00.A00;
                    C18N.A0W(c0m4).markerPoint(628370368, g9f.A01, "notifications_fetch_fail");
                    C18N.A0W(c0m4).markerEnd(628370368, g9f.A01, (short) 3);
                    g9f.A01 = -1;
                }
                th.printStackTrace();
                break;
            case 5:
                C24750yX.A0G(th, 0);
                ((HPZ) this.A00).C50();
                break;
            default:
                C35957H8v c35957H8v = (C35957H8v) this.A00;
                ((GLO) c35957H8v.A08.A0L.get()).A02(c35957H8v.A09, this.A01, C18O.A0g(c35957H8v.A03));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0309  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableListA0x;
        Object obj2;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht42;
        TreeJNI treeJNIA0L;
        int i;
        HT4 ht43;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        String strA0m;
        HT4 ht4A0J4;
        switch (this.f2033$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    if (((HT4) obj2).A0L(952877858, C30669Ea4.class, 1664378235) != null) {
                        G4v g4v = (G4v) this.A00;
                        C28061Ce c28061Ce = G4v.A06;
                        C48c c48cPutBoolean = C18P.A0V(g4v.A03).putBoolean(G4v.A07, !AbstractC165607oQ.A0H(C18N.A0J(r7, C30669Ea4.class, 952877858, 1664378235), C30668Ea3.class, -120851836, 1528071977).getBooleanValue(-2115215734));
                        c48cPutBoolean.CkF(G4v.A06, this.A01);
                        c48cPutBoolean.CkB(G4v.A08, C18P.A0E(g4v.A04));
                        c48cPutBoolean.commit();
                        return;
                    }
                }
                C18960nH.A0E(G4v.A09, "Empty result from server");
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (treeJNIA0L = ht42.A0L(-586190213, C31454Emt.class, 903180410)) == null || !treeJNIA0L.getBooleanValue(-446818807)) {
                    return;
                }
                Context context = (Context) this.A00;
                Intent intentA0E = C18N.A0E(context, NeueNuxActivity.class);
                String str = this.A01;
                if (!C24750yX.areEqual(str, "business_calling_nux")) {
                    i = C24750yX.areEqual(str, "business_calling_call_summarization_onboarding_nux") ? 340 : 102;
                    AbstractC22359AkK.A16(context, intentA0E);
                    return;
                }
                intentA0E.putExtra("flow_param", AbstractC44809L6o.A00(i));
                AbstractC22359AkK.A16(context, intentA0E);
                return;
            case 2:
                C56319S0n.A0q((C56319S0n) this.A00, this.A01);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C32987Fgk c32987Fgk = (C32987Fgk) this.A00;
                ((GE2) C273418w.A0D(c32987Fgk.A04)).A03(AbstractC10760Rg.A0k("Location: BusinessInboxFAQDetailsFetcher, Entry Point: ", this.A01, ", Success Message: Fetch FAQ list successfully"));
                AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = null;
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = null;
                if (abstractC1519679d3 != null && (ht4 = (HT4) abstractC1519679d3.A03) != null) {
                    ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4, C31218Ej0.class, -2108023118, 1778888126);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator<E> it = immutableListA0x2.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        builder.add((Object) c32987Fgk.A00((C31228EjA) AbstractC165607oQ.A0H((HT4) next, C31228EjA.class, 89602242, 480262938), i2));
                        i2 = i3;
                    }
                    ImmutableList.m410of();
                    ImmutableList immutableListBuild = builder.build();
                    C2N6.A07(immutableListBuild, "questions");
                    automatedResponseCustomQuestionListModel = new AutomatedResponseCustomQuestionListModel();
                    C2N6.A07(immutableListBuild, "questions");
                    automatedResponseCustomQuestionListModel.A00 = immutableListBuild;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    HT4 ht4A0P = ECF.A0P(ht4, C31217Eiz.class, 913502120);
                    if (ht4A0P != null && (ht4A0J = C18N.A0J(ht4A0P, C31216Eiy.class, 2080280124, 713602134)) != null) {
                        ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J, C31215Eix.class, -511133906);
                        Enum enumA0h = ht4A0P.A0h(FMW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1118400708);
                        Iterator<E> it2 = immutableListA0p.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                if (AbstractC165647oU.A0K(ht4A0V, C31225Ej7.class, 1341054326, -493910118).A0h(FN8.A02, 375833953) == FN8.A01) {
                                    HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0V, C31225Ej7.class, 1341054326, -493910118);
                                    C24750yX.A0G(ht4A0K, 0);
                                    G3H g3h = new G3H();
                                    FML fml = FML.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                    ImmutableList immutableListA0e = ht4A0K.A0e(fml, -2014337440);
                                    C24750yX.A0C(immutableListA0e);
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    C4GG c4ggA0e = C18N.A0e(immutableListA0e);
                                    while (c4ggA0e.hasNext()) {
                                        builder2.add((Object) c4ggA0e.next().toString());
                                    }
                                    ImmutableList immutableListA01 = C1C4.A01(builder2);
                                    g3h.A00 = immutableListA01;
                                    C2N6.A07(immutableListA01, "faqPlatforms");
                                    ImmutableList immutableListA0e2 = ht4A0K.A0e(fml, -2014337440);
                                    C24750yX.A0C(immutableListA0e2);
                                    g3h.A02 = immutableListA0e2.contains(FML.MESSENGER);
                                    g3h.A03 = C18O.A1W(enumA0h, FMW.FUZZY_EMBEDDING);
                                    g3h.A01 = ht4A0K.A0m();
                                    automatedResponseCustomQuestionSettingModel = new AutomatedResponseCustomQuestionSettingModel(g3h);
                                }
                            } else {
                                automatedResponseCustomQuestionSettingModel = null;
                            }
                        }
                    }
                }
                C179408bz c179408bz = (C179408bz) C273418w.A0D(c32987Fgk.A03);
                synchronized (c179408bz) {
                    String strA03 = automatedResponseCustomQuestionSettingModel != null ? ((C4n5) C273418w.A0D(c179408bz.A02)).A03(automatedResponseCustomQuestionSettingModel) : "";
                    String strA032 = automatedResponseCustomQuestionListModel != null ? ((C4n5) C273418w.A0D(c179408bz.A02)).A03(automatedResponseCustomQuestionListModel) : "";
                    String strBGH = C179408bz.A00(c179408bz).BGH(c179408bz.A03);
                    if (strBGH == null) {
                        strBGH = "";
                    }
                    if (C24750yX.areEqual(strA032, strBGH)) {
                        String strBGH2 = C179408bz.A00(c179408bz).BGH(c179408bz.A04);
                        if (!C24750yX.areEqual(strA03, strBGH2 != null ? strBGH2 : "")) {
                        }
                    }
                    C179408bz.A01(automatedResponseCustomQuestionSettingModel, c179408bz, false);
                    c179408bz.A03(automatedResponseCustomQuestionListModel);
                }
                c32987Fgk.A06 = "success";
                return;
            case 4:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                C35315Gpx c35315Gpx = (C35315Gpx) this.A00;
                c35315Gpx.A06 = false;
                if (abstractC1519679d4 != null) {
                    try {
                        C31344El3 c31344El3 = (C31344El3) abstractC1519679d4.A03;
                        immutableListA0x = c31344El3 != null ? AbstractC165607oQ.A0x(c31344El3, C31343El2.class, 1417062080, 2078588808) : null;
                    } catch (Exception e) {
                        C18960nH.A0H("NotificationDataSource", "Error processing notifications", e);
                        ImmutableList immutableListA0c = C18N.A0c();
                        EMV emvA0V = immutableListA0c.isEmpty() ? EMV.A04 : ECI.A0V(new G4C(EL0.A0e, immutableListA0c, null, c35315Gpx.A00.getResources().getString(2132029373), false));
                        C24750yX.A0F(emvA0V);
                        c35315Gpx.A03.BzG(emvA0V, c35315Gpx, c35315Gpx.A02, c35315Gpx.A04);
                        ((G9F) c35315Gpx.A05.getValue()).A00(this.A01, -1);
                        return;
                    }
                }
                ((G9F) c35315Gpx.A05.getValue()).A00(this.A01, immutableListA0x != null ? immutableListA0x.size() : -1);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null || (ht43 = (HT4) abstractC1519679d5.A03) == null || (ht4A0J2 = C18N.A0J(ht43, C31409EmA.class, -1604811024, 2021019481)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, C31408Em9.class, 1095692943, 1010950920)) == null || (strA0m = ht4A0J3.A0m()) == null || !strA0m.equals(this.A01)) {
                    return;
                }
                HT4 ht4A0J5 = C18N.A0J(ht43, C31409EmA.class, -1604811024, 2021019481);
                if (((ht4A0J5 == null || (ht4A0J4 = C18N.A0J(ht4A0J5, C31408Em9.class, 1095692943, 1010950920)) == null) ? null : ht4A0J4.A0f(FMX.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == FMX.CANCELED) {
                    ((HPZ) this.A00).onSuccess();
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.booleanValue()) {
                    C35957H8v c35957H8v = (C35957H8v) this.A00;
                    ((GLO) c35957H8v.A08.A0L.get()).A02(c35957H8v.A09, this.A01, C18O.A0g(c35957H8v.A03));
                    return;
                } else {
                    C35957H8v c35957H8v2 = (C35957H8v) this.A00;
                    ((GLO) c35957H8v2.A08.A0L.get()).A03(c35957H8v2.A09, this.A01, C18O.A0g(c35957H8v2.A03));
                    return;
                }
        }
    }
}
