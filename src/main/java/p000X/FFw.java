package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.model.UserSmsIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class FFw extends AbstractC35871H5j implements InterfaceC36424HSe {
    public HMN A00;
    public HMO A01;
    public String A02;
    public Set A03;
    public final C30239EEm A04;

    public FFw(C1BC c1bc) {
        super.A04 = C0RG.A01;
        this.A05 = new Object();
        super.A03 = c1bc;
        super.A01 = new EO7(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = new C30239EEm();
    }

    public static ImmutableList A01(AbstractC35871H5j abstractC35871H5j, CharSequence charSequence) {
        Object obj = abstractC35871H5j.A05(charSequence).A01;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.contacts.picker.ContactPickerFilterResult");
        ImmutableList immutableListA01 = ((C34381GKv) obj).A01();
        C24750yX.A0C(immutableListA01);
        return immutableListA01;
    }

    public boolean A07(UserIdentifier userIdentifier) {
        if (userIdentifier instanceof UserSmsIdentifier) {
            String str = ((UserSmsIdentifier) userIdentifier).A01;
            if (!AbstractC29281Ij.A09(str)) {
                C24750yX.A0F(str);
                if (str.length() > 63 || !C18O.A1V(str, A2L.A01)) {
                }
                return false;
            }
            Iterator it = this.A03.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof UserFbidIdentifier) {
                    return true;
                }
            }
            return false;
        }
        if (userIdentifier instanceof UserFbidIdentifier) {
            for (UserIdentifier userIdentifier2 : this.A03) {
                if (userIdentifier2 instanceof UserSmsIdentifier) {
                    String str2 = ((UserSmsIdentifier) userIdentifier2).A01;
                    if (!AbstractC29281Ij.A09(str2)) {
                        C24750yX.A0F(str2);
                        if (str2.length() <= 63 && C18O.A1V(str2, A2L.A01)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A08(UserIdentifier userIdentifier) {
        Set set = this.A03;
        if (set == null || set.isEmpty()) {
            return false;
        }
        return this.A03.contains(userIdentifier) | (this.A03.iterator().next().getClass() != userIdentifier.getClass());
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A04.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    public void BTM(HMO hmo) {
        this.A01 = hmo;
        this.A03 = AnonymousClass001.A0x();
        this.A02 = null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A04.A01(hnx);
    }

    public void Cw2(ImmutableList immutableList) {
        this.A03.clear();
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                this.A03.add(it.next());
            }
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str = (String) obj;
        if (!(this instanceof EY6) && !(this instanceof EY2)) {
            if (this instanceof EY5) {
                return new EMV(A01(this, str), C0RG.A0j);
            }
            if (this instanceof EY3) {
                return ECG.A0Z(A01(this, str));
            }
            AU0(null, str);
            return EMV.A05;
        }
        return ECG.A0Z(A01(this, str));
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4E(HMN hmn) {
        if (!(this instanceof EY3)) {
            this.A00 = hmn;
            return;
        }
        EY3 ey3 = (EY3) this;
        ((FFw) ey3).A00 = hmn;
        ey3.A06.D4E(hmn);
        ey3.A05.D4E(hmn);
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4X(String str) {
        if (!(this instanceof EY3)) {
            this.A02 = str;
            return;
        }
        EY3 ey3 = (EY3) this;
        C24750yX.A0G(str, 0);
        ey3.A06.D4X(str);
        ey3.A05.D4X(str);
        ((FFw) ey3).A02 = str;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this instanceof EY5 ? "ContactPickerServerBlendedResultCacheFilter" : this instanceof EY3 ? "ContactPickerLocalBlendedSearchFilter" : this instanceof EY4 ? "ContactPickerTincanThreadsFilter" : "AbstractContactPickerListFilter";
    }
}
