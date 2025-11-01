package p000X;

import android.os.SystemClock;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.state.gen.State;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3V {
    public boolean A00;
    public int A01;
    public long A02;
    public final C80113nm A03;
    public final C185608o7 A04;
    public final String A05;
    public final C0WF A06;
    public final C0WC A07;

    public D3V(C185608o7 c185608o7, String str) {
        C24750yX.A0H(str, 1, c185608o7);
        this.A05 = str;
        this.A04 = c185608o7;
        C80113nm c80113nmA02 = AbstractC79973nY.A02(str);
        this.A03 = c80113nmA02;
        C0VW c0vwA00 = AbstractC07270Ab.A00(C43311vL.A00);
        this.A07 = c0vwA00;
        this.A02 = -1L;
        this.A06 = c0vwA00;
        c80113nmA02.A01(C29976E3r.A01(this, 47), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(D3V d3v, C80023nd c80023nd) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        C43301vK c43301vK;
        Object value;
        int iIntValue;
        State state = (State) c80023nd.A00(State.class);
        Integer numValueOf = state != null ? Integer.valueOf(state.callState) : null;
        AudioModel audioModel = (AudioModel) c80023nd.A00(AudioModel.class);
        if (!(audioModel != null ? audioModel.audioBufferingStarted : false)) {
            z = d3v.A00;
        }
        d3v.A00 = z;
        CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
        int i = callModel != null ? callModel.inCallState : 0;
        C0WC c0wc = d3v.A07;
        if ((c0wc.getValue() instanceof C43301vK) && numValueOf != null && numValueOf.intValue() == 2 && d3v.A01 == 7) {
            z2 = true;
            if (i != 5) {
            }
        } else {
            z2 = false;
        }
        if (c0wc.getValue() instanceof C43311vL) {
            z3 = d3v.A00;
        }
        if ((c0wc.getValue() instanceof C43321vM) && numValueOf != null && numValueOf.intValue() == 2 && d3v.A01 == 5) {
            z4 = true;
            if (i != 7) {
            }
        } else {
            z4 = false;
        }
        boolean z7 = ((c0wc.getValue() instanceof BWA) || numValueOf == null || ((iIntValue = numValueOf.intValue()) != 4 && iIntValue != 0)) ? false : true;
        if (d3v.A02 == -1 && d3v.A00) {
            d3v.A02 = SystemClock.uptimeMillis();
        }
        EndedModel endedModel = (EndedModel) c80023nd.A00(EndedModel.class);
        if (endedModel != null) {
            z5 = endedModel.reason == 7;
        }
        EndedModel endedModel2 = (EndedModel) c80023nd.A00(EndedModel.class);
        Integer numValueOf2 = endedModel2 != null ? Integer.valueOf(endedModel2.reason) : null;
        EndedModel endedModel3 = (EndedModel) c80023nd.A00(EndedModel.class);
        String str = endedModel3 != null ? endedModel3.subReason : null;
        EndedModel endedModel4 = (EndedModel) c80023nd.A00(EndedModel.class);
        if (endedModel4 == null || endedModel4.reason != 1 || str == null) {
            z6 = false;
        } else {
            z6 = true;
            if (!AbstractC18130li.A0V(str, "devxagent", true)) {
            }
        }
        if (!z3 && !z4) {
            if (z2) {
                value = C43321vM.A00;
            } else if (z7) {
                boolean zAreEqual = C24750yX.areEqual(str, "bot_switch_failed");
                BWA bwa = new BWA();
                bwa.A02 = z5;
                bwa.A03 = z6;
                bwa.A04 = zAreEqual;
                bwa.A00 = numValueOf2;
                bwa.A01 = str;
                c43301vK = bwa;
            } else {
                value = c0wc.getValue();
            }
            if (!C24750yX.areEqual(c0wc.getValue(), value)) {
                C78333kU.A00.A03("SessionConnectionStateProvider", AnonymousClass001.A0Z(value, "Updating state to ", AnonymousClass001.A0k()));
            }
            c0wc.D60(value);
            d3v.A01 = i;
        }
        long j = d3v.A02;
        C43301vK c43301vK2 = new C43301vK();
        c43301vK2.A00 = j;
        c43301vK = c43301vK2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        value = c43301vK;
        if (!C24750yX.areEqual(c0wc.getValue(), value)) {
        }
        c0wc.D60(value);
        d3v.A01 = i;
    }
}
