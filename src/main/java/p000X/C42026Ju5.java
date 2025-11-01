package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* renamed from: X.Ju5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42026Ju5 {
    public int A00;
    public Context A01;
    public Resources A02;
    public LinearLayout A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public JMZ A0F;
    public C41842JqN A0G;
    public KDE A0H;
    public KDF A0I;
    public KDG A0J;
    public KDD A0K;
    public C6HV A0L;
    public EditorToolsIcon A0M;
    public EditorToolsIcon A0N;
    public EditorToolsIcon A0O;
    public EditorToolsIcon A0P;
    public EditorToolsIcon A0Q;
    public EditorToolsIcon A0R;
    public EditorToolsIcon A0S;
    public EditorToolsIcon A0T;
    public EditorToolsIcon A0U;
    public EditorToolsIcon A0V;
    public EditorToolsIcon A0W;
    public EditorToolsIcon A0X;
    public EditorToolsIcon A0Y;
    public EditorToolsIcon A0Z;
    public EditorToolsIcon A0a;
    public EditorToolsIcon A0b;
    public EditorToolsIcon A0c;
    public EnumC39851Ivw A0d;
    public ImmutableList A0e;
    public ImmutableList A0f;
    public ImmutableSet A0g;
    public Integer A0h;

    public static InterfaceC44447Kwp A00(C42026Ju5 c42026Ju5, EnumC39851Ivw enumC39851Ivw) {
        int iOrdinal = enumC39851Ivw.ordinal();
        if (iOrdinal == 17) {
            return c42026Ju5.A0I;
        }
        if (iOrdinal == 2) {
            return c42026Ju5.A0J;
        }
        if (iOrdinal == 12) {
            return c42026Ju5.A0H;
        }
        if (iOrdinal != 13) {
            return null;
        }
        return c42026Ju5.A0K;
    }

    public static EditorToolsIcon A01(C42026Ju5 c42026Ju5, EnumC39851Ivw enumC39851Ivw) {
        switch (enumC39851Ivw.ordinal()) {
            case 2:
                return c42026Ju5.A0U;
            case 3:
            case 6:
            case 8:
            case 9:
            case 16:
            case 18:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                return null;
            case 4:
            case 5:
            case 7:
                return c42026Ju5.A0T;
            case 10:
                return c42026Ju5.A0Q;
            case 11:
                return c42026Ju5.A0M;
            case 12:
                return c42026Ju5.A0N;
            case 13:
                return c42026Ju5.A0X;
            case 14:
                return c42026Ju5.A0b;
            case 15:
                return c42026Ju5.A0a;
            case 17:
                return c42026Ju5.A0O;
            case 19:
                return c42026Ju5.A0c;
            case 21:
                return c42026Ju5.A0S;
            case 26:
                return c42026Ju5.A0W;
        }
    }

    public static void A02(View view, ViewOnClickListenerC42210JzT viewOnClickListenerC42210JzT, C42026Ju5 c42026Ju5) {
        if (c42026Ju5.A0f != null) {
            EOX eoxA01 = ((GQ3) AbstractC272018e.A05(68400)).A01(view, (MigColorScheme) AbstractC36437HSs.A0z(view, 66204));
            C4GG it = c42026Ju5.A0f.iterator();
            while (it.hasNext()) {
                EditorToolsIcon editorToolsIcon = (EditorToolsIcon) it.next();
                MenuItem menuItemAdd = eoxA01.A04.add(editorToolsIcon.A05);
                Drawable drawable = editorToolsIcon.A04.getDrawable();
                C24750yX.A0C(drawable);
                menuItemAdd.setIcon(drawable);
                menuItemAdd.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC42178Jyx(editorToolsIcon, viewOnClickListenerC42210JzT, 1));
            }
            if (Build.VERSION.SDK_INT >= 29) {
                eoxA01.A00();
            }
            eoxA01.A01();
        }
    }

    public static void A03(FbUserSession fbUserSession, C42026Ju5 c42026Ju5, EnumC39851Ivw enumC39851Ivw) {
        Resources resources;
        int i;
        if (AbstractC36435HSq.A0I(c42026Ju5.A02) != 2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c42026Ju5.A03.getLayoutParams();
            int i2 = 8388613;
            if (A04(fbUserSession, c42026Ju5) && enumC39851Ivw != EnumC39851Ivw.A0I) {
                i2 = 17;
            }
            layoutParams.gravity = i2 | 48;
            EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0I;
            if (enumC39851Ivw == enumC39851Ivw2 || A04(fbUserSession, c42026Ju5)) {
                resources = c42026Ju5.A02;
                i = C01882._name_removed__res_0x7f19000e;
            } else {
                resources = c42026Ju5.A02;
                i = C01882._name_removed__res_0x7f19012a;
            }
            layoutParams.setMargins(0, resources.getDimensionPixelOffset(i), (enumC39851Ivw == enumC39851Ivw2 || !A04(fbUserSession, c42026Ju5)) ? resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190037) : 0, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }
    }

    public static boolean A04(FbUserSession fbUserSession, C42026Ju5 c42026Ju5) {
        c42026Ju5.A0B.get();
        return C81463qK.A03(fbUserSession, c42026Ju5.A0L);
    }

    public static boolean A05(C42026Ju5 c42026Ju5) {
        return ((AbstractC41979JtA) c42026Ju5.A0F.A00).A05.A02.A0Q.A0S == C0RG.A0C;
    }

    public static boolean A06(C42026Ju5 c42026Ju5) {
        FbUserSession fbUserSession = c42026Ju5.A04;
        return ((J7G) C1C7.A04(fbUserSession, 101167)).A00(fbUserSession, c42026Ju5.A0L);
    }

    public static boolean A07(C42026Ju5 c42026Ju5) {
        if (!A06(c42026Ju5)) {
            if (C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(c42026Ju5.A0B), 36323023754252012L) && A05(c42026Ju5)) {
                JMZ jmz = c42026Ju5.A0F;
                IZP izp = jmz.A00;
                if (((AbstractC41979JtA) izp).A06 == izp.A06()) {
                    IZP izp2 = jmz.A00;
                    EnumC131556Ha enumC131556Ha = ((AbstractC41979JtA) izp2).A05.A02.A06.A05;
                    if (enumC131556Ha == null || !enumC131556Ha.equals(EnumC131556Ha.A02)) {
                        boolean zA0I = AbstractC061004r.A0I(KD2.A00(((AbstractC41979JtA) izp2).A05).A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0R, EnumC39851Ivw.A0J});
                        boolean zA00 = JZM.A00(KD2.A00(((AbstractC41979JtA) izp2).A05));
                        if (!zA0I && zA00) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean A08(C42026Ju5 c42026Ju5, C6HV c6hv) {
        HighlightsMomentData highlightsMomentData;
        List list;
        if (A06(c42026Ju5)) {
            return false;
        }
        IZP izp = c42026Ju5.A0F.A00;
        J8Q j8q = izp.A05;
        if (C6HZ.A03.equals(izp.A06())) {
            return ((c6hv != C6HV.A0E && c6hv != C6HV.A0L && c6hv != C6HV.A0J) || (highlightsMomentData = j8q.A01.A0B.A01) == null || (list = highlightsMomentData.A0S) == null || list.isEmpty()) ? false : true;
        }
        return false;
    }

    public void A09() {
        ((C470925g) this.A0E.get()).A00();
        C4GG it = this.A0e.iterator();
        while (it.hasNext()) {
            ((EditorToolsIcon) it.next()).A03.A02();
        }
        this.A0h = C0RG.A0C;
        KDF kdf = this.A0I;
        if (kdf != null) {
            ((C470925g) kdf.A04.get()).A00();
            kdf.A07.A03.A02();
            kdf.A08.A03.A02();
            kdf.A09.A03.A02();
            kdf.A06.A03.A02();
        }
        KDG kdg = this.A0J;
        if (kdg != null) {
            ((C470925g) kdg.A06.get()).A00();
            kdg.A0A.A03.A02();
            kdg.A0B.A03.A02();
            EditorToolsIcon editorToolsIcon = kdg.A0C;
            if (editorToolsIcon != null) {
                editorToolsIcon.A03.A02();
            }
        }
        KDE kde = this.A0H;
        if (kde != null) {
            ((C470925g) kde.A03.get()).A00();
            kde.A07.A03.A02();
            kde.A05.A03.A02();
            kde.A06.A03.A02();
            kde.A08.A03.A02();
            kde.A0A.A03.A02();
        }
        KDD kdd = this.A0K;
        if (kdd != null) {
            ((C470925g) C273418w.A0D(kdd.A03)).A00();
        }
    }
}
