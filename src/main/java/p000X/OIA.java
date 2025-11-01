package p000X;

import androidx.lifecycle.LiveDataScope;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.litho.LithoView;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OIA implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f3035$t;
    public final Object A00;

    @NeverInline
    public OIA(Object obj, int i) {
        this.f3035$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        LM5 lm5;
        LithoView lithoView;
        int i;
        Object value;
        LVD lvd;
        switch (this.f3035$t) {
            case 0:
                ((C58643TaG) this.A00).A00.Cz8(C18N.A00(obj));
                break;
            case 1:
                Object objEmit = ((LiveDataScope) this.A00).emit(obj, interfaceC09350Kg);
                if (objEmit == C0AY.A02) {
                    return objEmit;
                }
                break;
            case 2:
                EnumC46597MHf enumC46597MHf = (EnumC46597MHf) obj;
                if (enumC46597MHf != null) {
                    C49176Nib c49176Nib = (C49176Nib) this.A00;
                    if (!c49176Nib.A08) {
                        C47889Mpz c47889Mpz = c49176Nib.A03.A02;
                        String str = enumC46597MHf.key;
                        C24750yX.A0G(str, 0);
                        Ma9.A00(c47889Mpz.A00, c47889Mpz.A01, str, 38);
                        break;
                    }
                }
                break;
            case 3:
                MMT mmt = (MMT) obj;
                if (mmt instanceof LVD) {
                    RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.A00;
                    LVD lvd2 = (LVD) mmt;
                    MFW mfw = lvd2.A00;
                    List list = lvd2.A01;
                    RecyclerView recyclerView = recentTabsActivity.A00;
                    if (recyclerView != null) {
                        C4K7 c4k7 = recyclerView.A0H;
                        if ((c4k7 instanceof LM5) && (lm5 = (LM5) c4k7) != null) {
                            boolean zA1O = AnonymousClass001.A1O(lm5.A00.size());
                            C24750yX.A0G(list, 0);
                            lm5.A00 = list;
                            List list2 = lm5.A01;
                            C24750yX.A0G(list2, 1);
                            LM2 lm2 = new LM2();
                            lm2.A01 = list2;
                            lm2.A00 = list;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C2QH c2qhA00 = C2QF.A00(lm2, true);
                            list2.clear();
                            list2.addAll(lm5.A00);
                            c2qhA00.A02(lm5);
                            if (C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962171913239L) || zA1O) {
                                RecyclerView recyclerView2 = recentTabsActivity.A00;
                                if (recyclerView2 != null) {
                                    recyclerView2.A0w(lm5.A00.size() - 1);
                                }
                                C24750yX.A0O("tabsGrid");
                            }
                            if (mfw == MFW.A03 && list.isEmpty()) {
                                lithoView = recentTabsActivity.A03;
                                if (lithoView != null) {
                                    i = 0;
                                    lithoView.setVisibility(i);
                                }
                                C24750yX.A0O("emptyLayout");
                            } else {
                                lithoView = recentTabsActivity.A03;
                                if (lithoView != null) {
                                    i = 8;
                                    lithoView.setVisibility(i);
                                    break;
                                }
                                C24750yX.A0O("emptyLayout");
                            }
                        }
                    } else {
                        C24750yX.A0O("tabsGrid");
                    }
                    throw C0RU.createAndThrow();
                }
                break;
            case 4:
                NPO npo = (NPO) obj;
                if (!NPO.A07(npo) || !AbstractC22359AkK.A1Y(npo.A01)) {
                    if (NPO.A05(npo)) {
                        NG9 ng9 = (NG9) this.A00;
                        Throwable th = npo.A02;
                        C24750yX.A0G(ng9, 0);
                        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, C0RG.A02, C0RG.A04, C0RG.A00, C0RG.A0C);
                        c99544ktA00.A01("ERROR_MSG", th != null ? th.getMessage() : null);
                        c99544ktA00.A01(TraceFieldType.Error, th != null ? AbstractC22810u3.A00(th) : null);
                        AbstractC44810L6p.A1D(c99544ktA00, ng9.A0J);
                        break;
                    }
                } else {
                    NG9 ng92 = (NG9) this.A00;
                    C46092Lpy c46092Lpy = ng92.A07.A06;
                    C17700kr c17700kr = C17700kr.A00;
                    C24750yX.A0G(c17700kr, 0);
                    c46092Lpy.A02 = c17700kr;
                    MbC.A00(ng92);
                    break;
                }
                break;
            case 5:
                C03R c03r = (C03R) obj;
                MFW mfw2 = (MFW) c03r.first;
                List list3 = (List) c03r.second;
                C0WC c0wc = ((C45045LLn) this.A00).A06;
                do {
                    value = c0wc.getValue();
                    C18P.A1I(mfw2, list3);
                    lvd = new LVD();
                    lvd.A00 = mfw2;
                    lvd.A01 = list3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!c0wc.AH4(value, lvd));
            default:
                if (obj != null) {
                    AbstractC22352AkD.A1V(this.A00, obj);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
