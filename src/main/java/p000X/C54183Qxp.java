package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qxp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54183Qxp implements InterfaceC55594RlG {
    public Context A00;

    @Override // p000X.InterfaceC55594RlG
    public void Bdt(final AbstractC52804Ptf abstractC52804Ptf) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC51037Oiw("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: X.RSm
            public static final String __redex_internal_original_name = "EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0";

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
            
                r10 = r2.authority;
                r9 = ((android.content.pm.PackageItemInfo) r2).packageName;
                r8 = r5.getPackageInfo(r9, 64).signatures;
                r5 = p000X.AnonymousClass001.A0t();
                r2 = r8.length;
                r1 = 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
            
                if (r1 >= r2) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
            
                r5.add(r8[r1].toByteArray());
                r1 = r1 + 1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
            
                r5 = new p000X.QOA(r10, r9, "emojicompat-emoji-font", java.util.Collections.singletonList(r5));
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
            
                r1 = p000X.QBG.A00;
                r2 = new p000X.C54184Qxq();
                r2.A04 = p000X.AnonymousClass001.A0S();
                r2.A00 = r7.getApplicationContext();
                r2.A01 = r5;
                r2.A03 = r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
            
                redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0084, code lost:
            
                new p000X.C54182Qxo();
                r1 = r2.A04;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x008b, code lost:
            
                monitor-enter(r1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x008c, code lost:
            
                r2.A05 = r3;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
            
                monitor-exit(r1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
            
                r2.Bdt(new p000X.OsY(r4, r6, r3));
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x0097, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
            
                throw r0;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ApplicationInfo applicationInfo;
                C54183Qxp c54183Qxp = this;
                AbstractC52804Ptf abstractC52804Ptf2 = abstractC52804Ptf;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                try {
                    Context context = c54183Qxp.A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    PackageManager packageManager = context.getPackageManager();
                    C06D.A03(packageManager, "Package manager required to locate emoji font provider");
                    Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ProviderInfo providerInfo = it.next().providerInfo;
                        if (providerInfo != null && (applicationInfo = ((ComponentInfo) providerInfo).applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                            try {
                                break;
                            } catch (PackageManager.NameNotFoundException e) {
                                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                                throw AnonymousClass001.A0T("EmojiCompat font provider not available on this device.");
                            }
                        }
                    }
                } catch (Throwable th) {
                    abstractC52804Ptf2.A01(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }
}
