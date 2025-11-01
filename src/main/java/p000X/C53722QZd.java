package p000X;

import com.facebook.inspiration.capture.layout.model.InspirationLayoutModeState;
import com.facebook.inspiration.model.InspirationFormModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QZd */
/* loaded from: classes10.dex */
public final class C53722QZd {
    public InspirationLayoutModeState A00;
    public EnumC52187Pes A01;
    public ImmutableList A02;
    public ImmutableMap A03;
    public Set A04;

    public C53722QZd(InspirationFormModel inspirationFormModel) {
        this.A04 = AnonymousClass001.A0x();
        C2N6.A06(inspirationFormModel);
        if (inspirationFormModel == null) {
            throw AnonymousClass001.A0R("getActiveFormType");
        }
        this.A01 = inspirationFormModel.A01;
        this.A00 = inspirationFormModel.A00;
        this.A03 = inspirationFormModel.A03;
        this.A02 = inspirationFormModel.A02;
        this.A04 = C18N.A0y(inspirationFormModel.A04);
    }

    public void A00(InspirationLayoutModeState inspirationLayoutModeState) {
        this.A00 = inspirationLayoutModeState;
        C2N6.A07(inspirationLayoutModeState, "layoutModeState");
        if (this.A04.contains("layoutModeState")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("layoutModeState");
    }

    public void A01(EnumC52187Pes enumC52187Pes) {
        this.A01 = enumC52187Pes;
        C2N6.A07(enumC52187Pes, "activeFormType");
        if (this.A04.contains("activeFormType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("activeFormType");
    }

    public C53722QZd() {
        this.A04 = AnonymousClass001.A0x();
        this.A02 = ImmutableList.m410of();
    }
}
