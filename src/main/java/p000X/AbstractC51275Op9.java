package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Op9 */
/* loaded from: classes10.dex */
public abstract class AbstractC51275Op9 {
    public ConcurrentHashMap A00 = AbstractC50863Ofy.A15();

    public abstract Typeface A01(Context context, Resources resources, C54179Qxl c54179Qxl, int i);

    public Typeface A02(Context context, Resources resources, String str, int i, int i2) {
        File fileA00 = AbstractC53789QbI.A00(context);
        if (fileA00 == null) {
            return null;
        }
        try {
            if (AbstractC53789QbI.A02(resources, fileA00, i)) {
                return Typeface.createFromFile(fileA00.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA00.delete();
        }
    }

    public Typeface A03(Context context, C52630Pqc[] c52630PqcArr, int i) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean zA1U;
        Typeface typefaceA05;
        boolean zA1U2;
        C51399OsV c51399OsV = (C51399OsV) this;
        int length = c52630PqcArr.length;
        if (length >= 1) {
            Method method = c51399OsV.A02;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            if (AnonymousClass001.A1S(method)) {
                HashMap mapA0w = AnonymousClass001.A0w();
                for (C52630Pqc c52630Pqc : c52630PqcArr) {
                    if (c52630Pqc.A00 == 0) {
                        Uri uri = c52630Pqc.A03;
                        if (!mapA0w.containsKey(uri)) {
                            mapA0w.put(uri, AbstractC53789QbI.A01(context, uri));
                        }
                    }
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w);
                Object objNewInstance = null;
                try {
                    objNewInstance = c51399OsV.A00.newInstance(null);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                }
                if (objNewInstance != null) {
                    boolean z = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            C52630Pqc c52630Pqc2 = c52630PqcArr[i2];
                            Object obj = mapUnmodifiableMap.get(c52630Pqc2.A03);
                            if (obj != null) {
                                try {
                                    zA1U2 = AnonymousClass001.A1U(c51399OsV.A03.invoke(objNewInstance, obj, Integer.valueOf(c52630Pqc2.A01), null, Integer.valueOf(c52630Pqc2.A02), Integer.valueOf(c52630Pqc2.A04 ? 1 : 0)));
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zA1U2 = false;
                                }
                                if (!zA1U2) {
                                    break;
                                }
                                z = true;
                            }
                            i2++;
                        } else if (z) {
                            try {
                                zA1U = AnonymousClass001.A1U(c51399OsV.A04.invoke(objNewInstance, null));
                            } catch (IllegalAccessException | InvocationTargetException unused3) {
                                zA1U = false;
                            }
                            if (zA1U && (typefaceA05 = c51399OsV.A05(objNewInstance)) != null) {
                                return Typeface.create(typefaceA05, i);
                            }
                        }
                    }
                    c51399OsV.A01.invoke(objNewInstance, null);
                }
            } else {
                C52630Pqc c52630PqcA04 = c51399OsV.A04(c52630PqcArr, i);
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c52630PqcA04.A03, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c52630PqcA04.A02).setItalic(c52630PqcA04.A04).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } finally {
                        }
                    }
                } catch (IOException | IllegalAccessException | InvocationTargetException unused4) {
                }
            }
        }
        return null;
    }

    public C52630Pqc A04(C52630Pqc[] c52630PqcArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean zA1N = AnonymousClass001.A1N(i & 2);
        C52630Pqc c52630Pqc = null;
        int i3 = Integer.MAX_VALUE;
        for (C52630Pqc c52630Pqc2 : c52630PqcArr) {
            int iA0D = (AbstractC36435HSq.A0D(c52630Pqc2.A02, i2) * 2) + (c52630Pqc2.A04 == zA1N ? 0 : 1);
            if (c52630Pqc == null || i3 > iA0D) {
                c52630Pqc = c52630Pqc2;
                i3 = iA0D;
            }
        }
        return c52630Pqc;
    }
}
