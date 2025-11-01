package p000X;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.894, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass894 implements InterfaceC56079RvU {
    public C118835ih A00;
    public C6PD A01;
    public C6PD A02;
    public final C6G0 A03;
    public final AtomicReference A05 = new AtomicReference("Unset");
    public final AtomicReference A04 = new AtomicReference("Unset");

    public AnonymousClass894(C6G0 c6g0) {
        this.A03 = c6g0;
    }

    @Override // p000X.InterfaceC56079RvU
    public void ABp(C118835ih c118835ih) {
        if (c118835ih == null || this.A00 == c118835ih) {
            return;
        }
        this.A00 = c118835ih;
        c118835ih.A0I.A00.add(new InterfaceC56032Rue() { // from class: X.8vE
            @Override // p000X.InterfaceC56032Rue
            public void Bq5(int i) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void BqF(C6PD c6pd) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void Bw5(String str, boolean z) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Bz2(List list) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Bzc(long j, String str, boolean z) {
                C24750yX.A0G(str, 0);
                AnonymousClass894 anonymousClass894 = this.A00;
                (z ? anonymousClass894.A05 : anonymousClass894.A04).set(str);
            }

            @Override // p000X.InterfaceC56032Rue
            public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
                C24750yX.A0G(c6pd, 0);
                AnonymousClass894 anonymousClass894 = this.A00;
                String str2 = c6pd.mimeType;
                anonymousClass894.A02 = (str2 == null || !C24750yX.A0W("video", 1, str2)) ? anonymousClass894.A02 : c6pd;
                String str3 = c6pd.mimeType;
                if (str3 == null || !C24750yX.A0W("audio", 1, str3)) {
                    c6pd = anonymousClass894.A01;
                }
                anonymousClass894.A01 = c6pd;
            }

            @Override // p000X.InterfaceC56032Rue
            public void C29() {
            }

            @Override // p000X.InterfaceC56032Rue
            public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void C6f() {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void C6v(String str, long j) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void C93(String str, byte[] bArr, long j) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void C99(C53407QFy c53407QFy) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CAC(boolean z) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CBO(String str, long j, long j2, long j3, long j4) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CBn(boolean z) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CBo(String str, byte[] bArr, long j, long j2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CBt(C52648Pqw c52648Pqw) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CFU(Object obj) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CHB(byte[] bArr, long j) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CHI(byte[] bArr) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CJb(String str, String str2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CKU() {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CKn(C6JP c6jp, float f, long j) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CLy(long j, String str) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CM7() {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CSj(long j, String str) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void CX8(QXJ qxj) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CXM(boolean z) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CaF(List list) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CdY(String str, String str2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cdm(C6JP c6jp) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cdn() {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cdo(int i, int i2, float f) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public /* synthetic */ void Cdy(C6JP c6jp) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void CeX(boolean z, boolean z2) {
            }

            @Override // p000X.InterfaceC56032Rue
            public void Cei(C53860QhX c53860QhX) {
            }
        });
    }

    @Override // p000X.InterfaceC56079RvU
    public void DGQ() {
        this.A00 = null;
    }
}
