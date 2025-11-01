package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: X.5p1 */
/* loaded from: classes4.dex */
public final class RunnableC122115p1 implements Runnable {
    public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$7";
    public final /* synthetic */ C0I5 A00;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl A01;
    public final /* synthetic */ List A02;

    public RunnableC122115p1(C0I5 c0i5, ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, List list) {
        this.A01 = shortcutInfoCompatSaverImpl;
        this.A02 = list;
        this.A00 = c0i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0006 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Resources.NotFoundException {
        String resourceName;
        String absolutePath;
        final Bitmap bitmapA04;
        for (C122045os c122045os : this.A02) {
            Set set = c122045os.A0F;
            if (set != null && !set.isEmpty()) {
                final ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.A01;
                IconCompat iconCompat = c122045os.A09;
                if (iconCompat == null) {
                    resourceName = null;
                    absolutePath = null;
                    C122095oz c122095oz = new C122095oz(c122045os);
                    c122095oz.A00.A09 = null;
                    C122105p0 c122105p0 = new C122105p0(c122095oz.A00(), resourceName, absolutePath);
                    IconCompat iconCompat2 = c122045os.A09;
                    final String str = c122105p0.A01;
                    bitmapA04 = str == null ? iconCompat2.A04() : null;
                    final String str2 = c122045os.A0D;
                    shortcutInfoCompatSaverImpl.A04.put(str2, c122105p0);
                    if (bitmapA04 == null) {
                        Runnable runnable = new Runnable() { // from class: X.5p2
                            public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$8";

                            @Override // java.lang.Runnable
                            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                Bitmap bitmap = bitmapA04;
                                String str3 = str;
                                if (TextUtils.isEmpty(str3)) {
                                    throw AnonymousClass001.A0L("path is empty");
                                }
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                                    try {
                                        if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                                            fileOutputStream.close();
                                        } else {
                                            Log.wtf("ShortcutInfoCompatSaver", "Unable to compress bitmap");
                                            throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("Unable to compress bitmap for saving ", str3));
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th2) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        }
                                        throw th;
                                    }
                                } catch (IOException | OutOfMemoryError | RuntimeException e) {
                                    Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e);
                                    throw C18N.A0r(AbstractC10760Rg.A0Z("Unable to write bitmap to file ", str3), e);
                                }
                            }
                        };
                        final C0I5 c0i5 = new C0I5();
                        shortcutInfoCompatSaverImpl.A06.submit(new RunnableC122135p3(c0i5, shortcutInfoCompatSaverImpl, runnable));
                        Future future = (Future) shortcutInfoCompatSaverImpl.A03.put(str2, c0i5);
                        if (future != null) {
                            future.cancel(false);
                        }
                        c0i5.addListener(new Runnable() { // from class: X.5p4
                            public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$7$1";

                            @Override // java.lang.Runnable
                            public void run() throws ExecutionException, InterruptedException {
                                RunnableC122115p1 runnableC122115p1 = this.A00;
                                runnableC122115p1.A01.A03.remove(str2);
                                ListenableFuture listenableFuture = c0i5;
                                if (listenableFuture.isCancelled()) {
                                    return;
                                }
                                try {
                                    listenableFuture.get();
                                } catch (Exception e) {
                                    runnableC122115p1.A00.A07(e);
                                }
                            }
                        }, shortcutInfoCompatSaverImpl.A05);
                    }
                } else {
                    int type = iconCompat.A02;
                    if (type == -1) {
                        type = ((Icon) iconCompat.A06).getType();
                    }
                    if (type == 1) {
                        absolutePath = new File(shortcutInfoCompatSaverImpl.A01, UUID.randomUUID().toString()).getAbsolutePath();
                        resourceName = null;
                        C122095oz c122095oz2 = new C122095oz(c122045os);
                        c122095oz2.A00.A09 = null;
                        C122105p0 c122105p02 = new C122105p0(c122095oz2.A00(), resourceName, absolutePath);
                        IconCompat iconCompat22 = c122045os.A09;
                        final String str3 = c122105p02.A01;
                        if (str3 == null) {
                        }
                        final String str22 = c122045os.A0D;
                        shortcutInfoCompatSaverImpl.A04.put(str22, c122105p02);
                        if (bitmapA04 == null) {
                        }
                    } else if (type != 2) {
                        if (type != 5) {
                        }
                        C122095oz c122095oz22 = new C122095oz(c122045os);
                        c122095oz22.A00.A09 = null;
                        C122105p0 c122105p022 = new C122105p0(c122095oz22.A00(), resourceName, absolutePath);
                        IconCompat iconCompat222 = c122045os.A09;
                        final String str32 = c122105p022.A01;
                        if (str32 == null) {
                        }
                        final String str222 = c122045os.A0D;
                        shortcutInfoCompatSaverImpl.A04.put(str222, c122105p022);
                        if (bitmapA04 == null) {
                        }
                    } else {
                        resourceName = shortcutInfoCompatSaverImpl.A00.getResources().getResourceName(iconCompat.A03());
                        absolutePath = null;
                        C122095oz c122095oz222 = new C122095oz(c122045os);
                        c122095oz222.A00.A09 = null;
                        C122105p0 c122105p0222 = new C122105p0(c122095oz222.A00(), resourceName, absolutePath);
                        IconCompat iconCompat2222 = c122045os.A09;
                        final String str322 = c122105p0222.A01;
                        if (str322 == null) {
                        }
                        final String str2222 = c122045os.A0D;
                        shortcutInfoCompatSaverImpl.A04.put(str2222, c122105p0222);
                        if (bitmapA04 == null) {
                        }
                    }
                }
            }
        }
        this.A01.A02(this.A00);
    }
}
