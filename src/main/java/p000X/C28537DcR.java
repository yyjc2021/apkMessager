package p000X;

import com.facebook.litho.ComponentTree;

/* renamed from: X.DcR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28537DcR implements OXH {
    public C42141JyM A00;
    public ComponentTree A01;
    public C57162hE A02;

    @Override // p000X.OXH
    public CharSequence BIT(HTZ htz) {
        if (htz == null) {
            throw AnonymousClass001.A0L("Receiving null BloksModel");
        }
        C41681s6 c41681s6 = this.A01.A0V;
        int i = htz.A05;
        if (i == 13717) {
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -33316469, this.A02);
            if (eventTrigger != null) {
                return (CharSequence) AbstractC22361AkM.A0m(eventTrigger);
            }
            return null;
        }
        if (i != 13732) {
            throw AbstractC10760Rg.A03("Unsupported MDS input style id: ", i);
        }
        C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s6, -727841488, this.A02);
        if (eventTrigger2 != null) {
            return (CharSequence) AbstractC22361AkM.A0m(eventTrigger2);
        }
        return null;
    }

    @Override // p000X.OXH
    public void D5J(HTZ htz, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 1);
        if (htz == null) {
            throw AnonymousClass001.A0L("Receiving null BloksModel");
        }
        C41681s6 c41681s6 = this.A01.A0V;
        int i = htz.A05;
        if (i == 13447) {
            C25487BxP.A06(c41681s6, this.A02, charSequence);
            return;
        }
        if (i == 13717) {
            C25503Bxf.A07(c41681s6, this.A02, charSequence);
            return;
        }
        if (i == 13732) {
            C25502Bxe.A07(c41681s6, this.A02, charSequence);
        } else {
            if (i != 13850) {
                throw AbstractC10760Rg.A03("Unknown MDS input style id: ", i);
            }
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1490785800, this.A02);
            if (eventTrigger != null) {
                AbstractC22361AkM.A1F(eventTrigger, charSequence);
            }
        }
    }
}
