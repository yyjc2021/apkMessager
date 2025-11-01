package com.facebook.presence.note.music.musicpicker;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.fetcher.MusicListGraphQLOptimalFetcher;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AnonymousClass016;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25114Bqh;
import p000X.C27042Cnt;
import p000X.C27185CqG;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27421Cun;
import p000X.C29039Dm1;
import p000X.C29497Dta;
import p000X.C29498Dtb;
import p000X.C29681Dwa;
import p000X.C30007E4w;
import p000X.DQA;
import p000X.EnumC131656Hr;
import p000X.EnumC25902CJa;
import p000X.EnumC26022CNw;
import p000X.EnumC81693qi;
import p000X.InterfaceC82773sf;
import p000X.InterfaceC880948m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MusicPickerBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public static final C27421Cun A0K = new C27421Cun();
    public long A00;
    public InputMethodManager A01;
    public EnumC81693qi A02;
    public EnumC131656Hr A03;
    public LithoView A04;
    public MusicListGraphQLOptimalFetcher A05;
    public MusicData A06;
    public Integer A07;
    public String A08;
    public List A09;
    public Function0 A0A;
    public Function3 A0B;
    public boolean A0C;
    public InterfaceC880948m A0D;
    public final C273418w A0E;
    public final InterfaceC82773sf A0F = new DQA(this, 2);
    public final C27042Cnt A0G = new C27042Cnt(this);
    public final String A0H;
    public final C0K4 A0I;
    public final C0K4 A0J;

    public MusicPickerBottomSheetFragment() {
        Integer num = C0RG.A0C;
        this.A0J = C29681Dwa.A00(num, this, 22);
        this.A0I = AnonymousClass016.A00(num, C29497Dta.A00);
        this.A00 = LocationComponentOptions.STALE_STATE_DELAY_MS;
        this.A0B = C30007E4w.A00;
        this.A0A = C29498Dtb.A00;
        this.A0E = C273518x.A00(83212);
        this.A09 = C17700kr.A00;
        this.A0H = C18P.A0i();
        this.A08 = "";
        this.A07 = C0RG.A01;
    }

    public static final void A06(MusicPickerBottomSheetFragment musicPickerBottomSheetFragment, EnumC25902CJa enumC25902CJa) {
        EnumC26022CNw enumC26022CNw;
        if (enumC25902CJa == EnumC25902CJa.A02) {
            C273418w.A0C(((C27185CqG) C273418w.A0D(musicPickerBottomSheetFragment.A0E)).A01).markerPoint(913384463, "music_songs_received");
        }
        LithoView lithoView = musicPickerBottomSheetFragment.A04;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = musicPickerBottomSheetFragment.fbUserSession;
        List list = musicPickerBottomSheetFragment.A09;
        long j = musicPickerBottomSheetFragment.A00;
        String str = musicPickerBottomSheetFragment.A08;
        MigColorScheme migColorSchemeA1U = musicPickerBottomSheetFragment.A1U();
        InterfaceC82773sf interfaceC82773sf = musicPickerBottomSheetFragment.A0F;
        C27042Cnt c27042Cnt = musicPickerBottomSheetFragment.A0G;
        EnumC131656Hr enumC131656Hr = musicPickerBottomSheetFragment.A03;
        EnumC81693qi enumC81693qi = musicPickerBottomSheetFragment.A02;
        int iIntValue = musicPickerBottomSheetFragment.A07.intValue();
        if (iIntValue == 0) {
            enumC26022CNw = EnumC26022CNw.A09;
        } else if (iIntValue == 1) {
            enumC26022CNw = EnumC26022CNw.A08;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            enumC26022CNw = EnumC26022CNw.A07;
        }
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A0u(2, list, str, migColorSchemeA1U, interfaceC82773sf);
        C24750yX.A0G(c27042Cnt, 7);
        C25114Bqh c25114Bqh = new C25114Bqh();
        c25114Bqh.A04 = fbUserSession;
        c25114Bqh.A0A = list;
        c25114Bqh.A00 = j;
        c25114Bqh.A09 = str;
        c25114Bqh.A06 = migColorSchemeA1U;
        c25114Bqh.A05 = interfaceC82773sf;
        c25114Bqh.A07 = c27042Cnt;
        c25114Bqh.A08 = enumC25902CJa;
        c25114Bqh.A02 = enumC131656Hr;
        c25114Bqh.A01 = enumC81693qi;
        c25114Bqh.A03 = enumC26022CNw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c25114Bqh);
    }

    public static final void A0B(MusicPickerBottomSheetFragment musicPickerBottomSheetFragment, boolean z) {
        InterfaceC880948m interfaceC880948m = musicPickerBottomSheetFragment.A0D;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        musicPickerBottomSheetFragment.A0D = AbstractC22353AkE.A16(new C0207x375b0aed(CoroutineExceptionHandler.Key, musicPickerBottomSheetFragment, C273518x.A00(100977)), new C29039Dm1(musicPickerBottomSheetFragment, null, 8, z), AbstractC22355AkG.A0E(musicPickerBottomSheetFragment));
    }

    public final void A1c(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        if (c0x0.A0a("MusicPickerBottomSheetFragment") == null && C0A8.A01(c0x0)) {
            A0x(c0x0, "MusicPickerBottomSheetFragment");
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-361871339);
        super.onCreate(bundle);
        this.A01 = AbstractC22361AkM.A07(requireContext());
        this.A05 = (MusicListGraphQLOptimalFetcher) AbstractC22353AkE.A0r(this, 83316);
        this.A00 = requireArguments().getLong("arg_snippet_duration_ms");
        Serializable serializable = requireArguments().getSerializable("arg_original_entrypoint");
        this.A03 = serializable instanceof EnumC131656Hr ? (EnumC131656Hr) serializable : null;
        Serializable serializable2 = requireArguments().getSerializable("arg_action_context_button_entrypoint");
        this.A02 = serializable2 instanceof EnumC81693qi ? (EnumC81693qi) serializable2 : null;
        Integer num = AbstractC22354AkF.A1b()[requireArguments().getInt("arg_product")];
        this.A07 = num;
        this.overrideColorScheme = num == C0RG.A00 ? AbstractC22361AkM.A0W(this) : null;
        MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher = this.A05;
        if (musicListGraphQLOptimalFetcher == null) {
            C24750yX.A0O("musicListGraphQLOptimalFetcher");
            throw C0RU.createAndThrow();
        }
        musicListGraphQLOptimalFetcher.A01();
        A0B(this, false);
        C0DX.A08(-58652664, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-474396510);
        super.onDestroy();
        MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher = this.A05;
        if (musicListGraphQLOptimalFetcher == null) {
            C24750yX.A0O("musicListGraphQLOptimalFetcher");
            throw C0RU.createAndThrow();
        }
        musicListGraphQLOptimalFetcher.A01();
        C0DX.A08(485739725, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C273418w.A0C(((C27185CqG) C273418w.A0D(this.A0E)).A01).markerEnd(913384463, (short) 4);
        if (this.A06 == null) {
            this.A0A.invoke();
            this.mHost.A03.A1P("MusicPickerBottomSheetFragment", C18N.A0G());
        }
    }
}
