package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TcA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58758TcA implements InterfaceC60178UCi {
    public boolean A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(AbstractC58758TcA abstractC58758TcA, TUX tux) {
        if (tux instanceof InterfaceC60092U7m) {
            ((InterfaceC60092U7m) tux).DIm(abstractC58758TcA.A00);
        }
    }

    public static final void A01(AbstractC58758TcA abstractC58758TcA, TUX tux, int i, int i2) {
        int iA04;
        long j = (i << 32) | (i2 & KeyPairVersion.UINT32MAX);
        tux.A0X(null, 0.0f, (abstractC58758TcA.A05() == EnumC56738STv.A02 || (iA04 = abstractC58758TcA.A04()) == 0) ? C58542TMw.A01(abstractC58758TcA, tux, j) : C58542TMw.A01(abstractC58758TcA, tux, AbstractC56225RyY.A0P((iA04 - tux.A01) - ((int) (j >> 32)), (int) (j & KeyPairVersion.UINT32MAX))));
    }

    public static final void A02(AbstractC58758TcA abstractC58758TcA, TUX tux, Function1 function1, int i, int i2) {
        int iA04;
        long j = (i << 32) | (i2 & KeyPairVersion.UINT32MAX);
        tux.A0X(function1, 0.0f, (abstractC58758TcA.A05() == EnumC56738STv.A02 || (iA04 = abstractC58758TcA.A04()) == 0) ? C58542TMw.A01(abstractC58758TcA, tux, j) : C58542TMw.A01(abstractC58758TcA, tux, AbstractC56225RyY.A0P((iA04 - tux.A01) - ((int) (j >> 32)), (int) (j & KeyPairVersion.UINT32MAX))));
    }

    public float A03(AbstractC57232SjJ abstractC57232SjJ) {
        int iA00;
        if (!(this instanceof C56439S6o)) {
            return Float.NaN;
        }
        C56439S6o c56439S6o = (C56439S6o) this;
        Function2 function2 = abstractC57232SjJ.A00;
        if (function2 != null) {
            return C18N.A00(function2.invoke(c56439S6o, Float.valueOf(Float.NaN)));
        }
        AbstractC56446S6v abstractC56446S6v = c56439S6o.A00;
        if (abstractC56446S6v.A04) {
            return Float.NaN;
        }
        AbstractC56446S6v abstractC56446S6v2 = abstractC56446S6v;
        while (true) {
            TDU tdu = abstractC56446S6v2.A01;
            float f = Float.NaN;
            if (tdu != null && (iA00 = AbstractC061004r.A00(tdu.A04, abstractC57232SjJ)) >= 0) {
                f = tdu.A03[iA00];
            }
            if (!Float.isNaN(f)) {
                AbstractC56446S6v.A02(abstractC57232SjJ, abstractC56446S6v.A0c(), abstractC56446S6v2);
                return abstractC57232SjJ.A00(abstractC56446S6v2.A0a(), abstractC56446S6v.A0a(), f);
            }
            AbstractC56446S6v abstractC56446S6vA0d = abstractC56446S6v2.A0d();
            if (abstractC56446S6vA0d == null) {
                AbstractC56446S6v.A02(abstractC57232SjJ, abstractC56446S6v.A0c(), abstractC56446S6v2);
                return Float.NaN;
            }
            abstractC56446S6v2 = abstractC56446S6vA0d;
        }
    }

    public int A04() {
        return this instanceof C56440S6p ? ((TUX) ((AndroidComposeView) ((C56440S6p) this).A00).A0g.A0Y.A06).A01 : ((C56439S6o) this).A00.A0T();
    }

    public EnumC56738STv A05() {
        return this instanceof C56440S6p ? (EnumC56738STv) ((AndroidComposeView) ((C56440S6p) this).A00).A0U.getValue() : ((C56439S6o) this).A00.Avp();
    }

    public final void A06(TUX tux, float f, int i, int i2) {
        tux.A0X(null, f, C58542TMw.A01(this, tux, AbstractC56224RyX.A0K(i, i2)));
    }

    public final void A07(TUX tux, float f, long j) {
        tux.A0X(null, f, C58542TMw.A01(this, tux, j));
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ int Csv(float f) {
        return AbstractC58547TNg.A01(this, f);
    }

    @Override // p000X.UAA
    public /* synthetic */ float DF4(long j) {
        return AbstractC58469THq.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF5(float f) {
        return f / AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DF9(long j) {
        return AbstractC58547TNg.A00(this, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ float DFA(float f) {
        return f * AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFD(long j) {
        return AbstractC58547TNg.A02(this, j);
    }

    @Override // p000X.UAA
    public /* synthetic */ long DFE(float f) {
        return AbstractC58469THq.A01(this, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public /* synthetic */ long DFF(float f) {
        return InterfaceC60178UCi.A00(this, f);
    }
}
