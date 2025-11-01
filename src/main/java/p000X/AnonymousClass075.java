package p000X;

import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.075, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass075 {
    public static final AnonymousClass076 A00(final InterfaceC09720Mh interfaceC09720Mh) {
        return new AnonymousClass076(new C32231Yq(interfaceC09720Mh, new Function0() { // from class: X.0Yk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return A00(interfaceC09720Mh);
            }

            public static final C0Es A00(final InterfaceC09720Mh interfaceC09720Mh2) {
                interfaceC09720Mh2.getLifecycle().addObserver(new LifecycleEventObserver(interfaceC09720Mh2) { // from class: X.1Z0
                    public final InterfaceC09720Mh A00;

                    {
                        this.A00 = interfaceC09720Mh2;
                    }

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws NoSuchMethodException, SecurityException {
                        C24750yX.A0G(lifecycleOwner, 0);
                        C24750yX.A0G(event, 1);
                        if (event != Lifecycle.Event.ON_CREATE) {
                            throw AnonymousClass001.A0J("Next event must be ON_CREATE");
                        }
                        lifecycleOwner.getLifecycle().removeObserver(this);
                        InterfaceC09720Mh interfaceC09720Mh3 = this.A00;
                        Bundle bundleA00 = interfaceC09720Mh3.getSavedStateRegistry().A00("androidx.savedstate.Restarter");
                        if (bundleA00 != null) {
                            ArrayList<String> stringArrayList = bundleA00.getStringArrayList("classes_to_restore");
                            if (stringArrayList == null) {
                                throw AnonymousClass001.A0P("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                            }
                            Iterator<String> it = stringArrayList.iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                try {
                                    Class<? extends U> clsAsSubclass = Class.forName(strA0h, false, C1Z0.class.getClassLoader()).asSubclass(C0Yj.class);
                                    C24750yX.A0F(clsAsSubclass);
                                    try {
                                        Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            C24750yX.A0F(declaredConstructor.newInstance(null));
                                            if (!(interfaceC09720Mh3 instanceof ViewModelStoreOwner)) {
                                                throw C18P.A0d(interfaceC09720Mh3, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ", AnonymousClass001.A0k());
                                            }
                                            ViewModelStore viewModelStore = ((ViewModelStoreOwner) interfaceC09720Mh3).getViewModelStore();
                                            SavedStateRegistry savedStateRegistry = interfaceC09720Mh3.getSavedStateRegistry();
                                            Iterator it2 = C18N.A0y(viewModelStore.map.keySet()).iterator();
                                            while (it2.hasNext()) {
                                                Object next = it2.next();
                                                C24750yX.A0G(next, 0);
                                                ViewModel viewModel = (ViewModel) viewModelStore.map.get(next);
                                                if (viewModel != null) {
                                                    LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry, interfaceC09720Mh3.getLifecycle());
                                                }
                                            }
                                            if (!C18N.A0y(viewModelStore.map.keySet()).isEmpty()) {
                                                savedStateRegistry.A02(LegacySavedStateHandleController.OnRecreation.class);
                                            }
                                        } catch (Exception e) {
                                            throw C18N.A0r(AbstractC10760Rg.A0Z("Failed to instantiate ", strA0h), e);
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException(AbstractC10760Rg.A0k("Class ", clsAsSubclass.getSimpleName(), " must have default constructor in order to be automatically recreated"), e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    throw C18N.A0r(AbstractC10760Rg.A0k("Class ", strA0h, " wasn't found"), e3);
                                }
                            }
                        }
                    }
                });
                return C0Es.A00;
            }
        }), null);
    }
}
