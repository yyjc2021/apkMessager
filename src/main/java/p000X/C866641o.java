package p000X;

import android.graphics.Typeface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.41o */
/* loaded from: classes3.dex */
public final class C866641o implements InterfaceC187048r6 {
    public C84613wW A00;
    public ThreadKey A02;
    public final Set A04 = Collections.newSetFromMap(new ConcurrentHashMap());
    public ThreadCustomization A03 = ThreadCustomization.A03;
    public UUID A01 = AbstractC066106z.A00();

    public C866641o() {
        EnumC84603wV enumC84603wV = EnumC84603wV.A02;
        C56762gV c56762gV = InterfaceC56752gU.A00;
        this.A00 = new C84613wW(enumC84603wV, ((C84443wC) C272118f.A01(68315)).A01(), C56762gV.A00);
    }

    private void A00(ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo, boolean z) {
        this.A03 = threadCustomization;
        this.A00 = new C84613wW(EnumC84603wV.A02, this.A00.A06, threadThemeInfo);
        if (z) {
            Iterator it = this.A04.iterator();
            while (it.hasNext()) {
                ((InterfaceC162357ib) it.next()).CZz();
            }
        }
    }

    @Override // p000X.InterfaceC187048r6
    public void A6K(InterfaceC162357ib interfaceC162357ib) {
        this.A04.add(interfaceC162357ib);
    }

    @Override // p000X.InterfaceC187048r6
    public String Aaj() {
        return this.A03.A01;
    }

    @Override // p000X.InterfaceC22259Aif
    public int AcT(EnumC84603wV enumC84603wV, Integer num, Integer num2) {
        return this.A00.AcT(enumC84603wV, num, num2);
    }

    @Override // p000X.InterfaceC22259Aif
    public int AcU(EnumC84603wV enumC84603wV, Integer num) {
        return this.A00.AcU(enumC84603wV, num);
    }

    @Override // p000X.InterfaceC22259Aif
    public ThreadViewColorScheme Af5() {
        return this.A00.A06;
    }

    @Override // p000X.InterfaceC22259Aif
    public int AfR() {
        return this.A00.AfR();
    }

    @Override // p000X.InterfaceC22259Aif
    public int AfW() {
        return this.A00.AfW();
    }

    @Override // p000X.InterfaceC22259Aif
    public C169397vs AfX() {
        return this.A00.AfX();
    }

    @Override // p000X.InterfaceC22259Aif
    public int AfY() {
        return this.A00.AfY();
    }

    @Override // p000X.InterfaceC187048r6
    public ThreadCustomization AiP() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22259Aif
    public ImmutableList AqQ() {
        return this.A00.AqQ();
    }

    @Override // p000X.InterfaceC187048r6
    public String Ars() {
        return this.A03.A02;
    }

    @Override // p000X.InterfaceC22259Aif
    public int Art(EnumC84603wV enumC84603wV) {
        return this.A00.Art(enumC84603wV);
    }

    @Override // p000X.InterfaceC22259Aif
    public int Aru() {
        return this.A00.Aru();
    }

    @Override // p000X.InterfaceC187048r6
    public MigColorScheme B0P() {
        return this.A00.A06.A0E;
    }

    @Override // p000X.InterfaceC22259Aif
    public int B2I(Integer num) {
        return this.A00.B2I(num);
    }

    @Override // p000X.InterfaceC22259Aif
    public int B2J(Integer num, Integer num2) {
        return this.A00.B2J(num, num2);
    }

    @Override // p000X.InterfaceC22259Aif
    public int B6y(Integer num) {
        return this.A00.B6y(num);
    }

    @Override // p000X.InterfaceC22259Aif
    public int B7U() {
        return this.A00.B7U();
    }

    @Override // p000X.InterfaceC22259Aif
    public ThreadThemeInfo BIk() {
        return this.A00.A07;
    }

    @Override // p000X.InterfaceC187048r6
    public ThreadKey BIw() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BJE() {
        return this.A00.A02;
    }

    @Override // p000X.InterfaceC187048r6
    public Typeface BLa() {
        return Typeface.DEFAULT;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BOV() {
        return this.A00.A03;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BOW() {
        return this.A00.A04;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BPT() {
        return this.A00.A06.A0D;
    }

    @Override // p000X.InterfaceC22259Aif
    public boolean BRR() {
        return this.A00.AqQ().size() > 1;
    }

    @Override // p000X.InterfaceC187048r6
    public void Cot(InterfaceC162357ib interfaceC162357ib) {
        this.A04.remove(interfaceC162357ib);
    }

    @Override // p000X.InterfaceC187048r6
    public void Crx() {
        this.A01 = AbstractC066106z.A00();
        this.A02 = null;
        ThreadCustomization threadCustomization = new ThreadCustomization();
        C56762gV c56762gV = InterfaceC56752gU.A00;
        A00(threadCustomization, C56762gV.A00, false);
    }

    @Override // p000X.InterfaceC187048r6
    public void CxP(ThreadViewColorScheme threadViewColorScheme) {
        if (Objects.equal(this.A00.A06, threadViewColorScheme)) {
            return;
        }
        this.A01 = AbstractC066106z.A00();
        C84613wW c84613wW = this.A00;
        C24750yX.A0G(threadViewColorScheme, 0);
        this.A00 = new C84613wW(c84613wW.A05, threadViewColorScheme, c84613wW.A07);
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((InterfaceC162357ib) it.next()).CZz();
        }
    }

    @Override // p000X.InterfaceC187048r6
    public void Cy9(ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo) {
        if (this.A02 != null || !Objects.equal(threadCustomization, this.A03) || !Objects.equal(threadThemeInfo, this.A00.A07)) {
            this.A01 = AbstractC066106z.A00();
        }
        this.A02 = null;
        A00(threadCustomization, threadThemeInfo, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001b  */
    @Override // p000X.InterfaceC187048r6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CyA(ThreadKey threadKey, ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo) {
        boolean z;
        if (threadCustomization.equals(this.A03) && threadThemeInfo.equals(this.A00.A07)) {
            z = false;
            if (!threadKey.equals(this.A02)) {
            }
        } else {
            z = true;
            this.A01 = AbstractC066106z.A00();
        }
        this.A02 = threadKey;
        A00(threadCustomization, threadThemeInfo, z);
    }

    @Override // p000X.InterfaceC187048r6
    public UUID DKB() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C866641o c866641o = (C866641o) obj;
                if (!Objects.equal(this.A03, c866641o.A03) || !Objects.equal(this.A00, c866641o.A00) || !Objects.equal(this.A02, c866641o.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A01(this.A03, this.A00, this.A02);
    }
}
