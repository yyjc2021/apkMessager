package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.72s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1514272s extends C0RQ implements Function1 {
    public final /* synthetic */ InterfaceC22045Aeh $attachmentPkResolver;
    public final /* synthetic */ InterfaceC21904AcO $cacheEfficiencyHelper;
    public final /* synthetic */ boolean $enableGifRendering;
    public final /* synthetic */ boolean $enableReuseOptimisticUri;
    public final /* synthetic */ C0K4 $ephemeralImagePostProcessorFactoryProvider;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isAvatarPowerUpsEnabled;
    public final /* synthetic */ boolean $isZoomablePhotoEnabled = true;
    public final /* synthetic */ boolean $loadThumbnailOnlyOptimizationEnabled = true;
    public final /* synthetic */ InterfaceC22192AhL $mediaInferencingManager;
    public final /* synthetic */ InterfaceC22180Ah9 $mediaStateRepository;
    public final /* synthetic */ C46F $mediaUploadProgressObserver;
    public final /* synthetic */ InterfaceC22031AeT $motionReductionPreferencesController;
    public final /* synthetic */ C0K4 $photoActionSelectedListener;
    public final /* synthetic */ boolean $photoLoadedReportEnabled;
    public final /* synthetic */ C0K4 $photoMessageClickHandler;
    public final /* synthetic */ InterfaceC22076AfC $photoRetryCallback;
    public final /* synthetic */ boolean $shouldUseVitoMultiPhotoRenderer;
    public final /* synthetic */ C0K4 $singlePhotoOverlayFactory;
    public final /* synthetic */ C140626hx $this_photoMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1514272s(FbUserSession fbUserSession, InterfaceC22031AeT interfaceC22031AeT, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC21904AcO interfaceC21904AcO, C140626hx c140626hx, InterfaceC22076AfC interfaceC22076AfC, InterfaceC22192AhL interfaceC22192AhL, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(1);
        this.$this_photoMessageFeature = c140626hx;
        this.$photoActionSelectedListener = c0k4;
        this.$photoMessageClickHandler = c0k42;
        this.$fbUserSession = fbUserSession;
        this.$enableGifRendering = z;
        this.$shouldUseVitoMultiPhotoRenderer = z2;
        this.$photoLoadedReportEnabled = z3;
        this.$singlePhotoOverlayFactory = c0k43;
        this.$isAvatarPowerUpsEnabled = z4;
        this.$ephemeralImagePostProcessorFactoryProvider = c0k44;
        this.$enableReuseOptimisticUri = z5;
        this.$photoRetryCallback = interfaceC22076AfC;
        this.$attachmentPkResolver = interfaceC22045Aeh;
        this.$mediaUploadProgressObserver = c46f;
        this.$cacheEfficiencyHelper = interfaceC21904AcO;
        this.$mediaStateRepository = interfaceC22180Ah9;
        this.$motionReductionPreferencesController = interfaceC22031AeT;
        this.$mediaInferencingManager = interfaceC22192AhL;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
        C24750yX.A0G(anonymousClass706, 0);
        C5W3 c5w3 = C5W3.A0I;
        C140626hx c140626hx = this.$this_photoMessageFeature;
        boolean z = this.$isZoomablePhotoEnabled;
        C0K4 c0k4 = this.$photoActionSelectedListener;
        C0K4 c0k42 = this.$photoMessageClickHandler;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z2 = this.$enableGifRendering;
        boolean z3 = this.$shouldUseVitoMultiPhotoRenderer;
        boolean z4 = this.$photoLoadedReportEnabled;
        C0K4 c0k43 = this.$singlePhotoOverlayFactory;
        boolean z5 = this.$isAvatarPowerUpsEnabled;
        C0K4 c0k44 = this.$ephemeralImagePostProcessorFactoryProvider;
        boolean z6 = this.$enableReuseOptimisticUri;
        InterfaceC22076AfC interfaceC22076AfC = this.$photoRetryCallback;
        InterfaceC22045Aeh interfaceC22045Aeh = this.$attachmentPkResolver;
        C46F c46f = this.$mediaUploadProgressObserver;
        InterfaceC21904AcO interfaceC21904AcO = this.$cacheEfficiencyHelper;
        anonymousClass706.A03(c5w3, new C167767t7(fbUserSession, this.$motionReductionPreferencesController, this.$mediaStateRepository, c46f, interfaceC22045Aeh, interfaceC21904AcO, c140626hx, interfaceC22076AfC, this.$mediaInferencingManager, c0k4, c0k42, c0k43, c0k44, z, z2, z3, z4, z5, z6, this.$loadThumbnailOnlyOptimizationEnabled));
        return C0Es.A00;
    }
}
