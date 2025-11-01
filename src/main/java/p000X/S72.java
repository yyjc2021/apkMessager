package p000X;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class S72 extends AbstractC56408S5c implements UCW {
    public AndroidEdgeEffectOverscrollEffect A00;
    public TNH A01;
    public UBB A02;

    public static final boolean A00(Canvas canvas, EdgeEffect edgeEffect, float f, long j) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    @Override // p000X.UCW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APU(UCD ucd) {
        boolean zA00;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.A00;
        androidEdgeEffectOverscrollEffect.A06(ucd.BEG());
        if (TMv.A01(ucd.BEG())) {
            ucd.APe();
            return;
        }
        ucd.APe();
        MutableState mutableState = androidEdgeEffectOverscrollEffect.A05;
        mutableState.getValue();
        Canvas canvasA00 = AbstractC58481TIl.A00(C58450TGl.A00(ucd));
        TNH tnh = this.A01;
        EdgeEffect edgeEffect = tnh.A05;
        if (edgeEffect == null || !AbstractC56225RyY.A1O(edgeEffect)) {
            zA00 = false;
        } else {
            EdgeEffect edgeEffectA03 = tnh.A03();
            float f = -AbstractC56224RyX.A04(ucd.BEG(), KeyPairVersion.UINT32MAX);
            TZB tzb = (TZB) this.A02;
            zA00 = A00(canvasA00, edgeEffectA03, 270.0f, (AbstractC56224RyX.A0H(f) << 32) | (KeyPairVersion.UINT32MAX & AbstractC56224RyX.A0H(ucd.DFA(ucd.Avp() == EnumC56738STv.A02 ? tzb.A02 : tzb.A01))));
        }
        EdgeEffect edgeEffect2 = tnh.A09;
        if (edgeEffect2 != null && AbstractC56225RyY.A1O(edgeEffect2)) {
            if (!A00(canvasA00, tnh.A05(), 0.0f, AbstractC56225RyY.A0O(0.0f, ucd.DFA(((TZB) this.A02).A03)))) {
                boolean z = zA00;
                zA00 = false;
                if (z) {
                    zA00 = true;
                }
            }
        }
        EdgeEffect edgeEffect3 = tnh.A07;
        if (edgeEffect3 != null && AbstractC56225RyY.A1O(edgeEffect3)) {
            EdgeEffect edgeEffectA04 = tnh.A04();
            int iA01 = C09670Ly.A01(AbstractC36439HSu.A01(ucd.BEG()));
            TZB tzb2 = (TZB) this.A02;
            if (!A00(canvasA00, edgeEffectA04, 90.0f, AbstractC56226RyZ.A0R(0.0f, (-iA01) + ucd.DFA(ucd.Avp() == EnumC56738STv.A02 ? tzb2.A01 : tzb2.A02)))) {
                boolean z2 = zA00;
                zA00 = false;
                if (z2) {
                    zA00 = true;
                }
            }
        }
        EdgeEffect edgeEffect4 = tnh.A03;
        if (edgeEffect4 != null && AbstractC56225RyY.A1O(edgeEffect4)) {
            EdgeEffect edgeEffectA02 = tnh.A02();
            float fDFA = ucd.DFA(((TZB) this.A02).A00);
            long jBEG = ucd.BEG();
            if (!A00(canvasA00, edgeEffectA02, 180.0f, AbstractC56226RyZ.A0S(-AbstractC36439HSu.A01(jBEG), (-AbstractC56224RyX.A04(jBEG, KeyPairVersion.UINT32MAX)) + fDFA))) {
            }
        } else if (!zA00) {
            return;
        }
        mutableState.D60(C0Es.A00);
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }
}
