package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZY {
    public float A00;
    public float A01;
    public int A02;
    public long A03;
    public InterfaceC60216UDy A04;
    public boolean A05;

    public static final JZY A00(InterfaceC60216UDy interfaceC60216UDy, float f, float f2, int i, long j, boolean z) {
        C24750yX.A0G(interfaceC60216UDy, 2);
        JZY jzy = new JZY();
        jzy.A01 = f;
        jzy.A00 = f2;
        jzy.A04 = interfaceC60216UDy;
        jzy.A02 = i;
        jzy.A03 = j;
        jzy.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jzy;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZY) {
                JZY jzy = (JZY) obj;
                if (Float.compare(this.A01, jzy.A01) != 0 || Float.compare(this.A00, jzy.A00) != 0 || !C24750yX.areEqual(this.A04, jzy.A04) || this.A02 != jzy.A02 || this.A03 != jzy.A03 || this.A05 != jzy.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC22364AkP.A00(this.A03, (AnonymousClass002.A03(this.A04, C18N.A01(AbstractC36435HSq.A09(this.A01), this.A00)) + this.A02) * 31), this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UiState(trimmerPlayheadPositionPercent=");
        sbA0k.append(this.A01);
        sbA0k.append(", numFramesInMaxTrimSelection=");
        sbA0k.append(this.A00);
        sbA0k.append(", filmstripFrames=");
        sbA0k.append(this.A04);
        sbA0k.append(", selectedTrimDurationSecs=");
        sbA0k.append(this.A02);
        sbA0k.append(", videoSeekPositionMs=");
        sbA0k.append(this.A03);
        sbA0k.append(", isInteractionDisabled=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }
}
