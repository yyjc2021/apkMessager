package p000X;

import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DUP implements EB0 {
    public final /* synthetic */ C25693C4o A00;

    public DUP(C25693C4o c25693C4o) {
        this.A00 = c25693C4o;
    }

    @Override // p000X.EB0
    public void AGU() {
        C25693C4o c25693C4o = this.A00;
        if (c25693C4o.A0I) {
            c25693C4o.A0I = false;
            AbstractC22359AkK.A1O(c25693C4o);
            AbstractC22363AkO.A14(c25693C4o);
            C25693C4o.A03(c25693C4o);
        }
    }

    @Override // p000X.EB0
    public void ByS(String str) {
    }

    @Override // p000X.EB0
    public void C85(int i) {
        String str;
        Window window;
        C25693C4o c25693C4o = this.A00;
        if (c25693C4o.A0I) {
            if (!c25693C4o.A0J) {
                AbstractC22359AkK.A1O(c25693C4o);
            }
            AbstractC22363AkO.A14(c25693C4o);
            C25693C4o.A03(c25693C4o);
        } else {
            c25693C4o.A1e();
            C25693C4o.A01(c25693C4o);
            FragmentActivity activity = c25693C4o.getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.setSoftInputMode(32);
            }
            LinearLayout linearLayout = c25693C4o.A03;
            if (linearLayout != null) {
                linearLayout.setPadding(0, 0, 0, AbstractC93744aC.A05(c25693C4o).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b) + i);
            }
            FbRelativeLayout fbRelativeLayout = c25693C4o.A0F;
            if (fbRelativeLayout != null) {
                fbRelativeLayout.setPadding(0, 0, 0, i + AbstractC93744aC.A05(c25693C4o).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
            }
            C25693C4o.A02(c25693C4o);
        }
        c25693C4o.A0I = !c25693C4o.A0I;
        C81433qH c81433qH = c25693C4o.A0B;
        if (c81433qH != null) {
            BS3 bs3 = c25693C4o.A0C;
            if (bs3 != null) {
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                boolean z = bs3.A0A;
                Note note = c25693C4o.A0A;
                str = "note";
                if (note != null) {
                    long j = note.A05;
                    long jA00 = BS3.A00(bs3);
                    Note note2 = c25693C4o.A0A;
                    if (note2 != null) {
                        long j2 = note2.A07;
                        C2KO c2ko = C2KO.A05;
                        C2KS c2ks = C2KS.A06;
                        EnumC81693qi enumC81693qi = EnumC81693qi.A0T;
                        BS3 bs32 = c25693C4o.A0C;
                        if (bs32 != null) {
                            c81433qH.A0E(enumC81693qi, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA00, j2, z, bs32.A09, false);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O("consumptionViewDataModel");
            throw C0RU.createAndThrow();
        }
        str = "notesLogger";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB0
    public void CNw(View view, BRQ brq, String str) {
    }

    @Override // p000X.EB0
    public void CPO(int i) {
        C25693C4o c25693C4o;
        View view;
        InputMethodManager inputMethodManager;
        String str;
        if ((i == 17 || i == 18) && (view = (c25693C4o = this.A00).mView) != null && (inputMethodManager = c25693C4o.A02) != null) {
            AbstractC22359AkK.A1A(view, inputMethodManager);
        }
        C25693C4o c25693C4o2 = this.A00;
        C26132CTd c26132CTd = c25693C4o2.A0D;
        if (c26132CTd == null) {
            str = "seenStateOperator";
        } else {
            Note note = c25693C4o2.A0A;
            if (note == null) {
                str = "note";
            } else {
                long j = note.A05;
                C81433qH c81433qH = c25693C4o2.A0B;
                if (c81433qH == null) {
                    str = "notesLogger";
                } else {
                    String str2 = c81433qH.A02;
                    C273418w.A0G(c26132CTd.A01);
                    if (C35791gc.A04(c26132CTd.A00)) {
                        ((C476027o) C273418w.A0D(c26132CTd.A02)).A01(str2, 2, j);
                    }
                    FhG fhG = ((EW8) c25693C4o2).A03;
                    if (fhG == null) {
                        return;
                    }
                    User user = c25693C4o2.A0G;
                    if (user != null) {
                        fhG.A0A(user);
                        return;
                    }
                    str = "paramUser";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB0
    public /* synthetic */ void CZN() {
    }

    @Override // p000X.EB0
    public void CZO() {
        C25693C4o.A02(this.A00);
    }

    @Override // p000X.EB0
    public /* synthetic */ void CZP() {
    }
}
