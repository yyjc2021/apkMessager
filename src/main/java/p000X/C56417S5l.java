package p000X;

import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.S5l */
/* loaded from: classes11.dex */
public final class C56417S5l extends AbstractC58722TbZ implements UCX, E71, UCP {
    public long A00;
    public TEO A01;
    public UBN A02;
    public EnumC56735STs A03;
    public ScrollingLogic A04;
    public InterfaceC60153UAx A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:76:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float A00(UBN ubn, C56417S5l c56417S5l) {
        int iOrdinal;
        float f;
        float f2;
        long j;
        float fA04;
        long j2;
        if (!AnonymousClass001.A1O((c56417S5l.A00 > 0L ? 1 : (c56417S5l.A00 == 0L ? 0 : -1)))) {
            C59779TxW c59779TxW = c56417S5l.A01.A00;
            int i = c59779TxW.A00 - 1;
            Object[] objArr = c59779TxW.A01;
            TNO tnoA02 = null;
            if (i < objArr.length) {
                while (true) {
                    if (i < 0) {
                        break;
                    }
                    TNO tno = (TNO) ((C57243SjV) objArr[i]).A00.invoke();
                    if (tno != null) {
                        long jA0H = (AbstractC56224RyX.A0H(tno.A00 - tno.A03) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(tno.A02 - tno.A01) << 32);
                        long jA00 = AbstractC57430Sn9.A00(c56417S5l.A00);
                        int iOrdinal2 = c56417S5l.A03.ordinal();
                        if (iOrdinal2 == 0) {
                            fA04 = AbstractC56224RyX.A04(jA0H, KeyPairVersion.UINT32MAX);
                            j2 = jA00 & KeyPairVersion.UINT32MAX;
                        } else {
                            if (iOrdinal2 != 1) {
                                throw C18N.A16();
                            }
                            fA04 = AbstractC36439HSu.A01(jA0H);
                            j2 = jA00 >> 32;
                        }
                        if (Float.compare(fA04, Float.intBitsToFloat((int) j2)) <= 0) {
                            tnoA02 = tno;
                        } else if (tnoA02 == null) {
                            tnoA02 = tno;
                        }
                    }
                    i--;
                }
                if (tnoA02 == null) {
                }
                long jA002 = AbstractC57430Sn9.A00(c56417S5l.A00);
                iOrdinal = c56417S5l.A03.ordinal();
                if (iOrdinal != 0) {
                    f = tnoA02.A03;
                    f2 = tnoA02.A00 - f;
                    j = jA002 & KeyPairVersion.UINT32MAX;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    f = tnoA02.A01;
                    f2 = tnoA02.A02 - f;
                    j = jA002 >> 32;
                }
                return ubn.ADE(f, f2, Float.intBitsToFloat((int) j));
            }
            if (!c56417S5l.A09 || (tnoA02 = A02(c56417S5l)) == null) {
                return 0.0f;
            }
            long jA0022 = AbstractC57430Sn9.A00(c56417S5l.A00);
            iOrdinal = c56417S5l.A03.ordinal();
            if (iOrdinal != 0) {
            }
            return ubn.ADE(f, f2, Float.intBitsToFloat((int) j));
        }
        return 0.0f;
    }

    public static final long A01(C56417S5l c56417S5l, TNO tno, long j) {
        long jA0H;
        int iFloatToRawIntBits;
        long jA00 = AbstractC57430Sn9.A00(j);
        int iOrdinal = c56417S5l.A03.ordinal();
        if (iOrdinal == 0) {
            UBN ubn = c56417S5l.A02;
            if (ubn == null) {
                ubn = (UBN) AbstractC57405Smj.A00(T8Q.A01, c56417S5l);
            }
            float f = tno.A03;
            float fADE = ubn.ADE(f, tno.A00 - f, AbstractC56224RyX.A04(jA00, KeyPairVersion.UINT32MAX));
            jA0H = AbstractC56224RyX.A0H(0.0f);
            iFloatToRawIntBits = Float.floatToRawIntBits(fADE);
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            UBN ubn2 = c56417S5l.A02;
            if (ubn2 == null) {
                ubn2 = (UBN) AbstractC57405Smj.A00(T8Q.A01, c56417S5l);
            }
            float f2 = tno.A01;
            jA0H = AbstractC56224RyX.A0H(ubn2.ADE(f2, tno.A02 - f2, AbstractC36439HSu.A01(jA00)));
            iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
        }
        return (jA0H << 32) | (iFloatToRawIntBits & KeyPairVersion.UINT32MAX);
    }

