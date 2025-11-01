package p000X;

import com.facebook.common.util.TriState;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.2LR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2LR extends C4L0 {
    public boolean A00;
    public final C2LN A01;
    public final C4Hb A02;
    public final InterfaceC872143w A03;
    public final boolean A04;
    public final /* synthetic */ C50502Kj A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2LR(final InterfaceC877346o interfaceC877346o, C4Hb c4Hb, final C50502Kj c50502Kj, InterfaceC872143w interfaceC872143w, boolean z) {
        super(interfaceC877346o);
        this.A05 = c50502Kj;
        this.A00 = false;
        this.A02 = c4Hb;
        Boolean bool = ((C46J) c4Hb).A07.A0I;
        this.A04 = bool != null ? bool.booleanValue() : z;
        this.A03 = interfaceC872143w;
        this.A01 = new C2LN(new C4Jw() { // from class: X.2LS
            @Override // p000X.C4Jw
            public void Ct0(C2CF c2cf, int i) throws IOException {
                C78303kQ c78303kQ;
                C113735Vf c113735VfTranscode;
                int i2;
                long j;
                C52792Wy c52792Wy;
                int i3 = i;
                C2LR c2lr = this.A00;
                if (c2cf == null) {
                    ((C4L0) c2lr).A00.CHQ(null, i3);
                    return;
                }
                InterfaceC872143w interfaceC872143w2 = c2lr.A03;
                C2CF.A03(c2cf);
                InterfaceC76353f8 interfaceC76353f8CreateImageTranscoder = interfaceC872143w2.createImageTranscoder(c2cf.A07, c2lr.A04);
                C0CO.A02(interfaceC76353f8CreateImageTranscoder);
                C4Hb c4Hb2 = c2lr.A02;
                C46J c46j = (C46J) c4Hb2;
                InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
                interfaceC90394Jt.CMi(c4Hb2, "ResizeAndRotateProducer");
                C2CD c2cd = c46j.A07;
                C4GQ c4gq = c2lr.A05.A00.A01;
                C54172bG c54172bG = new C54172bG(c4gq, c4gq.A00[0]);
                try {
                    try {
                        C49272Fd c49272Fd = c2cd.A0A;
                        c78303kQ = c2cd.A09;
                        C2CF.A03(c2cf);
                        c113735VfTranscode = interfaceC76353f8CreateImageTranscoder.transcode(c2cf, c54172bG, c49272Fd, c78303kQ, null, 85, c2cf.A06);
                        i2 = c113735VfTranscode.A00;
                    } catch (Exception e) {
                        interfaceC90394Jt.CMe(c4Hb2, "ResizeAndRotateProducer", e, null);
                        if ((i3 & 1) == 1) {
                            ((C4L0) c2lr).A00.onFailure(e);
                        }
                    }
                    if (i2 == 2) {
                        throw AnonymousClass001.A0T("Error while transcoding the image");
                    }
                    String identifier = interfaceC76353f8CreateImageTranscoder.getIdentifier();
                    if (interfaceC90394Jt.Crj(c4Hb2, "ResizeAndRotateProducer")) {
                        C2CF.A03(c2cf);
                        int i4 = c2cf.A05;
                        C2CF.A03(c2cf);
                        String strA0B = AbstractC10760Rg.A0B(i4, c2cf.A01, "x");
                        String strA0B2 = c78303kQ != null ? AbstractC10760Rg.A0B(c78303kQ.A03, c78303kQ.A02, "x") : "Unspecified";
                        HashMap mapA0w = AnonymousClass001.A0w();
                        C2CF.A03(c2cf);
                        mapA0w.put("Image format", String.valueOf(c2cf.A07));
                        mapA0w.put("Original size", strA0B);
                        mapA0w.put("Requested size", strA0B2);
                        C2LN c2ln = c2lr.A01;
                        synchronized (c2ln) {
                            try {
                                j = c2ln.A01 - c2ln.A02;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        mapA0w.put(AnonymousClass000.A00(258), String.valueOf(j));
                        mapA0w.put("Transcoder id", identifier);
                        C18N.A1K(c113735VfTranscode, "Transcoding result", mapA0w);
                        c52792Wy = new C52792Wy(mapA0w);
                    } else {
                        c52792Wy = null;
                    }
                    C2D2 c2d2A03 = C2D2.A03(c54172bG.A00());
                    try {
                        C2CF c2cf2 = new C2CF(c2d2A03);
                        c2cf2.A07 = c113735VfTranscode.A01;
                        try {
                            c2cf2.A07();
                            interfaceC90394Jt.CMg(c4Hb2, "ResizeAndRotateProducer", c52792Wy);
                            if (i2 != 1) {
                                i3 = i | 16;
                            }
                            ((C4L0) c2lr).A00.CHQ(c2cf2, i3);
                            C2D2.A04(c2d2A03);
                        } finally {
                            c2cf2.close();
                        }
                    } catch (Throwable th2) {
                        C2D2.A04(c2d2A03);
                    }
                } finally {
                    c54172bG.close();
                }
            }
        }, c50502Kj.A01, 100);
        c4Hb.A5V(new AbstractC88564Au() { // from class: X.2LT
            @Override // p000X.AbstractC88564Au
            public void A00() {
                C2LR c2lr = this;
                c2lr.A01.A02();
                c2lr.A00 = true;
                interfaceC877346o.BtI();
            }

            @Override // p000X.AbstractC88564Au
            public void A01() {
                C2LR c2lr = this;
                if (c2lr.A02.BYd()) {
                    c2lr.A01.A03();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a3  */
    @Override // p000X.C4EF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A05(Object obj, int i) throws IOException {
        boolean z;
        TriState triStateValueOf;
        int i2;
        C2CF c2cfA01 = (C2CF) obj;
        if (this.A00) {
            return;
        }
        boolean z2 = (i & 1) == 1;
        if (c2cfA01 == null) {
            if (z2) {
                ((C4L0) this).A00.CHQ(null, 1);
                return;
            }
            return;
        }
        C2CF.A03(c2cfA01);
        C2Da c2Da = c2cfA01.A07;
        C4Hb c4Hb = this.A02;
        C2CD c2cd = ((C46J) c4Hb).A07;
        InterfaceC76353f8 interfaceC76353f8CreateImageTranscoder = this.A03.createImageTranscoder(c2Da, this.A04);
        C0CO.A02(interfaceC76353f8CreateImageTranscoder);
        C2CF.A03(c2cfA01);
        if (c2cfA01.A07 == C2Da.A02) {
            triStateValueOf = TriState.UNSET;
        } else {
            C2CF.A03(c2cfA01);
            if (interfaceC76353f8CreateImageTranscoder.canTranscode(c2cfA01.A07)) {
                C49272Fd c49272Fd = c2cd.A0A;
                if (c49272Fd.A01) {
                    if (interfaceC76353f8CreateImageTranscoder.canResize(c2cfA01, c49272Fd, c2cd.A09)) {
                        C2CF.A03(c2cfA01);
                        z = false;
                    } else {
                        z = true;
                    }
                    triStateValueOf = TriState.valueOf(z);
                } else {
                    if (AbstractC93904aU.A02(c49272Fd, c2cfA01) == 0) {
                        if (c49272Fd.A00 != -2) {
                            C08060Dl c08060Dl = AbstractC93904aU.A00;
                            C2CF.A03(c2cfA01);
                            if (c08060Dl.contains(Integer.valueOf(c2cfA01.A00))) {
                            }
                        } else {
                            c2cfA01.A00 = 0;
                        }
                        if (interfaceC76353f8CreateImageTranscoder.canResize(c2cfA01, c49272Fd, c2cd.A09)) {
                        }
                        triStateValueOf = TriState.valueOf(z);
                    }
                    z = true;
                    triStateValueOf = TriState.valueOf(z);
                }
            } else {
                triStateValueOf = TriState.NO;
            }
        }
        if (z2 || triStateValueOf != TriState.UNSET) {
            if (triStateValueOf == TriState.YES) {
                C2LN c2ln = this.A01;
                if (c2ln.A04(c2cfA01, i)) {
                    if (z2 || c4Hb.BYd()) {
                        c2ln.A03();
                        return;
                    }
                    return;
                }
                return;
            }
            if (c2Da != C2E0.A07 && c2Da != C2E0.A05) {
                i2 = c2cd.A0A.A00;
                if (i2 != -1 && i2 != -2) {
                    c2cfA01 = C2CF.A01(c2cfA01);
                    if (c2cfA01 != null) {
                    }
                }
            } else if (!c2cd.A0A.A01) {
                C2CF.A03(c2cfA01);
                if (c2cfA01.A02 != 0) {
                    C2CF.A03(c2cfA01);
                    if (c2cfA01.A02 != -1) {
                        i2 = 0;
                        c2cfA01 = C2CF.A01(c2cfA01);
                        if (c2cfA01 != null) {
                            c2cfA01.A02 = i2;
                        }
                    }
                }
            }
            ((C4L0) this).A00.CHQ(c2cfA01, i);
        }
    }
}
