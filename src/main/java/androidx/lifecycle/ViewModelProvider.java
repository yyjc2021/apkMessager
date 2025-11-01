package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC069208n;
import p000X.AbstractC069308o;
import p000X.AbstractC10760Rg;
import p000X.AbstractC63202tV;
import p000X.AbstractC68763Cz;
import p000X.AnonymousClass001;
import p000X.AnonymousClass494;
import p000X.C08O;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C33771ck;
import p000X.C33781cl;
import p000X.C3NO;
import p000X.C62782sm;
import p000X.InterfaceC09800Mt;

/* loaded from: classes2.dex */
public class ViewModelProvider {
    public static final Companion Companion = new Companion();
    public static final AnonymousClass494 VIEW_MODEL_KEY = new C62782sm(4);
    public final C33781cl impl;

    public final class Companion {
    }

    public abstract class OnRequeryFactory {
        public abstract void onRequery(ViewModel viewModel);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner) {
        Factory defaultViewModelProviderFactory;
        AbstractC63202tV defaultViewModelCreationExtras;
        ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
        if (viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory) {
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwner;
            defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory();
            defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelProviderFactory = C3NO.A00;
            defaultViewModelCreationExtras = C33771ck.A00;
        }
        this(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
    }

    public static ViewModel A00(C33781cl c33781cl, InterfaceC09800Mt interfaceC09800Mt) {
        C24750yX.A0G(interfaceC09800Mt, 0);
        String strA00 = AbstractC069208n.A00(((C08O) interfaceC09800Mt).A00);
        if (strA00 != null) {
            return c33781cl.A00(AbstractC10760Rg.A0Z("androidx.lifecycle.ViewModelProvider.DefaultKey:", strA00), interfaceC09800Mt);
        }
        throw AnonymousClass001.A0L("Local and anonymous classes can not be ViewModels");
    }

    public final ViewModel get(InterfaceC09800Mt interfaceC09800Mt) {
        C24750yX.A0G(interfaceC09800Mt, 0);
        C33781cl c33781cl = this.impl;
        String strA00 = AbstractC069208n.A00(((C08O) interfaceC09800Mt).A00);
        if (strA00 != null) {
            return c33781cl.A00(AbstractC10760Rg.A0Z("androidx.lifecycle.ViewModelProvider.DefaultKey:", strA00), interfaceC09800Mt);
        }
        throw AnonymousClass001.A0L("Local and anonymous classes can not be ViewModels");
    }

    /* loaded from: classes3.dex */
    public interface Factory {
        public static final Companion Companion = Companion.$$INSTANCE;

        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV);

        ViewModel create(Class cls);

        ViewModel create(Class cls, AbstractC63202tV abstractC63202tV);

        /* renamed from: androidx.lifecycle.ViewModelProvider$Factory$-CC */
        /* loaded from: classes2.dex */
        public abstract /* synthetic */ class CC {
            public static ViewModel $default$create(Factory factory, InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
                C24750yX.A0G(interfaceC09800Mt, 1);
                C24750yX.A0G(abstractC63202tV, 2);
                return factory.create(AbstractC069308o.A00(interfaceC09800Mt), abstractC63202tV);
            }

            public static ViewModel $default$create(Factory factory, Class cls, AbstractC63202tV abstractC63202tV) {
                C24750yX.A0G(cls, 1);
                return factory.create(cls);
            }
        }
    }

    public class AndroidViewModelFactory extends NewInstanceFactory {
        public static AndroidViewModelFactory _instance;
        public final Application application;
        public static final Companion Companion = new Companion();
        public static final AnonymousClass494 APPLICATION_KEY = new C62782sm(3);

        public final class Companion {
        }

        public AndroidViewModelFactory(Application application) {
            C24750yX.A0G(application, 1);
            this.application = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls) {
            C24750yX.A0G(cls, 0);
            Application application = this.application;
            if (application != null) {
                return create(cls, application);
            }
            throw AnonymousClass001.A0q("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public AndroidViewModelFactory() {
            this.application = null;
        }

        private final ViewModel create(Class cls, Application application) {
            if (AndroidViewModel.class.isAssignableFrom(cls)) {
                try {
                    ViewModel viewModel = (ViewModel) cls.getConstructor(Application.class).newInstance(application);
                    C24750yX.A0F(viewModel);
                    return viewModel;
                } catch (IllegalAccessException e) {
                    throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e);
                } catch (InstantiationException e2) {
                    throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e2);
                } catch (NoSuchMethodException e3) {
                    throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e3);
                } catch (InvocationTargetException e4) {
                    throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e4);
                }
            }
            return super.create(cls);
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
            C24750yX.A0I(cls, abstractC63202tV);
            if (this.application != null) {
                return create(cls);
            }
            Application application = (Application) abstractC63202tV.A00(APPLICATION_KEY);
            if (application != null) {
                return create(cls, application);
            }
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            throw AnonymousClass001.A0L("CreationExtras must have an application by `APPLICATION_KEY`");
        }
    }

    /* loaded from: classes3.dex */
    public class NewInstanceFactory implements Factory {
        public static final Companion Companion = new Companion();
        public static final AnonymousClass494 VIEW_MODEL_KEY = ViewModelProvider.VIEW_MODEL_KEY;
        public static NewInstanceFactory _instance;

        /* loaded from: classes2.dex */
        public final class Companion {
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls) {
            C24750yX.A0G(cls, 0);
            return AbstractC68763Cz.A00(cls);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
            C24750yX.A0I(interfaceC09800Mt, abstractC63202tV);
            return create(AbstractC069308o.A00(interfaceC09800Mt), abstractC63202tV);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
            C24750yX.A0G(cls, 0);
            return create(cls);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner, Factory factory) {
        AbstractC63202tV defaultViewModelCreationExtras;
        C24750yX.A0G(viewModelStoreOwner, 1);
        C24750yX.A0G(factory, 2);
        ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
        if (viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory) {
            defaultViewModelCreationExtras = ((HasDefaultViewModelProviderFactory) viewModelStoreOwner).getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelCreationExtras = C33771ck.A00;
        }
        this(viewModelStore, factory, defaultViewModelCreationExtras);
    }

    public ViewModel get(Class cls) {
        return get(new C08O(cls));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStore viewModelStore, Factory factory) {
        this(viewModelStore, factory, C33771ck.A00);
        C24750yX.A0G(viewModelStore, 1);
    }

    public ViewModelProvider(ViewModelStore viewModelStore, Factory factory, AbstractC63202tV abstractC63202tV) {
        C24750yX.A0G(viewModelStore, 1);
        C24750yX.A0G(factory, 2);
        C24750yX.A0G(abstractC63202tV, 3);
        this.impl = new C33781cl(viewModelStore, factory, abstractC63202tV);
    }
}
