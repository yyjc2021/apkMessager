package p000X;

import android.os.Handler;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.Oh3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50921Oh3 implements InterfaceC56032Rue {
    public final CopyOnWriteArraySet A00;
    public final Handler A01;
    public final HeroPlayerSetting A02;

    public C50921Oh3(Handler handler, InterfaceC56032Rue interfaceC56032Rue, HeroPlayerSetting heroPlayerSetting) {
        this.A01 = handler;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.A00 = copyOnWriteArraySet;
        copyOnWriteArraySet.add(interfaceC56032Rue);
        this.A02 = heroPlayerSetting;
    }

    public static Iterator A00(C50921Oh3 c50921Oh3) {
        return c50921Oh3.A00.iterator();
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bq5(int i) {
        this.A01.post(new RunnableC54880RRf(this, i));
    }

    @Override // p000X.InterfaceC56032Rue
    public void BqF(final C6PD c6pd) {
        this.A01.post(new Runnable() { // from class: X.Ok8
            public static final String __redex_internal_original_name = "ListenerDispatcher$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C50921Oh3 c50921Oh3 = this.A00;
                C6PD c6pd2 = c6pd;
                Iterator itA00 = C50921Oh3.A00(c50921Oh3);
                while (itA00.hasNext()) {
                    ((InterfaceC56032Rue) itA00.next()).BqF(c6pd2);
                }
            }
        });
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bw5(String str, boolean z) {
        this.A01.post(new RunnableC54933RTm(this, str, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
        this.A01.post(new RunnableC54876RRb(this, list));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
        this.A01.post(new RunnableC51157Ol9(this, str, j, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
        this.A01.post(new RunnableC51085Ojm(this, c6pd, str, list, j, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
        this.A01.post(new RunnableC51091Ojs(this));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
        this.A01.post(new RunnableC50996OiG(this, c53860QhX, str, str2, str3, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C6f() {
        this.A01.post(new RunnableC54802RNu(this));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C6v(String str, long j) {
        if (!this.A02.enableMoveOffListenerDispatcher) {
            this.A01.post(new RunnableC54936RTp(this, str, j));
            return;
        }
        Iterator itA00 = A00(this);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).C6v(str, j);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C93(String str, byte[] bArr, long j) {
        this.A01.post(new RunnableC54965RUv(this, str, bArr, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C99(C53407QFy c53407QFy) {
        this.A01.post(new RunnableC54877RRc(this, c53407QFy));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CAC(final boolean z) {
        this.A01.post(new Runnable() { // from class: X.RRZ
            public static final String __redex_internal_original_name = "ListenerDispatcher$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                C50921Oh3 c50921Oh3 = this.A00;
                boolean z2 = z;
                Iterator itA00 = C50921Oh3.A00(c50921Oh3);
                while (itA00.hasNext()) {
                    AbstractC50863Ofy.A0V(itA00).CAC(z2);
                }
            }
        });
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
        this.A01.post(new RunnableC54976RVi(this, str, j, j2, j3, j4));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
        this.A01.post(new RunnableC54882RRh(this, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
        this.A01.post(new RVN(this, str, bArr, j, j2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBt(C52648Pqw c52648Pqw) {
        this.A01.post(new RunnableC51131Okf(this, c52648Pqw));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CFU(Object obj) {
        this.A01.post(new RunnableC54883RRi(this, obj));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
        this.A01.post(new RunnableC54934RTn(this, bArr, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHI(byte[] bArr) {
        this.A01.post(new RunnableC54884RRj(this, bArr));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CJb(String str, String str2) {
        this.A01.post(new RunnableC54935RTo(this, str, str2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKU() {
        this.A01.post(new RunnableC54803RNv(this));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        this.A01.post(new RunnableC54975RVh(this, qxj, c53860QhX, c6jq, c6jp, str));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKg(final EnumC116725e8 enumC116725e8) {
        this.A01.post(new Runnable() { // from class: X.RRa
            public static final String __redex_internal_original_name = "ListenerDispatcher$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C50921Oh3 c50921Oh3 = this.A00;
                EnumC116725e8 enumC116725e82 = enumC116725e8;
                Iterator itA00 = C50921Oh3.A00(c50921Oh3);
                while (itA00.hasNext()) {
                    AbstractC50863Ofy.A0V(itA00).CKg(enumC116725e82);
                }
            }
        });
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
        this.A01.post(new RUu(this, c6jp, f, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
        this.A01.post(new RunnableC51097Ojz(this, str, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
        this.A01.post(new RunnableC50997OiH(this));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
        this.A01.post(new RunnableC54932RTl(this, str, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
        this.A01.post(new RunnableC54989RVw(this, c6jq, c6jp, str, j, z, z2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
        this.A01.post(new RunnableC54990RVx(this, c6jp, j, j2, z, z2, z3));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CX8(final QXJ qxj) {
        this.A01.post(new Runnable() { // from class: X.RRY
            public static final String __redex_internal_original_name = "ListenerDispatcher$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C50921Oh3 c50921Oh3 = this.A00;
                QXJ qxj2 = qxj;
                Iterator itA00 = C50921Oh3.A00(c50921Oh3);
                while (itA00.hasNext()) {
                    AbstractC50863Ofy.A0V(itA00).CX8(qxj2);
                }
            }
        });
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
        this.A01.post(new RunnableC54881RRg(this, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
        this.A01.post(new RunnableC54879RRe(this, list));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
        this.A01.post(new RW6(this, c53860QhX, c6pd, c6pd2, str, str2, list, j));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        this.A01.post(new RunnableC51164OlG(this, c6jq, c6jp, str, str2, str3, str4, j, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        this.A01.post(new RWC(this, qxj, c6jq, c6jp, num, str, str2, str3, z, z2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
        this.A01.post(new RunnableC54931RTk(this, str, str2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        this.A01.post(new RWG(this, qxj, c6jq, c6jp, num, str, str2, str3, str4, str5, j, j2, z));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
        this.A01.post(new RunnableC51094Ojv(this, c6jp));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
        this.A01.post(new RunnableC54801RNt(this));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
        this.A01.post(new RunnableC51128Okc(this, f, i, i2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        Iterator itA00 = A00(this);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).Cdy(c6jp);
        }
        this.A01.post(new RunnableC51099Ok4(this, c6jq, c6jp, str, str2, str3, str4, str5, str6, str7, j, z, z2));
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Cdy(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
        this.A01.post(new RunnableC51098Ok3(this, z, z2));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
        this.A01.post(new RunnableC54878RRd(this, c53860QhX));
    }
}
