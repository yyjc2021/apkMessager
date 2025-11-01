package p000X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DOq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28166DOq implements InterfaceC30161EAv {
    public final /* synthetic */ CZL A00;

    public C28166DOq(CZL czl) {
        this.A00 = czl;
    }

    @Override // p000X.InterfaceC30161EAv
    public void A5O(AbstractC40277J7w abstractC40277J7w) {
    }

    @Override // p000X.InterfaceC30161EAv
    public void ASr() {
    }

    @Override // p000X.InterfaceC30161EAv
    public void CS3(int i) {
        float f;
        ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = this.A00.A09;
        if (viewOnClickListenerC23216Az8.A05.A02.A09 == C0RG.A0C) {
            if (i == 0) {
                f = 0.0f;
            } else if (i == 1) {
                f = 0.2f;
            } else if (i != 2) {
                f = 0.4f;
                if (i != 3) {
                    f = 0.5f;
                }
            } else {
                f = 0.3f;
            }
            int iA03 = AbstractC43351vP.A03(0.9f);
            int iA032 = AbstractC43351vP.A03(0.75f);
            int iA033 = AbstractC43351vP.A03(f);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC43351vP.A03(0.5f), iA033, iA033, iA033, iA032, iA032, iA03, iA03, AbstractC43351vP.A03(1.0f)});
            if (viewOnClickListenerC23216Az8.A00 != null) {
                ViewOnClickListenerC23216Az8.A01(gradientDrawable, viewOnClickListenerC23216Az8);
            }
        }
    }

    @Override // p000X.InterfaceC30161EAv
    public void CgL() {
    }

    @Override // p000X.InterfaceC30161EAv
    public void CoL(AbstractC40277J7w abstractC40277J7w) {
    }

    @Override // p000X.InterfaceC30161EAv
    public void Cw3(Function1 function1) {
    }

    @Override // p000X.InterfaceC30161EAv
    public void D1f(float f) {
    }
}
