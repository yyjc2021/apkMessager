package p000X;

/* loaded from: classes9.dex */
public final class LD3 implements InterfaceC50440OSt {
    public final /* synthetic */ LD4 A00;
    public final /* synthetic */ InterfaceC50440OSt A01;
    public final /* synthetic */ C4D5 A02;

    public LD3(LD4 ld4, InterfaceC50440OSt interfaceC50440OSt, C4D5 c4d5) {
        this.A00 = ld4;
        this.A01 = interfaceC50440OSt;
        this.A02 = c4d5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC50440OSt
    public void CPG(int i) {
        C4D5 c4d5;
        String strA01;
        C4D5 c4d52;
        String strA012;
        try {
            this.A01.CPG(i);
            LD4 ld4 = this.A00;
            Object obj = ld4.A0C.get();
            if (obj == null) {
                throw AnonymousClass001.A0L("Fetch summary is missing.");
            }
            LDG ldg = (LDG) obj;
            int i2 = ldg.A00;
            LDC ldc = ldg.A01;
            switch (i) {
                case 1:
                    c4d52 = this.A02;
                    strA012 = LD4.A01("initial_render_start", i2);
                    c4d52.markerPoint(strA012);
                    return;
                case 2:
                    this.A02.markerPoint(LD4.A01("initial_render_end", i2));
                    LD4.A02(ld4);
                    return;
                case 3:
                    C4D5 c4d53 = this.A02;
                    c4d53.markerPoint(LD4.A01("initial_render_data_end", i2));
                    if (ld4.A00 == null) {
                        c4d53.AD1(ldc.A03, "bloks_query", true, ld4.A09.now());
                    }
                    LGO lgo = ld4.A08;
                    if (lgo.A09 == null || lgo.A0I) {
                        c4d53.DD5("initial_content_step");
                        return;
                    }
                    return;
                case 4:
                    if (ldc.A0E) {
                        long j = ldc.A08;
                        if (j > 0) {
                            c4d52 = this.A02;
                            c4d52.Bim(LD4.A01("request_start", i2), j);
                            strA012 = LD4.A01("request_end", i2);
                            c4d52.markerPoint(strA012);
                            return;
                        }
                        return;
                    }
                    return;
                case 5:
                    AbstractC36793HdN abstractC36793HdN = (AbstractC36793HdN) ld4.A0D.get();
                    this.A02.ATA(abstractC36793HdN instanceof C37005Hgu ? ((C37005Hgu) abstractC36793HdN).A00.getMessage() : "Bloks Request Error.");
                    return;
                case 6:
                    c4d52 = this.A02;
                    strA012 = LD4.A01("render_start", i2);
                    c4d52.markerPoint(strA012);
                    return;
                case 7:
                    C4D5 c4d54 = this.A02;
                    c4d54.markerPoint(LD4.A01("render_end", i2));
                    if (ld4.A0D.get() instanceof C39371Ins) {
                        c4d54.DD5("action_load_step");
                        LD4.A03(ld4, c4d54, ldg);
                    }
                    LD4.A02(ld4);
                    return;
                case 8:
                case 10:
                default:
                    return;
                case 9:
                    C4D5 c4d55 = this.A02;
                    c4d55.markerPoint(LD4.A01("render_data_end", i2));
                    LD4.A03(ld4, c4d55, ldg);
                    return;
                case 11:
                    c4d52 = this.A02;
                    strA012 = LD4.A01("render_load_action_start", i2);
                    c4d52.markerPoint(strA012);
                    return;
            }
        } catch (Throwable th) {
            LD4 ld42 = this.A00;
            Object obj2 = ld42.A0C.get();
            if (obj2 == null) {
                throw AnonymousClass001.A0L("Fetch summary is missing.");
            }
            LDG ldg2 = (LDG) obj2;
            int i3 = ldg2.A00;
            LDC ldc2 = ldg2.A01;
            switch (i) {
                case 1:
                    c4d5 = this.A02;
                    strA01 = LD4.A01("initial_render_start", i3);
                    c4d5.markerPoint(strA01);
                    throw th;
                case 2:
                    this.A02.markerPoint(LD4.A01("initial_render_end", i3));
                    LD4.A02(ld42);
                    throw th;
                case 3:
                    C4D5 c4d56 = this.A02;
                    c4d56.markerPoint(LD4.A01("initial_render_data_end", i3));
                    if (ld42.A00 == null) {
                        c4d56.AD1(ldc2.A03, "bloks_query", true, ld42.A09.now());
                    }
                    LGO lgo2 = ld42.A08;
                    if (lgo2.A09 != null && !lgo2.A0I) {
                        throw th;
                    }
                    c4d56.DD5("initial_content_step");
                    throw th;
                case 4:
                    if (ldc2.A0E) {
                        long j2 = ldc2.A08;
                        if (j2 > 0) {
                            c4d5 = this.A02;
                            c4d5.Bim(LD4.A01("request_start", i3), j2);
                            strA01 = LD4.A01("request_end", i3);
                            c4d5.markerPoint(strA01);
                            throw th;
                        }
                    }
                    throw th;
                case 5:
                    AbstractC36793HdN abstractC36793HdN2 = (AbstractC36793HdN) ld42.A0D.get();
                    this.A02.ATA(abstractC36793HdN2 instanceof C37005Hgu ? ((C37005Hgu) abstractC36793HdN2).A00.getMessage() : "Bloks Request Error.");
                    throw th;
                case 6:
                    c4d5 = this.A02;
                    strA01 = LD4.A01("render_start", i3);
                    c4d5.markerPoint(strA01);
                    throw th;
                case 7:
                    C4D5 c4d57 = this.A02;
                    c4d57.markerPoint(LD4.A01("render_end", i3));
                    if (ld42.A0D.get() instanceof C39371Ins) {
                        c4d57.DD5("action_load_step");
                        LD4.A03(ld42, c4d57, ldg2);
                    }
                    LD4.A02(ld42);
                    throw th;
                case 8:
                case 10:
                default:
                    throw th;
                case 9:
                    C4D5 c4d58 = this.A02;
                    c4d58.markerPoint(LD4.A01("render_data_end", i3));
                    LD4.A03(ld42, c4d58, ldg2);
                    throw th;
                case 11:
                    c4d5 = this.A02;
                    strA01 = LD4.A01("render_load_action_start", i3);
                    c4d5.markerPoint(strA01);
                    throw th;
            }
        }
    }
}
