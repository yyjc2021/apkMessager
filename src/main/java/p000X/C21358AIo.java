package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AIo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21358AIo implements InterfaceC55960RtG {
    public final /* synthetic */ A4b A00;

    public C21358AIo(A4b a4b) {
        this.A00 = a4b;
    }

    @Override // p000X.InterfaceC55960RtG
    public void COO(Throwable th) {
        C24750yX.A0G(th, 0);
        A62 a62 = this.A00.A08.A00;
        C199429ba c199429ba = a62.A01;
        if (c199429ba == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        Iterator it = c199429ba.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC22247AiR) it.next()).D9k(th);
        }
        ((C133736Py) C273418w.A0D(a62.A09)).Bgn(th);
    }

    @Override // p000X.InterfaceC55960RtG
    public void COS() {
        A4b a4b = this.A00;
        a4b.A02 += C273418w.A00(a4b.A06) - a4b.A01;
        AbstractC93754aD.A0I(a4b.A07).post(a4b.A0C);
        AbstractC93754aD.A0I(a4b.A07).post(a4b.A0B);
    }

    @Override // p000X.InterfaceC55960RtG
    public void COT() {
    }

    @Override // p000X.InterfaceC55960RtG
    public void COU() {
        A4b a4b = this.A00;
        a4b.A02 = 0L;
        a4b.A03 = C273418w.A00(a4b.A06);
        AbstractC93754aD.A0I(a4b.A07).post(a4b.A0C);
        AbstractC93754aD.A0I(a4b.A07).post(a4b.A0B);
    }

    @Override // p000X.InterfaceC55960RtG
    public void COW(MediaResource mediaResource, long j) {
        long j2;
        int i;
        A4b a4b = this.A00;
        a4b.A01 = C273418w.A00(a4b.A06);
        if (mediaResource == null) {
            C208609vh c208609vh = a4b.A08;
            if (j < 0 || j > a4b.A00 + 100) {
                j = 0;
            }
            ((C133736Py) C273418w.A0D(c208609vh.A00.A09)).Bgk(TimeUnit.MILLISECONDS.toSeconds(j));
            return;
        }
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A08(mediaResource);
        c5vsA00.A07(C5VO.A04);
        c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A0A, C5VZ.A02);
        c5vsA00.A06(C5VT.A08);
        ImmutableList.m410of();
        List list = a4b.A0D;
        boolean z = a4b.A0E;
        ImmutableList immutableListA02 = AbstractC1520579m.A02(list, z);
        long j3 = AbstractC1520879p.A00;
        if (z) {
            j2 = 38;
            i = 1;
        } else {
            j2 = 50;
            i = 10;
        }
        c5vsA00.A0a = new WaveformData(immutableListA02, (int) (j3 / (j2 * i)));
        A62.A02(a4b.A08.A00, AbstractC93734aB.A0p(c5vsA00));
    }

    @Override // p000X.InterfaceC55960RtG
    public void COX() {
    }
}
