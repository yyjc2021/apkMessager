package p000X;

import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;
import com.instagram.common.bloks.componentquery.cache.DiskCacheMetadata;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.HfW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC36922HfW implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C36722HcA A01;
    public final /* synthetic */ LEE A02;
    public final /* synthetic */ C36926Hfc A03;
    public final /* synthetic */ BloksComponentQueryResources A04;
    public final /* synthetic */ String A05;

    public CallableC36922HfW(C36722HcA c36722HcA, LEE lee, C36926Hfc c36926Hfc, BloksComponentQueryResources bloksComponentQueryResources, String str, long j) {
        this.A05 = str;
        this.A03 = c36926Hfc;
        this.A00 = j;
        this.A04 = bloksComponentQueryResources;
        this.A01 = c36722HcA;
        this.A02 = lee;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        String str = this.A05;
        String strA0Z = AbstractC10760Rg.A0Z("storeResponseForKey:", str);
        C36926Hfc c36926Hfc = this.A03;
        long j = this.A00;
        BloksComponentQueryResources bloksComponentQueryResources = this.A04;
        C36722HcA c36722HcA = this.A01;
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", strA0Z);
            ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord = new ComponentQueryDiskCacheRecord(c36926Hfc, j, bloksComponentQueryResources);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(componentQueryDiskCacheRecord);
                objectOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                C36720Hc8 c36720Hc8 = c36722HcA.A01;
                C24750yX.A0G(str, 0);
                c36720Hc8.A00.write(str, byteArray);
                C18O.A1K(C0RG.A01, 0, C0RG.A00);
                Object obj = c36722HcA.A05.get();
                C24750yX.A0C(obj);
                C36722HcA.A01(c36722HcA, C05A.A0B(C05A.A0A((Map) obj), C18N.A17(str, new DiskCacheMetadata(j, bloksComponentQueryResources))));
                AbstractC40851qU.A00();
                return C0Es.A00;
            } finally {
            }
        } catch (Throwable th) {
            AbstractC40851qU.A00();
            throw th;
        }
    }
}
