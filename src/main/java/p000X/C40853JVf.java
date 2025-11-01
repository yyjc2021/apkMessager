package p000X;

import android.graphics.Paint;
import android.graphics.PathMeasure;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.JVf */
/* loaded from: classes8.dex */
public final class C40853JVf {
    public final /* synthetic */ DoodleControlsLayout A00;

    public C40853JVf(DoodleControlsLayout doodleControlsLayout) {
        this.A00 = doodleControlsLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(int i, int i2, boolean z) {
        C42576KCw c42576KCw;
        C42573KCt c42573KCt;
        DoodleControlsLayout doodleControlsLayout = this.A00;
        List list = DoodleControlsLayout.A0G;
        if (doodleControlsLayout.A08 != null) {
            Map map = DoodleControlsLayout.A0I;
            Integer numValueOf = Integer.valueOf(i2);
            if (map.get(numValueOf) != null) {
                float fA02 = AbstractC36435HSq.A02(doodleControlsLayout.getContext(), C18N.A00(map.get(numValueOf)));
                int iIntValue = doodleControlsLayout.A0B.intValue();
                if (iIntValue == 0) {
                    JQG jqg = doodleControlsLayout.A08;
                    if (z) {
                        C42574KCu c42574KCu = new C42574KCu();
                        c42574KCu.A04 = C18N.A11();
                        Paint paintA0T = AbstractC36437HSs.A0T();
                        c42574KCu.A01 = paintA0T;
                        c42574KCu.A02 = AbstractC36435HSq.A0W();
                        c42574KCu.A03 = new PathMeasure();
                        c42574KCu.A05 = AbstractC36435HSq.A1Y();
                        c42574KCu.A06 = new float[3];
                        c42574KCu.A00 = fA02;
                        AbstractC36439HSu.A14(paintA0T, fA02);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42576KCw = c42574KCu;
                    } else {
                        c42576KCw = new C42576KCw(i, fA02);
                    }
                    C39192IiH.A00(jqg.A00, c42576KCw, jqg.A01);
                    return;
                }
                if (iIntValue == 3) {
                    JQG jqg2 = doodleControlsLayout.A08;
                    if (z) {
                        C42575KCv c42575KCv = new C42575KCv();
                        c42575KCv.A06 = C18N.A11();
                        Paint paintA0T2 = AbstractC36437HSs.A0T();
                        c42575KCv.A02 = paintA0T2;
                        c42575KCv.A04 = AbstractC36435HSq.A0W();
                        c42575KCv.A03 = AbstractC36435HSq.A0W();
                        c42575KCv.A05 = new PathMeasure();
                        c42575KCv.A07 = AbstractC36435HSq.A1Y();
                        c42575KCv.A08 = new float[3];
                        c42575KCv.A00 = fA02;
                        AbstractC36439HSu.A14(paintA0T2, fA02);
                        c42575KCv.A01 = new Paint(paintA0T2);
                        c42573KCt = c42575KCv;
                    } else {
                        C42573KCt c42573KCt2 = new C42573KCt();
                        Paint paintA0T3 = AbstractC36437HSs.A0T();
                        c42573KCt2.A03 = paintA0T3;
                        c42573KCt2.A04 = AbstractC36435HSq.A0W();
                        c42573KCt2.A01 = i;
                        c42573KCt2.A00 = fA02;
                        paintA0T3.setColor(i);
                        AbstractC36439HSu.A14(paintA0T3, fA02);
                        c42573KCt2.A02 = new Paint(paintA0T3);
                        c42573KCt = c42573KCt2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C39192IiH.A00(jqg2.A00, c42573KCt, jqg2.A01);
                }
            }
        }
    }
}
