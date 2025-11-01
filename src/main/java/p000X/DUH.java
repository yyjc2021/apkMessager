package p000X;

import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;

/* loaded from: classes6.dex */
public final class DUH implements InterfaceC30165EAz {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ C2JG A04;
    public final /* synthetic */ C120855mo A05;
    public final /* synthetic */ C25174Brf A06;
    public final /* synthetic */ MusicStickerPickerUiState A07;
    public final /* synthetic */ C27547CxE A08;

    public DUH(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C120855mo c120855mo, C25174Brf c25174Brf, MusicStickerPickerUiState musicStickerPickerUiState, C27547CxE c27547CxE) {
        this.A01 = c2jg;
        this.A02 = c2jg2;
        this.A06 = c25174Brf;
        this.A05 = c120855mo;
        this.A07 = musicStickerPickerUiState;
        this.A04 = c2jg3;
        this.A03 = c2jg4;
        this.A08 = c27547CxE;
        this.A00 = c2jg5;
    }

    @Override // p000X.InterfaceC30165EAz
    public void CKM() {
        this.A00.A05(C29065Dma.A00);
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVD(float f) {
        C25174Brf c25174Brf = this.A06;
        C27547CxE c27547CxE = this.A08;
        C25174Brf.A05(this.A04, this.A03, this.A01, this.A05, c25174Brf, this.A07, c27547CxE, f, true);
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVE() {
        this.A01.A01();
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVF() {
        this.A01.A02();
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVG(float f) {
        C25174Brf c25174Brf = this.A06;
        C27547CxE c27547CxE = this.A08;
        C25174Brf.A05(this.A04, this.A03, this.A01, this.A05, c25174Brf, this.A07, c27547CxE, f, false);
    }

    @Override // p000X.InterfaceC30165EAz
    public void Cek() {
        long jRint;
        C25174Brf c25174Brf = this.A06;
        C120855mo c120855mo = this.A05;
        MusicStickerPickerUiState musicStickerPickerUiState = this.A07;
        if (c120855mo.A00() == null) {
            jRint = 0;
        } else {
            jRint = (long) Math.rint((musicStickerPickerUiState.A04.A00 - musicStickerPickerUiState.A00) * (r1.computeHorizontalScrollOffset() / (r1.computeHorizontalScrollRange() - r1.computeHorizontalScrollExtent())));
        }
        C25174Brf.A06(this.A04, this.A03, c25174Brf, jRint);
        C27547CxE c27547CxE = this.A08;
        c27547CxE.A00(null, jRint * c27547CxE.A04, false);
    }

    @Override // p000X.InterfaceC30165EAz
    public void Cel(boolean z) {
        this.A01.A01();
        AbstractC22355AkG.A1P(this.A02, z);
    }

    @Override // p000X.InterfaceC30165EAz
    public void Cem() {
        this.A01.A02();
        this.A02.A02();
    }
}
