package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.9Ut */
/* loaded from: classes5.dex */
public final class C9Ut extends HU3 {
    public boolean A00;
    public final HU3 A01;
    public final HU3 A02;
    public final /* synthetic */ C9W0 A03;

    public C9Ut(final C9W0 c9w0) {
        this.A03 = c9w0;
        this.A02 = new HU3() { // from class: X.9Ur
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVW(C113475Ty c113475Ty) {
                C24750yX.A0G(c113475Ty, 0);
                if (c113475Ty.A09.A00 == 0.0d) {
                    C9W0.A02(c9w0);
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                Drawable drawableMutate;
                C24750yX.A0G(c113475Ty, 0);
                float f = (float) c113475Ty.A09.A00;
                if (f != 0.0f) {
                    C9W0 c9w02 = c9w0;
                    Context contextA0B = AbstractC93734aB.A0B(c9w02);
                    InterfaceC22177Ah5 interfaceC22177Ah5 = c9w02.A0B;
                    if (interfaceC22177Ah5 == null) {
                        C24750yX.A0O("measureStrategy");
                        throw C0RU.createAndThrow();
                    }
                    float f2 = c9w02.A00;
                    float f3 = c9w02.A01;
                    int i = c9w02.A02;
                    int i2 = c9w02.A03;
                    C188358uM c188358uMBBp = interfaceC22177Ah5.BBp();
                    int i3 = c188358uMBBp.A00;
                    int i4 = c188358uMBBp.A01;
                    float fA00 = (AbstractC1732086v.A00(contextA0B) - i3) / 2.0f;
                    float fA01 = (AbstractC1732086v.A01(contextA0B) - i4) / 2.0f;
                    int iRound = Math.round((i3 - i) * f) + i;
                    int iRound2 = Math.round((i4 - i2) * f) + i2;
                    View view = c9w02.A05;
                    view.setX(((fA01 - f2) * f) + f2);
                    view.setY(((fA00 - f3) * f) + f3);
                    AbstractC36478HUu.A00(view, iRound2, iRound);
                    float fA002 = 255.0f * AbstractC18590mV.A00(f, 0.0f, 1.0f);
                    c9w02.A06.setAlpha(fA002);
                    ColorDrawable colorDrawable = c9w02.A04;
                    if (colorDrawable == null || (drawableMutate = colorDrawable.mutate()) == null) {
                        return;
                    }
                    drawableMutate.setAlpha((int) fA002);
                }
            }
        };
        this.A01 = new HU3() { // from class: X.9Uq
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVW(C113475Ty c113475Ty) {
                C24750yX.A0G(c113475Ty, 0);
                if (c113475Ty.A09.A00 == 0.0d) {
                    C9W0.A02(c9w0);
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                C24750yX.A0G(c113475Ty, 0);
                float f = (float) c113475Ty.A09.A00;
                if (f != 0.0f) {
                    C9W0 c9w02 = c9w0;
                    float fA00 = AbstractC1732086v.A00(AbstractC93734aB.A0B(c9w02));
                    c9w02.setY(fA00 - (fA00 * f));
                }
            }
        };
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        (this.A00 ? this.A01 : this.A02).CVW(c113475Ty);
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        (this.A00 ? this.A01 : this.A02).CVa(c113475Ty);
    }
}
