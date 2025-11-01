package p000X;

import android.os.Bundle;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F4D extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MessengerSupportInboxItemDetailFragment";
    public FbUserSession A00;
    public final C273418w A04 = AbstractC165607oQ.A0K();
    public final C273418w A02 = C273318u.A02(this, 100077);
    public final C273418w A01 = C273318u.A00(100079);
    public final C273418w A03 = C27791Ba.A01(this, 49494);
    public final C52082Sn A05 = new C52082Sn();

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        if (this.mArguments != null) {
            C34400GPo c34400GPo = (C34400GPo) C273418w.A0D(this.A02);
            Bundle bundle2 = this.mArguments;
            String string = bundle2 != null ? bundle2.getString("item_id") : null;
            C0CO.A02(string);
            c34400GPo.A02 = string;
        }
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        Bundle bundle;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || (bundle = this.mArguments) == null) {
            return;
        }
        String string = bundle.getString("item_id");
        Bundle bundle2 = this.mArguments;
        String string2 = bundle2 != null ? bundle2.getString("screen_title") : null;
        if (string == null) {
            A1b();
            return;
        }
        if (string2 == null) {
            string2 = "";
        }
        A1c();
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        new C44101wk(requireContext(), null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 6);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132027583;
        c27605CyS.A04 = string2;
        C27357CtL c27357CtLA00 = c27605CyS.A00();
        C26u c26uA00 = C26D.A00(c41681s6A0I);
        C2Sd c2SdA05 = C2SV.A05(c41681s6A0I);
        C2SW c2sw = new C2SW();
        C2SX c2sx = new C2SX();
        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
        c44261x0A00.A01(EnumC44251wz.A03);
        c2sx.A00 = c44261x0A00.A00();
        AbstractC22358AkJ.A1L(c2sw, c2sx.A00(), c2SdA05);
        C52082Sn c52082Sn = this.A05;
        c2SdA05.A2X(c52082Sn);
        BZ3 bz3A05 = C25470Bx8.A05(c41681s6A0I);
        bz3A05.A2P(2132023194);
        RunnableC35979H9z runnableC35979H9z = new RunnableC35979H9z(this);
        C25470Bx8 c25470Bx8 = bz3A05.A01;
        c25470Bx8.A03 = runnableC35979H9z;
        c25470Bx8.A04 = true;
        int iB7S = A1a().B7S();
        C25470Bx8 c25470Bx82 = bz3A05.A01;
        c25470Bx82.A00 = iB7S;
        c25470Bx82.A01 = Layout.Alignment.ALIGN_NORMAL;
        C1GB c1gbA2N = bz3A05.A2N();
        C24750yX.A0C(c1gbA2N);
        c2SdA05.A2T(c1gbA2N);
        Ez8 ez8 = new Ez8();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        ez8.A00 = fbUserSession;
        ez8.A04 = this;
        ez8.A01 = c52082Sn;
        ez8.A05 = A1a();
        ez8.A03 = (C34400GPo) C273418w.A0D(this.A02);
        ez8.A06 = string;
        ez8.A02 = (C33793Fvo) C273418w.A0D(this.A01);
        c2SdA05.A2W(ez8);
        C24134Bat c24134BatA1Z = A1Z(AbstractC165607oQ.A0X(c26uA00, c2SdA05.A2N()), c41681s6A0I, c27357CtLA00);
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            ECI.A1N(c24134BatA1Z, c41681s6A0I, lithoView);
        } else {
            componentTree.A0L(c24134BatA1Z);
        }
    }

    public void A1e(boolean z) {
        C273418w.A0E(this.A04).execute(new HC0(this, z));
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1129680636);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(1583470156, iA05);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1898761737);
        super.onStart();
        ((C34400GPo) C273418w.A0D(this.A02)).A01 = this;
        C0DX.A08(1748507271, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-320619074);
        super.onStop();
        ((C34400GPo) C273418w.A0D(this.A02)).A01 = null;
        C0DX.A08(-163774548, iA02);
    }
}
