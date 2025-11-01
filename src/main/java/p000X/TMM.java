package p000X;

import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.photos.creativeediting.model.AIBackdropParams;
import com.facebook.photos.creativeediting.model.AiImagineParams;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.photos.creativeediting.model.ExternalShareParams;
import com.facebook.photos.creativeediting.model.StoryBackgroundGradientColor;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TMM {
    public float A00;
    public float A01;
    public int A02;
    public InspirationZoomCropParams A03;
    public AIBackdropParams A04;
    public AiImagineParams A05;
    public ExternalShareParams A06;
    public StoryBackgroundGradientColor A07;
    public PersistableRect A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public ImmutableList A0E;
    public ImmutableList A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public Set A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    public TMM(UBT ubt) {
        this.A0P = AnonymousClass001.A0x();
        if (ubt instanceof CreativeEditingData) {
            CreativeEditingData creativeEditingData = (CreativeEditingData) ubt;
            this.A09 = creativeEditingData.A09;
            this.A04 = creativeEditingData.A04;
            this.A0I = creativeEditingData.A0I;
            this.A05 = creativeEditingData.A05;
            this.A0A = creativeEditingData.A0A;
            this.A00 = creativeEditingData.A00;
            this.A0J = creativeEditingData.A0J;
            this.A08 = creativeEditingData.A08;
            this.A0K = creativeEditingData.A0K;
            this.A0B = creativeEditingData.A0B;
            this.A0L = creativeEditingData.A0L;
            this.A06 = creativeEditingData.A06;
            this.A0M = creativeEditingData.A0M;
            this.A0C = creativeEditingData.A0C;
            this.A0D = creativeEditingData.A0D;
            this.A0Q = creativeEditingData.A0Q;
            this.A0R = creativeEditingData.A0R;
            this.A0N = creativeEditingData.A0N;
            this.A0O = creativeEditingData.A0O;
            this.A0E = creativeEditingData.A0E;
            this.A02 = creativeEditingData.A02;
            this.A01 = creativeEditingData.A01;
            this.A0S = creativeEditingData.A0S;
            this.A0F = creativeEditingData.A0F;
            this.A0G = creativeEditingData.A0G;
            this.A07 = creativeEditingData.A07;
            this.A0H = creativeEditingData.A0H;
            this.A03 = creativeEditingData.A03;
            this.A0P = new HashSet(creativeEditingData.A0P);
            return;
        }
        CreativeEditingData creativeEditingData2 = (CreativeEditingData) ubt;
        ImmutableList immutableList = creativeEditingData2.A09;
        this.A09 = immutableList;
        C2N6.A07(immutableList, "addYoursTemplateOverlayItems");
        this.A04 = creativeEditingData2.A04;
        this.A0I = creativeEditingData2.A0I;
        this.A05 = creativeEditingData2.A05;
        this.A0A = creativeEditingData2.A0A;
        this.A00 = creativeEditingData2.A00;
        this.A0J = creativeEditingData2.A0J;
        this.A08 = creativeEditingData2.A08;
        this.A0K = creativeEditingData2.A0K;
        ImmutableList immutableList2 = creativeEditingData2.A0B;
        this.A0B = immutableList2;
        C2N6.A07(immutableList2, "doodleParamsList");
        this.A0L = creativeEditingData2.A0L;
        this.A06 = creativeEditingData2.A06;
        A00(ubt.getFilterName());
        ImmutableList immutableList3 = creativeEditingData2.A0C;
        this.A0C = immutableList3;
        C2N6.A07(immutableList3, "frameOverlayItems");
        ImmutableList immutableList4 = creativeEditingData2.A0D;
        this.A0D = immutableList4;
        C2N6.A07(immutableList4, "framePacks");
        this.A0Q = creativeEditingData2.A0Q;
        this.A0R = creativeEditingData2.A0R;
        this.A0N = creativeEditingData2.A0N;
        this.A0O = creativeEditingData2.A0O;
        this.A0E = creativeEditingData2.A0E;
        this.A02 = creativeEditingData2.A02;
        this.A01 = creativeEditingData2.A01;
        this.A0S = creativeEditingData2.A0S;
        ImmutableList immutableList5 = creativeEditingData2.A0F;
        this.A0F = immutableList5;
        C2N6.A07(immutableList5, "stickerParamsList");
        ImmutableList immutableList6 = creativeEditingData2.A0G;
        this.A0G = immutableList6;
        C2N6.A07(immutableList6, "storiesPhotoOverlayItems");
        this.A07 = creativeEditingData2.A07;
        ImmutableList immutableList7 = creativeEditingData2.A0H;
        this.A0H = immutableList7;
        C2N6.A07(immutableList7, "textParamsList");
        this.A03 = creativeEditingData2.A03;
    }

    public void A00(String str) {
        this.A0M = str;
        C2N6.A07(str, "filterName");
        if (this.A0P.contains("filterName")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A0P);
        this.A0P = hashSet;
        hashSet.add("filterName");
    }

    public TMM() {
        this.A0P = AnonymousClass001.A0x();
        this.A09 = ImmutableList.m410of();
        this.A0B = ImmutableList.m410of();
        this.A0C = ImmutableList.m410of();
        this.A0D = ImmutableList.m410of();
        this.A01 = 1.0f;
        this.A0F = ImmutableList.m410of();
        this.A0G = ImmutableList.m410of();
        this.A0H = ImmutableList.m410of();
    }
}
