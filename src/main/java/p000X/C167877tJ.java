package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7tJ */
/* loaded from: classes5.dex */
public final class C167877tJ extends C0RQ implements Function0 {
    public final /* synthetic */ InterfaceC22045Aeh $attachmentPkResolver;
    public final /* synthetic */ InterfaceC21904AcO $cacheEfficiencyHelper;
    public final /* synthetic */ boolean $enableReuseOptimisticUri;
    public final /* synthetic */ C0K4 $ephemeralImagePostProcessorFactoryProvider;
    public final /* synthetic */ InterfaceC22073Af9 $failedSendRetryHandler;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $loadThumbnailOnlyOptimizationEnabled;
    public final /* synthetic */ InterfaceC22192AhL $mediaInferencingManager;
    public final /* synthetic */ InterfaceC22180Ah9 $mediaStateRepository;
    public final /* synthetic */ C46F $mediaUploadProgressObserver;
    public final /* synthetic */ InterfaceC22031AeT $motionReductionPreferencesController;
    public final /* synthetic */ C7t9 $photoGestureDetector;
    public final /* synthetic */ C08Q $photoLoadedCallback;
    public final /* synthetic */ InterfaceC22076AfC $photoRetryCallback;
    public final /* synthetic */ C0K4 $singlePhotoOverlayFactory;
    public final /* synthetic */ C140626hx $this_photoMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C167877tJ(FbUserSession fbUserSession, InterfaceC22031AeT interfaceC22031AeT, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC21904AcO interfaceC21904AcO, C7t9 c7t9, C140626hx c140626hx, InterfaceC22073Af9 interfaceC22073Af9, InterfaceC22076AfC interfaceC22076AfC, InterfaceC22192AhL interfaceC22192AhL, C0K4 c0k4, C0K4 c0k42, C08Q c08q, boolean z, boolean z2) {
        super(0);
        this.$this_photoMessageFeature = c140626hx;
        this.$ephemeralImagePostProcessorFactoryProvider = c0k4;
        this.$singlePhotoOverlayFactory = c0k42;
        this.$fbUserSession = fbUserSession;
        this.$enableReuseOptimisticUri = z;
        this.$photoGestureDetector = c7t9;
        this.$photoRetryCallback = interfaceC22076AfC;
        this.$photoLoadedCallback = c08q;
        this.$attachmentPkResolver = interfaceC22045Aeh;
        this.$mediaUploadProgressObserver = c46f;
        this.$cacheEfficiencyHelper = interfaceC21904AcO;
        this.$mediaStateRepository = interfaceC22180Ah9;
        this.$failedSendRetryHandler = interfaceC22073Af9;
        this.$motionReductionPreferencesController = interfaceC22031AeT;
        this.$mediaInferencingManager = interfaceC22192AhL;
        this.$loadThumbnailOnlyOptimizationEnabled = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = this.$this_photoMessageFeature.Af7();
        InterfaceC22151Agb interfaceC22151Agb = (InterfaceC22151Agb) this.$ephemeralImagePostProcessorFactoryProvider.getValue();
        final C85Z c85z = (C85Z) AbstractC272018e.A05(67609);
        InterfaceC22151Agb interfaceC22151Agb2 = new InterfaceC22151Agb(c85z) { // from class: X.85a
            public final C85Z A00;

            {
                C24750yX.A0G(c85z, 1);
                this.A00 = c85z;
            }

            @Override // p000X.InterfaceC22151Agb
            public C4ZN AsW(InterfaceC164647mX interfaceC164647mX) {
                return this.A00.A00();
            }

            @Override // p000X.InterfaceC22151Agb
            public boolean D7o(InterfaceC164647mX interfaceC164647mX) {
                return false;
            }
        };
        C0K4 c0k4 = this.$singlePhotoOverlayFactory;
        InterfaceC22189AhI interfaceC22189AhI = c0k4 != null ? (InterfaceC22189AhI) c0k4.getValue() : null;
        C1727985d c1727985d = new C1727985d();
        C140626hx c140626hx = this.$this_photoMessageFeature;
        boolean zBDt = c140626hx.BDt();
        InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
        InterfaceC22046Aei interfaceC22046AeiA00 = AbstractC148466w3.A00(this.$fbUserSession, this.$enableReuseOptimisticUri);
        FbUserSession fbUserSession = this.$fbUserSession;
        C7t9 c7t9 = this.$photoGestureDetector;
        InterfaceC22076AfC interfaceC22076AfC = this.$photoRetryCallback;
        C08Q c08q = this.$photoLoadedCallback;
        InterfaceC22045Aeh interfaceC22045Aeh = this.$attachmentPkResolver;
        return new C1728185f(fbUserSession, this.$motionReductionPreferencesController, this.$mediaStateRepository, this.$mediaUploadProgressObserver, interfaceC22045Aeh, interfaceC22046AeiA00, this.$cacheEfficiencyHelper, c7t9, interfaceC22348Ak9Af7, this.$failedSendRetryHandler, interfaceC22151Agb, interfaceC22151Agb2, interfaceC22189AhI, interfaceC22076AfC, interfaceC147926v3AyX, c1727985d, this.$mediaInferencingManager, c08q, zBDt, this.$loadThumbnailOnlyOptimizationEnabled);
    }
}
