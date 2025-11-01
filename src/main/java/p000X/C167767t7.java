package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167767t7 extends C0RQ implements Function0 {
    public final /* synthetic */ InterfaceC22045Aeh $attachmentPkResolver;
    public final /* synthetic */ InterfaceC21904AcO $cacheEfficiencyHelper;
    public final /* synthetic */ boolean $enableGifRendering;
    public final /* synthetic */ boolean $enableReuseOptimisticUri;
    public final /* synthetic */ C0K4 $ephemeralImagePostProcessorFactoryProvider;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isAvatarPowerUpsEnabled;
    public final /* synthetic */ boolean $isZoomablePhotoEnabled;
    public final /* synthetic */ boolean $loadThumbnailOnlyOptimizationEnabled;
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
    public C167767t7(FbUserSession fbUserSession, InterfaceC22031AeT interfaceC22031AeT, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC21904AcO interfaceC21904AcO, C140626hx c140626hx, InterfaceC22076AfC interfaceC22076AfC, InterfaceC22192AhL interfaceC22192AhL, C0K4 c0k4, C0K4 c0k42, C0K4 c0k43, C0K4 c0k44, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        super(0);
        this.$this_photoMessageFeature = c140626hx;
        this.$isZoomablePhotoEnabled = z;
        this.$photoActionSelectedListener = c0k4;
        this.$photoMessageClickHandler = c0k42;
        this.$fbUserSession = fbUserSession;
        this.$enableGifRendering = z2;
        this.$shouldUseVitoMultiPhotoRenderer = z3;
        this.$photoLoadedReportEnabled = z4;
        this.$singlePhotoOverlayFactory = c0k43;
        this.$isAvatarPowerUpsEnabled = z5;
        this.$ephemeralImagePostProcessorFactoryProvider = c0k44;
        this.$enableReuseOptimisticUri = z6;
        this.$photoRetryCallback = interfaceC22076AfC;
        this.$attachmentPkResolver = interfaceC22045Aeh;
        this.$mediaUploadProgressObserver = c46f;
        this.$cacheEfficiencyHelper = interfaceC21904AcO;
        this.$mediaStateRepository = interfaceC22180Ah9;
        this.$motionReductionPreferencesController = interfaceC22031AeT;
        this.$mediaInferencingManager = interfaceC22192AhL;
        this.$loadThumbnailOnlyOptimizationEnabled = z7;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC44631Kzp ak1;
        Function0 c186738qX;
        C140626hx c140626hx = this.$this_photoMessageFeature;
        boolean z = this.$isZoomablePhotoEnabled;
        C0K4 c0k4 = this.$photoActionSelectedListener;
        C24750yX.A0G(c140626hx, 0);
        C24750yX.A0G(c0k4, 2);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A01, new C22431AlV(22, c0k4, c140626hx, z));
        Context contextAZ5 = this.$this_photoMessageFeature.AZ5();
        InterfaceC22181AhA interfaceC22181AhA = (InterfaceC22181AhA) this.$photoMessageClickHandler.getValue();
        C0K4 c0k4AzG = this.$this_photoMessageFeature.AzG();
        C7t9 c7t9 = new C7t9(contextAZ5, interfaceC22181AhA, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, null, false, false);
        C08Q c21848AbN = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009802647L) ? new C21848AbN(this.$this_photoMessageFeature, new WeakReference(this.$this_photoMessageFeature.Adn()), this.$photoLoadedReportEnabled) : new C167817tD(this.$this_photoMessageFeature, this.$photoLoadedReportEnabled);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009802647L);
        C140626hx c140626hx2 = this.$this_photoMessageFeature;
        InterfaceC22073Af9 c21420AMa = zAc4 ? new C21420AMa(new WeakReference(c140626hx2.Adn())) : new C7rF(c140626hx2.Adn());
        C1508570e[] c1508570eArr = new C1508570e[4];
        c1508570eArr[0] = this.$enableGifRendering ? C186848qi.A02(AnonymousClass709.A0D, new C167837tF(), new C186738qX(9, this.$fbUserSession, this.$this_photoMessageFeature, this.$singlePhotoOverlayFactory)) : null;
        c1508570eArr[1] = C186848qi.A02(AnonymousClass709.A0Q, new C167857tH(), new C8qO(0, this.$this_photoMessageFeature, this.$isAvatarPowerUpsEnabled));
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0T;
        C167867tI c167867tI = new C167867tI();
        C140626hx c140626hx3 = this.$this_photoMessageFeature;
        C0K4 c0k42 = this.$ephemeralImagePostProcessorFactoryProvider;
        C0K4 c0k43 = this.$singlePhotoOverlayFactory;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z2 = this.$enableReuseOptimisticUri;
        InterfaceC22076AfC interfaceC22076AfC = this.$photoRetryCallback;
        c1508570eArr[2] = C186848qi.A02(anonymousClass709, c167867tI, new C167877tJ(fbUserSession, this.$motionReductionPreferencesController, this.$mediaStateRepository, this.$mediaUploadProgressObserver, this.$attachmentPkResolver, this.$cacheEfficiencyHelper, c7t9, c140626hx3, c21420AMa, interfaceC22076AfC, this.$mediaInferencingManager, c0k42, c0k43, c21848AbN, z2, this.$loadThumbnailOnlyOptimizationEnabled));
        boolean z3 = this.$shouldUseVitoMultiPhotoRenderer;
        AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0M;
        if (z3) {
            ak1 = new C167897tL();
            c186738qX = new C186778qb(2, this.$fbUserSession, this.$this_photoMessageFeature, c7t9, this.$ephemeralImagePostProcessorFactoryProvider, this.$cacheEfficiencyHelper);
        } else {
            ak1 = new AK1();
            c186738qX = new C186738qX(10, this.$ephemeralImagePostProcessorFactoryProvider, this.$this_photoMessageFeature, c0k4A00);
        }
        c1508570eArr[3] = C186848qi.A02(anonymousClass7092, ak1, c186738qX);
        return AbstractC061004r.A0C(c1508570eArr);
    }
}
