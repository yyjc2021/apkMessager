package p000X;

import com.facebook.inspiration.magicmontage.model.InspirationMagicMontageData;
import com.facebook.inspiration.model.InspirationAIBackdropData;
import com.facebook.inspiration.model.InspirationAIExpanderData;
import com.facebook.inspiration.model.InspirationAiImagineData;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationTextState;
import com.facebook.inspiration.model.pagescta.InspirationPagesCtaParams;
import com.facebook.ipc.inspiration.model.InspirationBackupEditingData;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationProcessedMediaData;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.Qj2 */
/* loaded from: classes10.dex */
public final class C53925Qj2 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public InspirationMagicMontageData A05;
    public InspirationAIBackdropData A06;
    public InspirationAIExpanderData A07;
    public InspirationAiImagineData A08;
    public Pe2 A09;
    public InspirationEffectWithSource A0A;
    public InspirationEffectWithSource A0B;
    public InspirationEffectWithSource A0C;
    public InspirationVideoEditingData A0D;
    public InspirationDoodleParams A0E;
    public InspirationPollInfo A0F;
    public InspirationTextState A0G;
    public InspirationPagesCtaParams A0H;
    public InspirationBackupEditingData A0I;
    public InspirationBackupEditingData A0J;
    public InspirationBackupEditingData A0K;
    public InspirationProcessedMediaData A0L;
    public InspirationProcessedMediaData A0M;
    public InspirationZoomCropParams A0N;
    public PeB A0O;
    public MediaData A0P;
    public PersistableRect A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public ImmutableList A0T;
    public ImmutableList A0U;
    public ImmutableMap A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public Set A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;

    public C53925Qj2(InterfaceC56090Rvf interfaceC56090Rvf) {
        this.A0b = AnonymousClass001.A0x();
        C2N6.A06(interfaceC56090Rvf);
        if (interfaceC56090Rvf instanceof InspirationEditingData) {
            InspirationEditingData inspirationEditingData = (InspirationEditingData) interfaceC56090Rvf;
            this.A0A = inspirationEditingData.A0A;
            this.A0B = inspirationEditingData.A0B;
            this.A0R = inspirationEditingData.A0R;
            this.A0W = inspirationEditingData.A0W;
            this.A0I = inspirationEditingData.A0I;
            this.A0S = inspirationEditingData.A0S;
            this.A09 = inspirationEditingData.A09;
            this.A0J = inspirationEditingData.A0J;
            this.A0X = inspirationEditingData.A0X;
            this.A00 = inspirationEditingData.A00;
            this.A01 = inspirationEditingData.A01;
            this.A06 = inspirationEditingData.A06;
            this.A07 = inspirationEditingData.A07;
            this.A0T = inspirationEditingData.A0T;
            this.A08 = inspirationEditingData.A08;
            this.A0E = inspirationEditingData.A0E;
            this.A0U = inspirationEditingData.A0U;
            this.A0H = inspirationEditingData.A0H;
            this.A0F = inspirationEditingData.A0F;
            this.A0L = inspirationEditingData.A0L;
            this.A0V = inspirationEditingData.A0V;
            this.A0G = inspirationEditingData.A0G;
            this.A0D = inspirationEditingData.A0D;
            this.A0N = inspirationEditingData.A0N;
            this.A0c = inspirationEditingData.A0c;
            this.A0d = inspirationEditingData.A0d;
            this.A0e = inspirationEditingData.A0e;
            this.A0M = inspirationEditingData.A0M;
            this.A0K = inspirationEditingData.A0K;
            this.A05 = inspirationEditingData.A05;
            this.A0Q = inspirationEditingData.A0Q;
            this.A0O = inspirationEditingData.A0O;
            this.A0Y = inspirationEditingData.A0Y;
            this.A0P = inspirationEditingData.A0P;
            this.A0Z = inspirationEditingData.A0Z;
            this.A02 = inspirationEditingData.A02;
            this.A03 = inspirationEditingData.A03;
            this.A0a = inspirationEditingData.A0a;
            this.A04 = inspirationEditingData.A04;
            this.A0C = inspirationEditingData.A0C;
            this.A0b = C18N.A0y(inspirationEditingData.A0b);
            return;
        }
        InspirationEditingData inspirationEditingData2 = (InspirationEditingData) interfaceC56090Rvf;
        this.A0A = inspirationEditingData2.A0A;
        this.A0B = inspirationEditingData2.A0B;
        ImmutableList immutableList = inspirationEditingData2.A0R;
        this.A0R = immutableList;
        C2N6.A07(immutableList, "appliedPrecaptureInspirationModels");
        this.A0W = inspirationEditingData2.A0W;
        this.A0I = inspirationEditingData2.A0I;
        this.A0S = inspirationEditingData2.A0S;
        Pe2 pe2Ah2 = interfaceC56090Rvf.Ah2();
        this.A09 = pe2Ah2;
        C2N6.A07(pe2Ah2, "cropMode");
        A00(this, "cropMode");
        this.A0J = inspirationEditingData2.A0J;
        this.A0X = inspirationEditingData2.A0X;
        this.A00 = inspirationEditingData2.A00;
        this.A01 = inspirationEditingData2.A01;
        this.A06 = inspirationEditingData2.A06;
        this.A07 = inspirationEditingData2.A07;
        ImmutableList immutableList2 = inspirationEditingData2.A0T;
        this.A0T = immutableList2;
        C2N6.A07(immutableList2, "inspirationAddYoursTemplateOverlayParams");
        this.A08 = inspirationEditingData2.A08;
        InspirationDoodleParams inspirationDoodleParamsAtU = interfaceC56090Rvf.AtU();
        this.A0E = inspirationDoodleParamsAtU;
        C2N6.A07(inspirationDoodleParamsAtU, "inspirationDoodleParams");
        A00(this, "inspirationDoodleParams");
        A03(inspirationEditingData2.A0U);
        this.A0H = inspirationEditingData2.A0H;
        this.A0F = inspirationEditingData2.A0F;
        this.A0L = inspirationEditingData2.A0L;
        this.A0V = inspirationEditingData2.A0V;
        A01(interfaceC56090Rvf.Atg());
        this.A0D = inspirationEditingData2.A0D;
        this.A0N = inspirationEditingData2.A0N;
        this.A0c = inspirationEditingData2.A0c;
        this.A0d = inspirationEditingData2.A0d;
        this.A0e = inspirationEditingData2.A0e;
        this.A0M = inspirationEditingData2.A0M;
        this.A0K = inspirationEditingData2.A0K;
        this.A05 = inspirationEditingData2.A05;
        A02(interfaceC56090Rvf.AyP());
        PeB peBAyi = interfaceC56090Rvf.Ayi();
        this.A0O = peBAyi;
        C2N6.A07(peBAyi, "mediaTypeGeneratedFromPhoto");
        A00(this, "mediaTypeGeneratedFromPhoto");
        this.A0Y = inspirationEditingData2.A0Y;
        this.A0P = inspirationEditingData2.A0P;
        this.A0Z = inspirationEditingData2.A0Z;
        this.A02 = inspirationEditingData2.A02;
        this.A03 = inspirationEditingData2.A03;
        this.A0a = inspirationEditingData2.A0a;
        this.A04 = inspirationEditingData2.A04;
        InspirationEffectWithSource inspirationEffectWithSourceBCl = interfaceC56090Rvf.BCl();
        this.A0C = inspirationEffectWithSourceBCl;
        C2N6.A07(inspirationEffectWithSourceBCl, "selectedEffectCopyForUndo");
        A00(this, "selectedEffectCopyForUndo");
    }

    public static void A00(C53925Qj2 c53925Qj2, String str) {
        if (c53925Qj2.A0b.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(c53925Qj2.A0b);
        c53925Qj2.A0b = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A01(InspirationTextState inspirationTextState) {
        this.A0G = inspirationTextState;
        C2N6.A07(inspirationTextState, "inspirationTextState");
        A00(this, "inspirationTextState");
    }

    public void A02(PersistableRect persistableRect) {
        this.A0Q = persistableRect;
        C2N6.A07(persistableRect, "mediaCropBox");
        A00(this, "mediaCropBox");
    }

    public void A03(ImmutableList immutableList) {
        this.A0U = immutableList;
        C2N6.A07(immutableList, "inspirationMovableOverlayParams");
    }

    public C53925Qj2() {
        this.A0b = AnonymousClass001.A0x();
        this.A0R = ImmutableList.m410of();
        this.A0T = ImmutableList.m410of();
        this.A0U = ImmutableList.m410of();
    }
}
