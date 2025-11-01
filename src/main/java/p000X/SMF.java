package p000X;

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class SMF extends SMG {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(5);
    public final C59563TsS A00;

    public SMF(View view, NMM nmm, C59563TsS c59563TsS) {
        super(view, nmm);
        this.A00 = c59563TsS;
        A07();
        A06();
    }

    public Rect A01() {
        C59563TsS c59563TsS = this.A00;
        Layout layout = c59563TsS.A02;
        if (layout == null) {
            NMM nmmA0Z = A0Z();
            return nmmA0Z == null ? AbstractC36435HSq.A0Y() : nmmA0Z.A0o();
        }
        int lineForOffset = layout.getLineForOffset(AbstractC50864Ofz.A07(c59563TsS.A04));
        boolean zA1U = AbstractC93754aD.A1U(lineForOffset, layout.getLineForOffset(AbstractC50864Ofz.A06(c59563TsS.A04)));
        int iRound = Math.round(layout.getPrimaryHorizontal(AbstractC50864Ofz.A07(c59563TsS.A04)));
        int iRound2 = Math.round(layout.getPrimaryHorizontal(zA1U ? layout.getLineEnd(lineForOffset) - 1 : AbstractC50864Ofz.A06(c59563TsS.A04)));
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        layout.getLineBounds(lineForOffset, rectA0Y);
        View view = super.A00;
        int scrollY = view.getScrollY() + c59563TsS.A01;
        rectA0Y.top += scrollY;
        rectA0Y.bottom += scrollY;
        int i = rectA0Y.left;
        int i2 = c59563TsS.A00;
        rectA0Y.left = i + ((iRound + i2) - view.getScrollX());
        rectA0Y.right = (iRound2 + i2) - view.getScrollX();
        return rectA0Y;
    }

    public Object A04(SX7 sx7) {
        NMM nmmA0Z = A0Z();
        if (nmmA0Z == null) {
            return null;
        }
        return nmmA0Z.A0d().A00(sx7);
    }

    private List A05() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Spans[");
        Iterator it = this.A00.A05.iterator();
        while (it.hasNext()) {
            sbA0k.append(((AbstractC58562TSq) it.next()).A00);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
        sbA0k.deleteCharAt(sbA0k.length() - 1);
        return Collections.singletonList(AnonymousClass001.A0e("]", sbA0k));
    }

    private void A06() {
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 13);
        CallableC59793Txl.A02(nfd, SX7.A09, this, 12);
        CallableC59793Txl.A02(nfd, SX7.A0B, this, 21);
        CallableC59793Txl.A02(nfd, SX7.A0J, this, 20);
        CallableC59793Txl.A02(nfd, SX7.A0K, this, 19);
        CallableC59793Txl.A02(nfd, SX7.A1J, this, 18);
        CallableC59793Txl.A02(nfd, SX7.A1P, this, 17);
        CallableC59793Txl.A02(nfd, SX7.A1O, this, 16);
        CallableC59793Txl.A02(nfd, SX7.A1K, this, 15);
        CallableC59793Txl.A02(nfd, SX7.A1I, this, 14);
    }

    private void A07() {
        this.A06.add(SUN.TEXT);
    }

    @Override // p000X.NMM
    public String A0p() {
        return (String) C18N.A0p(A05());
    }

    @Override // p000X.NMM
    public boolean A0r() {
        return true;
    }
}
