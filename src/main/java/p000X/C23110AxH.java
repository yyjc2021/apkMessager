package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import java.util.Collection;
import java.util.Set;

/* renamed from: X.AxH */
/* loaded from: classes6.dex */
public final class C23110AxH extends AndroidViewModel {
    public FbUserSession A00;
    public BSW A01;
    public MsgrQuicksnapAudienceList A02;
    public Set A03;
    public boolean A04;
    public boolean A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0WC A0C;
    public final C0WC A0D;
    public final C0WC A0E;
    public final C0WC A0F;
    public final C0WC A0G;
    public final C0WF A0H;
    public final C0WF A0I;
    public final C0WF A0J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23110AxH(Application application) {
        super(application);
        C24750yX.A0G(application, 1);
        this.A06 = C273318u.A00(164233);
        this.A07 = C273318u.A00(82757);
        Integer num = C0RG.A0C;
        this.A08 = C22603AoM.A00(num, this, 4);
        this.A0A = C22603AoM.A00(num, this, 6);
        this.A09 = C22603AoM.A00(num, this, 5);
        this.A0B = AnonymousClass016.A00(num, new C90W(4, application, this));
        this.A0F = AbstractC07270Ab.A00(null);
        C17700kr c17700kr = C17700kr.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(c17700kr);
        this.A0C = c0vwA00;
        this.A0H = AbstractC22352AkD.A0z(c0vwA00);
        C0VW c0vwA002 = AbstractC07270Ab.A00(c17700kr);
        this.A0D = c0vwA002;
        this.A0J = AbstractC22352AkD.A0z(c0vwA002);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BSW(C0RG.A00, "", "", "", 0, false, false, false));
        this.A0E = c0vwA10;
        this.A0I = AbstractC22352AkD.A0z(c0vwA10);
        this.A0G = AbstractC07270Ab.A00(C18170lm.A00);
    }

    public static final Set A00(C23110AxH c23110AxH) {
        Set set = (Set) c23110AxH.A0G.getValue();
        Set set2 = c23110AxH.A03;
        if (set2 != null) {
            return AbstractC061104s.A02(set2, set);
        }
        C24750yX.A0O("initialSelectedUsers");
        throw C0RU.createAndThrow();
    }

    public static /* synthetic */ boolean A01(C23110AxH c23110AxH, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = ((BSW) c23110AxH.A0I.getValue()).A02;
        }
        if ((i & 2) != 0) {
            str2 = ((BSW) c23110AxH.A0I.getValue()).A03;
        }
        BSW bsw = c23110AxH.A01;
        String str3 = "initialListUiModel";
        if (bsw != null) {
            if (C24750yX.areEqual(bsw.A02, str) || AbstractC18130li.A0Q(str)) {
                BSW bsw2 = c23110AxH.A01;
                if (bsw2 != null) {
                    if (C24750yX.areEqual(bsw2.A03, str2) && A00(c23110AxH).isEmpty()) {
                        Set set = c23110AxH.A03;
                        if (set == null) {
                            str3 = "initialSelectedUsers";
                        } else if (AbstractC061104s.A02((Iterable) c23110AxH.A0G.getValue(), set).isEmpty()) {
                            return false;
                        }
                    }
                }
            }
            if (!((Collection) c23110AxH.A0G.getValue()).isEmpty()) {
                return true;
            }
            C0WF c0wf = c23110AxH.A0I;
            return ((BSW) c0wf.getValue()).A05 && !((BSW) c0wf.getValue()).A06;
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    public final void A02(C5P c5p, boolean z) {
        C0WC c0wc = this.A0G;
        Set setA0w = AbstractC12100Xa.A0w((Iterable) c0wc.getValue());
        String str = c5p.A00;
        if (z) {
            setA0w.add(str);
        } else {
            setA0w.remove(str);
        }
        C0VW.A00(null, setA0w, (C0VW) c0wc);
        C0WC c0wc2 = this.A0E;
        BSW bsw = (BSW) c0wc2.getValue();
        int size = setA0w.size();
        c0wc2.D60(BSW.A00(AbstractC22354AkF.A0t(A01(this, null, null, 3) ? 1 : 0), bsw.A02, bsw.A03, bsw.A04, size, bsw.A06, bsw.A07, bsw.A05));
    }
}
