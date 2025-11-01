package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.C4o */
/* loaded from: classes6.dex */
public final class C25693C4o extends EW8 {
    public static final String __redex_internal_original_name = "MontageViewerNoteMidCardFragment";
    public Context A00;
    public View A01;
    public InputMethodManager A02;
    public LinearLayout A03;
    public FbUserSession A04;
    public MontageViewerControlsContainer A05;
    public MontageProgressIndicatorView A06;
    public MontageViewerQuickRepliesOverlay A07;
    public NavigationTrigger A08;
    public C33151bO A09;
    public Note A0A;
    public C81433qH A0B;
    public BS3 A0C;
    public C26132CTd A0D;
    public FbRelativeLayout A0E;
    public FbRelativeLayout A0F;
    public User A0G;
    public Integer A0H;
    public boolean A0I;
    public boolean A0J;
    public int A0K;
    public View.OnLayoutChangeListener A0L;
    public View A0M;
    public FrameLayout A0N;
    public LithoView A0O;
    public LithoView A0P;
    public C145146q2 A0Q;
    public C51S A0R;
    public CXF A0S;
    public NavigationTrigger A0T;
    public MigColorScheme A0U;
    public C27332Csq A0V;
    public HU6 A0W;
    public EnumC51172Oe A0X;
    public boolean A0Y;
    public final C46M A0i = (C46M) C272118f.A01(65608);
    public final C78543ks A0f = AbstractC22358AkJ.A0O();
    public final C273418w A0a = C273518x.A00(98436);
    public final C273418w A0Z = AbstractC22354AkF.A0P();
    public final C1071651o A0b = new C1071651o(C0RG.A00);
    public final InterfaceC17960lN A0e = C18P.A0P();
    public final Handler A0d = AbstractC22358AkJ.A0H();
    public final HXO A0g = (HXO) AbstractC272018e.A05(100821);
    public final DUP A0h = new DUP(this);
    public final DUK A0c = new DUK(this, 0);

    public static final void A01(C25693C4o c25693C4o) {
        InputMethodManager inputMethodManager;
        C27332Csq c27332Csq = c25693C4o.A0V;
        if (c27332Csq == null) {
            C24750yX.A0O("replyComposerController");
            throw C0RU.createAndThrow();
        }
        AbstractC167517se.A02(c27332Csq.A05, DeactivatePluginsAndSoftInputEvent.A03);
        View view = c25693C4o.mView;
        if (view == null || (inputMethodManager = c25693C4o.A02) == null) {
            return;
        }
        AbstractC22359AkK.A1A(view, inputMethodManager);
    }

    public static final void A02(C25693C4o c25693C4o) {
        FbRelativeLayout fbRelativeLayout = c25693C4o.A0E;
        if (fbRelativeLayout != null) {
            fbRelativeLayout.setBackground(null);
        }
        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = c25693C4o.A07;
        if (montageViewerQuickRepliesOverlay != null) {
            montageViewerQuickRepliesOverlay.A0A();
        }
    }

    public static final void A03(C25693C4o c25693C4o) {
        LinearLayout linearLayout = c25693C4o.A03;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        FbRelativeLayout fbRelativeLayout = c25693C4o.A0F;
        if (fbRelativeLayout != null) {
            fbRelativeLayout.setPadding(0, 0, 0, 0);
        }
    }

