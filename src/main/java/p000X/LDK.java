package p000X;

import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LDK extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f2691$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public LDK(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2691$t = i;
        switch (i) {
            case 0:
                cls = NNF.class;
                str = "hasCredentialType(Ljava/lang/String;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "hasCredentialType";
                break;
            case 1:
                cls = LDJ.class;
                str = "report(Lcom/bloks/foa/screen/tracker/NavigationEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "report";
                break;
            case 2:
                cls = C45045LLn.class;
                str = "isMostRecentTab(Ljava/lang/String;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "isMostRecentTab";
                break;
            case 3:
                cls = C45045LLn.class;
                str = "onTabCloseClicked(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onTabCloseClicked";
                break;
            case 4:
                cls = RecentTabsActivity.class;
                str = "filterClickHandler(Lcom/facebook/browser/lite/constants/TabsDataFilterType;)V";
                i2 = 0;
                i3 = 1;
                str2 = "filterClickHandler";
                break;
            case 5:
                cls = RecentTabsActivity.class;
                str = "getIabSessionId(Ljava/lang/String;)Ljava/lang/String;";
                i2 = 0;
                i3 = 1;
                str2 = "getIabSessionId";
                break;
            default:
                cls = C45168LUk.class;
                str = "onFailure(Ljava/lang/Throwable;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onFailure";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zA02;
        switch (this.f2691$t) {
            case 0:
                zA02 = NNF.A02((NNF) this.receiver, AbstractC22356AkH.A0v(obj));
                break;
            case 1:
                LDR ldr = (LDR) obj;
                C24750yX.A0G(ldr, 0);
                LDJ.A00((LDJ) this.receiver, ldr);
                return C0Es.A00;
            case 2:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C46113Lqe c46113Lqe = (C46113Lqe) AbstractC12100Xa.A0X(((C45045LLn) this.receiver).A01.A04.BHk());
                zA02 = strA0v.equals(c46113Lqe != null ? c46113Lqe.A04 : null);
                break;
            case 3:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                C45045LLn c45045LLn = (C45045LLn) this.receiver;
                NGS ngs = c45045LLn.A02;
                InterfaceC50569OZe interfaceC50569OZe = c45045LLn.A00;
                int iBHb = interfaceC50569OZe.BHb();
                String str2 = (String) c45045LLn.A03.invoke(null);
                C24750yX.A0G(str2, 2);
                AbstractC48721NNh.A00(ngs.A02, new String[]{"IABTabs.recentTabs.close"}[0]);
                NGS.A00(new C46099LqA(null, null, null, null, null, str, str2, null, null, iBHb), ngs, "ACTION_CLOSE_TAB", "CALL_EXTENSION_BROWSER_TAB_CLOSE", true);
                interfaceC50569OZe.Con(str);
                AbstractC42681u7.A02(null, null, new C22550AnU(c45045LLn, str, null, 2), ViewModelKt.getViewModelScope(c45045LLn), 3);
                return C0Es.A00;
            case 4:
                MFW mfw = (MFW) obj;
                C24750yX.A0G(mfw, 0);
                RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.receiver;
                int iOrdinal = mfw.ordinal();
                if (iOrdinal == 0) {
                    NGS ngs2 = recentTabsActivity.A06;
                    int iA00 = InterfaceC50569OZe.A00();
                    String strA1B = RecentTabsActivity.A1B(recentTabsActivity, null);
                    C24750yX.A0G(strA1B, 1);
                    NGS.A00(new C46099LqA(null, null, null, null, null, "", strA1B, null, null, iA00), ngs2, "ACTION_CLICK_TABS_GRID_FILTER_ALL_TABS_BUTTON", "CALL_EXTENSION_BROWSER_TABS_GRID_FILTER_ALL_TABS_CLICK", true);
                    ngs2.A01(InterfaceC50569OZe.A00(), RecentTabsActivity.A1B(recentTabsActivity, null));
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    NGS ngs3 = recentTabsActivity.A06;
                    int iA002 = InterfaceC50569OZe.A00();
                    String strA1B2 = RecentTabsActivity.A1B(recentTabsActivity, null);
                    C24750yX.A0G(strA1B2, 1);
                    NGS.A00(new C46099LqA(null, null, null, null, null, "", strA1B2, null, null, iA002), ngs3, "ACTION_CLICK_TABS_GRID_FILTER_SHOPPING_TABS_BUTTON", "CALL_EXTENSION_BROWSER_TABS_GRID_FILTER_SHOPPING_TABS_CLICK", true);
                    ngs3.A02(InterfaceC50569OZe.A00(), RecentTabsActivity.A1B(recentTabsActivity, null));
                }
                View viewFindViewById = recentTabsActivity.findViewById(R.id._name_removed__res_0x7f0b12b7);
                if (viewFindViewById != null && viewFindViewById.getVisibility() == 0 && (!C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962172961824L) ? mfw == MFW.A03 : mfw == MFW.A02)) {
                    recentTabsActivity.A08.invoke();
                }
                C45045LLn c45045LLn2 = recentTabsActivity.A02;
                if (c45045LLn2 == null) {
                    C24750yX.A0O("viewModel");
                    throw C0RU.createAndThrow();
                }
                c45045LLn2.A05.D60(mfw);
                AbstractC42681u7.A02(null, null, new L74(c45045LLn2, mfw, null, 48), ViewModelKt.getViewModelScope(c45045LLn2), 3);
                return C0Es.A00;
            case 5:
                return RecentTabsActivity.A1B((RecentTabsActivity) this.receiver, (String) obj);
            default:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                C45168LUk.A01((C45168LUk) this.receiver, th);
                return C0Es.A00;
        }
        return Boolean.valueOf(zA02);
    }
}
