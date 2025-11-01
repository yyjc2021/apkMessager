package com.facebook.presence.note.music.snippeteditor;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C25224Bsb;
import p000X.C27043Cnu;
import p000X.C29518Dtv;
import p000X.C29681Dwa;
import p000X.C30009E4y;
import p000X.EnumC131656Hr;
import p000X.EnumC81693qi;
import p000X.HT6;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MusicNotesSnippetEditorFragment extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public LyricsEntry A01;
    public MusicData A02;
    public Long A04;
    public boolean A08;
    public boolean A09;
    public EnumC81693qi A0B;
    public EnumC131656Hr A0C;
    public boolean A0D;
    public List A05 = C17700kr.A00;
    public long A0A = LocationComponentOptions.STALE_STATE_DELAY_MS;
    public Function3 A07 = C30009E4y.A00;
    public final Function3 A0E = new HT6(this, 26);
    public Function0 A06 = C29518Dtv.A00;
    public Integer A03 = C0RG.A01;

    public static final void A06(MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment) {
        C27043Cnu c27043Cnu = new C27043Cnu(musicNotesSnippetEditorFragment);
        AbstractC272018e.A05(83179);
        boolean zA1X = C18N.A1X(C1CO.A05(musicNotesSnippetEditorFragment.fbUserSession), 72341328168688409L);
        long j = musicNotesSnippetEditorFragment.A0A;
        if (zA1X && j < 0) {
            j = 0;
        }
        LithoView lithoView = musicNotesSnippetEditorFragment.A00;
        if (lithoView != null) {
            FbUserSession fbUserSession = musicNotesSnippetEditorFragment.fbUserSession;
            MigColorScheme migColorSchemeA1U = musicNotesSnippetEditorFragment.A1U();
            Integer num = musicNotesSnippetEditorFragment.A03;
            MusicData musicData = musicNotesSnippetEditorFragment.A02;
            if (musicData == null) {
                C24750yX.A0O("musicData");
                throw C0RU.createAndThrow();
            }
            List list = musicNotesSnippetEditorFragment.A05;
            boolean z = musicNotesSnippetEditorFragment.A08;
            C29681Dwa c29681DwaA01 = C29681Dwa.A01(musicNotesSnippetEditorFragment, 35);
            Function3 function3 = musicNotesSnippetEditorFragment.A0E;
            C29681Dwa c29681DwaA012 = C29681Dwa.A01(musicNotesSnippetEditorFragment, 36);
            C29681Dwa c29681DwaA013 = C29681Dwa.A01(musicNotesSnippetEditorFragment, 37);
            Long l = musicNotesSnippetEditorFragment.A04;
            LyricsEntry lyricsEntry = musicNotesSnippetEditorFragment.A01;
            boolean z2 = musicNotesSnippetEditorFragment.A0D;
            EnumC131656Hr enumC131656Hr = musicNotesSnippetEditorFragment.A0C;
            EnumC81693qi enumC81693qi = musicNotesSnippetEditorFragment.A0B;
            C18Q.A0W(fbUserSession, migColorSchemeA1U, num);
            AbstractC93744aC.A1L(list, 6, function3);
            C25224Bsb c25224Bsb = new C25224Bsb();
            c25224Bsb.A03 = fbUserSession;
            c25224Bsb.A04 = migColorSchemeA1U;
            c25224Bsb.A08 = num;
            c25224Bsb.A06 = musicData;
            c25224Bsb.A00 = j;
            c25224Bsb.A0A = list;
            c25224Bsb.A0F = z;
            c25224Bsb.A07 = c27043Cnu;
            c25224Bsb.A0D = c29681DwaA01;
            c25224Bsb.A0E = function3;
            c25224Bsb.A0C = c29681DwaA012;
            c25224Bsb.A0B = c29681DwaA013;
            c25224Bsb.A09 = l;
            c25224Bsb.A05 = lyricsEntry;
            c25224Bsb.A0G = z2;
            c25224Bsb.A02 = enumC131656Hr;
            c25224Bsb.A01 = enumC81693qi;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25224Bsb);
        }
    }

    @Override // p000X.C4C1
    public void A19() {
        if (this.A03 == C0RG.A00) {
            A0z();
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable thA0i;
        int i;
        Parcelable.Creator creator;
        int iA02 = C0DX.A02(-1166773329);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(MusicData.class.getDeclaredField("CREATOR"));
        if (creatorA0F != null) {
            Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundleRequireArguments, creatorA0F, MusicData.class, "arg_music_data");
            if (parcelableA0I != null) {
                this.A02 = (MusicData) parcelableA0I;
                this.A0A = requireArguments().getLong("arg_snippet_duration_ms");
                this.A08 = requireArguments().getBoolean("arg_can_select_lyrics");
                this.A04 = AbstractC22356AkH.A0j(requireArguments(), "arg_start_time_ms");
                Bundle bundleRequireArguments2 = requireArguments();
                Object objA0r = AbstractC22355AkG.A0r(LyricsEntry.class);
                if ((objA0r instanceof Parcelable.Creator) && (creator = (Parcelable.Creator) objA0r) != null) {
                    this.A01 = (LyricsEntry) AbstractC22358AkJ.A0I(bundleRequireArguments2, creator, LyricsEntry.class, "arg_pre_selected_lyrics");
                    this.A0D = requireArguments().getBoolean("arg_edit_mode");
                    Serializable serializable = requireArguments().getSerializable("arg_original_entrypoint");
                    this.A0C = serializable instanceof EnumC131656Hr ? (EnumC131656Hr) serializable : null;
                    Serializable serializable2 = requireArguments().getSerializable("arg_action_context_button_entrypoint");
                    this.A0B = serializable2 instanceof EnumC81693qi ? (EnumC81693qi) serializable2 : null;
                    Integer num = AbstractC22354AkF.A1b()[requireArguments().getInt("arg_product")];
                    this.A03 = num;
                    this.overrideColorScheme = num == C0RG.A00 ? AbstractC22361AkM.A0W(this) : null;
                    C0DX.A08(1232263546, iA02);
                    return;
                }
                thA0i = AbstractC22361AkM.A0i(LyricsEntry.class);
                i = -484939129;
            } else {
                thA0i = AnonymousClass001.A0O();
                i = 1513510577;
            }
        } else {
            thA0i = AbstractC22361AkM.A0i(MusicData.class);
            i = 1020510446;
        }
        C0DX.A08(i, iA02);
        throw thA0i;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1775668283);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-374893302, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (this.A09) {
            return;
        }
        this.A06.invoke();
        this.mHost.A03.A1P("MusicNotesSnippetEditorComponent", C18N.A0G());
    }
}
