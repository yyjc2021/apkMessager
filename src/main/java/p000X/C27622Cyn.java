package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.List;

/* renamed from: X.Cyn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27622Cyn {
    public final /* synthetic */ C23324B3t A00;

    public C27622Cyn(C23324B3t c23324B3t) {
        this.A00 = c23324B3t;
    }

    public void A00() {
        String str;
        C23324B3t c23324B3t = this.A00;
        C27606CyT c27606CyT = c23324B3t.A01;
        if (c27606CyT == null) {
            str = "mediaManagerLogger";
        } else if (c23324B3t.A00 == null) {
            str = "fbUserSession";
        } else {
            c27606CyT.A01("MEDIA_MANAGER_DELETE_CLICK", "SURFACE", "MEDIA_GALLERY");
            AbstractC272018e.A05(68401);
            D9E d9e = c23324B3t.A02;
            if (d9e == null) {
                str = "viewData";
            } else {
                int iA05 = AbstractC22359AkK.A05((List) d9e.A04.getValue());
                Context contextRequireContext = c23324B3t.requireContext();
                MigColorScheme migColorScheme = c23324B3t.A03;
                if (migColorScheme != null) {
                    C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                    c23061AwO.A0P(AbstractC22360AkL.A0r(AbstractC93744aC.A05(c23324B3t), iA05, R.plurals._name_removed__res_0x7f120065));
                    c23061AwO.A0J(c23324B3t.getString(2132025366));
                    DDF.A01(c23061AwO, c23324B3t.getString(2132025364), c23324B3t, 129);
                    c23061AwO.A0F(new DDF(c23324B3t, 130), c23324B3t.getString(2132025367));
                    c23061AwO.A03();
                    return;
                }
                str = "colorScheme";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A01() {
        String str;
        C23324B3t c23324B3t = this.A00;
        C27606CyT c27606CyT = c23324B3t.A01;
        if (c27606CyT == null) {
            str = "mediaManagerLogger";
        } else if (c23324B3t.A00 == null) {
            str = "fbUserSession";
        } else {
            c27606CyT.A01("MEDIA_MANAGER_SAVE_CLICK", "SURFACE", "MEDIA_GALLERY");
            D9E d9e = c23324B3t.A02;
            if (d9e != null) {
                Context contextRequireContext = c23324B3t.requireContext();
                C24750yX.A0G(C29908E1b.A00, 1);
                D9E.A00(d9e).A01("MEDIA_MANAGER_SAVE_CLICK", "SURFACE", "MEDIA_GALLERY");
                List list = (List) d9e.A04.getValue();
                if (list == null) {
                    list = C17700kr.A00;
                }
                D9E.A01(contextRequireContext, d9e, list);
                return;
            }
            str = "viewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A02() {
        D9E d9e = this.A00.A02;
        if (d9e == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        D9E.A00(d9e).A00("MEDIA_MANAGER_SELECT_CLICK");
        MutableLiveData mutableLiveData = d9e.A05;
        if (mutableLiveData.getValue() == CKC.A04) {
            AbstractC22357AkI.A0G(d9e.A07).A00(mutableLiveData, CKC.A06);
        }
    }
}
