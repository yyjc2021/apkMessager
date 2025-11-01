package p000X;

import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationEffectsModel;
import com.facebook.inspiration.model.InspirationInlineEffectsTrayState;
import com.facebook.ipc.inspiration.config.platform.PlatformCameraShareConfiguration;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.Qj9 */
/* loaded from: classes10.dex */
public final class C53930Qj9 {
    public int A00;
    public EnumC40006IyV A01;
    public InspirationEffectWithSource A02;
    public InspirationEffectWithSource A03;
    public InspirationEffectWithSource A04;
    public InspirationInlineEffectsTrayState A05;
    public PlatformCameraShareConfiguration A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;

    public C53930Qj9(InspirationEffectsModel inspirationEffectsModel) {
        this.A0E = AnonymousClass001.A0x();
        C2N6.A06(inspirationEffectsModel);
        if (inspirationEffectsModel == null) {
            throw AnonymousClass001.A0R("mBackedUpEffectGallerySelectedCategoryTab");
        }
        this.A0D = inspirationEffectsModel.A0D;
        this.A02 = inspirationEffectsModel.A02;
        this.A00 = inspirationEffectsModel.A00;
        this.A01 = inspirationEffectsModel.A01;
        this.A07 = inspirationEffectsModel.A07;
        this.A05 = inspirationEffectsModel.A05;
        this.A0F = inspirationEffectsModel.A0F;
        this.A06 = inspirationEffectsModel.A06;
        this.A08 = inspirationEffectsModel.A08;
        this.A09 = inspirationEffectsModel.A09;
        this.A0A = inspirationEffectsModel.A0A;
        this.A0B = inspirationEffectsModel.A0B;
        this.A03 = inspirationEffectsModel.A03;
        this.A04 = inspirationEffectsModel.A04;
        this.A0C = inspirationEffectsModel.A0C;
        this.A0E = C18N.A0y(inspirationEffectsModel.A0E);
    }

    private void A00(String str) {
        if (this.A0E.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0E);
        this.A0E = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A01(InspirationEffectWithSource inspirationEffectWithSource) {
        this.A03 = inspirationEffectWithSource;
        C2N6.A07(inspirationEffectWithSource, "selectedEffectWithSource");
        A00("selectedEffectWithSource");
    }

    public void A02(InspirationEffectWithSource inspirationEffectWithSource) {
        this.A04 = inspirationEffectWithSource;
        C2N6.A07(inspirationEffectWithSource, "selectedPreCaptureEffect");
        A00("selectedPreCaptureEffect");
    }

    public void A03(InspirationInlineEffectsTrayState inspirationInlineEffectsTrayState) {
        this.A05 = inspirationInlineEffectsTrayState;
        C2N6.A07(inspirationInlineEffectsTrayState, "inlineEffectsTrayState");
        A00("inlineEffectsTrayState");
    }

    public void A04(ImmutableList immutableList) {
        this.A0A = immutableList;
        C2N6.A07(immutableList, "savedEffectIds");
    }

    public C53930Qj9() {
        this.A0E = AnonymousClass001.A0x();
        this.A0D = "";
        this.A07 = ImmutableList.m410of();
        this.A08 = ImmutableList.m410of();
        this.A09 = ImmutableList.m410of();
        this.A0A = ImmutableList.m410of();
        this.A0B = ImmutableList.m410of();
        this.A0C = ImmutableList.m410of();
    }
}
