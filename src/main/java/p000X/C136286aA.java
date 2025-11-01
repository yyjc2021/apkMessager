package p000X;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.6aA */
/* loaded from: classes4.dex */
public final class C136286aA implements OYG {
    public C136316aD A00;
    public WeakReference A01;
    public final C273418w A03 = C273518x.A00(65727);
    public final C273418w A04 = C273318u.A00(65928);
    public final C273418w A02 = C273318u.A00(66628);

    public void A00() {
        S3W s3w;
        C140786iH c140786iH = (C140786iH) this.A02.A00.get();
        c140786iH.A00.clear();
        c140786iH.A01.clear();
        C136316aD c136316aD = this.A00;
        if (c136316aD == null || (s3w = c136316aD.A00) == null) {
            return;
        }
        s3w.A04.clear();
        s3w.removeCallbacks(s3w.A03);
        s3w.invalidate();
        c136316aD.A00 = null;
        c136316aD.A01.A00(s3w);
    }

    public final void A01(View view) {
        WeakReference weakReference = this.A01;
        if ((weakReference != null ? weakReference.get() : null) != view) {
            if (weakReference != null) {
                A00();
            }
            if (view == null) {
                this.A01 = null;
                this.A00 = null;
                return;
            }
            this.A01 = new WeakReference(view);
            this.A04.A00.get();
            Context context = view.getContext();
            C24750yX.A0C(context);
            this.A00 = new C136316aD(new C136306aC(view), new C50888OgQ(context, 49));
        }
    }

    public void A02(String str, Integer num) {
        C24750yX.A0I(str, num);
        C136316aD c136316aD = this.A00;
        if (c136316aD == null) {
            C273418w.A06(this.A03).DBI("T95972722", "release hearts called when no messages view set");
            return;
        }
        C140786iH c140786iH = (C140786iH) C273418w.A0D(this.A02);
        TC7 tc7 = new TC7(c136316aD, num);
        C7TA c7ta = (C7TA) c140786iH.A00.get(str);
        if (c7ta != null) {
            c7ta.A00(tc7);
        } else {
            c140786iH.A01.put(str, tc7);
        }
    }

    public boolean A03(Integer num, String str) {
        boolean z;
        boolean z2;
        C56359S3c c56359S3c;
        C56359S3c c56359S3c2;
        boolean zA0V = C24750yX.A0V(str, num);
        C136316aD c136316aD = this.A00;
        if (c136316aD == null) {
            C273418w.A06(this.A03).DBI("T95972722", "release hearts called when no messages view set");
            return false;
        }
        C140786iH c140786iH = (C140786iH) C273418w.A0D(this.A02);
        TC7 tc7 = new TC7(c136316aD, num);
        C7TA c7ta = (C7TA) c140786iH.A00.get(str);
        if (c7ta == null) {
            return false;
        }
        WeakReference weakReference = c7ta.A03;
        if (weakReference == null || (c56359S3c2 = (C56359S3c) weakReference.get()) == null || !c56359S3c2.A07()) {
            z = false;
        } else {
            Iterator it = c56359S3c2.A06.iterator();
            while (it.hasNext()) {
                C56359S3c.A04((C57222Sj8) it.next(), c56359S3c2, tc7);
            }
            z = true;
        }
        WeakReference weakReference2 = c7ta.A04;
        if (weakReference2 == null || (c56359S3c = (C56359S3c) weakReference2.get()) == null || !c56359S3c.A07()) {
            z2 = false;
        } else {
            Iterator it2 = c56359S3c.A06.iterator();
            while (it2.hasNext()) {
                C56359S3c.A04((C57222Sj8) it2.next(), c56359S3c, tc7);
            }
            z2 = true;
        }
        if (z || z2) {
            return zA0V;
        }
        return false;
    }

    @Override // p000X.OYG
    public void ABi(C56359S3c c56359S3c, String str) {
        ((C140786iH) C273418w.A0D(this.A02)).A01(c56359S3c, str);
    }

    @Override // p000X.OYG
    public void ABo(C56359S3c c56359S3c, String str) {
        ((C140786iH) C273418w.A0D(this.A02)).A02(c56359S3c, str);
    }

    @Override // p000X.OYG
    public void DGM(C56359S3c c56359S3c, String str) {
        ((C140786iH) C273418w.A0D(this.A02)).A03(c56359S3c, str);
    }

    @Override // p000X.OYG
    public void DGP(C56359S3c c56359S3c, String str) {
        ((C140786iH) C273418w.A0D(this.A02)).A04(c56359S3c, str);
    }
}
