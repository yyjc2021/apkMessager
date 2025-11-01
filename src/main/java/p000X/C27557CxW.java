package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.ComponentsSystrace;
import kotlin.jvm.functions.Function2;

/* renamed from: X.CxW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27557CxW {
    public int A00;
    public int A01;
    public RecyclerView A02;
    public Float A03;
    public Function2 A04;
    public Function2 A05;
    public final AnonymousClass476 A06;
    public final InterfaceC44401xI A07;
    public final C44Y A08;
    public final C1xM A09;
    public final C37521HsG A0A;
    public final RunnableC28570Dcy A0B;

    public C27557CxW(AnonymousClass476 anonymousClass476, C37521HsG c37521HsG) {
        C18P.A1I(anonymousClass476, c37521HsG);
        this.A06 = anonymousClass476;
        this.A0A = c37521HsG;
        this.A00 = -1;
        this.A09 = new C1xM(anonymousClass476, -1, -1);
        this.A0B = new RunnableC28570Dcy(this);
        this.A08 = new C28034DJf(this);
        AbstractC882949k abstractC882949kAvr = anonymousClass476.Avr();
        this.A07 = ((abstractC882949kAvr instanceof LinearLayoutManager) && ((LinearLayoutManager) abstractC882949kAvr).mStackFromEnd) ? InterfaceC44401xI.A01 : InterfaceC44401xI.A02;
    }

    public final void A00(int i, int i2) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.A02;
        if (recyclerView != null && this.A09.A04()) {
            RunnableC28570Dcy runnableC28570Dcy = this.A0B;
            recyclerView.removeCallbacks(runnableC28570Dcy);
            recyclerView.postOnAnimation(runnableC28570Dcy);
        }
        InterfaceC44401xI interfaceC44401xI = this.A07;
        Float f = this.A03;
        if (f == null || this.A04 == null || this.A05 == null || (i3 = this.A00) == -1) {
            return;
        }
        float fFloatValue = f.floatValue();
        int i5 = 0;
        int iMax = Math.max(i, 0);
        int iMax2 = Math.max(i2, 0);
        int iMax3 = Math.max(i3, iMax2 - iMax);
        C37521HsG c37521HsG = this.A0A;
        int size = c37521HsG.A0K().size();
        if (c37521HsG.A03) {
            i4 = size;
        } else {
            int i6 = (int) (iMax3 * fFloatValue);
            i5 = iMax - i6;
            i4 = iMax + iMax3 + i6;
        }
        JXF jxf = c37521HsG.A00;
        if (jxf != null) {
            C28033DJe c28033DJe = new C28033DJe(jxf.A00(), this, i5, i4);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("computeRange[");
            sbA0k.append(iMax);
            sbA0k.append('-');
            sbA0k.append(iMax2);
            String strA0g = AnonymousClass001.A0g(sbA0k, ']');
            try {
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A01(strA0g);
                }
                interfaceC44401xI.DFt(c28033DJe, size);
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A00();
                }
            } catch (Throwable th) {
                C18P.A0u();
                throw th;
            }
        }
    }
}
