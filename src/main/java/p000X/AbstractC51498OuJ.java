package p000X;

/* renamed from: X.OuJ */
/* loaded from: classes10.dex */
public abstract class AbstractC51498OuJ extends AbstractC50902Ogg {
    public long A00;
    public boolean A01;

    public void A01() {
        super.A00 = 0;
        this.A00 = 0L;
        this.A01 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A02() {
        AbstractC54247Qyz abstractC54247Qyz;
        C51437OtK c51437OtK;
        if (this instanceof C51495OuG) {
            C51495OuG c51495OuG = (C51495OuG) this;
            R0q r0q = ((C54248Qz0) c51495OuG.A00).A00;
            c51495OuG.A01();
            r0q.A0N.add(c51495OuG);
            return;
        }
        if (this instanceof C51496OuH) {
            C51496OuH c51496OuH = (C51496OuH) this;
            abstractC54247Qyz = c51496OuH.A00;
            c51437OtK = c51496OuH;
        } else {
            C51437OtK c51437OtK2 = (C51437OtK) this;
            abstractC54247Qyz = c51437OtK2.A01;
            c51437OtK = c51437OtK2;
        }
        Object obj = abstractC54247Qyz.A08;
        synchronized (obj) {
            c51437OtK.A01();
            AbstractC51498OuJ[] abstractC51498OuJArr = abstractC54247Qyz.A0C;
            int i = abstractC54247Qyz.A01;
            abstractC54247Qyz.A01 = i + 1;
            abstractC51498OuJArr[i] = c51437OtK;
            if (!abstractC54247Qyz.A09.isEmpty() && abstractC54247Qyz.A01 > 0) {
                obj.notify();
            }
        }
    }
}
