package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class NFT {
    public static final Map A0D = AnonymousClass001.A0w();
    public Context A00;
    public Intent A01;
    public ServiceConnection A02;
    public IBinder.DeathRecipient A03;
    public IInterface A04;
    public C48297Myp A05;
    public NBC A06;
    public Object A07;
    public WeakReference A08;
    public List A09;
    public Set A0A;
    public AtomicInteger A0B;
    public boolean A0C;

    public static final void A00(NFT nft) {
        synchronized (nft.A07) {
            Set set = nft.A0A;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((AnonymousClass415) it.next()).A04(AbstractC44813L6s.A08("com.google.android.finsky.inappreviewservice.InAppReviewService"));
            }
            set.clear();
        }
    }

    public final Handler A01() {
        Handler handler;
        Map map = A0D;
        synchronized (map) {
            if (!map.containsKey("com.google.android.finsky.inappreviewservice.InAppReviewService")) {
                map.put("com.google.android.finsky.inappreviewservice.InAppReviewService", AnonymousClass001.A0A(new HandlerThread("com.google.android.finsky.inappreviewservice.InAppReviewService", 10)));
            }
            handler = (Handler) map.get("com.google.android.finsky.inappreviewservice.InAppReviewService");
        }
        return handler;
    }
}
