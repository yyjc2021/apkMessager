package p000X;

import android.graphics.Bitmap;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KdM */
/* loaded from: classes8.dex */
public final class C43319KdM extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2509$t = 1;
    public Object A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43319KdM(C37455Hqz c37455Hqz, ImagineGeneratedMedia imagineGeneratedMedia, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.A01 = c37455Hqz;
        this.A00 = imagineGeneratedMedia;
        this.A02 = z;
        this.A03 = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f2509$t != 0) {
            return new C43319KdM((C37455Hqz) this.A01, (ImagineGeneratedMedia) this.A00, interfaceC09350Kg, this.A02, this.A03);
        }
        C43319KdM c43319KdM = new C43319KdM((AddYoursPromptEditSettingsRepositoryImpl) this.A01, interfaceC09350Kg, this.A03, this.A02);
        c43319KdM.A00 = obj;
        return c43319KdM;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43319KdM) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.f2509$t == 0) {
            C0AX.A01(obj);
            HT4 ht4 = (HT4) this.A00;
            TreeJNI treeJNIA0L = ht4.A0L(-1781093983, I5S.class, -1601350465);
            if (treeJNIA0L != null && AbstractC22353AkE.A1X(treeJNIA0L)) {
                AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl = (AddYoursPromptEditSettingsRepositoryImpl) this.A01;
                AbstractC22355AkG.A1W(addYoursPromptEditSettingsRepositoryImpl.A04, this.A03);
                AbstractC22355AkG.A1W(addYoursPromptEditSettingsRepositoryImpl.A03, this.A02);
            }
            TreeJNI treeJNIA0L2 = ht4.A0L(-1781093983, I5S.class, -1601350465);
            return Boolean.valueOf(treeJNIA0L2 != null && AbstractC22353AkE.A1X(treeJNIA0L2));
        }
        C0AX.A01(obj);
        C37455Hqz c37455Hqz = (C37455Hqz) this.A01;
        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A00;
        ImagineGenerationImageRepository imagineGenerationImageRepository = c37455Hqz.A08;
        String str = imagineGeneratedMedia.A08;
        Bitmap bitmapA00 = imagineGenerationImageRepository.A04.A00(str);
        String strA04 = bitmapA00 != null ? AbstractC41987JtI.A04(imagineGenerationImageRepository.A01, bitmapA00, str) : null;
        String str2 = ((ImagineGeneratedMedia) this.A00).A06;
        boolean z = this.A02;
        boolean z2 = this.A03;
        PromptParams promptParams = c37455Hqz.A0D.A09;
        String str3 = promptParams != null ? promptParams.A00 : null;
        String str4 = imagineGeneratedMedia.A08;
        if (strA04 == null) {
            strA04 = imagineGeneratedMedia.A0F;
        }
        String str5 = imagineGeneratedMedia.A0F;
        String str6 = imagineGeneratedMedia.A09;
        String str7 = imagineGeneratedMedia.A0C;
        String str8 = imagineGeneratedMedia.A0D;
        EnumC39826IvX enumC39826IvX = imagineGeneratedMedia.A00;
        C03R c03r = imagineGeneratedMedia.A0J;
        int iA04 = AbstractC22357AkI.A04(c03r);
        int iA042 = AbstractC22356AkH.A04(c03r);
        EnumC40013Iyc enumC40013Iyc = imagineGeneratedMedia.A01;
        String str9 = c37455Hqz.A0D.A0H;
        String str10 = imagineGeneratedMedia.A0E;
        String str11 = imagineGeneratedMedia.A0G;
        PromptSummaryData promptSummaryData = imagineGeneratedMedia.A02;
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineGeneratedMedia.A04;
        List listA07 = C24750yX.A07(new C40969JZy(enumC39826IvX, enumC40013Iyc, promptSummaryData, suggestionsPromptMetadata != null ? suggestionsPromptMetadata.A00() : null, str4, strA04, str5, str6, str7, str8, str9, str10, str11, str3, str2, iA04, iA042, z, z2));
        JYZ jyz = new JYZ();
        jyz.A00 = listA07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z3 = c37455Hqz.A0B instanceof C39510IqD;
        boolean z4 = imagineGenerationImageRepository.A0G;
        if (z3) {
            if (z4) {
                imagineGenerationImageRepository.A06.A02 = (J9P) imagineGenerationImageRepository.A0F.getValue();
            }
        } else if (z4) {
            imagineGenerationImageRepository.A06.A01 = (JZE) imagineGenerationImageRepository.A0D.getValue();
        }
        SuggestionsPromptMetadata suggestionsPromptMetadata2 = ((ImagineGeneratedMedia) this.A00).A04;
        if (suggestionsPromptMetadata2 != null && z4) {
            imagineGenerationImageRepository.A06.A03 = suggestionsPromptMetadata2;
        }
        C39515IqI c39515IqI = new C39515IqI();
        c39515IqI.A00 = jyz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C37455Hqz.A05(c37455Hqz, c39515IqI);
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43319KdM(AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.A01 = addYoursPromptEditSettingsRepositoryImpl;
        this.A03 = z;
        this.A02 = z2;
    }
}
