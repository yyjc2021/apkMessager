package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

/* renamed from: X.1Za */
/* loaded from: classes2.dex */
public final class C1Za {
    public Activity A00;
    public boolean A01;
    public int A02;
    public List A03;
    public List A04;
    public final C1HN A05;
    public final PriorityQueue A06;
    public final Set A07;

    public C1Za(C1Ae c1Ae) {
        Context contextA00 = AbstractC272018e.A00();
        C24750yX.A0C(contextA00);
        C32321Zh c32321Zh = (C32321Zh) AbstractC272018e.A08(contextA00, null, 16647);
        C1HN c1hn = (C1HN) AbstractC272018e.A08(null, c1Ae.A00.A00, 65885);
        C24750yX.A0G(c32321Zh, 1);
        C24750yX.A0G(c1hn, 2);
        this.A07 = new HashSet(1);
        this.A06 = new PriorityQueue(1, new C63172tS(C32331Zi.A00));
        this.A05 = c1hn;
        synchronized (this) {
            A05(c32321Zh);
        }
    }

    private final void A00() {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        A02();
        C02M.A05("FbActivityListeners.onActivated", -1793612652);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Bni();
            }
            A01();
            C02M.A00(1125180405);
            A03();
        } catch (Throwable th) {
            C02M.A00(649230325);
            A03();
            throw th;
        }
    }

    private final void A01() {
        this.A05.A00(this.A07.size() - 1);
    }

    private final synchronized void A02() {
        this.A02++;
    }

    private final synchronized void A03() {
        int i = this.A02;
        if (i <= 0) {
            throw C18N.A0k();
        }
        int i2 = i - 1;
        this.A02 = i2;
        if (i2 <= 0) {
            List<C4GX> list = this.A04;
            if (list != null) {
                for (C4GX c4gx : list) {
                    C07260Aa.A00(this.A07).remove(c4gx);
                    this.A06.remove(c4gx);
                }
                this.A04 = null;
            }
            List<C4GX> list2 = this.A03;
            if (list2 != null) {
                for (C4GX c4gx2 : list2) {
                    this.A06.add(c4gx2);
                    if (c4gx2 instanceof C49N) {
                        this.A07.add(c4gx2);
                    }
                }
                this.A03 = null;
            }
        }
    }

    public static void A04(C1Za c1Za, int i, int i2) {
        C02M.A00(i);
        c1Za.A03();
        c1Za.A05.A00(i2 - 1);
    }

    private final void A05(C4GX c4gx) {
        if (this.A02 == 0) {
            this.A06.add(c4gx);
            if (c4gx instanceof C49N) {
                this.A07.add(c4gx);
                return;
            }
            return;
        }
        List listA01 = this.A03;
        if (listA01 == null) {
            listA01 = AbstractC29301Ir.A01(1);
            this.A03 = listA01;
        }
        C24750yX.A0F(listA01);
        listA01.add(c4gx);
    }

    public final Boolean A06(KeyEvent keyEvent, int i) {
        A02();
        C02M.A05("FbActivityListeners.onKeyDown", 179775662);
        try {
            Iterator it = this.A07.iterator();
            Boolean boolCAm = null;
            int i2 = 0;
            while (it.hasNext()) {
                boolCAm = ((C49N) it.next()).CAm(this.A00, keyEvent, i);
                i2++;
                if (boolCAm != null) {
                    break;
                }
            }
            C02M.A00(1043020771);
            A03();
            this.A05.A00(i2 - 1);
            return boolCAm;
        } catch (Throwable th) {
            C02M.A00(-1072097216);
            A03();
            throw th;
        }
    }

    public final Boolean A07(KeyEvent keyEvent, int i) {
        A02();
        C02M.A05("FbActivityListeners.onKeyUp", -588276079);
        try {
            Iterator it = this.A07.iterator();
            Boolean boolCAs = null;
            int i2 = 0;
            while (it.hasNext()) {
                boolCAs = ((C49N) it.next()).CAs(this.A00, keyEvent, i);
                i2++;
                if (boolCAs != null) {
                    break;
                }
            }
            C02M.A00(-875045133);
            A03();
            this.A05.A00(i2 - 1);
            return boolCAs;
        } catch (Throwable th) {
            C02M.A00(799921313);
            A03();
            throw th;
        }
    }

    public final void A08() {
        A02();
        C02M.A05("FbActivityListeners.finish", -280541786);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).AUc(this.A00);
            }
            A01();
            C02M.A00(-293866112);
            A03();
        } catch (Throwable th) {
            C02M.A00(-2036062952);
            A03();
            throw th;
        }
    }

    public final void A09() {
        A02();
        C02M.A05("FbActivityListeners.onActivityCreate", -1490131782);
        try {
            Iterator it = this.A06.iterator();
            C24750yX.A0C(it);
            int i = 0;
            while (it.hasNext()) {
                C4GX c4gx = (C4GX) it.next();
                i++;
                Activity activity = this.A00;
                if (activity != null) {
                    if (activity.isFinishing()) {
                        break;
                    }
                    C02M.A05(AbstractC34521e6.A00(c4gx.getClass()), 177647799);
                    try {
                        c4gx.Bnp(this.A00);
                        C02M.A00(712909321);
                    } catch (Throwable th) {
                        C02M.A00(713230371);
                        throw th;
                    }
                } else {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
            }
            C02M.A00(-741485139);
            A03();
            this.A05.A00(i - 1);
        } catch (Throwable th2) {
            C02M.A00(-551060310);
            A03();
            throw th2;
        }
    }

    public final void A0A() {
        A02();
        C02M.A05("FbActivityListeners.onApplyThemeResource", -1225551862);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).BpU();
            }
            A01();
            C02M.A00(-360602710);
            A03();
        } catch (Throwable th) {
            C02M.A00(565523551);
            A03();
            throw th;
        }
    }

    public final void A0B() {
        A02();
        C02M.A05("FbActivityListeners.onConfigurationChanged", 1137321572);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).BxB();
            }
            A01();
            C02M.A00(-1789571093);
            A03();
        } catch (Throwable th) {
            C02M.A00(-1017783488);
            A03();
            throw th;
        }
    }

    public final void A0C() {
        A02();
        C02M.A05("FbActivityListeners.onContentChanged", -680664483);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Bxt();
            }
            A01();
            C02M.A00(1533189297);
            A03();
        } catch (Throwable th) {
            C02M.A00(-823849659);
            A03();
            throw th;
        }
    }

    public final void A0D() {
        A02();
        C02M.A05("FbActivityListeners.onCreateDialog", 1492285008);
        try {
            Iterator it = this.A07.iterator();
            int i = 0;
            while (it.hasNext()) {
                ((C49N) it.next()).Byb();
                i++;
            }
            C02M.A00(-1149808638);
            A03();
            this.A05.A00(i - 1);
        } catch (Throwable th) {
            C02M.A00(571105069);
            A03();
            throw th;
        }
    }

    public final void A0E() {
        A02();
        C02M.A05("FbActivityListeners.onDestroy", 616308016);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).C03(this.A00);
            }
            A01();
            C02M.A00(89817685);
            A03();
        } catch (Throwable th) {
            C02M.A00(-186406746);
            A03();
            throw th;
        }
    }

    public final void A0F() {
        A02();
        C02M.A05("FbActivityListeners.onKeyLongPress", -26268625);
        try {
            Iterator it = this.A07.iterator();
            int i = 0;
            while (it.hasNext()) {
                ((C49N) it.next()).CAr();
                i++;
            }
            C02M.A00(-358599298);
            A03();
            this.A05.A00(i - 1);
        } catch (Throwable th) {
            C02M.A00(1389401241);
            A03();
            throw th;
        }
    }

    public final void A0G() {
        this.A01 = false;
        A02();
        C02M.A05("FbActivityListeners.onPause", -498395143);
        try {
            Iterator it = this.A06.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                ((C4GX) it.next()).CJK(this.A00);
            }
            A01();
            C02M.A00(-1064679226);
            A03();
        } catch (Throwable th) {
            C02M.A00(-223417005);
            A03();
            throw th;
        }
    }

    public final void A0H() {
        A02();
        C02M.A05("FbActivityListeners.onPrepareDialog", 687284057);
        try {
            Iterator it = this.A07.iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                ((C49N) it.next()).CLm();
            }
            A04(this, 577836229, i);
        } catch (Throwable th) {
            C02M.A00(-1874991970);
            A03();
            throw th;
        }
    }

    public final void A0I() {
        A02();
        C02M.A05("FbActivityListeners.onPrepareOptionsMenu", -1186039755);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).CLv();
            }
            A01();
            C02M.A00(-2017827122);
            A03();
        } catch (Throwable th) {
            C02M.A00(596647941);
            A03();
            throw th;
        }
    }

    public final void A0J() {
        A00();
        A02();
        C02M.A05("FbActivityListeners.onResume", -2017871193);
        try {
            Iterator it = this.A06.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C4GX c4gx = (C4GX) it.next();
                C02M.A05(AbstractC34521e6.A00(c4gx.getClass()), 1212224750);
                try {
                    c4gx.CQZ(this.A00);
                    C02M.A00(-582653294);
                } catch (Throwable th) {
                    C02M.A00(179365913);
                    throw th;
                }
            }
            A01();
            C02M.A00(1627240335);
            A03();
        } catch (Throwable th2) {
            C02M.A00(82520664);
            A03();
            throw th2;
        }
    }

    public final void A0K() {
        A02();
        C02M.A05("FbActivityListeners.onResumeFragments", 27138216);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).CQf();
            }
            A01();
            C02M.A00(656350350);
            A03();
        } catch (Throwable th) {
            C02M.A00(-1738320561);
            A03();
            throw th;
        }
    }

    public final void A0L() {
        A02();
        C02M.A05("FbActivityListeners.onSearchRequested", 1123198891);
        try {
            Iterator it = this.A07.iterator();
            int i = 0;
            while (it.hasNext()) {
                ((C49N) it.next()).CSI();
                i++;
            }
            C02M.A00(1663968250);
            A03();
            this.A05.A00(i - 1);
        } catch (Throwable th) {
            C02M.A00(373192741);
            A03();
            throw th;
        }
    }

    public final void A0M() {
        A00();
        A02();
        C02M.A05("FbActivityListeners.onStart", -31554435);
        try {
            Iterator it = this.A06.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C4GX c4gx = (C4GX) it.next();
                C02M.A05(AbstractC34521e6.A00(c4gx.getClass()), 1254224912);
                try {
                    c4gx.CVj(this.A00);
                    C02M.A00(-1977841759);
                } catch (Throwable th) {
                    C02M.A00(1283630524);
                    throw th;
                }
            }
            A01();
            C02M.A00(2111051030);
            A03();
        } catch (Throwable th2) {
            C02M.A00(-192568119);
            A03();
            throw th2;
        }
    }

    public final void A0N() {
        A02();
        C02M.A05("FbActivityListeners.onStop", 1552892959);
        try {
            Iterator it = this.A06.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                ((C4GX) it.next()).CWu(this.A00);
            }
            A01();
            C02M.A00(-567937595);
            A03();
        } catch (Throwable th) {
            C02M.A00(-781311731);
            A03();
            throw th;
        }
    }

    public final void A0O() {
        A02();
        C02M.A05("FbActivityListeners.onTitleChanged", 1469503793);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).CaI();
            }
            A01();
            C02M.A00(-1345853628);
            A03();
        } catch (Throwable th) {
            C02M.A00(394197727);
            A03();
            throw th;
        }
    }

    public final void A0P() {
        A02();
        C02M.A05("FbActivityListeners.onTrimMemory", 1933100203);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Cbm();
            }
            A01();
            C02M.A00(1279300210);
            A03();
        } catch (Throwable th) {
            C02M.A00(1255634127);
            A03();
            throw th;
        }
    }

    public final void A0Q() {
        A02();
        C02M.A05("FbActivityListeners.onUserInteraction", -1764298469);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Cd0(this.A00);
            }
            A01();
            C02M.A00(1915239492);
            A03();
        } catch (Throwable th) {
            C02M.A00(-1763314711);
            A03();
            throw th;
        }
    }

    public final void A0R() {
        A02();
        C02M.A05("FbActivityListeners.onUserLeaveHint", -965952027);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Cd3(this.A00);
            }
            A01();
            C02M.A00(-1881102383);
            A03();
        } catch (Throwable th) {
            C02M.A00(-26044321);
            A03();
            throw th;
        }
    }

    public final void A0S() {
        A02();
        C02M.A05("FbActivityListeners.onWindowFocusChanged", 136529153);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Ceu();
            }
            A01();
            C02M.A00(-797931327);
            A03();
        } catch (Throwable th) {
            C02M.A00(1834476569);
            A03();
            throw th;
        }
    }

    public final void A0T(int i, int i2, Intent intent) {
        A02();
        C02M.A05("FbActivityListeners.onActivityResult", -1955364585);
        try {
            for (C49N c49n : this.A07) {
                if (c49n instanceof C46G) {
                    ((C46G) c49n).Bo2(this.A00, intent, i, i2);
                }
            }
            A01();
            C02M.A00(2081617337);
            A03();
        } catch (Throwable th) {
            C02M.A00(-2118536266);
            A03();
            throw th;
        }
    }

    public final void A0U(Activity activity) {
        this.A00 = activity;
    }

    public final void A0V(Intent intent) {
        A00();
        A02();
        C02M.A05("FbActivityListeners.onNewIntent", -1627367807);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).CHE(this.A00, intent);
            }
            A01();
            C02M.A00(-1732403031);
            A03();
        } catch (Throwable th) {
            C02M.A00(1519403155);
            A03();
            throw th;
        }
    }

    public final void A0W(Bundle bundle) {
        A02();
        C02M.A05("FbActivityListeners.onPostCreate", -1537007441);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).CLN(bundle);
            }
            A01();
            C02M.A00(1397529862);
            A03();
        } catch (Throwable th) {
            C02M.A00(-1751831682);
            A03();
            throw th;
        }
    }

    public final void A0X(Bundle bundle) {
        A02();
        C02M.A05("FbActivityListeners.onSaveInstanceState", -537580678);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).onSaveInstanceState(bundle);
            }
            A01();
            C02M.A00(1212120082);
            A03();
        } catch (Throwable th) {
            C02M.A00(-616643847);
            A03();
            throw th;
        }
    }

    public final void A0Y(Menu menu) {
        A02();
        C02M.A05("FbActivityListeners.onCreateOptionsMenu", -200224186);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Bye(menu);
            }
            A01();
            C02M.A00(-492264595);
            A03();
        } catch (Throwable th) {
            C02M.A00(-1149111797);
            A03();
            throw th;
        }
    }

    public final void A0Z(Fragment fragment) {
        A02();
        C02M.A05("FbActivityListeners.onAttachFragment", 934559197);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).Bph(this.A00, fragment);
            }
            A01();
            C02M.A00(-1073744155);
            A03();
        } catch (Throwable th) {
            C02M.A00(1741363174);
            A03();
            throw th;
        }
    }

    public final synchronized void A0a(C4GX c4gx) {
        A05(c4gx);
    }

    public final synchronized void A0b(C4GX c4gx) {
        if (this.A02 == 0) {
            C07260Aa.A00(this.A07).remove(c4gx);
            this.A06.remove(c4gx);
        } else {
            List listA0u = this.A04;
            if (listA0u == null) {
                listA0u = AnonymousClass001.A0u(1);
                this.A04 = listA0u;
            }
            listA0u.add(c4gx);
        }
    }

    public final void A0c(boolean z) {
        A02();
        C02M.A05("FbActivityListeners.onPictureInPictureModeChanged", 1661928356);
        try {
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                ((C49N) it.next()).CK5(this.A00, z);
            }
            A01();
            C02M.A00(2062909810);
            A03();
        } catch (Throwable th) {
            C02M.A00(322313087);
            A03();
            throw th;
        }
    }

    public final boolean A0d() {
        A02();
        C02M.A05("FbActivityListeners.onBackPressed", -397774479);
        try {
            Iterator it = this.A07.iterator();
            boolean z = false;
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i++;
                if (((C49N) it.next()).Bqs(this.A00)) {
                    z = true;
                    break;
                }
            }
            A04(this, 1511811288, i);
            return z;
        } catch (Throwable th) {
            C02M.A00(-1300432862);
            A03();
            throw th;
        }
    }

    public final boolean A0e() {
        boolean z;
        A00();
        A02();
        C02M.A05("FbActivityListeners.onBeforeActivityCreate", 1745674735);
        try {
            Iterator it = this.A07.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                C49N c49n = (C49N) it.next();
                i++;
                Activity activity = this.A00;
                if (activity == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (activity.isFinishing()) {
                    z = true;
                    break;
                }
                C02M.A05(AbstractC34521e6.A00(c49n.getClass()), -1012081346);
                try {
                    c49n.BrL(this.A00);
                    C02M.A00(636126452);
                } catch (Throwable th) {
                    C02M.A00(324048007);
                    throw th;
                }
            }
            C02M.A00(-301663138);
            A03();
            this.A05.A00(i - 1);
            if (!z) {
                Activity activity2 = this.A00;
                if (activity2 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (!activity2.isFinishing()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            C02M.A00(162431495);
            A03();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x003d, code lost:
    
        p000X.C02M.A00(-1388445208);
        A03();
        r6.A05.A00(r3 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x004c, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0f(Bundle bundle) {
        A00();
        A02();
        C02M.A05("FbActivityListeners.onBeforeSuperOnCreate", 823374683);
        try {
            Iterator it = this.A07.iterator();
            boolean z = false;
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ((C49N) it.next()).Brd(this.A00, bundle);
                i++;
                Activity activity = this.A00;
                if (activity == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (activity.isFinishing()) {
                    z = true;
                    break;
                }
            }
        } catch (Throwable th) {
            C02M.A00(-1084125077);
            A03();
            throw th;
        }
    }

    public final boolean A0g(MenuItem menuItem) {
        A02();
        C02M.A05("FbActivityListeners.onOptionsItemSelected", 1623552787);
        try {
            Iterator it = this.A07.iterator();
            boolean z = false;
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i++;
                if (((C49N) it.next()).CIi(menuItem)) {
                    z = true;
                    break;
                }
            }
            A04(this, 466917668, i);
            return z;
        } catch (Throwable th) {
            C02M.A00(-903211423);
            A03();
            throw th;
        }
    }

    public final boolean A0h(Throwable th) {
        A02();
        C02M.A05("FbActivityListeners.handleServiceException", -1058640876);
        try {
            Iterator it = this.A07.iterator();
            boolean z = false;
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i++;
                if (((C49N) it.next()).CTb(this.A00, th)) {
                    z = true;
                    break;
                }
            }
            A04(this, 314532058, i);
            return z;
        } catch (Throwable th2) {
            C02M.A00(-604380646);
            A03();
            throw th2;
        }
    }
}