    public static final void A04(C25693C4o c25693C4o) {
        String str;
        LithoView lithoView = c25693C4o.A0O;
        if (lithoView != null) {
            FbUserSession fbUserSession = c25693C4o.A04;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = c25693C4o.A0U;
                if (migColorScheme == null) {
                    str = "userColorScheme";
                } else {
                    Note note = c25693C4o.A0A;
                    if (note == null) {
                        str = "note";
                    } else {
                        BS3 bs3 = c25693C4o.A0C;
                        if (bs3 == null) {
                            str = "consumptionViewDataModel";
                        } else {
                            DUK duk = c25693C4o.A0c;
                            FragmentActivity activity = c25693C4o.getActivity();
                            C81433qH c81433qH = c25693C4o.A0B;
                            if (c81433qH == null) {
                                str = "notesLogger";
                            } else {
                                C35791gc c35791gc = (C35791gc) C273418w.A0D(c25693C4o.A0Z);
                                Integer num = c25693C4o.A0H;
                                HU6 hu6 = c25693C4o.A0W;
                                if (hu6 != null) {
                                    C1071651o c1071651o = c25693C4o.A0b;
                                    FrameLayout frameLayout = c25693C4o.A0N;
                                    C22387Akn c22387Akn = new C22387Akn(c25693C4o, 27);
                                    AbstractC165617oR.A1U(duk, 5, c35791gc);
                                    C25145BrC c25145BrC = new C25145BrC();
                                    c25145BrC.A04 = fbUserSession;
                                    c25145BrC.A06 = migColorScheme;
                                    c25145BrC.A07 = note;
                                    c25145BrC.A0A = bs3;
                                    c25145BrC.A0C = duk;
                                    c25145BrC.A03 = activity;
                                    c25145BrC.A09 = c81433qH;
                                    c25145BrC.A08 = c35791gc;
                                    c25145BrC.A0M = false;
                                    c25145BrC.A0L = false;
                                    c25145BrC.A0O = false;
                                    c25145BrC.A0J = false;
                                    c25145BrC.A0N = false;
                                    c25145BrC.A0E = num;
                                    c25145BrC.A0D = hu6;
                                    c25145BrC.A05 = c1071651o;
                                    c25145BrC.A02 = frameLayout;
                                    c25145BrC.A0F = c22387Akn;
                                    c25145BrC.A0B = null;
                                    c25145BrC.A0K = false;
                                    c25145BrC.A00 = 1;
                                    c25145BrC.A01 = 10000L;
                                    c25145BrC.A0G = null;
                                    c25145BrC.A0H = null;
                                    c25145BrC.A0I = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView.A11(c25145BrC);
                                    return;
                                }
                                str = "softKeyboardStateHelper";
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A05(C25693C4o c25693C4o, C81433qH c81433qH, BS3 bs3) {
        EnumC131656Hr enumC131656Hr = bs3.A02;
        EnumC56827SXp enumC56827SXp = bs3.A03;
        boolean z = bs3.A0A;
        Note note = c25693C4o.A0A;
        if (note != null) {
            long j = note.A05;
            long jA00 = BS3.A00(bs3);
            Note note2 = c25693C4o.A0A;
            if (note2 != null) {
                c81433qH.A0E(null, enumC131656Hr, C2KO.A06, enumC56827SXp, C2KS.A12, bs3.A01(), bs3.A00, j, jA00, note2.A07, z, bs3.A09, false);
                return;
            }
        }
        C24750yX.A0O("note");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EW8, p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        Note note;
        super.A1P(z, z2);
        if (!z) {
            if (z2) {
                this.A0b.Bki(C0RG.A01);
                return;
            }
            return;
        }
        this.A0b.Bki(C0RG.A00);
        C81433qH c81433qH = this.A0B;
        if (c81433qH == null || (note = this.A0A) == null) {
            return;
        }
        C81433qH.A03(EnumC81683qh.AN_TRAY, note.A0C, c81433qH, Long.valueOf(note.A05), 2, false, true);
        C273418w.A0C(((C27041Cns) AbstractC272018e.A05(83216)).A00).markerStart(91365879);
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x00e4, code lost:
    
        if (r0 != null) goto L129;
     */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        Note note;
        Parcelable.Creator creator;
        Integer numA0h;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        this.A00 = requireContext();
        this.A04 = C18P.A0L(this);
        Context context = this.A00;
        if (context != null) {
            this.A0U = AbstractC22354AkF.A0h(context, 66203);
            FbUserSession fbUserSession = this.A04;
            if (fbUserSession != null) {
                this.A09 = (C33151bO) C1C7.A05(fbUserSession, 68393);
                FbUserSession fbUserSession2 = this.A04;
                if (fbUserSession2 != null) {
                    this.A0B = (C81433qH) C1C7.A05(fbUserSession2, 83211);
                    FbUserSession fbUserSession3 = this.A04;
                    if (fbUserSession3 != null) {
                        this.A0Q = (C145146q2) C1C7.A05(fbUserSession3, 67411);
                        FbUserSession fbUserSession4 = this.A04;
                        if (fbUserSession4 != null) {
                            this.A0D = (C26132CTd) C1C7.A05(fbUserSession4, 83210);
                            FbUserSession fbUserSession5 = this.A04;
                            if (fbUserSession5 != null) {
                                this.A0S = (CXF) C1C7.A05(fbUserSession5, 83225);
                                Context context2 = this.A00;
                                if (context2 != null) {
                                    this.A0R = (C51S) C28231Dh.A01(context2, 65901);
                                    Bundle bundle2 = this.mArguments;
                                    if (bundle2 != null) {
                                        Object objA0r = AbstractC22355AkG.A0r(Note.class);
                                        if (!(objA0r instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0r) == null) {
                                            throw AbstractC22361AkM.A0i(Note.class);
                                        }
                                        note = (Note) AbstractC22358AkJ.A0I(bundle2, creator3, Note.class, "note");
                                    } else {
                                        note = null;
                                    }
                                    if (note == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    this.A0A = note;
                                    Bundle bundle3 = this.mArguments;
                                    if (bundle3 != null) {
                                        Object objA0r2 = AbstractC22355AkG.A0r(User.class);
                                        if (!(objA0r2 instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r2) == null) {
                                            throw AbstractC22361AkM.A0i(User.class);
                                        }
                                        User user = (User) AbstractC22358AkJ.A0I(bundle3, creator, User.class, "user");
                                        if (user != null) {
                                            this.A0G = user;
                                            Bundle bundle4 = this.mArguments;
                                            EnumC51172Oe enumC51172Oe = (EnumC51172Oe) (bundle4 != null ? bundle4.getSerializable("tile_badge") : null);
                                            if (enumC51172Oe == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            this.A0X = enumC51172Oe;
                                            NavigationTrigger navigationTrigger = this.A08;
                                            if (navigationTrigger == null) {
                                                Bundle bundle5 = this.mArguments;
                                                if (bundle5 != null) {
                                                    Object objA0r3 = AbstractC22355AkG.A0r(NavigationTrigger.class);
                                                    if (!(objA0r3 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r3) == null) {
                                                        throw AbstractC22361AkM.A0i(NavigationTrigger.class);
                                                    }
                                                    navigationTrigger = (NavigationTrigger) AbstractC22358AkJ.A0I(bundle5, creator2, NavigationTrigger.class, "navigation_trigger");
                                                }
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            this.A0T = navigationTrigger;
                                            Bundle bundle6 = this.mArguments;
                                            if (bundle6 != null) {
                                                boolean z = bundle6.getBoolean("has_active_story");
                                                if (Boolean.valueOf(z) != null) {
                                                    this.A0Y = z;
                                                    Bundle bundle7 = this.mArguments;
                                                    if (bundle7 == null || (numA0h = AbstractC22356AkH.A0h(bundle7, "relative_position")) == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    this.A0K = numA0h.intValue();
                                                    return;
                                                }
                                            }
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                    }
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                C24750yX.A0O("context");
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
        } else {
            C24750yX.A0O("context");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EW8
    public long A1X() {
        Note note = this.A0A;
        if (note == null) {
            C24750yX.A0O("note");
            throw C0RU.createAndThrow();
        }
        if (AbstractC56632gB.A00(note.A0C)) {
            return LocationComponentOptions.STALE_STATE_DELAY_MS;
        }
        return 10000L;
    }

    @Override // p000X.EW8
    public Handler A1Y() {
        return this.A0d;
    }

    @Override // p000X.EW8
    public View A1Z() {
        return this.A01;
    }

    @Override // p000X.EW8
    public InterfaceC17960lN A1a() {
        return this.A0e;
    }

    @Override // p000X.EW8
    public HXO A1b() {
        return this.A0g;
    }

    @Override // p000X.EW8
    public MontageViewerControlsContainer A1c() {
        return this.A05;
    }

    @Override // p000X.EW8
    public MontageProgressIndicatorView A1d() {
        return this.A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00db  */
    @Override // p000X.EW8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1g(View view) {
        long j;
        MontageProgressIndicatorView montageProgressIndicatorView;
        User user;
        C53512a1 c53512a1A02;
        User user2;
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ebc);
        C24750yX.A0K(viewA07, "null cannot be cast to non-null type com.facebook.widget.CustomFrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewA07;
        MigColorScheme migColorScheme = this.A0U;
        String str = "userColorScheme";
        if (migColorScheme != null) {
            C18P.A11(viewGroup, migColorScheme);
            MontageViewerControlsContainer montageViewerControlsContainer = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f80);
            this.A05 = montageViewerControlsContainer;
            if (montageViewerControlsContainer != null) {
                montageViewerControlsContainer.A04 = false;
                montageViewerControlsContainer.A02 = false;
                montageViewerControlsContainer.A02(false);
            }
            this.A0O = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0590);
            View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0de2);
            this.A0M = viewA072;
            viewA072.setVisibility(0);
            View view2 = this.A0M;
            if (view2 != null) {
                DFH.A02(view2, this, 37);
            }
            this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0480);
            Context context = this.A00;
            if (context == null) {
                str = "context";
            } else {
                if (this.A09 == null) {
                    str = "darkModeUtils";
                } else {
                    MontageProgressIndicatorView montageProgressIndicatorView2 = new MontageProgressIndicatorView(context, !r0.A00(), true);
                    this.A06 = montageProgressIndicatorView2;
                    montageProgressIndicatorView2.setPosition(0, 1);
                    Note note = this.A0A;
                    if (note == null) {
                        str = "note";
                    } else {
                        boolean zA00 = AbstractC56632gB.A00(note.A0C);
                        MontageProgressIndicatorView montageProgressIndicatorView3 = this.A06;
                        if (zA00) {
                            if (montageProgressIndicatorView3 != null) {
                                j = LocationComponentOptions.STALE_STATE_DELAY_MS;
                                montageProgressIndicatorView3.A06(j);
                            }
                            montageProgressIndicatorView = this.A06;
                            if (montageProgressIndicatorView != null) {
                                montageProgressIndicatorView.A02();
                            }
                            ((ViewGroup) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0f82)).addView(this.A06);
                            UserTileView userTileView = (UserTileView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f85);
                            C46M c46m = this.A0i;
                            user = this.A0G;
                            String str2 = "paramUser";
                            if (user != null) {
                                boolean zBcN = c46m.BcN(user.A0n);
                                User user3 = this.A0G;
                                if (zBcN) {
                                    if (user3 != null) {
                                        c53512a1A02 = C53512a1.A04(user3.A0n, EnumC51172Oe.A01);
                                        userTileView.A03(c53512a1A02);
                                        TextView textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f84);
                                        user2 = this.A0G;
                                        if (user2 != null) {
                                            textView.setText(AbstractC22353AkE.A0z(user2));
                                            TextView textView2 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f83);
                                            Note note2 = this.A0A;
                                            if (note2 == null) {
                                                str2 = "note";
                                            } else {
                                                Long l = note2.A0G;
                                                if (l != null) {
                                                    textView2.setText(this.A0f.A0U(C0RG.A0z, l.longValue()));
                                                }
                                                MigColorScheme migColorScheme2 = this.A0U;
                                                if (migColorScheme2 != null) {
                                                    AbstractC22355AkG.A16(textView, migColorScheme2);
                                                    MigColorScheme migColorScheme3 = this.A0U;
                                                    if (migColorScheme3 != null) {
                                                        textView2.setTextColor(migColorScheme3.BCT());
                                                        userTileView.setClickable(true);
                                                        textView.setClickable(true);
                                                        textView2.setClickable(true);
                                                        DFH.A02(userTileView, this, 38);
                                                        DFH.A02(textView, this, 39);
                                                        DFH.A02(textView2, this, 40);
                                                        Context context2 = this.A00;
                                                        str = "context";
                                                        if (context2 != null) {
                                                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context2);
                                                            Context context3 = this.A00;
                                                            if (context3 != null) {
                                                                C137236bs c137236bs = new C137236bs(context3);
                                                                LithoView lithoView = new LithoView(c41681s6A0L);
                                                                lithoView.setPadding(0, lithoView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19005a), 0, 0);
                                                                AnonymousClass209 anonymousClass209 = new AnonymousClass209(c41681s6A0L);
                                                                C07550Bi c07550BiA00 = AnonymousClass051.A00(AnonymousClass050.defaultInstance);
                                                                c07550BiA00.A0F = false;
                                                                anonymousClass209.A08 = c07550BiA00.A00();
                                                                anonymousClass209.A05 = this.A0b;
                                                                AbstractC22354AkF.A1L(anonymousClass209, lithoView);
                                                                lithoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                                                                this.A0P = lithoView;
                                                                Context context4 = this.A00;
                                                                if (context4 != null) {
                                                                    FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context4);
                                                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                                                                    layoutParams.gravity = 80;
                                                                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = frameLayoutA08.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
                                                                    frameLayoutA08.setLayoutParams(layoutParams);
                                                                    this.A0N = frameLayoutA08;
                                                                    viewGroup.addView(frameLayoutA08);
                                                                    AbstractC272018e.A05(148100);
                                                                    Context context5 = this.A00;
                                                                    if (context5 != null) {
                                                                        LithoView lithoView2 = this.A0P;
                                                                        if (lithoView2 == null) {
                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                        }
                                                                        FrameLayout frameLayout = this.A0N;
                                                                        if (frameLayout == null) {
                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                        }
                                                                        DUP dup = this.A0h;
                                                                        FbUserSession fbUserSession = this.A04;
                                                                        str2 = "fbUserSession";
                                                                        if (fbUserSession != null) {
                                                                            C27332Csq c27332Csq = new C27332Csq();
                                                                            c27332Csq.A05 = c137236bs;
                                                                            c27332Csq.A03 = lithoView2;
                                                                            c27332Csq.A00 = frameLayout;
                                                                            c27332Csq.A04 = dup;
                                                                            c27332Csq.A01 = fbUserSession;
                                                                            c27332Csq.A02 = AbstractC22352AkD.A0L(context5);
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A0V = c27332Csq;
                                                                            Context context6 = this.A00;
                                                                            if (context6 != null) {
                                                                                LinearLayout linearLayout = new LinearLayout(context6);
                                                                                linearLayout.setOrientation(0);
                                                                                linearLayout.addView(this.A0P);
                                                                                Context context7 = this.A00;
                                                                                if (context7 != null) {
                                                                                    HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context7);
                                                                                    horizontalScrollView.addView(linearLayout);
                                                                                    C36251hR c36251hR = (C36251hR) C273418w.A0D(this.A0a);
                                                                                    if (this.A04 != null) {
                                                                                        if (C18N.A1X(c36251hR.A00, 36322959330201138L)) {
                                                                                            this.A0E = (FbRelativeLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b104f);
                                                                                            View viewA01 = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1275).A01();
                                                                                            C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay");
                                                                                            MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = (MontageViewerQuickRepliesOverlay) viewA01;
                                                                                            this.A07 = montageViewerQuickRepliesOverlay;
                                                                                            if (montageViewerQuickRepliesOverlay != null) {
                                                                                                montageViewerQuickRepliesOverlay.A03 = new C29959E3a(this, 31);
                                                                                            }
                                                                                        }
                                                                                        FbRelativeLayout fbRelativeLayout = (FbRelativeLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1051);
                                                                                        this.A0F = fbRelativeLayout;
                                                                                        if (fbRelativeLayout != null) {
                                                                                            fbRelativeLayout.addView(horizontalScrollView);
                                                                                        }
                                                                                        this.A03 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f7f);
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (user3 != null) {
                                    c53512a1A02 = C53512a1.A02(user3.A0n);
                                    userTileView.A03(c53512a1A02);
                                    TextView textView3 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f84);
                                    user2 = this.A0G;
                                    if (user2 != null) {
                                    }
                                }
                            }
                            C24750yX.A0O(str2);
                        } else {
                            if (montageProgressIndicatorView3 != null) {
                                j = 10000;
                                montageProgressIndicatorView3.A06(j);
                            }
                            montageProgressIndicatorView = this.A06;
                            if (montageProgressIndicatorView != null) {
                            }
                            ((ViewGroup) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0f82)).addView(this.A06);
                            UserTileView userTileView2 = (UserTileView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f85);
                            C46M c46m2 = this.A0i;
                            user = this.A0G;
                            String str22 = "paramUser";
                            if (user != null) {
                            }
                            C24750yX.A0O(str22);
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EW8, p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        return (this.A0J || this.A0I) ? false : true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        FhG fhG;
        if (i2 != -1 || (fhG = super.A03) == null) {
            onResume();
        } else {
            fhG.A03();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-986683305);
        C24750yX.A0G(layoutInflater, 0);
        AbstractC22363AkO.A14(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(1);
        }
        Context context = this.A00;
        if (context == null) {
            C24750yX.A0O("context");
            throw C0RU.createAndThrow();
        }
        this.A02 = AbstractC22361AkM.A07(context);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater.cloneInContext(requireContext()), viewGroup, C01932._name_removed__res_0x7f1e0455, false);
        C0DX.A08(1863832497, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        int iA02 = C0DX.A02(1667633464);
        super.onDestroy();
        C81433qH c81433qH = this.A0B;
        if (c81433qH == null) {
            str = "notesLogger";
        } else {
            c81433qH.A08();
            C145146q2 c145146q2 = this.A0Q;
            if (c145146q2 == null) {
                str = "activeNowConversionLogger";
            } else {
                c145146q2.A02 = false;
                c145146q2.A00 = null;
                c145146q2.A01 = null;
                HU6 hu6 = this.A0W;
                if (hu6 != null) {
                    hu6.A03();
                    AbstractC22362AkN.A17(this);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        activity.setRequestedOrientation(-1);
                    }
                    this.A0I = false;
                    C0DX.A08(318612587, iA02);
                    return;
                }
                str = "softKeyboardStateHelper";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(454256749);
        super.onDestroyView();
        LithoView lithoView = this.A0O;
        if (lithoView != null) {
            lithoView.removeOnLayoutChangeListener(this.A0L);
        }
        this.A0O = null;
        this.A0P = null;
        this.A0N = null;
        this.A05 = null;
        this.A0M = null;
        this.A01 = null;
        this.A06 = null;
        this.A02 = null;
        this.A07 = null;
        this.A0E = null;
        C27041Cns c27041Cns = (C27041Cns) AbstractC272018e.A05(83216);
        if (this.A04 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C273418w.A0C(c27041Cns.A00).markerEnd(91365879, (short) 4);
        this.A0b.Bki(C0RG.A0C);
        C0DX.A08(1289173295, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0065  */
    @Override // p000X.EW8, p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        FbUserSession fbUserSession;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A0O;
        CXF cxf = this.A0S;
        if (cxf != null) {
            User user = this.A0G;
            String str2 = "paramUser";
            if (user != null) {
                String str3 = user.A17;
                C24750yX.A0C(str3);
                ReentrantReadWriteLock reentrantReadWriteLock = cxf.A04;
                reentrantReadWriteLock.readLock().lock();
                BTN btn = (BTN) cxf.A03.get(str3);
                reentrantReadWriteLock.readLock().unlock();
                if (btn == null || (threadKeyA00 = (ThreadKey) btn.A00) == null) {
                    C51S c51s = this.A0R;
                    if (c51s == null) {
                        str = "threadKeyFactory";
                    } else {
                        User user2 = this.A0G;
                        if (user2 != null) {
                            UserKey userKey = user2.A0n;
                            C24750yX.A0C(userKey);
                            ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
                            fbUserSession = this.A04;
                            str = "fbUserSession";
                            if (fbUserSession == null) {
                                C81343q8 c81343q8 = (C81343q8) C1C7.A02(null, fbUserSession, 82481);
                                C145146q2 c145146q2 = this.A0Q;
                                if (c145146q2 == null) {
                                    str2 = "activeNowConversionLogger";
                                } else {
                                    c145146q2.A02 = false;
                                    c145146q2.A00 = null;
                                    c145146q2.A01 = null;
                                    c145146q2.A00 = threadKeyA00;
                                    Context context = this.A00;
                                    if (context == null) {
                                        str2 = "context";
                                    } else {
                                        EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0D;
                                        User user3 = this.A0G;
                                        if (user3 != null) {
                                            EnumC51172Oe enumC51172Oe = this.A0X;
                                            if (enumC51172Oe == null) {
                                                str2 = "paramTileBadge";
                                            } else {
                                                NavigationTrigger navigationTrigger = this.A0T;
                                                if (navigationTrigger == null) {
                                                    str2 = "paramNavigationTrigger";
                                                } else {
                                                    if (threadKeyA00 == null) {
                                                        throw AnonymousClass001.A0P("threadKey required");
                                                    }
                                                    boolean z = this.A0Y;
                                                    int i = this.A0K;
                                                    Note note = this.A0A;
                                                    str2 = "note";
                                                    if (note != null) {
                                                        this.A0C = new BS3(context, enumC131656Hr, null, c81343q8.A00(note), threadKeyA00, navigationTrigger, user3, enumC51172Oe, i, true, z);
                                                        this.A0W = new HU6(view);
                                                        if (lithoView != null) {
                                                            DFN dfn = new DFN(this, 2);
                                                            this.A0L = dfn;
                                                            lithoView.addOnLayoutChangeListener(dfn);
                                                            A04(this);
                                                        }
                                                        FbUserSession fbUserSession2 = this.A04;
                                                        if (fbUserSession2 != null) {
                                                            BS3 bs3 = this.A0C;
                                                            if (bs3 == null) {
                                                                C24750yX.A0O("consumptionViewDataModel");
                                                            } else {
                                                                Context context2 = bs3.A01;
                                                                NavigationTrigger navigationTrigger2 = bs3.A06;
                                                                User user4 = bs3.A07;
                                                                boolean z2 = bs3.A0A;
                                                                BRQ brq = new BRQ(context2, bs3.A02, bs3.A03, fbUserSession2, bs3.A05, navigationTrigger2, bs3.A01(), user4, bs3.A00, z2, bs3.A09, false);
                                                                C27332Csq c27332Csq = this.A0V;
                                                                if (c27332Csq == null) {
                                                                    str = "replyComposerController";
                                                                } else {
                                                                    Note note2 = this.A0A;
                                                                    if (note2 != null) {
                                                                        C27332Csq.A00(this, note2, null, brq, null, c27332Csq);
                                                                        C26132CTd c26132CTd = this.A0D;
                                                                        if (c26132CTd == null) {
                                                                            str = "seenStateOperator";
                                                                        } else {
                                                                            Note note3 = this.A0A;
                                                                            if (note3 != null) {
                                                                                long j = note3.A05;
                                                                                C81433qH c81433qH = this.A0B;
                                                                                if (c81433qH == null) {
                                                                                    str = "notesLogger";
                                                                                } else {
                                                                                    String str4 = c81433qH.A02;
                                                                                    C273418w.A0G(c26132CTd.A01);
                                                                                    if (C35791gc.A04(c26132CTd.A00)) {
                                                                                        ((C476027o) C273418w.A0D(c26132CTd.A02)).A01(str4, 1, j);
                                                                                    }
                                                                                    HU6 hu6 = this.A0W;
                                                                                    if (hu6 == null) {
                                                                                        str = "softKeyboardStateHelper";
                                                                                    } else {
                                                                                        DW7.A00(hu6, this, 4);
                                                                                        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = this.A07;
                                                                                        if (montageViewerQuickRepliesOverlay == null) {
                                                                                            return;
                                                                                        }
                                                                                        montageViewerQuickRepliesOverlay.A02 = C22660ApM.A00(brq, this, 21);
                                                                                        FbUserSession fbUserSession3 = this.A04;
                                                                                        if (fbUserSession3 != null) {
                                                                                            montageViewerQuickRepliesOverlay.A0B(fbUserSession3);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                } else {
                    fbUserSession = this.A04;
                    str = "fbUserSession";
                    if (fbUserSession == null) {
                    }
                }
            } else {
                C24750yX.A0O(str2);
            }
            throw C0RU.createAndThrow();
        }
        str = "noteThreadKeyFetcher";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