    public static final TNO A02(C56417S5l c56417S5l) {
        if (!((AbstractC58722TbZ) c56417S5l).A09) {
            return null;
        }
        S7C s7cA04 = TVU.A04(c56417S5l);
        InterfaceC60153UAx interfaceC60153UAx = c56417S5l.A05;
        if (interfaceC60153UAx == null || !interfaceC60153UAx.BVT()) {
            return null;
        }
        return s7cA04.BeX(interfaceC60153UAx, false);
    }

    public static final void A03(C56417S5l c56417S5l) {
        Object objA00 = c56417S5l.A02;
        if (objA00 == null) {
            objA00 = AbstractC57405Smj.A00(T8Q.A01, c56417S5l);
        }
        if (c56417S5l.A07) {
            throw AnonymousClass001.A0P("launchAnimation called when previous animation was running");
        }
        if (c56417S5l.A02 == null) {
            AbstractC57405Smj.A00(T8Q.A01, c56417S5l);
        }
        U7F u7f = TKW.A00;
        UpdatableAnimationState updatableAnimationState = new UpdatableAnimationState();
        updatableAnimationState.A03 = u7f.DKI(AbstractC58511TKg.A02);
        updatableAnimationState.A01 = Long.MIN_VALUE;
        updatableAnimationState.A02 = UpdatableAnimationState.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC42681u7.A02(C0RG.A0N, null, new C22561Ang(updatableAnimationState, c56417S5l, objA00, (InterfaceC09350Kg) null, 2, 42), c56417S5l.A07(), 1);
    }

    public static final boolean A04(C56417S5l c56417S5l, TNO tno, long j) {
        long jA01 = A01(c56417S5l, tno, j);
        return Math.abs(AbstractC36440HSv.A00(jA01)) <= 0.5f && Math.abs(AbstractC56224RyX.A03(jA01)) <= 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0078  */
    @Override // p000X.E71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ACG(InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        TNO tno = (TNO) function0.invoke();
        if (tno != null && !A04(this, tno, this.A00)) {
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(interfaceC09350Kg);
            C57243SjV c57243SjV = new C57243SjV();
            c57243SjV.A00 = function0;
            c57243SjV.A01 = c42811uKA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TEO teo = this.A01;
            TNO tno2 = (TNO) function0.invoke();
            if (tno2 == null) {
                c57243SjV.A01.resumeWith(C0Es.A00);
            } else {
                c57243SjV.A01.BUr(new C59830TyM(teo, c57243SjV, 3));
                C59779TxW c59779TxW = teo.A00;
                C066307b c066307bA09 = AbstractC066207a.A09(0, c59779TxW.A00);
                int i = c066307bA09.A00;
                int i2 = c066307bA09.A01;
                if (i <= i2) {
                    while (true) {
                        TNO tno3 = (TNO) ((C57243SjV) c59779TxW.A01[i2]).A00.invoke();
                        if (tno3 != null) {
                            TNO tnoA03 = tno2.A03(tno3);
                            if (C24750yX.areEqual(tnoA03, tno2)) {
                                c59779TxW.A0A(i2 + 1, c57243SjV);
                                break;
                            }
                            if (!C24750yX.areEqual(tnoA03, tno3)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i3 = c59779TxW.A00 - 1;
                                if (i3 <= i2) {
                                    while (true) {
                                        ((C57243SjV) c59779TxW.A01[i2]).A01.ADx(cancellationException);
                                        if (i3 == i2) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        if (i2 == i) {
                            break;
                        }
                        i2--;
                    }
                    if (!this.A07) {
                        A03(this);
                    }
                } else {
                    c59779TxW.A0A(0, c57243SjV);
                    if (!this.A07) {
                    }
                }
            }
            Object objA0F = c42811uKA0w.A0F();
            if (objA0F == C0AY.A02) {
                return objA0F;
            }
        }
        return C0Es.A00;
    }

    @Override // p000X.UCX
    public /* synthetic */ void CKD(InterfaceC60153UAx interfaceC60153UAx) {
    }

    @Override // p000X.UCX
    public void COx(long j) {
        int i;
        long j2;
        TNO tnoA02;
        long j3 = this.A00;
        this.A00 = j;
        int iOrdinal = this.A03.ordinal();
        if (iOrdinal == 0) {
            i = (int) (j & KeyPairVersion.UINT32MAX);
            j2 = j3 & KeyPairVersion.UINT32MAX;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = (int) (j >> 32);
            j2 = j3 >> 32;
        }
        if (C24750yX.A00(i, (int) j2) >= 0 || this.A07 || this.A09 || (tnoA02 = A02(this)) == null || !A04(this, tnoA02, j3)) {
            return;
        }
        this.A06 = true;
    }
}
