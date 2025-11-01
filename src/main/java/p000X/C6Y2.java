package p000X;

import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.6Y2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Y2 {
    public C137796cr A00;
    public C6YM A01;
    public MigColorScheme A02;
    public C2YN A03;
    public ThreadThemeInfo A04;
    public boolean A05;
    public final C0X0 A06;
    public final FbUserSession A07;
    public final Set A08;
    public final C0K4 A09;
    public final View A0A;
    public final C41681s6 A0B;
    public final LithoView A0C;

    public C6Y2(View view, C0X0 c0x0, FbUserSession fbUserSession, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(threadThemeInfo, 4);
        C24750yX.A0G(migColorScheme, 5);
        this.A07 = fbUserSession;
        this.A0A = view;
        this.A06 = c0x0;
        this.A04 = threadThemeInfo;
        this.A02 = migColorScheme;
        C03b c03bA01 = AnonymousClass016.A01(new C186638qM(this, 12));
        this.A09 = c03bA01;
        this.A08 = new HashSet();
        this.A03 = C6Y5.A00(fbUserSession, (C6Y4) c03bA01.getValue(), this.A02, this.A04);
        View viewInflate = ((ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b1747)).inflate();
        if (viewInflate == null) {
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.litho.LithoView");
            throw C0RU.createAndThrow();
        }
        LithoView lithoView = (LithoView) viewInflate;
        this.A0C = lithoView;
        this.A0B = lithoView.A0A;
        lithoView.setElevation(lithoView.getContext().getResources().getDimensionPixelSize(2132344832));
        A00(lithoView, AbstractC1283162j.A00());
    }

    public static final void A00(View view, ViewOutlineProvider viewOutlineProvider) {
        view.setOutlineProvider(viewOutlineProvider);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C6Y2 c6y2) {
        List listAsList;
        boolean z;
        Object next;
        Object obj;
        InterfaceC165447ny interfaceC165447ny;
        Object c6yc;
        ImmutableCollection immutableCollection;
        C0K4 c0k4 = c6y2.A09;
        LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment = ((C6Y4) c0k4.getValue()).A00;
        if (legacyMigBottomSheetDialogFragment != null && legacyMigBottomSheetDialogFragment.isVisible()) {
            ((C6Y4) c0k4.getValue()).A00();
        }
        C137796cr c137796cr = c6y2.A00;
        if (c137796cr == null || (immutableCollection = (ImmutableCollection) c137796cr.A00.values()) == null || (listAsList = immutableCollection.asList()) == null) {
            listAsList = C17700kr.A00;
        }
        if (!listAsList.isEmpty()) {
            Iterator it = listAsList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object obj2 = (InterfaceC161587hM) it.next();
                    if ((obj2 instanceof C6YE) && (obj = (C6YE) obj2) != null) {
                        break;
                    }
                } else {
                    Iterator it2 = listAsList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        if ((next instanceof C6Y8) || (next instanceof C6Y6)) {
                            break;
                        }
                    }
                    obj = (InterfaceC161587hM) next;
                    if (obj == null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj3 : listAsList) {
                            if ((obj3 instanceof C6YA) && obj3 != null) {
                                arrayListA0t.add(obj3);
                            }
                        }
                        if (arrayListA0t.isEmpty()) {
                            Object objA0U = AbstractC12100Xa.A0U(listAsList);
                            C24750yX.A0K(objA0U, "null cannot be cast to non-null type com.facebook.messaging.threadview.banner.model.ThreadViewBanner");
                            interfaceC165447ny = (InterfaceC165447ny) objA0U;
                        } else {
                            if (arrayListA0t.size() == 1) {
                                c6yc = AbstractC12100Xa.A0U(arrayListA0t);
                            } else {
                                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0t);
                                C24750yX.A0C(immutableListCopyOf);
                                c6yc = new C6YC(immutableListCopyOf);
                            }
                            interfaceC165447ny = (InterfaceC165447ny) c6yc;
                        }
                    }
                }
            }
            interfaceC165447ny = (InterfaceC165447ny) obj;
            if (interfaceC165447ny != null) {
                C1GB c1gbA00 = C2YR.A00(c6y2.A0B, c6y2.A03, interfaceC165447ny, null);
                if (c1gbA00 != null) {
                    c6y2.A0C.A11(c1gbA00);
                    C6YM c6ym = c6y2.A01;
                    if (c6ym != null) {
                        c6ym.A00(interfaceC165447ny);
                    }
                    z = true;
                } else {
                    C18960nH.A0G("ThreadViewBannerRenderer", AnonymousClass001.A0Z(interfaceC165447ny, "No banner renderer found for ", AnonymousClass001.A0k()));
                    if (c6y2.A05) {
                    }
                }
            } else {
                if (c6y2.A05) {
                    return;
                }
                LithoView lithoView = c6y2.A0C;
                lithoView.A12(new AnonymousClass209(lithoView.A0A).A00());
                C6YM c6ym2 = c6y2.A01;
                if (c6ym2 != null) {
                    C6Y0 c6y0 = c6ym2.A01;
                    c6y0.A04 = null;
                    C6Y0.A00(c6y0);
                }
                z = false;
            }
        }
        c6y2.A05 = z;
        A02(c6y2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C6Y2 c6y2) {
        boolean z;
        if (c6y2.A08.isEmpty()) {
            z = c6y2.A05;
        }
        c6y2.A0C.setVisibility(z ? 0 : 8);
        C6YM c6ym = c6y2.A01;
        if (c6ym != null) {
            c6ym.A00.A05.Crd(!z);
        }
    }
}
