package p000X;

/* loaded from: classes9.dex */
public final class LW6 extends AbstractC53982QkK {
    public final String A00;
    public final String A01;
    public final boolean A02;
    public static final C48619NCr A04 = new C48619NCr(EnumC52240Phk.A0y, "com.facebook.cameracore.mediapipeline.dataproviders.segmentation.implementation.SegmentationDataProviderModule");
    public static final C48619NCr A03 = new C48619NCr(EnumC52240Phk.A0W, "com.facebook.cameracore.mediapipeline.dataproviders.hairsegmentation.implementation.HairSegmentationDataProviderModule");

    public LW6(String str, String str2, boolean z) {
        C18P.A1I(str, str2);
        if (str.length() == 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0n("Invalid segmentation config, ", "initNetPath", str, '='));
        }
        if (str2.length() == 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0n("Invalid segmentation config, ", "predictNetPath", str2, '='));
        }
        this.A00 = str;
        this.A01 = str2;
        this.A02 = z;
    }
}
