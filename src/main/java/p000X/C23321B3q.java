package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B3q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23321B3q extends C62082rd {
    public static final String __redex_internal_original_name = "MessengerReelsViewerFragment";
    public LithoView A00;
    public MigColorScheme A01;
    public final C273418w A02;
    public final C26995Cmx A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C23321B3q() {
        C22603AoM c22603AoM = new C22603AoM(this, 36);
        C0K4 c0k4A00 = C22603AoM.A00(C0RG.A0C, new C22603AoM(this, 33), 34);
        this.A05 = AbstractC22352AkD.A0C(new C22603AoM(c0k4A00, 35), c22603AoM, new C90W(10, null, c0k4A00), AbstractC93734aB.A1G(C23124Axb.class));
        C03b c03bA01 = AnonymousClass016.A01(new C22603AoM(this, 32));
        this.A04 = c03bA01;
        this.A03 = new C26995Cmx(this);
        this.A02 = AbstractC22358AkJ.A0R(c03bA01, 81942);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = AbstractC22354AkF.A0h(context, 66204);
        Activity activityA1Q = A1Q();
        if (activityA1Q != null) {
            C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
            Window window = activityA1Q.getWindow();
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme == null) {
                C24750yX.A0O("darkColorScheme");
                throw C0RU.createAndThrow();
            }
            c93774aF.A02(window, migColorScheme);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(549335446);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA0Q);
        anonymousClass209A0a.A05 = new C1071551n(this);
        anonymousClass209A0a.A02 = this;
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA0Q);
        this.A00 = lithoViewA0Q;
        if (C18N.A1X(AbstractC165617oR.A0Q(((CSj) C273418w.A0D(this.A02)).A01), 72341426952149905L)) {
            ((C135586Xg) AbstractC22353AkE.A0u(this.A04.getValue(), 81975)).A00(this, "msgr_reels");
        }
        C0DX.A08(-2117416708, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C27846D9n c27846D9n;
        CUA cua;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundleRequireArguments = requireArguments();
        Context contextRequireContext = requireContext();
        String string = bundleRequireArguments.getString("initial_video_id");
        C23124Axb c23124Axb = (C23124Axb) this.A05.getValue();
        if (string != null) {
            String string2 = bundleRequireArguments.getString("initial_video_id");
            if (string2 == null) {
                throw AnonymousClass001.A0O();
            }
            boolean z = bundleRequireArguments.getBoolean("from_e2ee_thread", false);
            c27846D9n = c23124Axb.A01;
            FbUserSession fbUserSession = c23124Axb.A00;
            Integer num = C0RG.A0C;
            C18P.A1I(fbUserSession, num);
            cua = new CUA();
            cua.A00 = fbUserSession;
            cua.A01 = num;
            cua.A02 = string2;
            cua.A03 = z;
        } else {
            c27846D9n = c23124Axb.A01;
            c27846D9n.A04.D60(C17700kr.A00);
            c27846D9n.A03.D60(null);
            FbUserSession fbUserSession2 = c23124Axb.A00;
            Integer num2 = C0RG.A00;
            C18P.A1I(fbUserSession2, num2);
            cua = new CUA();
            cua.A00 = fbUserSession2;
            cua.A01 = num2;
            cua.A02 = null;
            cua.A03 = false;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c27846D9n.A02(contextRequireContext, cua);
        C22411AlB.A0G(this, null, AbstractC22355AkG.A0E(this), 19);
    }
}
