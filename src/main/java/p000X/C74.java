package p000X;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C74 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "AiVoiceOptionsFragment";
    public MediaPlayer A00;
    public InterfaceC30151EAl A01;
    public InterfaceC30126E9m A02;
    public MigColorScheme A03;
    public Integer A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C0K4 A08;

    public C74() {
        C0K4 c0k4A00 = C22392Aks.A00(C0RG.A0C, this, 34);
        this.A08 = c0k4A00;
        this.A07 = AbstractC22358AkJ.A0R(c0k4A00, 82584);
        this.A05 = AbstractC22354AkF.A0Q();
        this.A06 = AbstractC22358AkJ.A0R(this.A08, 66035);
    }

    public static final void A01(LithoView lithoView, BQM bqm, C74 c74, CQB cqb, List list) {
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c74.A08);
        MigColorScheme migColorSchemeA1a = c74.A1a();
        C22602AoL c22602AoLA01 = C22602AoL.A01(c74, 33);
        AbstractC165637oT.A1P(fbUserSessionA0C, migColorSchemeA1a, list);
        C24750yX.A0G(cqb, 5);
        C24580Bi5 c24580Bi5 = new C24580Bi5();
        c24580Bi5.A00 = fbUserSessionA0C;
        c24580Bi5.A02 = migColorSchemeA1a;
        c24580Bi5.A01 = bqm;
        c24580Bi5.A04 = list;
        c24580Bi5.A03 = cqb;
        c24580Bi5.A05 = c22602AoLA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24580Bi5);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A01 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1811593283);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-439526581, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(965768041);
        super.onDestroyView();
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer == null) {
            C24750yX.A0O("audioPlayer");
            throw C0RU.createAndThrow();
        }
        mediaPlayer.release();
        C0DX.A08(-2059139675, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-546965027);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A01;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034499);
        }
        C0DX.A08(1627521461, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1474553090);
        super.onStop();
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                MediaPlayer mediaPlayer2 = this.A00;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.stop();
                }
            }
            C0DX.A08(-1740985458, iA02);
            return;
        }
        C24750yX.A0O("audioPlayer");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ThreadKey threadKeyA0T;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = new MediaPlayer();
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A05);
        Object value = this.A08.getValue();
        Bundle bundle2 = this.mArguments;
        ThreadKey threadKey = null;
        if (bundle2 != null && (threadKeyA0T = AbstractC22355AkG.A0T(bundle2)) != null) {
            threadKey = threadKeyA0T;
        }
        Bundle bundle3 = this.mArguments;
        C2ON c2onA0H = AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("entry_point") : null);
        C24750yX.A0G(value, 0);
        C2J8.A05(c2onA0H, EnumC77263iL.A01, null, c2j8A0d, null, null, threadKey != null ? C18O.A0g(threadKey) : null, null, 1, 37, 7);
        if (((C43021uj) C273418w.A0D(this.A06)).A04()) {
            C22429AlT.A0D(this, AbstractC22355AkG.A0E(this), 18);
        }
        ((C26198CYe) C273418w.A0D(this.A07)).A01(requireContext(), AbstractC22355AkG.A0E(this));
        C22429AlT.A0D(this, AbstractC22355AkG.A0E(this), 17);
    }
}
