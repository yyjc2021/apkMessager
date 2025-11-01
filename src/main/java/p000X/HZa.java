package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.facebook.orca.R;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HZa extends HZM {
    public InterfaceC44069Kqa A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final /* synthetic */ HZ0 A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HZa(Window.Callback callback, HZ0 hz0) {
        super(callback);
        this.A04 = hz0;
    }

    public static void A00(HZ0 hz0) {
        HZa hZa = hz0.A0F;
        Window.Callback callback = hz0.A0A.getCallback();
        try {
            hZa.A02 = true;
            callback.onContentChanged();
        } finally {
            hZa.A02 = false;
        }
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.A01 ? super.A00.dispatchKeyEvent(keyEvent) : this.A04.A0b(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    @Override // p000X.HZM, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        C40239J6c c40239J6c;
        K2O k2o;
        K2O k2o2;
        boolean zPerformShortcut;
        K2O k2o3;
        if (!super.dispatchKeyShortcutEvent(keyEvent)) {
            HZ0 hz0 = this.A04;
            int keyCode = keyEvent.getKeyCode();
            HZ0.A0A(hz0);
            JB6 jb6 = hz0.A0E;
            if (jb6 == null) {
                c40239J6c = hz0.A0I;
                if (c40239J6c != null) {
                    int keyCode2 = keyEvent.getKeyCode();
                    if (!keyEvent.isSystem() && ((c40239J6c.A0D || HZ0.A0D(keyEvent, c40239J6c, hz0)) && (k2o2 = c40239J6c.A0A) != null && k2o2.performShortcut(keyCode2, keyEvent, 1))) {
                        C40239J6c c40239J6c2 = hz0.A0I;
                        if (c40239J6c2 != null) {
                            c40239J6c2.A0B = true;
                        }
                    } else {
                        if (hz0.A0I != null) {
                            return false;
                        }
                        C40239J6c c40239J6cA0T = hz0.A0T(0);
                        HZ0.A0D(keyEvent, c40239J6cA0T, hz0);
                        int keyCode3 = keyEvent.getKeyCode();
                        boolean zPerformShortcut2 = false;
                        if (!keyEvent.isSystem() && ((c40239J6cA0T.A0D || HZ0.A0D(keyEvent, c40239J6cA0T, hz0)) && (k2o = c40239J6cA0T.A0A) != null)) {
                            zPerformShortcut2 = k2o.performShortcut(keyCode3, keyEvent, 1);
                        }
                        c40239J6cA0T.A0D = false;
                        if (!zPerformShortcut2) {
                            return false;
                        }
                    }
                }
            } else if (jb6 instanceof C37355Hod) {
                C37364Hon c37364Hon = ((C37355Hod) jb6).A04;
                if (c37364Hon != null && (k2o3 = c37364Hon.A03) != null) {
                    k2o3.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = k2o3.performShortcut(keyCode, keyEvent, 0);
                    if (!zPerformShortcut) {
                    }
                }
                c40239J6c = hz0.A0I;
                if (c40239J6c != null) {
                }
            } else {
                K2O k2oA00 = C37354Hoc.A00((C37354Hoc) jb6);
                if (k2oA00 != null) {
                    k2oA00.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = k2oA00.performShortcut(keyCode, keyEvent, 0);
                    if (!zPerformShortcut) {
                    }
                }
                c40239J6c = hz0.A0I;
                if (c40239J6c != null) {
                }
            }
        }
        return true;
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof K2O)) {
            return super.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public View onCreatePanelView(int i) {
        InterfaceC44069Kqa interfaceC44069Kqa = this.A00;
        if (interfaceC44069Kqa != null) {
            C42283K1o c42283K1o = (C42283K1o) interfaceC44069Kqa;
            if (i == 0) {
                return new View(((K27) c42283K1o.A00.A02).A09.getContext());
            }
        }
        return super.onCreatePanelView(i);
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        super.onMenuOpened(i, menu);
        HZ0 hz0 = this.A04;
        if (i != 108) {
            return true;
        }
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (jb6 == null) {
            return true;
        }
        jb6.A06(true);
        return true;
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (this.A03) {
            super.A00.onPanelClosed(i, menu);
            return;
        }
        super.onPanelClosed(i, menu);
        HZ0 hz0 = this.A04;
        if (i == 108) {
            HZ0.A0A(hz0);
            JB6 jb6 = hz0.A0E;
            if (jb6 != null) {
                jb6.A06(false);
                return;
            }
            return;
        }
        if (i == 0) {
            C40239J6c c40239J6cA0T = hz0.A0T(i);
            if (c40239J6cA0T.A0C) {
                hz0.A0Y(c40239J6cA0T, false);
            }
        }
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        K2O k2o = menu instanceof K2O ? (K2O) menu : null;
        if (i == 0 && k2o == null) {
            return false;
        }
        if (k2o != null) {
            k2o.A0C = true;
        }
        InterfaceC44069Kqa interfaceC44069Kqa = this.A00;
        if (interfaceC44069Kqa != null) {
            C42283K1o c42283K1o = (C42283K1o) interfaceC44069Kqa;
            if (i == 0) {
                C37354Hoc c37354Hoc = c42283K1o.A00;
                if (!c37354Hoc.A07) {
                    ((K27) c37354Hoc.A02).A0D = true;
                    c37354Hoc.A07 = true;
                }
            }
        }
        boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
        if (k2o != null) {
            k2o.A0C = false;
        }
        return zOnPreparePanel;
    }

    @Override // p000X.HZM, android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        K2O k2o = this.A04.A0T(0).A0A;
        if (k2o != null) {
            super.onProvideKeyboardShortcuts(list, k2o, i);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e9  */
    @Override // p000X.HZM, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        Context contextA02;
        Context c5z2;
        C37364Hon c37364Hon;
        HZ0 hz0 = this.A04;
        if (!hz0.A0W || i != 0) {
            return super.onWindowStartingActionMode(callback, i);
        }
        Context context = hz0.A0j;
        C42284K1p c42284K1p = new C42284K1p();
        c42284K1p.A00 = context;
        c42284K1p.A01 = callback;
        c42284K1p.A03 = AnonymousClass001.A0t();
        c42284K1p.A02 = new C0SJ(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        J85 j85 = hz0.A0L;
        if (j85 != null) {
            j85.A00();
        }
        C42285K1q c42285K1q = new C42285K1q(hz0, c42284K1p);
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (jb6 != null) {
            if (jb6 instanceof C37355Hod) {
                C37355Hod c37355Hod = (C37355Hod) jb6;
                C37364Hon c37364Hon2 = c37355Hod.A04;
                if (c37364Hon2 != null) {
                    c37364Hon2.A00();
                }
                c37355Hod.A0A.A03(false);
                c37355Hod.A09.A04();
                c37364Hon = new C37364Hon(c37355Hod.A09.getContext(), c37355Hod, c42285K1q);
                K2O k2o = c37364Hon.A03;
                k2o.A07();
                try {
                    if (c37364Hon.A00.ByY(k2o, c37364Hon)) {
                        c37355Hod.A04 = c37364Hon;
                        c37364Hon.A01();
                        c37355Hod.A09.A05(c37364Hon);
                        c37355Hod.A07(true);
                    }
                    hz0.A0L = c37364Hon;
                } finally {
                    k2o.A06();
                }
            } else {
                c37364Hon = null;
                hz0.A0L = c37364Hon;
            }
        }
        if (hz0.A0L == null) {
            C0VG c0vg = hz0.A0O;
            if (c0vg != null) {
                c0vg.A01();
            }
            J85 j852 = hz0.A0L;
            if (j852 != null) {
                j852.A00();
            }
            if (hz0.A0M == null) {
                if (hz0.A0Z) {
                    TypedValue typedValueA0g = AbstractC36435HSq.A0g();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr._name_removed__res_0x7f04001a, typedValueA0g, true);
                    if (typedValueA0g.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValueA0g.resourceId, true);
                        c5z2 = new C5Z2(context, 0);
                        c5z2.getTheme().setTo(themeNewTheme);
                    } else {
                        c5z2 = context;
                    }
                    hz0.A0M = new ActionBarContextView(c5z2, null);
                    PopupWindow popupWindow = new PopupWindow(c5z2, (AttributeSet) null, R.attr._name_removed__res_0x7f040033);
                    hz0.A0B = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    hz0.A0B.setContentView(hz0.A0M);
                    hz0.A0B.setWidth(-1);
                    c5z2.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040014, typedValueA0g, true);
                    hz0.A0M.A00 = TypedValue.complexToDimensionPixelSize(typedValueA0g.data, C18O.A08(c5z2));
                    hz0.A0B.setHeight(-2);
                    hz0.A0Q = new KQJ(hz0);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) hz0.A09.findViewById(R.id._name_removed__res_0x7f0b0065);
                    if (viewStubCompat != null) {
                        HZ0.A0A(hz0);
                        JB6 jb62 = hz0.A0E;
                        if (jb62 == null || (contextA02 = jb62.A02()) == null) {
                            contextA02 = context;
                        }
                        viewStubCompat.A00 = LayoutInflater.from(contextA02);
                        hz0.A0M = (ActionBarContextView) viewStubCompat.A00();
                    }
                }
            }
            if (hz0.A0M != null) {
                C0VG c0vg2 = hz0.A0O;
                if (c0vg2 != null) {
                    c0vg2.A01();
                }
                hz0.A0M.A04();
                ActionBarContextView actionBarContextView = hz0.A0M;
                Context context2 = actionBarContextView.getContext();
                C37363Hom c37363Hom = new C37363Hom();
                c37363Hom.A00 = context2;
                c37363Hom.A03 = actionBarContextView;
                c37363Hom.A01 = c42285K1q;
                K2O k2o2 = new K2O(context2);
                k2o2.A00 = 1;
                c37363Hom.A02 = k2o2;
                k2o2.A03 = c37363Hom;
                if (c42285K1q.A00.ByY(k2o2, c37363Hom)) {
                    c37363Hom.A01();
                    hz0.A0M.A05(c37363Hom);
                    hz0.A0L = c37363Hom;
                    if (!hz0.A0d || (viewGroup = hz0.A09) == null) {
                        z = false;
                        ActionBarContextView actionBarContextView2 = hz0.A0M;
                        if (z) {
                            actionBarContextView2.setAlpha(1.0f);
                            hz0.A0M.setVisibility(0);
                            if (hz0.A0M.getParent() instanceof View) {
                                AbstractC36439HSu.A0F(hz0.A0M).requestApplyInsets();
                            }
                        } else {
                            actionBarContextView2.setAlpha(0.0f);
                            C0VG c0vgA03 = C0AH.A03(hz0.A0M);
                            c0vgA03.A03(1.0f);
                            hz0.A0O = c0vgA03;
                            c0vgA03.A08(new C37410Hq3(hz0, 1));
                        }
                        if (hz0.A0B != null) {
                            hz0.A0A.getDecorView().post(hz0.A0Q);
                        }
                    } else {
                        boolean zIsLaidOut = viewGroup.isLaidOut();
                        z = true;
                        if (!zIsLaidOut) {
                        }
                        ActionBarContextView actionBarContextView22 = hz0.A0M;
                        if (z) {
                        }
                        if (hz0.A0B != null) {
                        }
                    }
                } else {
                    hz0.A0L = null;
                }
            }
            hz0.A0V();
            hz0.A0L = hz0.A0L;
        }
        hz0.A0V();
        J85 j853 = hz0.A0L;
        if (j853 != null) {
            return c42284K1p.A00(j853);
        }
        return null;
    }
}
