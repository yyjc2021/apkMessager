package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.7TA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TA {
    public TC7 A00;
    public TC7 A01;
    public String A02;
    public WeakReference A03;
    public WeakReference A04;

    public final void A00(TC7 tc7) {
        C56359S3c c56359S3c;
        C56359S3c c56359S3c2;
        WeakReference weakReference = this.A03;
        if (weakReference == null || (c56359S3c2 = (C56359S3c) weakReference.get()) == null) {
            this.A00 = tc7;
        } else {
            c56359S3c2.A06(tc7);
        }
        WeakReference weakReference2 = this.A04;
        if (weakReference2 == null || (c56359S3c = (C56359S3c) weakReference2.get()) == null) {
            this.A01 = tc7;
        } else {
            c56359S3c.A06(tc7);
        }
    }
}
