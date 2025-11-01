package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.reels.unreadviewer.viewmodel.UnreadReelsViewerViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4X extends C62082rd {
    public static final String __redex_internal_original_name = "UnreadReelsViewerFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public MontageProgressIndicatorView A02;
    public C36481hq A03;
    public C124925uN A04;
    public C26994Cmw A05;
    public UnreadReelsViewerModel A06;
    public LithoView A07;
    public C27168Cpz A08;
    public MigColorScheme A09;
    public final C0K4 A0C;
    public final C273418w A0B = AbstractC165607oQ.A0P();
    public final C273418w A0A = AbstractC165607oQ.A0M();

    public B4X() {
        C22603AoM c22603AoM = new C22603AoM(this, 31);
        C0K4 c0k4A00 = C22603AoM.A00(C0RG.A0C, new C22603AoM(this, 28), 29);
        this.A0C = AbstractC22352AkD.A0C(new C22603AoM(c0k4A00, 30), c22603AoM, new C90W(9, null, c0k4A00), AbstractC93734aB.A1G(UnreadReelsViewerViewModel.class));
    }

    public static final void A01(View view, B4X b4x, List list) {
        Uri uriA00;
        Drawable drawable;
        String str;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                uriA00 = null;
                break;
            }
            UnreadReelModel unreadReelModel = (UnreadReelModel) it.next();
            if (unreadReelModel instanceof UnreadReelModel.SenderCopy) {
                uriA00 = ((C208699vr) AbstractC272018e.A05(69518)).A00(AbstractC93734aB.A0F(((UnreadReelModel.SenderCopy) unreadReelModel).A03));
            } else if ((unreadReelModel instanceof UnreadReelModel$ReceiverFetch$Fetched) && (str = ((UnreadReelModel$ReceiverFetch$Fetched) unreadReelModel).A01) != null) {
                uriA00 = C0C4.A04(str);
            }
            if (uriA00 != null) {
                break;
            }
        }
        Object objAK9 = C1075053c.A01().AK9(null);
        C24750yX.A0K(objAK9, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
        C7n7 c7n7 = (C7n7) objAK9;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        MigColorScheme migColorScheme = b4x.A09;
        if (migColorScheme == null) {
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
        c53gA0E.A03(migColorScheme.BHB());
        ((HTF) c53gA0E).A0B = AnonymousClass001.A0K();
        AbstractC22364AkP.A0w(c53gA0E);
        AbstractC22352AkD.A1F(c53gA0E);
        C64U c64u = new C64U(C18N.A0F(view.getContext()), c7n7, null, c53gA0E, C5LL.A01(uriA00, null), __redex_internal_original_name);
        C64W.A00(c64u);
        Object obj = c64u.A05;
        if (!(obj instanceof Drawable) || (drawable = (Drawable) obj) == null || uriA00 == null) {
            view.setBackgroundColor(-14935758);
        } else {
            view.setBackground(drawable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(B4X b4x) {
        MontageProgressIndicatorView montageProgressIndicatorView;
        MontageProgressIndicatorView montageProgressIndicatorView2;
        MontageProgressIndicatorView montageProgressIndicatorView3;
        LithoView lithoView;
        MontageProgressIndicatorView montageProgressIndicatorView4 = b4x.A02;
        if (montageProgressIndicatorView4 != null) {
            montageProgressIndicatorView4.setPosition(0, 1);
        }
        MontageProgressIndicatorView montageProgressIndicatorView5 = b4x.A02;
        if (montageProgressIndicatorView5 != null) {
            montageProgressIndicatorView5.setVisibility(0);
        }
        MontageProgressIndicatorView montageProgressIndicatorView6 = b4x.A02;
        if (montageProgressIndicatorView6 == null) {
            montageProgressIndicatorView = b4x.A02;
            if (montageProgressIndicatorView != null) {
                if (b4x.A03 != null) {
                    montageProgressIndicatorView.A07(AbstractC22355AkG.A04(C18N.A08(C1CO.A03(), 72623267000812880L)));
                }
            }
            montageProgressIndicatorView2 = b4x.A02;
            if (montageProgressIndicatorView2 != null) {
                long j = montageProgressIndicatorView2.A01;
                if (j < 0) {
                    throw AnonymousClass001.A0P("Must call setTotalDuration(long) first");
                }
                MontageProgressIndicatorView.A00(montageProgressIndicatorView2, j);
            }
            montageProgressIndicatorView3 = b4x.A02;
            if (montageProgressIndicatorView3 != null) {
                montageProgressIndicatorView3.A04 = new C28151DOb(b4x, 3);
            }
            lithoView = b4x.A07;
            C0BN c0bn = new C0BN();
            C10700Qz c10700Qz = new C10700Qz();
            C0BN c0bn2 = new C0BN();
            if (lithoView == null) {
                lithoView.setOnTouchListener(new DFS(b4x, c0bn, c0bn2, c10700Qz));
                return;
            }
            return;
        }
        if (b4x.A03 != null) {
            montageProgressIndicatorView6.A06(AbstractC22355AkG.A04(C18N.A08(C1CO.A03(), 72623267000812880L)));
            montageProgressIndicatorView = b4x.A02;
            if (montageProgressIndicatorView != null) {
            }
            montageProgressIndicatorView2 = b4x.A02;
            if (montageProgressIndicatorView2 != null) {
            }
            montageProgressIndicatorView3 = b4x.A02;
            if (montageProgressIndicatorView3 != null) {
            }
            lithoView = b4x.A07;
            C0BN c0bn3 = new C0BN();
            C10700Qz c10700Qz2 = new C10700Qz();
            C0BN c0bn22 = new C0BN();
            if (lithoView == null) {
            }
        }
        C24750yX.A0O("unreadReelsGating");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(UnreadReelsViewerModel.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(UnreadReelsViewerModel.class);
            }
            UnreadReelsViewerModel unreadReelsViewerModel = (UnreadReelsViewerModel) AbstractC22358AkJ.A0I(bundle2, creator, UnreadReelsViewerModel.class, C18M.A00(2200));
            if (unreadReelsViewerModel != null) {
                this.A06 = unreadReelsViewerModel;
                this.A00 = C18P.A0L(this);
                this.A09 = AbstractC22361AkM.A0W(this);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    this.A04 = (C124925uN) C1C7.A02(null, fbUserSession, 82742);
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        this.A03 = (C36481hq) C1C7.A02(null, fbUserSession2, 67461);
                        return;
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
        }
        throw AnonymousClass001.A0O();
    }

    public final void A1X(List list) {
        String str;
        C24750yX.A0G(list, 0);
        LithoView lithoView = this.A07;
        if (lithoView != null) {
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A0A);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = this.A09;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C124925uN c124925uN = this.A04;
                    if (c124925uN == null) {
                        str = "unreadReelsLogger";
                    } else {
                        C27168Cpz c27168Cpz = this.A08;
                        if (c27168Cpz != null) {
                            C24750yX.A0G(c45761zkA0D, 2);
                            C25025BpG c25025BpG = new C25025BpG();
                            c25025BpG.A05 = list;
                            c25025BpG.A01 = c45761zkA0D;
                            c25025BpG.A00 = fbUserSession;
                            c25025BpG.A04 = migColorScheme;
                            c25025BpG.A02 = c124925uN;
                            c25025BpG.A03 = c27168Cpz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A10(c25025BpG);
                            return;
                        }
                        str = "unreadReelsViewerListener";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(895909122);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e045c, viewGroup, false);
        this.A07 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b17d2);
        this.A02 = (MontageProgressIndicatorView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b122e);
        C0DX.A08(-1529181672, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int i;
        Window window;
        int iA02 = C0DX.A02(1272447349);
        super.onDestroyView();
        this.A02 = null;
        this.A07 = null;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            i = 1858098180;
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C43411vV.A03(window, ((C33151bO) C1C7.A02(null, fbUserSession, 68393)).A00());
            i = -1537437029;
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1628119958);
        super.onPause();
        MontageProgressIndicatorView montageProgressIndicatorView = this.A02;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A02();
        }
        C0DX.A08(144104823, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        Window window;
        int iA02 = C0DX.A02(-1602959125);
        super.onResume();
        MontageProgressIndicatorView montageProgressIndicatorView = this.A02;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A03();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C43411vV.A03(window, true);
            MigColorScheme migColorScheme = this.A09;
            if (migColorScheme != null) {
                C43411vV.A02(window, migColorScheme.BHB());
                MigColorScheme migColorScheme2 = this.A09;
                if (migColorScheme2 != null) {
                    AbstractC43401vU.A03(window, migColorScheme2.BHB());
                    i = -90308706;
                }
            }
            C24750yX.A0O("colorScheme");
            throw C0RU.createAndThrow();
        }
        i = -1062010417;
        C0DX.A08(i, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        this.A08 = new C27168Cpz(view, this);
        this.A05 = new C26994Cmw(this);
        if (this.A03 == null) {
            str = "unreadReelsGating";
        } else {
            boolean zA1X = C18N.A1X(C1CO.A03(), 72341792024633040L);
            str = "unreadReelsViewerModel";
            UnreadReelsViewerModel unreadReelsViewerModel = this.A06;
            if (zA1X) {
                if (unreadReelsViewerModel != null) {
                    A1X(unreadReelsViewerModel.A00);
                    C22556Anb.A00(view, this, AbstractC22355AkG.A0D(this), 6);
                    return;
                }
            } else if (unreadReelsViewerModel != null) {
                A01(view, this, unreadReelsViewerModel.A00);
                A02(this);
                UnreadReelsViewerModel unreadReelsViewerModel2 = this.A06;
                if (unreadReelsViewerModel2 != null) {
                    A1X(unreadReelsViewerModel2.A00);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
