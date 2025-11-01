package p000X;

import java.util.Comparator;

/* renamed from: X.Twt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59758Twt implements Comparator {
    public static final C59758Twt A00 = new C59758Twt();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        TNO tno = (TNO) ((C03R) obj).first;
        float f = tno.A03;
        TNO tno2 = (TNO) ((C03R) obj2).first;
        int iCompare = Float.compare(f, tno2.A03);
        return iCompare == 0 ? Float.compare(tno.A00, tno2.A00) : iCompare;
    }
}
