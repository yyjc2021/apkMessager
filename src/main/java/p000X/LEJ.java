package p000X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.Scroller;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LEJ implements OXU {
    public final /* synthetic */ LEK A03;
    public boolean A02 = false;
    public int A01 = 0;
    public int A00 = -1;

    public LEJ(LEK lek) {
        this.A03 = lek;
    }

    @Override // p000X.OXU
    public void C20(int i) {
        if (i == 1) {
            LEH leh = this.A03.A0A;
            Set set = leh.A0B;
            InterfaceC50439OSs interfaceC50439OSs = LEK.A0N;
            if (set.contains(interfaceC50439OSs)) {
                leh.A0B.remove(interfaceC50439OSs);
                return;
            }
            return;
        }
        if (i == 0) {
            LEK lek = this.A03;
            if (lek.A0H) {
                return;
            }
            LEK.A01(lek);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x001b  */
    @Override // p000X.OXU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CLC(View view, int i) {
        boolean z;
        int iA06;
        Object parent = view.getParent();
        int paddingBottom = parent instanceof View ? ((View) parent).getPaddingBottom() : 0;
        int i2 = this.A00;
        if (i2 > 0) {
            z = i2 != view.getHeight();
        }
        boolean z2 = this.A01 != paddingBottom;
        if (this.A02 || z || z2) {
            this.A01 = paddingBottom;
            this.A02 = true;
            return;
        }
        int top = view.getTop();
        int i3 = i - paddingBottom;
        LEK lek = this.A03;
        int height = lek.A0J ? i3 : view.getHeight();
        float f = (!lek.A0D || height == 0) ? 1.0f : (i3 - top) / height;
        lek.A00 = f;
        C47642Mll c47642Mll = lek.A05;
        if (c47642Mll != null) {
            LDX ldx = ((MsgCdsBottomSheetFragment) c47642Mll.A00).A01;
            if (ldx == null) {
                C24750yX.A0O("bottomSheetDelegate");
                throw C0RU.createAndThrow();
            }
            LDY ldy = ldx.A03;
            if (ldy != null) {
                ColorDrawable colorDrawable = null;
                if (f > 0.0f && (iA06 = AbstractC43351vP.A06(ldy.A03, (int) (ldy.A02 * Math.min(f, 1.0f)))) != 0) {
                    colorDrawable = new ColorDrawable(iA06);
                }
                ldy.setForeground(colorDrawable);
            }
        }
        if (lek.A0D) {
            LEK.A02(lek, lek.A00);
        }
    }

    @Override // p000X.OXU
    public void CLH(View view, InterfaceC50439OSs interfaceC50439OSs) {
        this.A00 = view.getHeight();
        this.A02 = false;
        LEK lek = this.A03;
        LF0 lf0 = lek.A0A.A07;
        C48299Myr c48299Myr = lek.A06;
        Scroller scrollerA00 = c48299Myr == null ? null : c48299Myr.A00();
        Scroller scroller = lf0.A0B;
        if (scrollerA00 != null || scroller != lf0.A0A) {
            lf0.A0A(scrollerA00);
        }
        if (interfaceC50439OSs == LEK.A0N) {
            if (!lek.A0H) {
                lek.A07(C0RG.A00);
            }
            lek.A04();
        }
    }
}
