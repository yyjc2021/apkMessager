package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.video.heroplayer.service.HeroKeepAliveService;

/* renamed from: X.4sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103484sg {
    public static C103484sg A04;
    public static volatile boolean A05;
    public final Context A00;
    public volatile Intent A01;
    public volatile ServiceConnection A02 = new ServiceConnection() { // from class: X.4sl
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Object[] objArr = new Object[0];
            if (AbstractC103564sq.A00) {
                AbstractC103564sq.A02("HeroKeepAliveService.Client", "Service Connected", objArr);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AbstractC103564sq.A02("HeroKeepAliveService.Client", "Service Disconnected", C18N.A1Z());
        }
    };
    public volatile Boolean A03;

    public C103484sg(Context context) {
        this.A00 = context;
        this.A01 = new Intent(context, (Class<?>) HeroKeepAliveService.class);
    }
}
