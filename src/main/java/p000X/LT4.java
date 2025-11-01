package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceManager;
import android.preference.PreferenceScreen;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes9.dex */
public abstract class LT4 extends C62082rd {
    public static final String __redex_internal_original_name = "FbPreferenceFragment";
    public Handler A00;
    public PreferenceManager A01;
    public ListView A02;
    public FbUserSession A03;
    public boolean A04;
    public boolean A05;
    public final Runnable A06 = new O99(this);

    public static Preference A0J(Fragment fragment) {
        Preference preference = new Preference(fragment.getContext());
        preference.setLayoutResource(C01932._name_removed__res_0x7f1e060a);
        return preference;
    }

    public static PreferenceCategory A0K(Fragment fragment) {
        return new PreferenceCategory(fragment.getContext());
    }

    private PreferenceScreen A0L() throws NoSuchMethodException, SecurityException {
        AnonymousClass066.A00(this.A03);
        PreferenceManager preferenceManager = this.A01;
        try {
            Method declaredMethod = PreferenceManager.class.getDeclaredMethod("getPreferenceScreen", null);
            declaredMethod.setAccessible(true);
            return (PreferenceScreen) declaredMethod.invoke(preferenceManager, null);
        } catch (Exception e) {
            C18960nH.A0I("PreferenceManagerCompat", "Couldn't call PreferenceManager.getPreferenceScreen by reflection", e);
            return null;
        }
    }

    public static void A0M(LT4 lt4) throws NoSuchMethodException, SecurityException {
        PreferenceScreen preferenceScreenA0L = lt4.A0L();
        if (preferenceScreenA0L != null) {
            if (lt4.A02 == null) {
                View view = lt4.mView;
                if (view == null) {
                    throw AnonymousClass001.A0P("Content view not yet created");
                }
                View viewFindViewById = view.findViewById(R.id.list);
                if (!(viewFindViewById instanceof ListView)) {
                    throw AnonymousClass001.A0T("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                ListView listView = (ListView) viewFindViewById;
                lt4.A02 = listView;
                if (listView == null) {
                    throw AnonymousClass001.A0T("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                }
                lt4.A00.post(lt4.A06);
            }
            preferenceScreenA0L.bind(lt4.A02);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        PreferenceManager preferenceManager;
        this.A03 = ECJ.A09(this);
        this.A00 = new HandlerC36827Hdw(this, 2);
        Context context = getContext();
        try {
            Constructor declaredConstructor = PreferenceManager.class.getDeclaredConstructor(Context.class);
            declaredConstructor.setAccessible(true);
            preferenceManager = (PreferenceManager) declaredConstructor.newInstance(context);
        } catch (Exception e) {
            C18960nH.A0I("PreferenceManagerCompat", "Couldn't call constructor PreferenceManager by reflection", e);
            preferenceManager = null;
        }
        this.A01 = preferenceManager;
    }

    public void A1X(PreferenceScreen preferenceScreen) {
        AnonymousClass066.A00(this.A03);
        PreferenceManager preferenceManager = this.A01;
        try {
            Method declaredMethod = PreferenceManager.class.getDeclaredMethod("setPreferences", PreferenceScreen.class);
            declaredMethod.setAccessible(true);
            if (!AnonymousClass001.A1U(declaredMethod.invoke(preferenceManager, preferenceScreen)) || preferenceScreen == null) {
                return;
            }
            this.A04 = true;
            if (!this.A05 || this.A00.hasMessages(1)) {
                return;
            }
            this.A00.obtainMessage(1).sendToTarget();
        } catch (Exception e) {
            C18960nH.A0I("PreferenceManagerCompat", "Couldn't call PreferenceManager.setPreferences by reflection", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreenA0L;
        int iA02 = C0DX.A02(937828973);
        super.onActivityCreated(bundle);
        if (this.A04) {
            A0M(this);
        }
        this.A05 = true;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreenA0L = A0L()) != null) {
            preferenceScreenA0L.restoreHierarchyState(bundle2);
        }
        C0DX.A08(-2027702677, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onActivityResult(i, i2, intent);
        PreferenceManager preferenceManager = this.A01;
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = PreferenceManager.class.getDeclaredMethod("dispatchActivityResult", cls, cls, Intent.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, Integer.valueOf(i), Integer.valueOf(i2), intent);
        } catch (Exception e) {
            C18960nH.A0I("PreferenceManagerCompat", "Couldn't call PreferenceManager.dispatchActivityResult by reflection", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C0DX.A08(906525091, C0DX.A02(-899127106));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-537788257);
        super.onDestroy();
        PreferenceManager preferenceManager = this.A01;
        try {
            Method declaredMethod = PreferenceManager.class.getDeclaredMethod("dispatchActivityDestroy", null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, null);
        } catch (Exception e) {
            C18960nH.A0I("PreferenceManagerCompat", "Couldn't call PreferenceManager.dispatchActivityDestroy by reflection", e);
        }
        C0DX.A08(1167204991, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-734800337);
        this.A02 = null;
        this.A00.removeCallbacks(this.A06);
        this.A00.removeMessages(1);
        super.onDestroyView();
        C0DX.A08(247736955, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreenA0L = A0L();
        if (preferenceScreenA0L != null) {
            Bundle bundleA0G = C18N.A0G();
            preferenceScreenA0L.saveHierarchyState(bundleA0G);
            bundle.putBundle("android:preferences", bundleA0G);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1335437561);
        super.onStop();
        PreferenceManager preferenceManager = this.A01;
        try {
            Method declaredMethod = PreferenceManager.class.getDeclaredMethod("dispatchActivityStop", null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, null);
        } catch (Exception e) {
            C18960nH.A0I("PreferenceManagerCompat", "Couldn't call PreferenceManager.dispatchActivityStop by reflection", e);
        }
        C0DX.A08(357159160, iA02);
    }
}
