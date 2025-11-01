package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.messaging.media.photoquality.PhotoQualityCacheItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class N10 {
    public final C273418w A04;
    public final C273418w A06;
    public final InterfaceC50553OYf A08;
    public final C4EB A09;
    public final C273418w A01 = C27791Ba.A00(C18N.A0D(), 65619);
    public final C273418w A00 = C273518x.A00(65736);
    public final C273418w A07 = C273518x.A00(131877);
    public final C273418w A05 = C273518x.A00(99625);
    public final C273418w A03 = C273518x.A00(16397);
    public final C273418w A02 = AbstractC22354AkF.A0A();

    public N10() {
        List<PhotoQualityCacheItem> list;
        ThreadKey threadKeyA0T;
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(7L, TimeUnit.DAYS);
        c31701Wa.A03(50L);
        this.A08 = c31701Wa.A02();
        this.A04 = C18N.A0L();
        this.A06 = C273318u.A00(98345);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        String strA0q = AbstractC93754aD.A0q(C273418w.A0B(this.A04), AbstractC47607MlC.A01);
        if (strA0q.length() != 0) {
            try {
                Object objA0N = C37991kY.A00().A0N(new M36(), strA0q);
                C24750yX.A0F(objA0N);
                list = (List) objA0N;
            } catch (Throwable th) {
                C18960nH.A0Q("PhotoQualityCacheItem", th, "Unable to deserialize PhotoQualityCacheItem collection");
                list = C17700kr.A00;
            }
            for (PhotoQualityCacheItem photoQualityCacheItem : list) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = photoQualityCacheItem.threadKey;
                if (str.length() > 0 && photoQualityCacheItem.resolution != 0 && photoQualityCacheItem.thumbnailResolution != 0 && jCurrentTimeMillis <= photoQualityCacheItem.expirationTimeMs && (threadKeyA0T = ECG.A0T(str)) != null) {
                    photoQualityCacheItem.A00 = new PhotoQuality(photoQualityCacheItem.thumbnailResolution);
                    this.A08.Cju(threadKeyA0T, photoQualityCacheItem);
                }
            }
        }
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(this.A01)), new EG5(this, fbUserSessionA03, 4), "com.facebook.orca.ACTION_THREAD_KEY_SET");
        this.A09 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    public final void finalize() {
        int iA03 = C0DX.A03(-1733560435);
        this.A09.DGl();
        C0DX.A09(-1732993371, iA03);
    }
}
