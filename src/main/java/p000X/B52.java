package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.p095ui.C0213x20b5e361;
import com.google.common.collect.ImmutableList;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B52 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "NotesSettingsFragment";
    public Context A02;
    public DialogInterfaceC37358Hog A03;
    public EnumC81693qi A04;
    public EnumC131656Hr A05;
    public FbUserSession A06;
    public C81443qI A07;
    public NotesAudienceControlType A08;
    public NotesAudienceControlType A09;
    public NotesCreationScreenInfoManager A0A;
    public C126815yE A0B;
    public ImmutableList A0C;
    public Long A0D;
    public boolean A0E;
    public InterfaceC875145m A0F;
    public LithoView A0G;
    public int A01 = 24;
    public int A00 = 24;
    public boolean A0H = true;
    public final C27045Cnw A0I = new C27045Cnw(this);

    public static final void A01(B52 b52) {
        InterfaceC875145m interfaceC875145m = b52.A0F;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj() || !b52.isAdded()) {
                return;
            }
            b52.getParentFragmentManager().A1P("NotesPreferenceFragment", C18N.A0G());
            InterfaceC875145m interfaceC875145m2 = b52.A0F;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh("NotesPreferenceFragment");
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A02(B52 b52, int i) {
        String str;
        LithoView lithoView = b52.A0G;
        if (lithoView != null) {
            FbUserSession fbUserSession = b52.A06;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                Context context = b52.A02;
                if (context == null) {
                    str = "context";
                } else {
                    MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(context, 66203);
                    C27045Cnw c27045Cnw = b52.A0I;
                    boolean zA03 = b52.A03();
                    NotesAudienceControlType notesAudienceControlType = b52.A09;
                    if (notesAudienceControlType == null) {
                        str = "selectedAudienceOptionTag";
                    } else {
                        int i2 = b52.A01;
                        InterfaceC875145m interfaceC875145m = b52.A0F;
                        if (interfaceC875145m == null) {
                            str = "contentViewManager";
                        } else {
                            C81443qI c81443qI = b52.A07;
                            if (c81443qI != null) {
                                EnumC131656Hr enumC131656Hr = b52.A05;
                                EnumC81693qi enumC81693qi = b52.A04;
                                Long l = b52.A0D;
                                C24750yX.A0J(migColorSchemeA0h, c27045Cnw);
                                C25121Bqo c25121Bqo = new C25121Bqo();
                                c25121Bqo.A04 = fbUserSession;
                                c25121Bqo.A06 = migColorSchemeA0h;
                                c25121Bqo.A09 = c27045Cnw;
                                c25121Bqo.A0B = zA03;
                                c25121Bqo.A08 = notesAudienceControlType;
                                c25121Bqo.A00 = i2;
                                c25121Bqo.A05 = interfaceC875145m;
                                c25121Bqo.A01 = i;
                                c25121Bqo.A07 = c81443qI;
                                c25121Bqo.A03 = enumC131656Hr;
                                c25121Bqo.A02 = enumC81693qi;
                                c25121Bqo.A0A = l;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c25121Bqo);
                                return;
                            }
                            str = "notesCreationLogger";
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A03() {
        String str;
        boolean z;
        boolean z2;
        C126815yE c126815yE = this.A0B;
        if (c126815yE == null) {
            str = "notesSharedPreferences";
        } else {
            NotesAudienceControlType notesAudienceControlType = this.A09;
            str = "selectedAudienceOptionTag";
            if (notesAudienceControlType != null) {
                NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.A03;
                NotesAudienceListType notesAudienceListType = notesAudienceControlType == notesAudienceControlType2 ? NotesAudienceListType.A02 : NotesAudienceListType.A03;
                C28061Ce c28061Ce = C126815yE.A05;
                int iAtr = C273418w.A0B(c126815yE.A01).Atr(AbstractC22356AkH.A0a(C28061Ce.A01, notesAudienceListType == NotesAudienceListType.A02 ? C126815yE.A03 : C126815yE.A02, c126815yE.A00), 0);
                NotesAudienceControlType notesAudienceControlType3 = this.A09;
                if (notesAudienceControlType3 != null) {
                    NotesAudienceControlType notesAudienceControlType4 = this.A08;
                    if (notesAudienceControlType4 != null) {
                        if (notesAudienceControlType3 == notesAudienceControlType4) {
                            z = this.A0E ? false : true;
                        }
                        boolean zA1P = AnonymousClass001.A1P(this.A00, this.A01);
                        if (notesAudienceControlType3 == notesAudienceControlType2) {
                            z2 = iAtr == 0;
                        }
                        return ((z || z2) && zA1P) ? false : true;
                    }
                    str = "oldSelectedAudienceType";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        this.A05 = (EnumC131656Hr) (bundle2 != null ? bundle2.getSerializable("original_entrypoint_key") : null);
        Bundle bundle3 = this.mArguments;
        this.A04 = (EnumC81693qi) (bundle3 != null ? bundle3.getSerializable("action_context_button_entrypoint_key") : null);
        Bundle bundle4 = this.mArguments;
        this.A0D = (Long) (bundle4 != null ? bundle4.getSerializable("previous_note_id_key") : null);
    }

    public final void A1X() {
        if (this.A0H) {
            this.A0H = false;
            A02(this, 0);
        }
        AbstractC42681u7.A02(null, new C0213x20b5e361(CoroutineExceptionHandler.Key, this), new C22416AlG(this, null, 3), AbstractC22355AkG.A0E(this), 2);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C81443qI c81443qI = this.A07;
        String str = "notesCreationLogger";
        if (c81443qI != null) {
            c81443qI.A07(6);
            C81443qI c81443qI2 = this.A07;
            if (c81443qI2 != null) {
                if (this.A06 != null) {
                    c81443qI2.A08(null, EnumC81693qi.A0O, this.A04, null, this.A05, this.A0D);
                    if (A03()) {
                        NotesAudienceControlType notesAudienceControlType = this.A08;
                        if (notesAudienceControlType == null) {
                            str = "oldSelectedAudienceType";
                        } else {
                            NotesAudienceControlType notesAudienceControlType2 = this.A09;
                            if (notesAudienceControlType2 == null) {
                                str = "selectedAudienceOptionTag";
                            } else if (notesAudienceControlType != notesAudienceControlType2 || this.A00 != this.A01) {
                                AbstractC272018e.A05(68401);
                                Context context = this.A02;
                                if (context != null) {
                                    MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
                                    C24750yX.A0I(context, migColorSchemeA0Y);
                                    C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
                                    c23061AwO.A0M(2132034933);
                                    c23061AwO.A05(2132029271);
                                    DDF.A03(c23061AwO, this, 133, 2132029269);
                                    DDF.A04(c23061AwO, this, 134, 2132029270);
                                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                                    this.A03 = dialogInterfaceC37358HogA0L;
                                    dialogInterfaceC37358HogA0L.show();
                                    return true;
                                }
                                str = "context";
                            }
                        }
                    }
                    A01(this);
                    return true;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2048670842);
        this.A02 = requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A06 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A0B = (C126815yE) C1C7.A05(fbUserSessionA0L, 83208);
            HTL htlA0H = AbstractC22355AkG.A0H(627);
            FbUserSession fbUserSession = this.A06;
            if (fbUserSession == null) {
                C24750yX.A0O("fbUserSession");
            } else {
                Context context = this.A02;
                if (context != null) {
                    this.A0A = htlA0H.A1G(context, fbUserSession);
                    C126815yE c126815yE = this.A0B;
                    if (c126815yE != null) {
                        NotesAudienceControlType notesAudienceControlTypeA01 = c126815yE.A01();
                        this.A08 = notesAudienceControlTypeA01;
                        this.A09 = notesAudienceControlTypeA01;
                        C126815yE c126815yE2 = this.A0B;
                        if (c126815yE2 != null) {
                            int iA00 = c126815yE2.A00();
                            this.A00 = iA00;
                            this.A01 = iA00;
                            FbUserSession fbUserSession2 = this.A06;
                            if (fbUserSession2 != null) {
                                this.A07 = (C81443qI) C1C7.A05(fbUserSession2, 83213);
                                C126815yE c126815yE3 = this.A0B;
                                if (c126815yE3 != null) {
                                    this.A09 = c126815yE3.A01();
                                    Context context2 = this.A02;
                                    if (context2 != null) {
                                        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context2);
                                        this.A0G = lithoViewA0N;
                                        C0DX.A08(493019932, iA02);
                                        return lithoViewA0N;
                                    }
                                    C24750yX.A0O("context");
                                }
                            }
                            C24750yX.A0O("fbUserSession");
                        }
                    }
                    C24750yX.A0O("notesSharedPreferences");
                } else {
                    C24750yX.A0O("context");
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1280867142);
        super.onDestroyView();
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A03;
        if (dialogInterfaceC37358Hog != null) {
            dialogInterfaceC37358Hog.dismiss();
        }
        this.A03 = null;
        this.A0G = null;
        C0DX.A08(667094718, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0F = AbstractC44921yC.A00(view);
        A1X();
    }
}
