package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import androidx.compose.p002ui.scrollcapture.ComposeScrollCaptureCallback;
import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tbk */
/* loaded from: classes11.dex */
public final class C58733Tbk implements InterfaceC60093U7n {
    public final MutableState A00 = AbstractC58634Ta7.A03(C18N.A0g());

    public static final void A00(C58572TUr c58572TUr, Function1 function1, int i) {
        Object[] objArr = new C58572TUr[16];
        int i2 = 0;
        while (true) {
            List listA0A = c58572TUr.A0A(false, false);
            if (!listA0A.isEmpty()) {
                int size = listA0A.size();
                int i3 = i2 + size;
                if (objArr.length < i3) {
                    int length = objArr.length;
                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                    System.arraycopy(objArr, 0, objArr2, 0, length);
                    objArr = objArr2;
                }
                int size2 = listA0A.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    objArr[i2 + i4] = listA0A.get(i4);
                }
                i2 += size;
            }
            while (i2 != 0) {
                i2--;
                Object obj = objArr[i2];
                objArr[i2] = null;
                c58572TUr = (C58572TUr) obj;
                if (!TUF.A02(c58572TUr)) {
                    C59567Tsa c59567Tsa = c58572TUr.A05;
                    if (C59567Tsa.A00(c59567Tsa, T9h.A05)) {
                        continue;
                    } else {
                        S7C s7cA07 = c58572TUr.A07();
                        if (s7cA07 == null) {
                            throw AnonymousClass001.A0P("Expected semantics node to have a coordinator.");
                        }
                        TN4 tn4A00 = AbstractC57429Sn8.A00(AbstractC58464THi.A00(s7cA07));
                        if (tn4A00.A01 < tn4A00.A02 && tn4A00.A03 < tn4A00.A00) {
                            Object objA01 = AbstractC58467THl.A01(c59567Tsa, AbstractC58316T9g.A0K);
                            C57251Sjg c57251Sjg = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0c);
                            if (objA01 == null || c57251Sjg == null || AbstractC56225RyY.A01(c57251Sjg.A00) <= 0.0f) {
                                break;
                            }
                            int i5 = i + 1;
                            C57259Sjr c57259Sjr = new C57259Sjr();
                            c57259Sjr.A02 = c58572TUr;
                            c57259Sjr.A00 = i5;
                            c57259Sjr.A03 = tn4A00;
                            c57259Sjr.A01 = s7cA07;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            function1.invoke(c57259Sjr);
                            A00(c58572TUr, function1, i5);
                        }
                    }
                }
            }
            return;
        }
    }

    public final void A01(View view, C201459hE c201459hE, Consumer consumer, InterfaceC09530Lf interfaceC09530Lf) {
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C57259Sjr[16]);
        Object obj = null;
        A00(c201459hE.A00(), new C43342Kdm(c59779TxWA02, 0), 0);
        c59779TxWA02.A0C(new C270717q(new Function1[]{C59964U2c.A00, C59965U2d.A00}, 2));
        int i = c59779TxWA02.A00;
        if (i != 0) {
            obj = c59779TxWA02.A01[i - 1];
        }
        C57259Sjr c57259Sjr = (C57259Sjr) obj;
        if (c57259Sjr != null) {
            C43081up c43081upA02 = AbstractC42831uN.A02(interfaceC09530Lf);
            C58572TUr c58572TUr = c57259Sjr.A02;
            TN4 tn4 = c57259Sjr.A03;
            ComposeScrollCaptureCallback composeScrollCaptureCallback = new ComposeScrollCaptureCallback(view, this, c58572TUr, tn4, c43081upA02);
            InterfaceC60153UAx interfaceC60153UAx = c57259Sjr.A01;
            TNO tnoBeX = AbstractC58464THi.A01(interfaceC60153UAx).BeX(interfaceC60153UAx, true);
            int i2 = tn4.A01;
            int i3 = tn4.A03;
            long j = (i3 & KeyPairVersion.UINT32MAX) | (i2 << 32);
            TN4 tn4A00 = AbstractC57429Sn8.A00(tnoBeX);
            ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(view, new Rect(tn4A00.A01, tn4A00.A03, tn4A00.A02, tn4A00.A00), new Point((int) (j >> 32), (int) (j & KeyPairVersion.UINT32MAX)), composeScrollCaptureCallback);
            scrollCaptureTarget.setScrollBounds(new Rect(i2, i3, tn4.A02, tn4.A00));
            consumer.accept(scrollCaptureTarget);
        }
    }

    public final boolean A02() {
        return MutableState.A02(this.A00);
    }

    @Override // p000X.InterfaceC60093U7n
    public void CTi() {
        MutableState.A01(this.A00, false);
    }
}
